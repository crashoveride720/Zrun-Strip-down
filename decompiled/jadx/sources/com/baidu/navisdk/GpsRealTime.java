package com.baidu.navisdk;

import android.location.Location;
import com.baidu.navisdk.comapi.geolocate.InterfaceC4554b;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.logic.C7369k;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.exception.ComInitException;
import com.baidu.platform.comapi.exception.InvalidComException;
import com.baidu.platform.comapi.longlink.ELongLinkStatus;
import com.baidu.platform.comapi.longlink.LongLinkClient;
import com.baidu.platform.comapi.longlink.LongLinkDataCallback;
import com.baidu.platform.comapi.longlink.LongLinkFileData;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import com.zijun.baidu.location.BaiduLocationProvider;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public class GpsRealTime {
    private float maxV = LlmConfig.TEMPERATURE_MIN;
    private float maxAcc = LlmConfig.TEMPERATURE_MIN;
    private long lastGpsTime = 0;
    private long firstPointTime = 0;
    private Location lastGps = null;
    private Location lastLastGps = null;
    private byte[] cuidByte = null;
    private byte[] versionByte = new byte[4];
    private List<Byte> mGpsData = null;
    private int mGpsNum = 0;
    private boolean isStarted = false;
    private boolean inBackground = false;
    private LongLinkClient mLongLinkClient = null;
    private LongLinkDataCallback mLongLinkDataCallback = null;
    private InterfaceC4554b mLocationListener = new InterfaceC4554b() { // from class: com.baidu.navisdk.GpsRealTime.1
        @Override // com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onGpsStatusChange(boolean z10, boolean z11) {
        }

        @Override // com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onLocationChange(C4906l c4906l) {
        }

        @Override // com.baidu.navisdk.comapi.geolocate.InterfaceC4554b
        public void onWGS84LocationChange(C4906l c4906l, C4906l c4906l2) {
            Location location = new Location("GPS");
            location.setTime(System.currentTimeMillis());
            location.setLongitude(c4906l.f23359b);
            location.setLatitude(c4906l.f23358a);
            location.setSpeed(c4906l.f23360c);
            location.setBearing(c4906l.f23362e);
            GpsRealTime.this.updateLocation(location);
        }
    };

    private void addFirstGps(Location location) {
        this.firstPointTime = System.currentTimeMillis();
        addInt((int) (location.getTime() / 1000));
        addInt((int) (location.getLongitude() * 1000000.0d));
        addInt((int) (location.getLatitude() * 1000000.0d));
        int i10 = !location.hasBearing() ? 1 : 0;
        int i11 = !location.hasSpeed() ? 1 : 0;
        if (i10 > 0) {
            this.mGpsData.add(Byte.valueOf(CommandCode.COMMAND_SET_REAL_SYNCH));
        } else {
            this.mGpsData.add(Byte.valueOf((byte) (((byte) (((int) (location.getBearing() / 15.0f)) & 255)) & CommandCode.COMMAND_SEND_NAVIGATION)));
        }
        if (i11 > 0) {
            this.mGpsData.add((byte) -128);
        } else {
            this.mGpsData.add(Byte.valueOf((byte) (((byte) (((int) ((((double) location.getSpeed()) * 3.6d) / 4.0d)) & 255)) & 127)));
        }
        this.lastGps = location;
    }

    private void addInt(int i10) {
        byte[] bArrIntToByte = intToByte(i10);
        for (int i11 = 0; i11 < 4; i11++) {
            this.mGpsData.add(Byte.valueOf(bArrIntToByte[i11]));
        }
    }

    private void addNextGps(Location location) {
        if (location == null) {
            return;
        }
        int longitude = (int) ((location.getLongitude() - this.lastGps.getLongitude()) * 1000000.0d);
        int latitude = (int) ((location.getLatitude() - this.lastGps.getLatitude()) * 1000000.0d);
        int i10 = !location.hasBearing() ? 1 : 0;
        int i11 = !location.hasSpeed() ? 1 : 0;
        char c10 = longitude > 0 ? (char) 0 : (char) 1;
        int iAbs = Math.abs(longitude);
        char c11 = latitude > 0 ? (char) 0 : (char) 1;
        int iAbs2 = Math.abs(latitude);
        if (this.mGpsNum > 1) {
            this.lastLastGps = this.lastGps;
        }
        this.lastGps = location;
        if (this.lastLastGps != null && location.getTime() > this.lastLastGps.getTime() && this.lastGps.getTime() - this.lastLastGps.getTime() < 5000) {
            long time = this.lastGps.getTime() - this.lastLastGps.getTime();
            float[] fArr = new float[2];
            Location.distanceBetween(this.lastGps.getAltitude(), this.lastGps.getLongitude(), this.lastLastGps.getLatitude(), this.lastLastGps.getLongitude(), fArr);
            double speed = ((fArr[0] - (this.lastLastGps.getSpeed() * time)) * 2.0f) / (time * time);
            if (speed > this.maxAcc) {
                this.maxAcc = (float) speed;
            }
        }
        this.mGpsData.add(Byte.valueOf((byte) (iAbs & 255)));
        this.mGpsData.add(Byte.valueOf((byte) ((iAbs & 65280) >> 8)));
        this.mGpsData.add(Byte.valueOf((byte) (iAbs2 & 255)));
        this.mGpsData.add(Byte.valueOf((byte) ((iAbs2 & 65280) >> 8)));
        if (i10 > 0) {
            byte b10 = c11 > 0 ? (byte) 96 : CommandCode.COMMAND_SET_REAL_SYNCH;
            if (c10 > 0) {
                b10 = (byte) (b10 | (-128));
            }
            this.mGpsData.add(Byte.valueOf(b10));
        } else {
            byte bearing = (byte) (((byte) (((int) (location.getBearing() / 15.0f)) & 255)) & BTConstants.NOTIFY_TYPE_OTHER);
            if (c11 > 0) {
                bearing = (byte) (bearing | CommandCode.COMMAND_SET_NOTIFY);
            }
            if (c10 > 0) {
                bearing = (byte) (bearing | (-128));
            }
            this.mGpsData.add(Byte.valueOf(bearing));
        }
        if (i11 > 0) {
            this.mGpsData.add((byte) -128);
        } else {
            this.mGpsData.add(Byte.valueOf((byte) (((byte) (((int) ((((double) location.getSpeed()) * 3.6d) / 4.0d)) & 255)) & 127)));
        }
    }

    private void checkNetwork() {
        List<Byte> list;
        if (this.firstPointTime == 0 || System.currentTimeMillis() - this.firstPointTime < BaiduLocationProvider.GPS_WAIT_TIMEOUT_MS || (list = this.mGpsData) == null) {
            return;
        }
        int size = list.size();
        this.mGpsData.set(0, Byte.valueOf((byte) (size & 255)));
        this.mGpsData.set(1, Byte.valueOf((byte) ((65280 & size) >> 8)));
        this.mGpsData.set(3, Byte.valueOf((byte) (this.mGpsNum & 255)));
        byte[] bArr = new byte[size];
        for (int i10 = 0; i10 < size; i10++) {
            bArr[i10] = this.mGpsData.get(i10).byteValue();
        }
        uploadData(bArr);
        reset();
    }

    private byte[] encode(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes();
        byte bNextInt = (byte) new Random().nextInt(255);
        byte bNextInt2 = (byte) new Random().nextInt(255);
        byte[] bArr = new byte[bytes.length + 2];
        int length = bytes.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            bArr[i11] = (byte) (bytes[i10] ^ bNextInt);
            i10++;
            i11++;
        }
        bArr[i11] = bNextInt;
        bArr[i11 + 1] = bNextInt2;
        return bArr;
    }

    private void init() {
        String[] strArrSplit = C4820j.m21707b().split("\\.");
        int length = strArrSplit.length;
        byte[] bArr = this.versionByte;
        bArr[0] = 0;
        bArr[1] = 0;
        bArr[2] = 0;
        bArr[3] = 0;
        if (length >= 4) {
            length = 4;
        }
        for (int i10 = 0; i10 < length; i10++) {
            try {
                this.versionByte[i10] = (byte) (Integer.valueOf(strArrSplit[i10]).intValue() & 255);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        this.cuidByte = encode(C7261e0.m38058g() + SystemInfoUtil.COLON + C7261e0.m38054e());
    }

    private void initGpsData() {
        this.mGpsData.add((byte) 0);
        this.mGpsData.add((byte) 0);
        boolean z10 = this.inBackground;
        List<Byte> list = this.mGpsData;
        if (z10) {
            list.add(Byte.valueOf(CommandCode.COMMAND_TEST_SET_ADDRESS));
        } else {
            list.add((byte) -66);
        }
        this.mGpsData.add((byte) 0);
        this.mGpsData.add(Byte.valueOf(this.versionByte[0]));
        this.mGpsData.add(Byte.valueOf(this.versionByte[1]));
        this.mGpsData.add(Byte.valueOf(this.versionByte[2]));
        this.mGpsData.add(Byte.valueOf(this.versionByte[3]));
        int length = this.cuidByte.length;
        this.mGpsData.add(Byte.valueOf((byte) ((length + 1) & 255)));
        for (int i10 = 0; i10 < length; i10++) {
            this.mGpsData.add(Byte.valueOf(this.cuidByte[i10]));
        }
    }

    private synchronized void initLinkClient() throws ComInitException, InvalidComException {
        try {
            if (this.mLongLinkClient == null) {
                LongLinkClient longLinkClientCreate = LongLinkClient.create(6);
                this.mLongLinkClient = longLinkClientCreate;
                longLinkClientCreate.start();
                if (this.mLongLinkDataCallback == null) {
                    this.mLongLinkDataCallback = new LongLinkDataCallback() { // from class: com.baidu.navisdk.GpsRealTime.2
                        @Override // com.baidu.platform.comapi.longlink.LongLinkDataCallback
                        public boolean onReceiveData(ELongLinkStatus eLongLinkStatus, int i10, byte[] bArr, boolean z10) {
                            LogUtil.out("GpsRealTime", "onReceiveData:reqId:" + i10 + " status:" + eLongLinkStatus + " data: " + new String(bArr));
                            return true;
                        }
                    };
                }
                this.mLongLinkClient.register(this.mLongLinkDataCallback);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private byte[] intToByte(int i10) {
        return new byte[]{(byte) (i10 & 255), (byte) ((65280 & i10) >> 8), (byte) ((16711680 & i10) >> 16), (byte) ((i10 & (-16777216)) >> 24)};
    }

    private void recordLocation(Location location) {
        if (System.currentTimeMillis() - this.lastGpsTime < 1000 || location == null) {
            return;
        }
        this.lastGpsTime = System.currentTimeMillis();
        if (location.hasSpeed() && location.getSpeed() > this.maxV) {
            this.maxV = location.getSpeed();
        }
        try {
            if (this.mGpsData == null) {
                this.mGpsData = new ArrayList();
                initGpsData();
                addFirstGps(location);
            } else {
                addNextGps(location);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        this.mGpsNum++;
    }

    private synchronized void releaseLinkClient() {
        LongLinkClient longLinkClient = this.mLongLinkClient;
        if (longLinkClient != null) {
            try {
                longLinkClient.unRegister(this.mLongLinkDataCallback);
                this.mLongLinkClient.stop();
                this.mLongLinkClient.release();
                this.mLongLinkClient = null;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    private void reset() {
        this.mGpsData = null;
        this.firstPointTime = 0L;
        this.mGpsNum = 0;
        this.lastGps = null;
        this.lastLastGps = null;
        this.maxV = LlmConfig.TEMPERATURE_MIN;
        this.maxAcc = LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateLocation(Location location) {
        if (!this.isStarted) {
            start();
        }
        recordLocation(location);
        checkNetwork();
    }

    private void uploadData(byte[] bArr) {
        if (bArr.length <= 0) {
            return;
        }
        try {
            initLinkClient();
            ArrayList<LongLinkFileData> arrayList = new ArrayList<>();
            LongLinkFileData longLinkFileData = new LongLinkFileData();
            longLinkFileData.fileName = "location.dat";
            String str = "filename=" + longLinkFileData.fileName;
            longLinkFileData.binData = Arrays.copyOf(bArr, bArr.length);
            arrayList.add(longLinkFileData);
            this.mLongLinkClient.sendFileData(str, arrayList);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public void setInBackground(boolean z10) {
        this.inBackground = z10;
    }

    public void start() {
        if (this.isStarted) {
            return;
        }
        this.isStarted = true;
        init();
        C7369k.m38753r().m38692a(this.mLocationListener);
    }

    public void stop() {
        if (this.isStarted) {
            this.isStarted = false;
            reset();
            releaseLinkClient();
            C7369k.m38753r().m38699b(this.mLocationListener);
        }
    }
}
