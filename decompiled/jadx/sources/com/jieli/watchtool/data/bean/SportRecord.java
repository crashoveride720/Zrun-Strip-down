package com.jieli.watchtool.data.bean;

import android.content.Context;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.jl_rcsp.util.RcspUtil;
import com.qix.library.command.CommandCode;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SportRecord {
    public static final int TYPE_INDOOR = 2;
    public static final int TYPE_NONE = 0;
    public static final int TYPE_OUTDOOR = 1;
    private byte[] data;
    private List<Info> dataList;
    private short distance;
    private short duration;
    private byte internal;
    private short kcal;
    private short recoveryTime;
    private byte[] reserve;
    private long startTime;
    private int step;
    private long stopTime;
    private boolean sync;
    private byte type;
    private String uid;
    private byte version;

    public static class Info {
        public int heart;
        public float speed;
        public int stride;
        public long time;

        public String toString() {
            return "BaseData{speed=" + this.speed + ", stride=" + this.stride + ", heart=" + this.heart + ", time=" + this.time + '}';
        }
    }

    public static SportRecord from(byte[] bArr) {
        int i10;
        SportRecord sportRecord = new SportRecord();
        sportRecord.setData(bArr);
        sportRecord.setType(bArr[0]);
        byte b10 = 1;
        sportRecord.setVersion(bArr[1]);
        byte b11 = bArr[2];
        sportRecord.setInternal(b11);
        int i11 = b11 * CommandCode.COMMAND_RET_AI_DIAL_CMD;
        byte[] bArr2 = new byte[10];
        System.arraycopy(bArr, 3, bArr2, 0, 10);
        sportRecord.setReserve(bArr2);
        System.out.println("SportRecord\tspace = " + i11 + "\ttype = " + ((int) sportRecord.getType()) + "\tversion = " + ((int) sportRecord.getVersion()));
        ArrayList arrayList = new ArrayList();
        int i12 = 13;
        long j10 = 0;
        long time = 0L;
        while (i12 < bArr.length) {
            byte b12 = bArr[i12];
            int i13 = i12 + 2;
            byte b13 = bArr[i12 + 1];
            if (b13 < b10) {
                JL_Log.m62986e("SportRecord", "error len  index = " + i13 + "\tlen = " + ((int) b13));
                i12 = i13;
                break;
            }
            if (b12 == 0) {
                time = toTime(bArr, i13);
                if (sportRecord.getStartTime() == j10) {
                    sportRecord.setStartTime(time);
                }
                System.out.println("startTime = " + CalendarUtil.serverDateFormat().format(new Date(time)));
            } else if (b12 == b10 && (i10 = i12 + 6) < bArr.length) {
                Info info = new Info();
                time += (long) i11;
                info.time = time;
                info.heart = bArr[i13] & 255;
                info.stride = CHexConver.bytesToInt(bArr[i12 + 4], bArr[i12 + 3]);
                info.speed = CHexConver.bytesToInt(bArr[i10], bArr[i12 + 5]) * 0.01f;
                arrayList.add(info);
                System.out.println("数据包 = " + info.toString());
            } else if (b12 == 2) {
                long time2 = toTime(bArr, i13);
                sportRecord.setStopTime(time2);
                System.out.println("pauseTime = " + CalendarUtil.serverDateFormat().format(new Date(time2)));
            } else {
                if (b12 == -1) {
                    long time3 = toTime(bArr, i13);
                    sportRecord.setStopTime(time3);
                    System.out.println("stopTime = " + CalendarUtil.serverDateFormat().format(new Date(time3)));
                    i12 = i13 + b13;
                    break;
                }
                System.out.println("SportRecord\t错误flag = " + ((int) b12) + "\tindex = " + String.format("0X%x", Integer.valueOf(i13)));
            }
            i12 = i13 + b13;
            b10 = 1;
            j10 = 0;
        }
        if (bArr.length < i12 + 14) {
            return sportRecord;
        }
        sportRecord.dataList = arrayList;
        sportRecord.setDuration(CHexConver.bytesToShort(bArr[i12 + 1], bArr[i12]));
        sportRecord.setDistance(CHexConver.bytesToShort(bArr[i12 + 7], bArr[i12 + 6]));
        sportRecord.setKcal(CHexConver.bytesToShort(bArr[i12 + 9], bArr[i12 + 8]));
        sportRecord.setStep(CHexConver.bytesLittleToInt(bArr, i12 + 10, 4));
        sportRecord.setRecoveryTime(CHexConver.bytesToShort(bArr[i12 + 15], bArr[i12 + 14]));
        return sportRecord;
    }

    public static SportRecord fromHeader(byte[] bArr) {
        SportRecord sportRecord = new SportRecord();
        sportRecord.setData(bArr);
        sportRecord.setType(bArr[0]);
        sportRecord.setVersion(bArr[1]);
        byte b10 = bArr[2];
        sportRecord.setInternal(b10);
        int i10 = b10 * CommandCode.COMMAND_RET_AI_DIAL_CMD;
        byte[] bArr2 = new byte[10];
        System.arraycopy(bArr, 3, bArr2, 0, 10);
        sportRecord.setReserve(bArr2);
        System.out.println("SportRecord\tspace = " + i10 + "\ttype = " + ((int) sportRecord.getType()) + "\tversion = " + ((int) sportRecord.getVersion()));
        new ArrayList();
        int i11 = 13;
        while (i11 < bArr.length) {
            int i12 = i11 + 1;
            byte b11 = bArr[i11];
            int i13 = i11 + 2;
            byte b12 = bArr[i12];
            if (b12 < 1) {
                JL_Log.m62986e("SportRecord", "error len  index = " + i13 + "\tlen = " + ((int) b12));
                return sportRecord;
            }
            if (b11 == 0) {
                sportRecord.setStartTime(toTime(bArr, i13));
                return sportRecord;
            }
            i11 = i13 + b12;
        }
        return sportRecord;
    }

    public static SportRecord test(Context context) throws IOException {
        InputStream inputStreamOpen = context.getAssets().open("5678.SPT");
        byte[] bArr = new byte[inputStreamOpen.available()];
        inputStreamOpen.read(bArr);
        SportRecord sportRecordFrom = from(bArr);
        System.out.println(sportRecordFrom.toString());
        return sportRecordFrom;
    }

    private static long toTime(byte[] bArr, int i10) {
        return RcspUtil.intToTime(CHexConver.bytesLittleToInt(bArr, i10, 4));
    }

    public byte[] getData() {
        return this.data;
    }

    public short getDistance() {
        return this.distance;
    }

    public short getDuration() {
        return this.duration;
    }

    public byte getInternal() {
        return this.internal;
    }

    public short getKcal() {
        return this.kcal;
    }

    public short getRecoveryTime() {
        return this.recoveryTime;
    }

    public byte[] getReserve() {
        return this.reserve;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public int getStep() {
        return this.step;
    }

    public long getStopTime() {
        return this.stopTime;
    }

    public byte getType() {
        return this.type;
    }

    public String getUid() {
        return this.uid;
    }

    public byte getVersion() {
        return this.version;
    }

    public boolean isSync() {
        return this.sync;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public void setDistance(short s10) {
        this.distance = s10;
    }

    public void setDuration(short s10) {
        this.duration = s10;
    }

    public void setInternal(byte b10) {
        this.internal = b10;
    }

    public void setKcal(short s10) {
        this.kcal = s10;
    }

    public void setRecoveryTime(short s10) {
        this.recoveryTime = s10;
    }

    public void setReserve(byte[] bArr) {
        this.reserve = bArr;
    }

    public void setStartTime(long j10) {
        this.startTime = j10;
    }

    public void setStep(int i10) {
        this.step = i10;
    }

    public void setStopTime(long j10) {
        this.stopTime = j10;
    }

    public void setSync(boolean z10) {
        this.sync = z10;
    }

    public void setType(byte b10) {
        this.type = b10;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public void setVersion(byte b10) {
        this.version = b10;
    }

    public String toString() {
        SimpleDateFormat simpleDateFormatServerDateFormat = CalendarUtil.serverDateFormat();
        return "SportRecord{, type=" + ((int) this.type) + ", startTime=" + simpleDateFormatServerDateFormat.format(new Date(this.startTime)) + ", internal=" + ((int) this.internal) + ", reserve=" + CHexConver.byte2HexStr(this.reserve) + ", duration=" + ((int) this.duration) + ", stopTime=" + simpleDateFormatServerDateFormat.format(new Date(this.stopTime)) + ", distance=" + ((int) this.distance) + ", kcal=" + ((int) this.kcal) + ", step=" + this.step + ", recoveryTime=" + ((int) this.recoveryTime) + ", sync=" + this.sync + ", uid=" + this.uid + ", data=" + CHexConver.byte2HexStr(this.data) + '}';
    }
}
