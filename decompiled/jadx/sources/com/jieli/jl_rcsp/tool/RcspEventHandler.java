package com.jieli.jl_rcsp.tool;

import android.bluetooth.BluetoothDevice;
import android.graphics.Color;
import com.jieli.jl_rcsp.impl.RcspOpImpl;
import com.jieli.jl_rcsp.model.device.AlarmBean;
import com.jieli.jl_rcsp.model.device.AlarmListInfo;
import com.jieli.jl_rcsp.model.device.AttrBean;
import com.jieli.jl_rcsp.model.device.BatteryInfo;
import com.jieli.jl_rcsp.model.device.ChannelInfo;
import com.jieli.jl_rcsp.model.device.DefaultAlarmBell;
import com.jieli.jl_rcsp.model.device.DevStorageInfo;
import com.jieli.jl_rcsp.model.device.DeviceInfo;
import com.jieli.jl_rcsp.model.device.DynamicLimiterParam;
import com.jieli.jl_rcsp.model.device.EqInfo;
import com.jieli.jl_rcsp.model.device.EqPresetInfo;
import com.jieli.jl_rcsp.model.device.ExpandFunction;
import com.jieli.jl_rcsp.model.device.FmStatusInfo;
import com.jieli.jl_rcsp.model.device.ID3MusicInfo;
import com.jieli.jl_rcsp.model.device.IrkMessage;
import com.jieli.jl_rcsp.model.device.LightControlInfo;
import com.jieli.jl_rcsp.model.device.MusicNameInfo;
import com.jieli.jl_rcsp.model.device.MusicStatusInfo;
import com.jieli.jl_rcsp.model.device.PlayModeInfo;
import com.jieli.jl_rcsp.model.device.ReverberationParam;
import com.jieli.jl_rcsp.model.device.VoiceMode;
import com.jieli.jl_rcsp.model.device.VolumeInfo;
import com.jieli.jl_rcsp.model.device.health.AutomaticPressureDetection;
import com.jieli.jl_rcsp.model.device.health.BloodOxygenMeasurementAlert;
import com.jieli.jl_rcsp.model.device.health.DisconnectReminder;
import com.jieli.jl_rcsp.model.device.health.EmergencyContact;
import com.jieli.jl_rcsp.model.device.health.ExerciseHeartRateReminder;
import com.jieli.jl_rcsp.model.device.health.FallDetection;
import com.jieli.jl_rcsp.model.device.health.HealthSettingInfo;
import com.jieli.jl_rcsp.model.device.health.HeartRateMeasure;
import com.jieli.jl_rcsp.model.device.health.LiftWristDetection;
import com.jieli.jl_rcsp.model.device.health.SedentaryReminder;
import com.jieli.jl_rcsp.model.device.health.SensorInfo;
import com.jieli.jl_rcsp.model.device.health.SleepDetection;
import com.jieli.jl_rcsp.model.device.health.UserInfo;
import com.jieli.jl_rcsp.tool.callback.RcspEventListenerManager;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.JL_Log;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RcspEventHandler {

    /* JADX INFO: renamed from: c */
    public static final String f65292c = "rcsp_handler";

    /* JADX INFO: renamed from: d */
    public static final int f65293d = 64;

    /* JADX INFO: renamed from: a */
    public final RcspOpImpl f65294a;

    /* JADX INFO: renamed from: b */
    public final RcspEventListenerManager f65295b;

    public RcspEventHandler(RcspOpImpl rcspOpImpl, RcspEventListenerManager rcspEventListenerManager) {
        this.f65294a = rcspOpImpl;
        this.f65295b = rcspEventListenerManager;
    }

    /* JADX INFO: renamed from: a */
    public final void m62732a(BluetoothDevice bluetoothDevice, byte[] bArr) {
        JL_Log.m62984d(f65292c, "parseFixedLenData", "data ---> " + CHexConver.byte2HexStr(bArr));
        DeviceInfo deviceInfo = this.f65294a.getDeviceInfo(bluetoothDevice);
        if (deviceInfo == null) {
            return;
        }
        ExpandFunction expandFunction = deviceInfo.getExpandFunction();
        int i10 = 4;
        if (bArr.length >= 4) {
            int iBytesToInt = CHexConver.bytesToInt(bArr, 0, 4);
            if (expandFunction == null) {
                expandFunction = new ExpandFunction();
                expandFunction.setMask(iBytesToInt);
            } else {
                expandFunction.setMask(expandFunction.getMask() | iBytesToInt);
            }
            if ((iBytesToInt & 1) == 1 && bArr.length >= 9) {
                byte[] bArr2 = new byte[5];
                System.arraycopy(bArr, 4, bArr2, 0, 5);
                expandFunction.putData(0, bArr2);
                this.f65295b.onExpandFunction(bluetoothDevice, 0, bArr2);
                ReverberationParam data = ReverberationParam.parseData(bArr2);
                if (data != null) {
                    this.f65295b.onReverberation(bluetoothDevice, data);
                }
                i10 = 9;
            }
            if ((iBytesToInt & 2) == 2 && bArr.length >= i10 + 2) {
                byte[] bArr3 = new byte[2];
                System.arraycopy(bArr, i10, bArr3, 0, 2);
                expandFunction.putData(1, bArr3);
                this.f65295b.onExpandFunction(bluetoothDevice, 1, bArr3);
                DynamicLimiterParam data2 = DynamicLimiterParam.parseData(bArr3);
                if (data2 != null) {
                    this.f65295b.onDynamicLimiter(bluetoothDevice, data2);
                }
            }
            deviceInfo.setExpandFunction(expandFunction);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m62734b(BluetoothDevice bluetoothDevice, List<AttrBean> list) {
        DeviceInfo deviceInfo;
        String strConcat;
        String strConcat2;
        String strConcat3;
        String str;
        if (list == null || (deviceInfo = this.f65294a.getDeviceInfo(bluetoothDevice)) == null) {
            return;
        }
        ID3MusicInfo iD3MusicInfo = deviceInfo.getiD3MusicInfo();
        if (iD3MusicInfo == null) {
            iD3MusicInfo = new ID3MusicInfo();
        }
        ID3MusicInfo iD3MusicInfo2 = iD3MusicInfo;
        boolean z10 = false;
        for (AttrBean attrBean : list) {
            byte[] attrData = attrBean.getAttrData();
            if (attrData != null && attrData.length != 0) {
                switch (attrBean.getType()) {
                    case 0:
                        String strByte2HexStr = CHexConver.byte2HexStr(attrData);
                        try {
                            strConcat = new String(attrData, StandardCharsets.UTF_8);
                        } catch (Exception e10) {
                            e10.printStackTrace();
                            strConcat = null;
                        }
                        if (strConcat != null && attrData.length == 64) {
                            strConcat = strConcat.substring(0, strConcat.length() - 1).concat("...");
                        }
                        iD3MusicInfo2.setTitle("00".equals(strByte2HexStr) ? "" : strConcat);
                        break;
                    case 1:
                        String strByte2HexStr2 = CHexConver.byte2HexStr(attrData);
                        try {
                            strConcat2 = new String(attrData, 0, attrData.length, StandardCharsets.UTF_8);
                        } catch (Exception e11) {
                            e11.printStackTrace();
                            strConcat2 = null;
                        }
                        if (strConcat2 != null && attrData.length == 64) {
                            strConcat2 = strConcat2.substring(0, strConcat2.length() - 1).concat("...");
                        }
                        iD3MusicInfo2.setArtist("00".equals(strByte2HexStr2) ? "" : strConcat2);
                        break;
                    case 2:
                        String strByte2HexStr3 = CHexConver.byte2HexStr(attrData);
                        try {
                            strConcat3 = new String(attrData, StandardCharsets.UTF_8);
                        } catch (Exception e12) {
                            e12.printStackTrace();
                            strConcat3 = null;
                        }
                        if (strConcat3 != null && attrData.length == 64) {
                            strConcat3 = strConcat3.substring(0, strConcat3.length() - 1).concat("...");
                        }
                        iD3MusicInfo2.setAlbum("00".equals(strByte2HexStr3) ? "" : strConcat3);
                        break;
                    case 3:
                        int iByteToInt = CHexConver.byteToInt(attrData[0]);
                        JL_Log.m62984d(f65292c, "parseBtData", "id3 number: " + iByteToInt);
                        iD3MusicInfo2.setNumber(iByteToInt);
                        break;
                    case 4:
                        int iBytesToInt = attrData.length >= 2 ? CHexConver.bytesToInt(attrData, 0, 2) : 0;
                        JL_Log.m62984d(f65292c, "parseBtData", "id3 allNum: " + iBytesToInt);
                        iD3MusicInfo2.setTotal(iBytesToInt);
                        break;
                    case 5:
                        try {
                            str = new String(attrData, 0, attrData.length, StandardCharsets.UTF_8);
                        } catch (Exception e13) {
                            e13.printStackTrace();
                            str = null;
                        }
                        JL_Log.m62984d(f65292c, "parseBtData", "id3 genre: " + str);
                        iD3MusicInfo2.setGenre(str);
                        break;
                    case 6:
                        int iBytesToInt2 = attrData.length >= 2 ? CHexConver.bytesToInt(attrData, 0, 2) : 0;
                        JL_Log.m62990i(f65292c, "parseBtData", "id3 allTime: " + iBytesToInt2);
                        iD3MusicInfo2.setTotalTime(iBytesToInt2);
                        break;
                    case 7:
                        boolean z11 = (attrData[0] & 1) == 1;
                        JL_Log.m62984d(f65292c, "parseBtData", "id3 isPlay: " + z11);
                        iD3MusicInfo2.setPlayStatus(z11);
                        break;
                    case 8:
                        int iBytesToInt3 = attrData.length >= 4 ? CHexConver.bytesToInt(attrData, 0, 4) / 1000 : 0;
                        JL_Log.m62984d(f65292c, "parseBtData", "id3 currentTime: " + iBytesToInt3);
                        iD3MusicInfo2.setCurrentTime(iBytesToInt3);
                        break;
                    case 9:
                    default:
                        continue;
                    case 10:
                        IrkMessage irkMessage = new IrkMessage();
                        if (irkMessage.parse(attrData) > 0) {
                            deviceInfo.setIrkMessage(irkMessage);
                            this.f65295b.onIrkMessage(bluetoothDevice, irkMessage);
                        } else {
                            continue;
                        }
                        break;
                }
                z10 = true;
            }
        }
        if (z10) {
            deviceInfo.setiD3MusicInfo(iD3MusicInfo2);
            this.f65295b.onID3MusicInfo(bluetoothDevice, iD3MusicInfo2);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m62735c(BluetoothDevice bluetoothDevice, List<AttrBean> list) {
        DeviceInfo deviceInfo;
        if (list == null || (deviceInfo = this.f65294a.getDeviceInfo(bluetoothDevice)) == null) {
            return;
        }
        for (AttrBean attrBean : list) {
            byte[] attrData = attrBean.getAttrData();
            if (attrData != null && attrData.length != 0) {
                byte type = attrBean.getType();
                int i10 = 1;
                if (type == 0) {
                    FmStatusInfo fmStatusInfo = new FmStatusInfo(CHexConver.byteToInt(attrData[0]) == 1, attrData.length > 1 ? CHexConver.byteToInt(attrData[1]) : 0, attrData.length > 3 ? CHexConver.bytesToInt(attrData[2], attrData[3]) / 10.0f : LlmConfig.TEMPERATURE_MIN, attrData.length > 4 ? CHexConver.byteToInt(attrData[4]) : 0);
                    deviceInfo.setFmStatusInfo(fmStatusInfo);
                    this.f65295b.onFmStatusChange(bluetoothDevice, fmStatusInfo);
                } else if (type == 1) {
                    ArrayList arrayList = new ArrayList();
                    int length = attrData.length;
                    while (length - i10 >= 3) {
                        int iByteToInt = CHexConver.byteToInt(attrData[i10]);
                        float fBytesToInt = CHexConver.bytesToInt(attrData[i10 + 1], attrData[i10 + 2]) / 10.0f;
                        i10 += 3;
                        arrayList.add(new ChannelInfo(iByteToInt, fBytesToInt));
                    }
                    deviceInfo.setChannelInfos(arrayList);
                    this.f65295b.onFmChannelsChange(bluetoothDevice, arrayList);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0090  */
    /* JADX INFO: renamed from: d */
    public final void m62736d(BluetoothDevice bluetoothDevice, List<AttrBean> list) {
        DeviceInfo deviceInfo;
        String str;
        int i10;
        int iBytesToInt;
        if (list == null || (deviceInfo = this.f65294a.getDeviceInfo(bluetoothDevice)) == null) {
            return;
        }
        for (AttrBean attrBean : list) {
            byte[] attrData = attrBean.getAttrData();
            if (attrData != null && attrData.length != 0) {
                byte type = attrBean.getType();
                int iByteToInt = 0;
                if (type == 0) {
                    boolean z10 = (attrData[0] & 1) == 1;
                    if (attrData.length > 4) {
                        byte[] bArr = new byte[4];
                        System.arraycopy(attrData, 1, bArr, 0, 4);
                        int iBytesToInt2 = CHexConver.bytesToInt(bArr) * 1000;
                        if (attrData.length > 8) {
                            System.arraycopy(attrData, 5, bArr, 0, 4);
                            iBytesToInt = CHexConver.bytesToInt(bArr) * 1000;
                            if (attrData.length > 9) {
                                iByteToInt = CHexConver.byteToInt(attrData[9]);
                            }
                        } else {
                            iBytesToInt = 0;
                        }
                        i10 = iByteToInt;
                        iByteToInt = iBytesToInt2;
                    } else {
                        i10 = 0;
                        iBytesToInt = 0;
                    }
                    MusicStatusInfo musicStatusInfo = new MusicStatusInfo(z10, iByteToInt, iBytesToInt, i10);
                    deviceInfo.setMusicStatusInfo(musicStatusInfo);
                    deviceInfo.setCurrentDevIndex(CHexConver.intToByte(musicStatusInfo.getCurrentDev()));
                    this.f65295b.onMusicStatusChange(bluetoothDevice, musicStatusInfo);
                } else if (type != 1) {
                    if (type == 2) {
                        int iByteToInt2 = CHexConver.byteToInt(attrData[0]);
                        JL_Log.m62984d(f65292c, "parseMusicData", "music play mode : " + iByteToInt2);
                        PlayModeInfo playModeInfo = new PlayModeInfo(iByteToInt2);
                        deviceInfo.setPlayModeInfo(playModeInfo);
                        this.f65295b.onPlayModeChange(bluetoothDevice, playModeInfo);
                    }
                } else if (attrData.length > 3) {
                    byte[] bArr2 = new byte[4];
                    System.arraycopy(attrData, 0, bArr2, 0, 4);
                    int iBytesToInt3 = CHexConver.bytesToInt(bArr2);
                    if (attrData.length <= 4) {
                        str = null;
                    } else {
                        boolean z11 = (attrData[4] & 255) == 1;
                        if (attrData.length > 5) {
                            try {
                                str = new String(attrData, 5, attrData.length - 5, z11 ? "gbk" : "utf-16le");
                            } catch (UnsupportedEncodingException e10) {
                                e10.printStackTrace();
                                str = null;
                            }
                        } else {
                            str = null;
                        }
                    }
                    MusicNameInfo musicNameInfo = new MusicNameInfo(iBytesToInt3, str);
                    deviceInfo.setMusicNameInfo(musicNameInfo);
                    deviceInfo.setCluster(musicNameInfo.getCluster());
                    this.f65295b.onMusicNameChange(bluetoothDevice, musicNameInfo);
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m62737e(BluetoothDevice bluetoothDevice, List<AttrBean> list) {
        String str;
        DeviceInfo deviceInfo = this.f65294a.getDeviceInfo(bluetoothDevice);
        if (deviceInfo == null) {
            return;
        }
        for (AttrBean attrBean : list) {
            byte[] attrData = attrBean.getAttrData();
            if (attrData != 0 && attrData.length != 0) {
                int i10 = 1;
                int iBytesToInt = 0;
                switch (attrBean.getType()) {
                    case 0:
                        this.f65295b.onBatteryChange(bluetoothDevice, new BatteryInfo(CHexConver.byteToInt(attrData[0])));
                        break;
                    case 1:
                        int maxVol = deviceInfo.getMaxVol();
                        boolean zIsSupportVolumeSync = deviceInfo.isSupportVolumeSync();
                        int iByteToInt = CHexConver.byteToInt(attrData[0]);
                        deviceInfo.setVolume(iByteToInt);
                        this.f65295b.onVolumeChange(bluetoothDevice, new VolumeInfo(maxVol, iByteToInt, zIsSupportVolumeSync));
                        break;
                    case 2:
                        DevStorageInfo devStorageInfo = new DevStorageInfo();
                        devStorageInfo.parseData(attrData);
                        deviceInfo.setDevStorageInfo(devStorageInfo);
                        this.f65295b.onDevStorageInfoChange(bluetoothDevice, devStorageInfo);
                        break;
                    case 4:
                        byte b10 = attrData[0];
                        boolean z10 = (b10 & 128) == 128;
                        int iByteToInt2 = CHexConver.byteToInt(b10) & 127;
                        EqInfo eqInfo = new EqInfo();
                        eqInfo.setMode(iByteToInt2);
                        eqInfo.setDynamic(z10);
                        if (z10) {
                            int i11 = attrData[1];
                            byte[] bArr = new byte[i11];
                            System.arraycopy(attrData, 2, bArr, 0, i11);
                            eqInfo.setValue(bArr);
                            EqPresetInfo eqPresetInfoM62730a = m62730a(list);
                            if (eqPresetInfoM62730a == null) {
                                eqPresetInfoM62730a = deviceInfo.getEqPresetInfo();
                            }
                            if (eqPresetInfoM62730a != null) {
                                eqInfo.setFreqs(eqPresetInfoM62730a.getFreqs());
                            }
                            JL_Log.m62984d(f65292c, "parsePublicData", "eq data freq-->" + eqPresetInfoM62730a);
                        } else {
                            byte[] bArr2 = new byte[0];
                            if (attrData.length > 10) {
                                bArr2 = new byte[10];
                                System.arraycopy(attrData, 1, bArr2, 0, 10);
                            }
                            eqInfo.setValue(bArr2);
                        }
                        deviceInfo.setEqInfo(eqInfo);
                        this.f65295b.onEqChange(bluetoothDevice, eqInfo);
                        break;
                    case 5:
                        try {
                            str = new String(attrData);
                        } catch (Exception e10) {
                            e10.printStackTrace();
                            str = null;
                        }
                        deviceInfo.setPlayFileFormat(str);
                        this.f65295b.onFileFormatChange(bluetoothDevice, str);
                        break;
                    case 6:
                        int iByteToInt3 = CHexConver.byteToInt(attrData[0]);
                        deviceInfo.setCurFunction(attrData[0]);
                        JL_Log.m62990i(f65292c, "parsePublicData", "onDeviceModeChange >> " + iByteToInt3);
                        this.f65295b.onDeviceModeChange(bluetoothDevice, iByteToInt3);
                        break;
                    case 7:
                        JL_Log.m62990i(f65292c, "parsePublicData", "SYS_INFO_ATTR_LIGHT");
                        int iByteToInt4 = CHexConver.byteToInt(attrData[0]);
                        int iByteToInt5 = CHexConver.byteToInt(attrData[1]);
                        int iByteToInt6 = CHexConver.byteToInt(attrData[2]);
                        int iByteToInt7 = CHexConver.byteToInt(attrData[3]);
                        int iByteToInt8 = CHexConver.byteToInt(attrData[4]);
                        int iByteToInt9 = CHexConver.byteToInt(attrData[5]);
                        int iByteToInt10 = CHexConver.byteToInt(attrData[6]);
                        LightControlInfo luminance = new LightControlInfo().setSwitchState(iByteToInt4 & 3).setLightMode((iByteToInt4 & 12) >>> 2).setColor(Color.rgb(iByteToInt5, iByteToInt6, iByteToInt7)).setTwinkleMode(iByteToInt8).setTwinkleFreq(iByteToInt9).setSceneMode(iByteToInt10).setHue(CHexConver.bytesToInt(attrData[7], attrData[8])).setSaturation(CHexConver.byteToInt(attrData[9])).setLuminance(CHexConver.byteToInt(attrData[10]));
                        deviceInfo.setLightControlInfo(luminance);
                        this.f65295b.onLightControlInfo(bluetoothDevice, luminance);
                        break;
                    case 8:
                        if (attrData.length >= 2 && attrData.length < 4) {
                            byte[] bArr3 = new byte[2];
                            System.arraycopy(attrData, 0, bArr3, 0, 2);
                            iBytesToInt = CHexConver.bytesToInt(bArr3[0], bArr3[1]);
                        } else if (attrData.length >= 4) {
                            byte[] bArr4 = new byte[4];
                            System.arraycopy(attrData, 0, bArr4, 0, 4);
                            iBytesToInt = CHexConver.bytesToInt(bArr4);
                        }
                        float f10 = iBytesToInt / 10.0f;
                        deviceInfo.setFrequency(f10);
                        this.f65295b.onFrequencyTx(bluetoothDevice, f10);
                        break;
                    case 9:
                        this.f65295b.onPeripheralsModeChange(bluetoothDevice, CHexConver.byteToInt(attrData[0]));
                        break;
                    case 10:
                        byte[] bArr5 = new byte[0];
                        boolean z11 = attrData[0] == 1;
                        if (z11 && attrData.length > 6) {
                            bArr5 = new byte[6];
                            System.arraycopy(attrData, 1, bArr5, 0, 6);
                        }
                        this.f65295b.onPeripheralsConnectStatusChange(bluetoothDevice, z11, CHexConver.hexDataCovetToAddress(bArr5));
                        break;
                    case 11:
                        if (attrData.length >= 8) {
                            this.f65295b.onHighAndBassChange(bluetoothDevice, CHexConver.bytesToInt(attrData, 0, 4), CHexConver.bytesToInt(attrData, 4, 4));
                        }
                        break;
                    case 12:
                        JL_Log.m62984d(f65292c, "parsePublicData", "eq preset data-->" + CHexConver.byte2HexStr(attrData, attrData.length));
                        EqPresetInfo eqPresetInfoM62729a = m62729a(attrBean);
                        deviceInfo.setEqPresetInfo(eqPresetInfoM62729a);
                        this.f65295b.onEqPresetChange(bluetoothDevice, eqPresetInfoM62729a);
                        break;
                    case 13:
                        if (attrData.length >= 9) {
                            byte[] bArr6 = new byte[9];
                            System.arraycopy(attrData, 0, bArr6, 0, 9);
                            VoiceMode voiceMode = VoiceMode.parse(bArr6);
                            deviceInfo.setCurrentVoiceMode(voiceMode);
                            this.f65295b.onCurrentVoiceMode(bluetoothDevice, voiceMode);
                        }
                        break;
                    case 14:
                        int i12 = attrData[0];
                        if (i12 > 0 && attrData.length >= (i12 * 9) + 1) {
                            byte[] bArr7 = new byte[9];
                            ArrayList arrayList = new ArrayList();
                            for (int i13 = 0; i13 < i12; i13++) {
                                System.arraycopy(attrData, i10, bArr7, 0, 9);
                                i10 += 9;
                                arrayList.add(VoiceMode.parse(bArr7));
                            }
                            deviceInfo.setVoiceModeList(arrayList);
                            this.f65295b.onVoiceModeList(bluetoothDevice, arrayList);
                        }
                        break;
                    case 15:
                        JL_Log.m62987e(f65292c, "parsePublicData", "phone status change ：" + CHexConver.byte2HexStr(attrData));
                        int iByteToInt11 = CHexConver.byteToInt(attrData[0]);
                        deviceInfo.setPhoneStatus(iByteToInt11);
                        this.f65295b.onPhoneCallStatusChange(bluetoothDevice, iByteToInt11);
                        break;
                    case 16:
                        int length = attrData.length;
                        byte[] bArr8 = new byte[length];
                        System.arraycopy(attrData, 0, bArr8, 0, length);
                        m62732a(bluetoothDevice, bArr8);
                        break;
                    case 17:
                        EqInfo eqInfo2 = new EqInfo();
                        eqInfo2.setDynamic(true);
                        eqInfo2.setMode(0);
                        int i14 = attrData[0];
                        int[] iArr = new int[i14];
                        while (iBytesToInt < i14) {
                            iArr[iBytesToInt] = CHexConver.bytesToInt(attrData, i10, 2);
                            iBytesToInt++;
                            i10 += 2;
                        }
                        eqInfo2.setFreqs(iArr);
                        deviceInfo.setSoundCardEqInfo(eqInfo2);
                        break;
                    case 18:
                        EqInfo soundCardEqInfo = deviceInfo.getSoundCardEqInfo();
                        if (soundCardEqInfo != null) {
                            int i15 = attrData[0];
                            byte[] bArr9 = new byte[i15];
                            System.arraycopy(attrData, 1, bArr9, 0, i15);
                            soundCardEqInfo.setValue(bArr9);
                            deviceInfo.setSoundCardEqInfo(soundCardEqInfo);
                            this.f65295b.onSoundCardEqChange(bluetoothDevice, soundCardEqInfo);
                        }
                        break;
                    case 19:
                        JL_Log.m62984d(f65292c, "parsePublicData", "SYS_INFO_ATTR_SOUND_CARD : " + CHexConver.byte2HexStr(attrData));
                        if (attrData.length >= 8) {
                            long jBytesToLong = CHexConver.bytesToLong(attrData, 0, 8);
                            JL_Log.m62984d(f65292c, "parsePublicData", "mask  ->  " + CHexConver.byte2HexStr(attrData, 8));
                            byte[] bArr10 = new byte[0];
                            if (attrData.length > 8) {
                                int length2 = attrData.length - 8;
                                byte[] bArr11 = new byte[length2];
                                System.arraycopy(attrData, 8, bArr11, 0, length2);
                                JL_Log.m62984d(f65292c, "parsePublicData", "values  ->  " + CHexConver.byte2HexStr(bArr11));
                                bArr10 = bArr11;
                            }
                            this.f65295b.onSoundCardStatusChange(bluetoothDevice, jBytesToLong, bArr10);
                        }
                        break;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final void m62738f(BluetoothDevice bluetoothDevice, List<AttrBean> list) {
        DeviceInfo deviceInfo;
        Iterator<AttrBean> it;
        int i10;
        String str;
        String str2;
        int i11;
        byte b10;
        byte b11;
        int iBytesToInt;
        AlarmBean alarmBean;
        List<AlarmBean> alarmBeans;
        if (list == null || (deviceInfo = this.f65294a.getDeviceInfo(bluetoothDevice)) == null) {
            return;
        }
        int iM62733b = m62733b(list);
        Iterator<AttrBean> it2 = list.iterator();
        while (it2.hasNext()) {
            AttrBean next = it2.next();
            byte[] attrData = next.getAttrData();
            if (attrData == 0 || attrData.length == 0) {
                it = it2;
            } else {
                byte type = next.getType();
                int i12 = 5;
                int i13 = 1;
                boolean z10 = false;
                if (type != 1) {
                    if (type == 2 || type == 3) {
                        int iByteToInt = CHexConver.byteToInt(attrData[0]);
                        if (deviceInfo.getAlarmListInfo() != null && (alarmBeans = deviceInfo.getAlarmListInfo().getAlarmBeans()) != null && !alarmBeans.isEmpty()) {
                            Iterator<AlarmBean> it3 = alarmBeans.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    alarmBean = null;
                                    break;
                                }
                                AlarmBean next2 = it3.next();
                                if (iByteToInt == next2.getIndex()) {
                                    alarmBean = next2.copy();
                                    break;
                                }
                            }
                        } else {
                            alarmBean = null;
                            break;
                        }
                        if (alarmBean == null) {
                            alarmBean = new AlarmBean();
                            alarmBean.setIndex((byte) iByteToInt);
                            alarmBean.setName("Alarm");
                            Calendar calendar = Calendar.getInstance();
                            alarmBean.setHour((byte) calendar.get(11));
                            alarmBean.setMin((byte) calendar.get(12));
                        }
                        JL_Log.m62987e(f65292c, "parseRTCData", "index = " + iByteToInt + " " + alarmBean);
                        byte type2 = next.getType();
                        RcspEventListenerManager rcspEventListenerManager = this.f65295b;
                        if (type2 == 3) {
                            rcspEventListenerManager.onAlarmStop(bluetoothDevice, alarmBean);
                        } else {
                            rcspEventListenerManager.onAlarmNotify(bluetoothDevice, alarmBean);
                        }
                    } else if (type == 4) {
                        JL_Log.m62984d(f65292c, "parseRTCData", "parse alarm ver " + CHexConver.byte2HexStr(attrData));
                        deviceInfo.setAlarmVersion(iM62733b);
                        if (deviceInfo.getAlarmListInfo() == null) {
                            deviceInfo.setAlarmListInfo(new AlarmListInfo(iM62733b, new ArrayList()));
                        } else {
                            deviceInfo.getAlarmListInfo().setVersion(iM62733b);
                        }
                    } else if (type == 5) {
                        JL_Log.m62990i(f65292c, "parseRTCData", "parse alarm default bell " + CHexConver.byte2HexStr(attrData));
                        int i14 = attrData[0] & 15;
                        ArrayList arrayList = new ArrayList();
                        while (i13 < attrData.length && arrayList.size() < i14) {
                            int i15 = i13 + 1;
                            int i16 = attrData[i13];
                            int i17 = i13 + 2;
                            int i18 = attrData[i15];
                            byte[] bArr = new byte[i18];
                            System.arraycopy(attrData, i17, bArr, 0, i18);
                            i13 = i17 + i18;
                            arrayList.add(new DefaultAlarmBell(i16, new String(bArr), false));
                        }
                        deviceInfo.setAlarmDefaultBells(arrayList);
                        this.f65295b.onAlarmDefaultBellListChange(bluetoothDevice, arrayList);
                    } else if (type == 7) {
                        deviceInfo.setAlarmExpandFlag(attrData[0]);
                    }
                    it = it2;
                } else {
                    int iByteToInt2 = CHexConver.byteToInt(attrData[0]);
                    ArrayList arrayList2 = new ArrayList();
                    if (iByteToInt2 > 0) {
                        int i19 = 1;
                        int i20 = 0;
                        while (true) {
                            if (i20 >= iByteToInt2 || attrData.length - i19 <= i12) {
                                i10 = iM62733b;
                                break;
                            }
                            byte b12 = attrData[i19];
                            int i21 = i19 + 2;
                            boolean z11 = CHexConver.byteToInt(attrData[i19 + 1]) == i13 ? i13 : z10;
                            byte b13 = attrData[i21];
                            byte b14 = attrData[i19 + 3];
                            byte b15 = attrData[i19 + 4];
                            int i22 = i19 + 6;
                            int iByteToInt3 = CHexConver.byteToInt(attrData[i19 + 5]);
                            i10 = iM62733b;
                            if (iByteToInt3 > attrData.length - i22) {
                                break;
                            }
                            if (iByteToInt3 > 0) {
                                try {
                                    str = new String(attrData, i22, iByteToInt3);
                                    i22 += iByteToInt3;
                                } catch (Exception e10) {
                                    e10.printStackTrace();
                                    str = null;
                                }
                            } else {
                                str = null;
                            }
                            int alarmVersion = i10 == 0 ? deviceInfo.getAlarmVersion() : i10;
                            int length = attrData.length - i22;
                            int i23 = iByteToInt2;
                            if (alarmVersion != 1 || length <= 6) {
                                str2 = "";
                                i11 = i22;
                                b10 = 0;
                                b11 = 0;
                                iBytesToInt = 0;
                                attrData = attrData;
                            } else {
                                byte b16 = attrData[i22];
                                int i24 = i22 + 2;
                                b10 = attrData[i22 + 1];
                                int i25 = i22;
                                byte[] bArr2 = new byte[4];
                                System.arraycopy(attrData, i24, bArr2, 0, 4);
                                iBytesToInt = CHexConver.bytesToInt(bArr2);
                                int i26 = i25 + 7;
                                int i27 = attrData[i25 + 6] & 255;
                                if (i27 <= attrData.length - i26) {
                                    try {
                                        str2 = new String(attrData, i26, i27);
                                        i11 = i26 + i27;
                                    } catch (Exception e11) {
                                        e11.printStackTrace();
                                        str2 = "";
                                        i11 = i26;
                                    }
                                } else {
                                    str2 = "";
                                    i11 = i26;
                                }
                                b11 = b16;
                            }
                            arrayList2.add(new AlarmBean().setVersion(alarmVersion).setIndex(b12).setRepeatMode(b13).setName(str).setDevIndex(b10).setHour(b14).setMin(b15).setBellCluster(iBytesToInt).setBellName(str2).setBellType(b11).setOpen(z11));
                            i20++;
                            iM62733b = alarmVersion;
                            i19 = i11;
                            attrData = attrData;
                            it2 = it2;
                            iByteToInt2 = i23;
                            i12 = 5;
                            i13 = 1;
                            z10 = false;
                        }
                        it = it2;
                        iM62733b = i10;
                    } else {
                        it = it2;
                    }
                    AlarmListInfo alarmListInfo = new AlarmListInfo(arrayList2);
                    alarmListInfo.setVersion(iM62733b);
                    deviceInfo.setAlarmListInfo(alarmListInfo);
                    this.f65295b.onAlarmListChange(bluetoothDevice, alarmListInfo);
                }
            }
            it2 = it;
        }
    }

    public void parseAttrMessage(BluetoothDevice bluetoothDevice, byte b10, List<AttrBean> list) {
        if (bluetoothDevice == null || list == null) {
            return;
        }
        if (b10 == -1) {
            m62737e(bluetoothDevice, list);
            return;
        }
        if (b10 == 0) {
            m62734b(bluetoothDevice, list);
            return;
        }
        if (b10 == 1) {
            m62736d(bluetoothDevice, list);
            return;
        }
        if (b10 == 2) {
            m62738f(bluetoothDevice, list);
        } else if (b10 == 3) {
            m62731a(bluetoothDevice, list);
        } else {
            if (b10 != 4) {
                return;
            }
            m62735c(bluetoothDevice, list);
        }
    }

    public void parseHealthSetting(BluetoothDevice bluetoothDevice, List<AttrBean> list) {
        DeviceInfo deviceInfo = this.f65294a.getDeviceInfo(bluetoothDevice);
        if (deviceInfo == null) {
            return;
        }
        HealthSettingInfo healthSettingInfo = deviceInfo.getHealthSettingInfo();
        if (healthSettingInfo == null) {
            healthSettingInfo = new HealthSettingInfo();
            deviceInfo.setHealthSettingInfo(healthSettingInfo);
        }
        for (AttrBean attrBean : list) {
            byte[] attrData = attrBean.getAttrData();
            healthSettingInfo.setFuncFlag(attrBean.getType());
            switch (attrBean.getType()) {
                case 1:
                    healthSettingInfo.setSensorInfo(new SensorInfo(CHexConver.bytesToInt(attrData, 0, 2)));
                    break;
                case 2:
                    healthSettingInfo.setSedentaryReminder(new SedentaryReminder(attrData));
                    break;
                case 3:
                    healthSettingInfo.setHeartRateMeasure(new HeartRateMeasure(attrData));
                    break;
                case 4:
                    healthSettingInfo.setExerciseHeartRateReminder(new ExerciseHeartRateReminder(attrData));
                    break;
                case 5:
                    healthSettingInfo.setAutomaticPressureDetection(new AutomaticPressureDetection(attrData));
                    break;
                case 6:
                    healthSettingInfo.setSleepDetection(new SleepDetection(attrData));
                    break;
                case 7:
                    healthSettingInfo.setFallDetection(new FallDetection(attrData));
                    break;
                case 8:
                    healthSettingInfo.setLiftWristDetection(new LiftWristDetection(attrData));
                    break;
                case 9:
                    healthSettingInfo.setUserInfo(new UserInfo(attrData));
                    break;
                case 10:
                    healthSettingInfo.setDisconnectReminder(new DisconnectReminder(attrData));
                    break;
                case 11:
                    healthSettingInfo.setBloodOxygenMeasurementAlert(new BloodOxygenMeasurementAlert(attrData));
                    break;
                case 12:
                    healthSettingInfo.setEmergencyContact(new EmergencyContact(attrData));
                    break;
            }
            this.f65295b.onHealthSettingChange(bluetoothDevice, healthSettingInfo.cloneObject());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62731a(BluetoothDevice bluetoothDevice, List<AttrBean> list) {
        DeviceInfo deviceInfo;
        if (list == null || (deviceInfo = this.f65294a.getDeviceInfo(bluetoothDevice)) == null) {
            return;
        }
        for (AttrBean attrBean : list) {
            byte[] attrData = attrBean.getAttrData();
            if (attrData != null && attrData.length != 0 && attrBean.getType() == 0) {
                boolean z10 = CHexConver.byteToInt(attrData[0]) == 1;
                JL_Log.m62990i(f65292c, "parseAUXData", "onAuxStatusChange >> " + z10);
                deviceInfo.setAuxPlay(z10);
                this.f65295b.onAuxStatusChange(bluetoothDevice, z10);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    /* JADX INFO: renamed from: a */
    public final EqPresetInfo m62730a(List<AttrBean> list) {
        for (AttrBean attrBean : list) {
            if (attrBean.getType() == 12) {
                if (attrBean == null) {
                    return null;
                }
                return m62729a(attrBean);
            }
        }
        attrBean = null;
        if (attrBean == null) {
            return null;
        }
        return m62729a(attrBean);
    }

    /* JADX INFO: renamed from: a */
    public final EqPresetInfo m62729a(AttrBean attrBean) {
        EqPresetInfo eqPresetInfo = new EqPresetInfo();
        byte[] attrData = attrBean.getAttrData();
        ArrayList arrayList = new ArrayList();
        int i10 = attrData[0];
        int[] iArr = new int[i10];
        int i11 = 1;
        for (int i12 = 0; i12 < i10; i12++) {
            iArr[i12] = ((attrData[i11] & 255) << 8) | (attrData[i11 + 1] & 255);
            i11 += 2;
        }
        for (int i13 = 0; i13 < 7; i13++) {
            byte[] bArr = new byte[i10];
            byte b10 = (byte) (attrData[i11] & 127);
            System.arraycopy(attrData, i11 + 1, bArr, 0, i10);
            EqInfo eqInfo = new EqInfo(b10, bArr, iArr);
            eqInfo.setDynamic((attrData[i11] & 128) == 128);
            arrayList.add(eqInfo);
            i11 += i10 + 1;
        }
        eqPresetInfo.setNumber(i10);
        eqPresetInfo.setFreqs(iArr);
        eqPresetInfo.setEqInfos(arrayList);
        JL_Log.m62984d(f65292c, "parseEqPresetInfo", "eq--->" + eqPresetInfo);
        return eqPresetInfo;
    }

    /* JADX INFO: renamed from: b */
    public final int m62733b(List<AttrBean> list) {
        for (AttrBean attrBean : list) {
            if (attrBean.getType() == 4) {
                return attrBean.getAttrData()[0] & 7;
            }
        }
        return 0;
    }
}
