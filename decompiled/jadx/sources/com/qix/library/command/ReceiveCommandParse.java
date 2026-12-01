package com.qix.library.command;

import android.content.Context;
import android.util.Log;
import com.android.mltcode.paycertificationapi.IWrite;
import com.android.mltcode.paycertificationapi.PayCertificationApi;
import com.baidu.entity.p068pb.PoiResult;
import com.jieli.jl_audio_decode.constant.ErrorCode;
import com.p259uc.crashsdk.export.ExitType;
import com.qix.library.bean.AIAudioConfigReturn;
import com.qix.library.bean.AIFunctionReturn;
import com.qix.library.bean.AlarmClockReturn;
import com.qix.library.bean.BadgeInfoReturn;
import com.qix.library.bean.BatteryReturn;
import com.qix.library.bean.BindResponse;
import com.qix.library.bean.BloodFatReturn;
import com.qix.library.bean.BloodFatReturn.BloodFat;
import com.qix.library.bean.BloodOxygenDetectReturn;
import com.qix.library.bean.BloodPressureDetectReturn;
import com.qix.library.bean.BloodSugarReturn;
import com.qix.library.bean.BloodSugarReturn.BloodSugar;
import com.qix.library.bean.BootAnimationReturn;
import com.qix.library.bean.CustomTheme;
import com.qix.library.bean.DataCollectStateReturn;
import com.qix.library.bean.DisturbReturn;
import com.qix.library.bean.FunctionReturn;
import com.qix.library.bean.HRAlarmReturn;
import com.qix.library.bean.HRDetectReturn;
import com.qix.library.bean.HeartRatesReturn;
import com.qix.library.bean.HeartRatesReturn.HeartRate;
import com.qix.library.bean.MassiveDialInfo;
import com.qix.library.bean.MetReturn;
import com.qix.library.bean.MetReturn.Met;
import com.qix.library.bean.MoreDial;
import com.qix.library.bean.NewRecordEventReturn;
import com.qix.library.bean.OxygensReturn;
import com.qix.library.bean.OxygensReturn.Oxygen;
import com.qix.library.bean.PictureSize;
import com.qix.library.bean.PressuresReturn;
import com.qix.library.bean.PressuresReturn.Pressure;
import com.qix.library.bean.QRCodeConfigReturn;
import com.qix.library.bean.QRCodeInfoReturn;
import com.qix.library.bean.RecordEventReturn;
import com.qix.library.bean.ResponseState;
import com.qix.library.bean.ScheduleEventReturn;
import com.qix.library.bean.SedentaryReturn;
import com.qix.library.bean.SleepsReturn;
import com.qix.library.bean.SleepsReturn.Sleep;
import com.qix.library.bean.SportHeartRateReturn;
import com.qix.library.bean.SportModeReturn;
import com.qix.library.bean.SportReturn;
import com.qix.library.bean.SportSpeedReturn;
import com.qix.library.bean.SportSupportStepsReturn;
import com.qix.library.bean.StepsReturn;
import com.qix.library.bean.StepsReturn.Step;
import com.qix.library.bean.StressReturn;
import com.qix.library.bean.StressReturn.Stress;
import com.qix.library.bean.SubHealthReturn;
import com.qix.library.bean.TempDetectReturn;
import com.qix.library.bean.TempsReturn;
import com.qix.library.bean.TempsReturn.Temp;
import com.qix.library.bean.Theme;
import com.qix.library.bean.UricAcidReturn;
import com.qix.library.bean.UricAcidReturn.UricAcid;
import com.qix.library.bean.UserReturn;
import com.qix.library.bean.VersionReturn;
import com.qix.library.bean.VideoDialInfoReturn;
import com.qix.library.bean.WCDeviceMsgBean;
import com.qix.library.bean.WCDeviceReqEvent;
import com.qix.library.bean.WCVoiceStateBean;
import com.qix.library.sdk.BTBluetoothManager;
import com.qix.library.sdk.BTCommandManager;
import com.qix.library.sdk.IReceiveListener;
import com.qix.library.sdk.SendCommandManager;
import com.qix.library.utils.ALog;
import com.qix.library.utils.TypeConversion;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class ReceiveCommandParse {
    private static final String TAG = "[ReceiveParse]";
    private static volatile int lastWechatChatAppType;
    private Context context;
    private int pactVersion = 23;
    private int alarmClockDataLength = 5;
    private BTCommandManager commandManager = BTCommandManager.getInstance();

    public ReceiveCommandParse(Context context) {
        this.context = context;
    }

    private int AI_DIAL_CMD(byte[] bArr) {
        if (bArr.length >= 1) {
            return bArr[0];
        }
        return 0;
    }

    private int[] ChatAIRQParse(byte[] bArr) {
        int[] iArr = new int[2];
        if (bArr.length >= 2) {
            iArr[0] = bArr[0];
            iArr[1] = bArr[1];
            return iArr;
        }
        if (bArr.length == 1) {
            iArr[0] = bArr[0];
        }
        return iArr;
    }

    private int ChatAIVStream(byte[] bArr) {
        if (bArr.length >= 1) {
            return bArr[0];
        }
        return 0;
    }

    private Object aiConfigReturnParse(byte[] bArr) {
        byte b10 = bArr[1];
        if (b10 == 0) {
            if (bArr.length > 11) {
                return new AIFunctionReturn(bArr[2], bArr[3] == 1, bArr[4] == 1, bArr[5] == 1, bArr[6] == 1, bArr[7] == 1, bArr[8] == 1, bArr[9] == 1, bArr[10] == 1, bArr[11] == 1);
            }
            if (bArr.length > 10) {
                return new AIFunctionReturn(bArr[2], bArr[3] == 1, bArr[4] == 1, bArr[5] == 1, bArr[6] == 1, bArr[7] == 1, bArr[8] == 1, bArr[9] == 1, bArr[10] == 1, false);
            }
            if (bArr.length > 9) {
                return new AIFunctionReturn(bArr[2], bArr[3] == 1, bArr[4] == 1, bArr[5] == 1, bArr[6] == 1, bArr[7] == 1, bArr[8] == 1, bArr[9] == 1, false, false);
            }
            return new AIFunctionReturn(bArr[2], bArr[3] == 1, bArr[4] == 1, bArr[5] == 1, bArr[6] == 1, bArr[7] == 1, bArr[8] == 1, false, false, false);
        }
        if (b10 != 1) {
            return null;
        }
        AIAudioConfigReturn aIAudioConfigReturn = new AIAudioConfigReturn();
        aIAudioConfigReturn.setWay(bArr[2]);
        aIAudioConfigReturn.setEncodingType(bArr[3]);
        aIAudioConfigReturn.setSampleRate((bArr[4] & 255) | ((bArr[5] & 255) << 8));
        int i10 = (bArr[6] & 255) | ((bArr[7] & 255) << 8);
        byte b11 = bArr[8];
        aIAudioConfigReturn.setFrameSize(i10);
        aIAudioConfigReturn.setFrameCount(b11);
        aIAudioConfigReturn.setPackageSize(i10 * b11);
        return aIAudioConfigReturn;
    }

    private ArrayList<AlarmClockReturn> alarmClockReturnParse(byte[] bArr) {
        int i10;
        boolean z10;
        if (bArr.length < 1) {
            return null;
        }
        int i11 = bArr[0] & 255;
        if (bArr.length != (this.alarmClockDataLength * i11) + 1) {
            return null;
        }
        ArrayList<AlarmClockReturn> arrayList = new ArrayList<>();
        int i12 = 1;
        for (int i13 = 0; i13 < i11; i13++) {
            int i14 = bArr[i12] & 255;
            int i15 = i12 + 2;
            boolean z11 = bArr[i12 + 1] == 1;
            int i16 = bArr[i15] & 255;
            int i17 = bArr[i12 + 3] & 255;
            int i18 = i12 + 5;
            int i19 = bArr[i12 + 4] & 255;
            if (this.alarmClockDataLength == 7) {
                int i20 = i12 + 6;
                z10 = (bArr[i18] & 255) == 1;
                i12 += 7;
                i10 = bArr[i20] & 255;
            } else {
                i10 = 0;
                i12 = i18;
                z10 = false;
            }
            AlarmClockReturn alarmClockReturn = new AlarmClockReturn();
            alarmClockReturn.setType(i14);
            alarmClockReturn.setEnable(z11);
            alarmClockReturn.setHour(i16);
            alarmClockReturn.setMinute(i17);
            alarmClockReturn.setRepeat(i19);
            alarmClockReturn.setRingEnable(z10);
            alarmClockReturn.setRingIndex(i10);
            arrayList.add(alarmClockReturn);
        }
        return arrayList;
    }

    private int alarmRingNumberReturnParse(byte[] bArr) {
        if (bArr.length == 1) {
            return bArr[0] & 255;
        }
        return 0;
    }

    private BadgeInfoReturn badgeInfoReturnParse(byte[] bArr) {
        BadgeInfoReturn badgeInfoReturn = new BadgeInfoReturn();
        if (bArr != null && bArr.length != 0) {
            int i10 = 0;
            int i11 = bArr[0] & 255;
            badgeInfoReturn.setSubCmd(i11);
            if (i11 == 1) {
                int i12 = (bArr[1] & 255) | ((bArr[2] & 255) << 8);
                int i13 = (bArr[3] & 255) | ((bArr[4] & 255) << 8);
                int i14 = (bArr[5] & 255) | ((bArr[6] & 255) << 8);
                int i15 = ((bArr[8] & 255) << 8) | (bArr[7] & 255);
                int iBytes2Int = TypeConversion.bytes2Int(new byte[]{bArr[9], bArr[10], bArr[11], bArr[12]});
                badgeInfoReturn.setWidth(i12);
                badgeInfoReturn.setHeight(i13);
                badgeInfoReturn.setPictureWidth(i14);
                badgeInfoReturn.setPictureHeigh(i15);
                badgeInfoReturn.setMemory(iBytes2Int);
                return badgeInfoReturn;
            }
            if (i11 == 2 || i11 == 3 || i11 == 4) {
                if (bArr.length >= 2) {
                    badgeInfoReturn.setState(bArr[1] & 255);
                }
            } else if (i11 == 32 && bArr.length >= 4) {
                int i16 = bArr[1] & 255;
                int i17 = bArr[2] & 255;
                int i18 = bArr[3] & 255;
                badgeInfoReturn.setSupportParamType(i16);
                badgeInfoReturn.setSupportParamFlag(i17);
                badgeInfoReturn.setConfigFlag(i18);
                if (i18 == 1 && bArr.length >= 5) {
                    badgeInfoReturn.setDeviceSeries(bArr[4] & 255);
                    return badgeInfoReturn;
                }
                if (i18 == 2 && bArr.length >= 12) {
                    int[] iArr = new int[3];
                    int i19 = 0;
                    int i20 = 4;
                    while (i19 < 3) {
                        iArr[i19] = bArr[i20] & 255;
                        i19++;
                        i20++;
                    }
                    int[] iArr2 = new int[4];
                    while (i10 < 4) {
                        iArr2[i10] = bArr[i20] & 255;
                        i10++;
                        i20++;
                    }
                    badgeInfoReturn.setVideoQuality(iArr);
                    badgeInfoReturn.setVideoFps(iArr2);
                    badgeInfoReturn.setImageQuality(bArr[i20] & 255);
                    badgeInfoReturn.setHasCustomConfig(true);
                    return badgeInfoReturn;
                }
            }
        }
        return badgeInfoReturn;
    }

    private BatteryReturn batteryReturnParse(byte[] bArr) {
        if (bArr.length != 2) {
            return null;
        }
        BatteryReturn batteryReturn = new BatteryReturn();
        int i10 = bArr[0] & 255;
        int i11 = bArr[1] & 255;
        batteryReturn.setStatu(i10);
        batteryReturn.setBattery(i11);
        return batteryReturn;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x008d  */
    /* JADX WARN: Code duplicated, block: B:20:0x009e  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:23:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:26:0x00be  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:32:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:34:0x0104  */
    /* JADX WARN: Code duplicated, block: B:35:0x0109  */
    /* JADX WARN: Code duplicated, block: B:39:0x011a  */
    private BindResponse bindResponseParse(byte[] bArr) {
        char c10;
        int i10;
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        int i11;
        int i12;
        int i13;
        int i14;
        long jBytes8ToLong;
        int iBytes2Int;
        int iBytes2Int2;
        int i15;
        BindResponse bindResponse = new BindResponse();
        bindResponse.setState(bArr[0]);
        if (bArr.length >= 23) {
            byte[] bArr5 = new byte[3];
            byte[] bArr6 = new byte[10];
            byte[] bArr7 = new byte[5];
            System.arraycopy(bArr, 1, bArr5, 0, 3);
            String strProcessBytesToString = processBytesToString(bArr5);
            System.arraycopy(bArr, 4, bArr6, 0, 10);
            int i16 = bArr[14] & 255;
            int i17 = bArr[15] & 255;
            int pactValue = getPactValue(strProcessBytesToString);
            this.pactVersion = pactValue;
            this.commandManager.setPactVersion(pactValue);
            int i18 = this.pactVersion;
            if (i18 < 24) {
                c10 = 2;
            } else {
                if (i18 >= 29) {
                    i17 |= (bArr[16] & 255) << 8;
                    c10 = 16;
                    i10 = 16;
                } else {
                    if (i18 >= 27) {
                        i17 |= (bArr[16] & 255) << 8;
                        c10 = '\b';
                    } else if (i18 >= 26) {
                        i17 |= (bArr[16] & 255) << 8;
                        c10 = 4;
                    } else {
                        c10 = 4;
                    }
                    i10 = 16;
                }
                bArr2 = new byte[4];
                bArr3 = new byte[4];
                bArr4 = new byte[8];
                i11 = i10 + 1;
                System.arraycopy(bArr, i11, bArr2, 0, 4);
                i12 = this.pactVersion;
                if (i12 >= 29) {
                    i13 = 0;
                    System.arraycopy(bArr, i10 + 5, bArr3, 0, 4);
                    System.arraycopy(bArr, i10 + 9, bArr4, 0, 8);
                    i11 = i10 + 13;
                    i14 = 4;
                } else {
                    i13 = 0;
                    if (i12 >= 27) {
                        i11 = i10 + 5;
                        i14 = 4;
                        System.arraycopy(bArr, i11, bArr3, 0, 4);
                    } else {
                        i14 = 4;
                    }
                }
                System.arraycopy(bArr, i11 + i14, bArr7, i13, 5);
                String strProcessBytesToString2 = processBytesToString(bArr6);
                String strProcessBytesToString3 = processBytesToString(bArr7);
                jBytes8ToLong = 0;
                if (c10 == 2) {
                    byte b10 = bArr2[i13];
                    byte b11 = bArr2[1];
                    i15 = (b10 & 255) | ((b11 & 255) << 8);
                    byte[] bArr8 = new byte[2];
                    bArr8[i13] = b10;
                    bArr8[1] = b11;
                    bindResponse.setFunctionBytes(bArr8);
                    iBytes2Int2 = i13;
                } else {
                    if (c10 == 16) {
                        iBytes2Int = TypeConversion.bytes2Int(bArr2);
                        iBytes2Int2 = TypeConversion.bytes2Int(bArr3);
                        jBytes8ToLong = TypeConversion.bytes8ToLong(bArr4);
                        byte[] bArr9 = new byte[16];
                        System.arraycopy(bArr2, i13, bArr9, i13, 4);
                        System.arraycopy(bArr3, i13, bArr9, 4, 4);
                        System.arraycopy(bArr4, i13, bArr9, 8, 8);
                        bindResponse.setFunctionBytes(bArr9);
                    } else {
                        iBytes2Int = TypeConversion.bytes2Int(bArr2);
                        if (c10 == '\b') {
                            iBytes2Int2 = TypeConversion.bytes2Int(bArr3);
                        } else {
                            iBytes2Int2 = i13;
                        }
                        byte[] bArr10 = new byte[8];
                        System.arraycopy(bArr2, i13, bArr10, i13, 4);
                        System.arraycopy(bArr3, i13, bArr10, 4, 4);
                        bindResponse.setFunctionBytes(bArr10);
                    }
                    i15 = iBytes2Int;
                }
                long j10 = jBytes8ToLong;
                if ((iBytes2Int2 & 64) != 0) {
                    this.alarmClockDataLength = 7;
                }
                bindResponse.setPactVersion(strProcessBytesToString);
                bindResponse.setFirmwaVersion(strProcessBytesToString2);
                bindResponse.setSerialNumber(i17);
                bindResponse.setPlatform(i16);
                bindResponse.setFunctionConfig(i15);
                bindResponse.setFunctionConfig1(iBytes2Int2);
                bindResponse.setUiVersion(strProcessBytesToString3);
                bindResponse.setFunctionConfig2(j10);
            }
            i10 = 15;
            bArr2 = new byte[4];
            bArr3 = new byte[4];
            bArr4 = new byte[8];
            i11 = i10 + 1;
            System.arraycopy(bArr, i11, bArr2, 0, 4);
            i12 = this.pactVersion;
            if (i12 >= 29) {
                i13 = 0;
                System.arraycopy(bArr, i10 + 5, bArr3, 0, 4);
                System.arraycopy(bArr, i10 + 9, bArr4, 0, 8);
                i11 = i10 + 13;
                i14 = 4;
            } else {
                i13 = 0;
                if (i12 >= 27) {
                    i11 = i10 + 5;
                    i14 = 4;
                    System.arraycopy(bArr, i11, bArr3, 0, 4);
                } else {
                    i14 = 4;
                }
            }
            System.arraycopy(bArr, i11 + i14, bArr7, i13, 5);
            String strProcessBytesToString4 = processBytesToString(bArr6);
            String strProcessBytesToString5 = processBytesToString(bArr7);
            jBytes8ToLong = 0;
            if (c10 == 2) {
                byte b12 = bArr2[i13];
                byte b13 = bArr2[1];
                i15 = (b12 & 255) | ((b13 & 255) << 8);
                byte[] bArr11 = new byte[2];
                bArr11[i13] = b12;
                bArr11[1] = b13;
                bindResponse.setFunctionBytes(bArr11);
                iBytes2Int2 = i13;
            } else {
                if (c10 == 16) {
                    iBytes2Int = TypeConversion.bytes2Int(bArr2);
                    iBytes2Int2 = TypeConversion.bytes2Int(bArr3);
                    jBytes8ToLong = TypeConversion.bytes8ToLong(bArr4);
                    byte[] bArr12 = new byte[16];
                    System.arraycopy(bArr2, i13, bArr12, i13, 4);
                    System.arraycopy(bArr3, i13, bArr12, 4, 4);
                    System.arraycopy(bArr4, i13, bArr12, 8, 8);
                    bindResponse.setFunctionBytes(bArr12);
                } else {
                    iBytes2Int = TypeConversion.bytes2Int(bArr2);
                    if (c10 == '\b') {
                        iBytes2Int2 = TypeConversion.bytes2Int(bArr3);
                    } else {
                        iBytes2Int2 = i13;
                    }
                    byte[] bArr13 = new byte[8];
                    System.arraycopy(bArr2, i13, bArr13, i13, 4);
                    System.arraycopy(bArr3, i13, bArr13, 4, 4);
                    bindResponse.setFunctionBytes(bArr13);
                }
                i15 = iBytes2Int;
            }
            long j11 = jBytes8ToLong;
            if ((iBytes2Int2 & 64) != 0) {
                this.alarmClockDataLength = 7;
            }
            bindResponse.setPactVersion(strProcessBytesToString);
            bindResponse.setFirmwaVersion(strProcessBytesToString4);
            bindResponse.setSerialNumber(i17);
            bindResponse.setPlatform(i16);
            bindResponse.setFunctionConfig(i15);
            bindResponse.setFunctionConfig1(iBytes2Int2);
            bindResponse.setUiVersion(strProcessBytesToString5);
            bindResponse.setFunctionConfig2(j11);
        }
        return bindResponse;
    }

    private BloodFatReturn bloodFatReturnReturnParse(byte[] bArr) {
        int i10 = 4;
        if (bArr.length <= 4) {
            return null;
        }
        int i11 = bArr[0] & 255;
        int i12 = bArr[1] & 255;
        int i13 = bArr[2] & 255;
        int i14 = bArr[3] & 255;
        if (bArr.length != (i14 * 10) + 4) {
            return null;
        }
        String strBin2HexStr = TypeConversion.bin2HexStr(bArr);
        BloodFatReturn bloodFatReturn = new BloodFatReturn();
        bloodFatReturn.setYear(i11);
        bloodFatReturn.setMonth(i12);
        bloodFatReturn.setDay(i13);
        bloodFatReturn.setDataStr(strBin2HexStr);
        ArrayList<BloodFatReturn.BloodFat> arrayList = new ArrayList<>();
        for (int i15 = 0; i15 < i14; i15++) {
            BloodFatReturn.BloodFat bloodFat = bloodFatReturn.new BloodFat();
            int i16 = ((bArr[i10 + 1] & 255) << 8) | (bArr[i10] & 255);
            int i17 = ((bArr[i10 + 3] & 255) << 8) | (bArr[i10 + 2] & 255);
            int i18 = ((bArr[i10 + 5] & 255) << 8) | (bArr[i10 + 4] & 255);
            int i19 = ((bArr[i10 + 7] & 255) << 8) | (bArr[i10 + 6] & 255);
            int i20 = i10 + 9;
            int i21 = bArr[i10 + 8] & 255;
            i10 += 10;
            int i22 = ((bArr[i20] & 255) << 8) | i21;
            bloodFat.setTimestamp(i16);
            bloodFat.setCholesterol(i17);
            bloodFat.setTriglyceride(i18);
            bloodFat.setHighCholesterol(i19);
            bloodFat.setLowCholesterol(i22);
            arrayList.add(bloodFat);
        }
        bloodFatReturn.setBloodFatList(arrayList);
        return bloodFatReturn;
    }

    private BloodOxygenDetectReturn bloodOxygenDetectReturnParse(byte[] bArr) {
        BloodOxygenDetectReturn bloodOxygenDetectReturn = new BloodOxygenDetectReturn();
        if (bArr.length == 3) {
            boolean z10 = bArr[0] == 1;
            int i10 = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            bloodOxygenDetectReturn.setEnable(z10);
            bloodOxygenDetectReturn.setInterval(i10);
        }
        return bloodOxygenDetectReturn;
    }

    private BloodPressureDetectReturn bloodPressureDetectReturnParse(byte[] bArr) {
        BloodPressureDetectReturn bloodPressureDetectReturn = new BloodPressureDetectReturn();
        if (bArr.length == 3) {
            boolean z10 = bArr[0] == 1;
            int i10 = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            bloodPressureDetectReturn.setEnable(z10);
            bloodPressureDetectReturn.setInterval(i10);
        }
        return bloodPressureDetectReturn;
    }

    private BloodSugarReturn bloodSugarReturnParse(byte[] bArr) {
        if (bArr.length <= 4) {
            return null;
        }
        int i10 = bArr[0] & 255;
        int i11 = bArr[1] & 255;
        int i12 = bArr[2] & 255;
        int i13 = bArr[3] & 255;
        if (bArr.length != (i13 * 4) + 4) {
            return null;
        }
        String strBin2HexStr = TypeConversion.bin2HexStr(bArr);
        BloodSugarReturn bloodSugarReturn = new BloodSugarReturn();
        bloodSugarReturn.setYear(i10);
        bloodSugarReturn.setMonth(i11);
        bloodSugarReturn.setDay(i12);
        bloodSugarReturn.setDataStr(strBin2HexStr);
        ArrayList<BloodSugarReturn.BloodSugar> arrayList = new ArrayList<>();
        int i14 = 4;
        for (int i15 = 0; i15 < i13; i15++) {
            BloodSugarReturn.BloodSugar bloodSugar = bloodSugarReturn.new BloodSugar();
            int i16 = ((bArr[i14 + 1] & 255) << 8) | (bArr[i14] & 255);
            int i17 = i14 + 3;
            int i18 = bArr[i14 + 2] & 255;
            i14 += 4;
            int i19 = ((bArr[i17] & 255) << 8) | i18;
            bloodSugar.setTimestamp(i16);
            bloodSugar.setValue(i19);
            arrayList.add(bloodSugar);
        }
        bloodSugarReturn.setBloodSugarList(arrayList);
        return bloodSugarReturn;
    }

    private BootAnimationReturn bootAnimation(byte[] bArr) {
        int i10 = (bArr[0] & 255) | ((bArr[1] & 255) << 8);
        int i11 = (bArr[2] & 255) | ((bArr[3] & 255) << 8);
        byte b10 = bArr[4];
        BootAnimationReturn bootAnimationReturn = new BootAnimationReturn();
        bootAnimationReturn.setWidth(i10);
        bootAnimationReturn.setHeight(i11);
        bootAnimationReturn.setType(b10);
        return bootAnimationReturn;
    }

    private int callReturnParse(byte[] bArr) {
        if (bArr.length == 1) {
            return bArr[0] & 255;
        }
        return -1;
    }

    private int cameraReturnParse(byte[] bArr) {
        if (bArr.length == 1) {
            return bArr[0] & 255;
        }
        return -1;
    }

    private DataCollectStateReturn collectStateReturnParse(byte[] bArr) {
        if (bArr.length == 2) {
            DataCollectStateReturn dataCollectStateReturn = new DataCollectStateReturn();
            int i10 = bArr[0] & 255;
            int i11 = bArr[1] & 255;
            dataCollectStateReturn.setDataType(i10);
            dataCollectStateReturn.setState(i11);
            return dataCollectStateReturn;
        }
        if (bArr.length != 1) {
            return null;
        }
        DataCollectStateReturn dataCollectStateReturn2 = new DataCollectStateReturn();
        int i12 = bArr[0] & 255;
        dataCollectStateReturn2.setDataType(4);
        dataCollectStateReturn2.setState(i12);
        return dataCollectStateReturn2;
    }

    private int contactsTotalReturnParse(byte[] bArr) {
        if (bArr.length == 1) {
            return bArr[0] & 255;
        }
        if (bArr.length != 2) {
            return 50;
        }
        return ((bArr[1] & 255) << 8) | (bArr[0] & 255);
    }

    private DisturbReturn disturbReturnParse(byte[] bArr) {
        if (bArr.length != 5) {
            return null;
        }
        DisturbReturn disturbReturn = new DisturbReturn();
        boolean z10 = bArr[0] == 1;
        int i10 = bArr[1] & 255;
        int i11 = bArr[2] & 255;
        int i12 = bArr[3] & 255;
        int i13 = bArr[4] & 255;
        disturbReturn.setEnable(z10);
        disturbReturn.setStartHour(i10);
        disturbReturn.setStartMinute(i11);
        disturbReturn.setEndHour(i12);
        disturbReturn.setEndMinute(i13);
        return disturbReturn;
    }

    private int dormantReturnParse(byte[] bArr) {
        if (bArr.length == 1) {
            return bArr[0] & 255;
        }
        return 2;
    }

    private boolean drinkEnableReturnParse(byte[] bArr) {
        return bArr.length == 1 && bArr[0] == 1;
    }

    private void flagStatuParse(byte b10, byte b11) {
        if ((b11 & 2) != 0) {
            this.commandManager.command_a2d_sendResponse(b10, true);
        }
    }

    private FunctionReturn functionReturnParse(byte[] bArr) {
        int iBytes2Int;
        int i10;
        int i11;
        int i12;
        if (bArr.length <= 3) {
            return null;
        }
        int i13 = 0;
        if (this.pactVersion > 24) {
            iBytes2Int = TypeConversion.bytes2Int(new byte[4]);
            i10 = bArr[4] & 255;
            i11 = 5;
        } else {
            iBytes2Int = ((bArr[1] & 255) << 8) | (bArr[0] & 255);
            i10 = bArr[2] & 255;
            i11 = 3;
        }
        FunctionReturn functionReturn = new FunctionReturn();
        if (i10 + i11 != bArr.length) {
            return null;
        }
        int[] iArr = new int[i10];
        int i14 = i11 == 3 ? 5 : i12;
        while (i13 < i10) {
            i12 = i14 + 1;
            iArr[i13] = bArr[i14] & 255;
            i13++;
        }
        functionReturn.setFunction(iBytes2Int);
        functionReturn.setSerialLength(i10);
        functionReturn.setSerial(iArr);
        functionReturn.setData(TypeConversion.bin2HexStr(bArr));
        return functionReturn;
    }

    private int geolReturnParse(byte[] bArr) {
        if (bArr.length == 1) {
            return bArr[0] & 255;
        }
        return -1;
    }

    private int getPactValue(String str) {
        if (str.equals("")) {
            return 23;
        }
        try {
            return Integer.valueOf(str.replaceAll("\\.", "")).intValue();
        } catch (NumberFormatException unused) {
            Log.e(TAG, "Abnormal parameter.");
            return 23;
        }
    }

    private int goalReturnParse(byte[] bArr) {
        if (bArr.length == 4) {
            return TypeConversion.bytes2Int(bArr);
        }
        return 0;
    }

    private boolean hourSystemReturnParse(byte[] bArr) {
        return bArr.length == 1 && bArr[0] == 0;
    }

    private HRAlarmReturn hrAlarmReturnParse(byte[] bArr) {
        HRAlarmReturn hRAlarmReturn = new HRAlarmReturn();
        if (bArr.length == 3) {
            boolean z10 = bArr[0] == 1;
            int i10 = bArr[1] & 255;
            int i11 = bArr[2] & 255;
            hRAlarmReturn.setEnable(z10);
            hRAlarmReturn.setLowValue(i10);
            hRAlarmReturn.setHighValue(i11);
        }
        return hRAlarmReturn;
    }

    private HRDetectReturn hrDetectReturnParse(byte[] bArr) {
        HRDetectReturn hRDetectReturn = new HRDetectReturn();
        if (bArr.length == 2) {
            boolean z10 = bArr[0] == 1;
            int i10 = bArr[1] & 255;
            hRDetectReturn.setEnable(z10);
            hRDetectReturn.setInterval(i10);
        }
        return hRDetectReturn;
    }

    private HeartRatesReturn hrsReturnParse(byte[] bArr, byte[] bArr2) {
        int i10 = 4;
        if (bArr.length <= 4) {
            return null;
        }
        int i11 = bArr[0] & 255;
        int i12 = bArr[1] & 255;
        int i13 = bArr[2] & 255;
        int i14 = bArr[3] & 255;
        if (bArr.length != (i14 * 3) + 4) {
            return null;
        }
        String strBin2HexStr = TypeConversion.bin2HexStr(bArr2);
        HeartRatesReturn heartRatesReturn = new HeartRatesReturn();
        heartRatesReturn.setYear(i11);
        heartRatesReturn.setMonth(i12);
        heartRatesReturn.setDay(i13);
        heartRatesReturn.setDataStr(strBin2HexStr);
        ArrayList<HeartRatesReturn.HeartRate> arrayList = new ArrayList<>();
        for (int i15 = 0; i15 < i14; i15++) {
            HeartRatesReturn.HeartRate heartRate = heartRatesReturn.new HeartRate();
            int i16 = i10 + 2;
            int i17 = ((bArr[i10 + 1] & 255) << 8) | (bArr[i10] & 255);
            i10 += 3;
            int i18 = bArr[i16] & 255;
            heartRate.setTimestamp(i17);
            heartRate.setValue(i18);
            arrayList.add(heartRate);
        }
        heartRatesReturn.setHrList(arrayList);
        return heartRatesReturn;
    }

    private RecordEventReturn interpretationParse(byte[] bArr) {
        if (bArr.length >= 2) {
            return new RecordEventReturn(bArr[0], bArr[1]);
        }
        return null;
    }

    private int mapReturnParse(byte[] bArr) {
        if (bArr.length == 1) {
            return bArr[0] & 255;
        }
        return -1;
    }

    private MassiveDialInfo massiveDialInfoParse(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int i10 = 6;
        if (bArr.length < 6) {
            return null;
        }
        MassiveDialInfo massiveDialInfo = new MassiveDialInfo();
        massiveDialInfo.setFreeSpace((((long) bArr[0]) & 255) | ((((long) bArr[1]) & 255) << 8) | ((((long) bArr[2]) & 255) << 16) | ((255 & ((long) bArr[3])) << 24));
        massiveDialInfo.setTotalDial(bArr[4] & 255);
        massiveDialInfo.setShowDial(bArr[5] & 255);
        ArrayList arrayList = new ArrayList();
        while (true) {
            int i11 = i10 + 1;
            if (i11 >= bArr.length) {
                massiveDialInfo.setSerials(arrayList);
                return massiveDialInfo;
            }
            arrayList.add(Integer.valueOf(((bArr[i11] & 255) << 8) | (bArr[i10] & 255)));
            i10 += 2;
        }
    }

    private MetReturn metReturnParse(byte[] bArr) {
        if (bArr.length <= 4) {
            return null;
        }
        int i10 = bArr[0] & 255;
        int i11 = bArr[1] & 255;
        int i12 = bArr[2] & 255;
        int i13 = bArr[3] & 255;
        if (bArr.length != (i13 * 4) + 4) {
            return null;
        }
        MetReturn metReturn = new MetReturn();
        metReturn.setYear(i10);
        metReturn.setMonth(i11);
        metReturn.setDay(i12);
        ArrayList<MetReturn.Met> arrayList = new ArrayList<>();
        int i14 = 4;
        for (int i15 = 0; i15 < i13; i15++) {
            MetReturn.Met met = metReturn.new Met();
            int i16 = ((bArr[i14 + 1] & 255) << 8) | (bArr[i14] & 255);
            int i17 = i14 + 3;
            int i18 = bArr[i14 + 2] & 255;
            i14 += 4;
            int i19 = ((bArr[i17] & 255) << 8) | i18;
            met.setTimestamp(i16);
            met.setValue(i19);
            arrayList.add(met);
        }
        metReturn.setMetArrayList(arrayList);
        return metReturn;
    }

    private boolean metricReturnParse(byte[] bArr) {
        return bArr.length == 1 && bArr[0] == 0;
    }

    private int musicReturnParse(byte[] bArr) {
        if (bArr.length == 1) {
            return bArr[0] & 255;
        }
        return -1;
    }

    private NewRecordEventReturn newRecordStateParse(byte[] bArr) {
        if (bArr.length >= 2) {
            return new NewRecordEventReturn(bArr[0], bArr[1]);
        }
        return null;
    }

    private int notifyConfigReturnParse(byte[] bArr) {
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 0, bArr2, 0, 4);
        return TypeConversion.bytes2Int(bArr2);
    }

    private int notifySwitchReturnParse(byte[] bArr) {
        if (bArr.length == 2) {
            return ((bArr[1] & 255) << 8) | (bArr[0] & 255);
        }
        if (bArr.length == 4) {
            return TypeConversion.bytes2Int(bArr);
        }
        return 0;
    }

    private int notifySwitchStateReturnParse(byte[] bArr) {
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 0, bArr2, 0, 4);
        return TypeConversion.bytes2Int(bArr2);
    }

    private int notifyTypeParse(byte[] bArr) {
        return bArr[0] & 255;
    }

    private OxygensReturn oxygensReturnParse(byte[] bArr) {
        int i10 = 4;
        if (bArr.length <= 4) {
            return null;
        }
        int i11 = bArr[0] & 255;
        int i12 = bArr[1] & 255;
        int i13 = bArr[2] & 255;
        int i14 = bArr[3] & 255;
        if (bArr.length != (i14 * 3) + 4) {
            return null;
        }
        String strBin2HexStr = TypeConversion.bin2HexStr(bArr);
        OxygensReturn oxygensReturn = new OxygensReturn();
        oxygensReturn.setYear(i11);
        oxygensReturn.setMonth(i12);
        oxygensReturn.setDay(i13);
        oxygensReturn.setDataStr(strBin2HexStr);
        ArrayList<OxygensReturn.Oxygen> arrayList = new ArrayList<>();
        for (int i15 = 0; i15 < i14; i15++) {
            OxygensReturn.Oxygen oxygen = oxygensReturn.new Oxygen();
            int i16 = i10 + 2;
            int i17 = ((bArr[i10 + 1] & 255) << 8) | (bArr[i10] & 255);
            i10 += 3;
            int i18 = bArr[i16] & 255;
            oxygen.setTimestamp(i17);
            oxygen.setValue(i18);
            arrayList.add(oxygen);
        }
        oxygensReturn.setOxygenList(arrayList);
        return oxygensReturn;
    }

    private int payAuthStatus(byte[] bArr) {
        return bArr[0];
    }

    private PictureSize pictureSizeReturnParse(byte[] bArr) {
        PictureSize pictureSize = new PictureSize();
        int i10 = ((bArr[0] & 255) << 8) | (bArr[1] & 255);
        int i11 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        int i12 = ((bArr[4] & 255) << 8) | (bArr[5] & 255);
        int i13 = ((bArr[6] & 255) << 8) | (bArr[7] & 255);
        int i14 = ((bArr[8] & 255) << 8) | (bArr[9] & 255);
        int i15 = ((bArr[10] & 255) << 8) | (bArr[11] & 255);
        int i16 = ((bArr[12] & 255) << 8) | (bArr[13] & 255);
        int i17 = ((bArr[14] & 255) << 8) | (bArr[15] & 255);
        int i18 = ((bArr[16] & 255) << 8) | (bArr[17] & 255);
        int i19 = ((bArr[18] & 255) << 8) | (bArr[19] & 255);
        pictureSize.setAlbumShrinkWide(i10);
        pictureSize.setAlbumShrinkHigh(i11);
        pictureSize.setAlbumWide(i12);
        pictureSize.setAlbumHigh(i13);
        pictureSize.setDialShrinkWide(i14);
        pictureSize.setDialShrinkHigh(i15);
        pictureSize.setDialWide(i16);
        pictureSize.setDialHigh(i17);
        pictureSize.setMapWide(i18);
        pictureSize.setMapHigh(i19);
        if (bArr.length > 20) {
            int i20 = ((bArr[20] & 255) << 8) | (bArr[21] & 255);
            int i21 = (bArr[23] & 255) | ((bArr[22] & 255) << 8);
            pictureSize.setPreviewWide(i20);
            pictureSize.setPreviewHigh(i21);
        }
        return pictureSize;
    }

    private PressuresReturn pressuresReturnParse(byte[] bArr) {
        if (bArr.length <= 4) {
            return null;
        }
        int i10 = bArr[0] & 255;
        int i11 = bArr[1] & 255;
        int i12 = bArr[2] & 255;
        int i13 = bArr[3] & 255;
        if (bArr.length != (i13 * 4) + 4) {
            return null;
        }
        String strBin2HexStr = TypeConversion.bin2HexStr(bArr);
        PressuresReturn pressuresReturn = new PressuresReturn();
        pressuresReturn.setYear(i10);
        pressuresReturn.setMonth(i11);
        pressuresReturn.setDay(i12);
        pressuresReturn.setDataStr(strBin2HexStr);
        ArrayList<PressuresReturn.Pressure> arrayList = new ArrayList<>();
        int i14 = 4;
        for (int i15 = 0; i15 < i13; i15++) {
            PressuresReturn.Pressure pressure = pressuresReturn.new Pressure();
            int i16 = ((bArr[i14 + 1] & 255) << 8) | (bArr[i14] & 255);
            int i17 = i14 + 3;
            int i18 = bArr[i14 + 2] & 255;
            i14 += 4;
            int i19 = bArr[i17] & 255;
            if (i18 > i19) {
                i18 = i19;
                i19 = i18;
            }
            pressure.setTimestamp(i16);
            pressure.setLowValue(i18);
            pressure.setHighValue(i19);
            arrayList.add(pressure);
        }
        pressuresReturn.setPressureList(arrayList);
        return pressuresReturn;
    }

    private String processBytesToString(byte[] bArr) {
        int i10 = 0;
        for (int length = bArr.length - 1; length >= 0 && bArr[length] == 0; length--) {
            i10++;
        }
        int length2 = bArr.length - i10;
        byte[] bArr2 = new byte[length2];
        System.arraycopy(bArr, 0, bArr2, 0, length2);
        return TypeConversion.bytes2Chars(bArr2);
    }

    private MoreDial pushDialReturnParse(byte[] bArr) {
        if (bArr.length != 4) {
            return null;
        }
        MoreDial moreDial = new MoreDial();
        int i10 = bArr[0] & 255;
        int i11 = bArr[1] & 255;
        int i12 = bArr[2] & 255;
        int i13 = bArr[3] & 255;
        moreDial.setType(i10);
        moreDial.setTotalDial(i11);
        moreDial.setIsShow(i12);
        moreDial.setShowDial(i13);
        return moreDial;
    }

    private QRCodeConfigReturn qrCodeConfigReturnParse(byte[] bArr) {
        QRCodeConfigReturn qRCodeConfigReturn = new QRCodeConfigReturn();
        if (bArr.length == 10) {
            qRCodeConfigReturn.setSupportBC(bArr[0] == 1);
            qRCodeConfigReturn.setSupportBC(TypeConversion.bytes2Int(new byte[]{bArr[1], bArr[2], bArr[3], bArr[4]}));
            qRCodeConfigReturn.setSupportWallet(bArr[5] == 1);
            qRCodeConfigReturn.setSupportWallet(TypeConversion.bytes2Int(new byte[]{bArr[6], bArr[7], bArr[8], bArr[9]}));
        }
        return qRCodeConfigReturn;
    }

    private QRCodeInfoReturn qrCodeInfoReturnParse(byte[] bArr) {
        if (bArr.length != 20) {
            return null;
        }
        QRCodeInfoReturn qRCodeInfoReturn = new QRCodeInfoReturn();
        int i10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            int i12 = i10 + 1;
            boolean z10 = bArr[i10] == 1;
            int i13 = (bArr[i12] & 255) | ((bArr[i10 + 2] & 255) << 8);
            int i14 = i10 + 4;
            int i15 = bArr[i10 + 3] & 255;
            i10 += 5;
            int i16 = ((bArr[i14] & 255) << 8) | i15;
            if (i11 == 0) {
                qRCodeInfoReturn.setWechatCard(z10);
                qRCodeInfoReturn.setWechatCardWidth(i13);
                qRCodeInfoReturn.setWechatCardHeight(i16);
            } else if (i11 == 1) {
                qRCodeInfoReturn.setWechatPay(z10);
                qRCodeInfoReturn.setWechatPayWidth(i13);
                qRCodeInfoReturn.setWechatPayHeight(i16);
            } else if (i11 == 2) {
                qRCodeInfoReturn.setAlipayPay(z10);
                qRCodeInfoReturn.setAlipayPayWidth(i13);
                qRCodeInfoReturn.setAlipayPayHeight(i16);
            } else if (i11 == 3) {
                qRCodeInfoReturn.setHealthy(z10);
                qRCodeInfoReturn.setHealthyWidth(i13);
                qRCodeInfoReturn.setHealthyHeight(i16);
            }
        }
        return qRCodeInfoReturn;
    }

    private boolean raiseHandReturnParse(byte[] bArr) {
        return bArr.length == 1 && bArr[0] != 0;
    }

    private RecordEventReturn recordStateParse(byte[] bArr) {
        if (bArr.length >= 2) {
            return new RecordEventReturn(bArr[0], bArr[1]);
        }
        return null;
    }

    private ResponseState responseStateParse(byte[] bArr) {
        return new ResponseState(bArr[0], bArr[1] == 0);
    }

    private ScheduleEventReturn scheduleStateParse(byte[] bArr) {
        if (bArr.length >= 2) {
            return new ScheduleEventReturn(bArr[0], bArr[1]);
        }
        return null;
    }

    private SedentaryReturn sedentaryReturnParse(byte[] bArr) {
        if (bArr.length != 8) {
            return null;
        }
        SedentaryReturn sedentaryReturn = new SedentaryReturn();
        boolean z10 = bArr[0] == 1;
        int i10 = bArr[1] & 255;
        int i11 = bArr[2] & 255;
        int i12 = bArr[3] & 255;
        int i13 = bArr[4] & 255;
        int i14 = bArr[5] & 255;
        int i15 = ((bArr[7] & 255) << 8) | (bArr[6] & 255);
        sedentaryReturn.setEnable(z10);
        sedentaryReturn.setStartHour(i10);
        sedentaryReturn.setStartMinute(i11);
        sedentaryReturn.setEndHour(i12);
        sedentaryReturn.setEndMinute(i13);
        sedentaryReturn.setRepeat(i14);
        sedentaryReturn.setTime(i15);
        return sedentaryReturn;
    }

    private SleepsReturn sleepsReturnParse(byte[] bArr) {
        int i10 = 4;
        if (bArr.length <= 4) {
            return null;
        }
        int i11 = bArr[0] & 255;
        int i12 = bArr[1] & 255;
        int i13 = bArr[2] & 255;
        int i14 = bArr[3] & 255;
        if (bArr.length != (i14 * 3) + 4) {
            return null;
        }
        SleepsReturn sleepsReturn = new SleepsReturn();
        sleepsReturn.setYear(i11);
        sleepsReturn.setMonth(i12);
        sleepsReturn.setDay(i13);
        ArrayList<SleepsReturn.Sleep> arrayList = new ArrayList<>();
        for (int i15 = 0; i15 < i14; i15++) {
            SleepsReturn.Sleep sleep = sleepsReturn.new Sleep();
            int i16 = i10 + 2;
            int i17 = ((bArr[i10 + 1] & 255) << 8) | (bArr[i10] & 255);
            i10 += 3;
            int i18 = bArr[i16] & 255;
            if (i15 == 0) {
                sleep.setDataStr(TypeConversion.bin2HexStr(bArr));
            }
            sleep.setTimestamp(i17);
            sleep.setMode(i18);
            arrayList.add(sleep);
        }
        sleepsReturn.setSleepList(arrayList);
        return sleepsReturn;
    }

    private ArrayList<SportHeartRateReturn> sportHeartRateReturnParse(byte[] bArr) {
        ArrayList<SportHeartRateReturn> arrayList = new ArrayList<>();
        if (bArr.length >= 5) {
            byte[] bArr2 = new byte[4];
            System.arraycopy(bArr, 0, bArr2, 0, 4);
            long jBytes4ToLong = TypeConversion.bytes4ToLong(bArr2);
            int i10 = bArr[4] & 255;
            if (bArr.length == (i10 * 5) + 5) {
                int i11 = 5;
                for (int i12 = 0; i12 < i10; i12++) {
                    SportHeartRateReturn sportHeartRateReturn = new SportHeartRateReturn();
                    byte[] bArr3 = new byte[4];
                    System.arraycopy(bArr, i11, bArr3, 0, 4);
                    int i13 = i11 + 4;
                    int iBytes2Int = TypeConversion.bytes2Int(bArr3);
                    i11 += 5;
                    int i14 = bArr[i13] & 255;
                    sportHeartRateReturn.setStartTimestamp(jBytes4ToLong);
                    sportHeartRateReturn.setTimestamp(iBytes2Int);
                    sportHeartRateReturn.setValue(i14);
                    arrayList.add(sportHeartRateReturn);
                }
            }
        }
        return arrayList;
    }

    private SportModeReturn sportModeReturnParse(byte[] bArr) {
        SportModeReturn sportModeReturn = new SportModeReturn();
        if (bArr.length == 2) {
            int i10 = ((bArr[1] & 255) << 8) | (bArr[0] & 255);
            sportModeReturn.setMoreSports(false);
            sportModeReturn.setSportGroup1(i10);
            return sportModeReturn;
        }
        if (bArr.length > 2) {
            int i11 = (bArr[0] & 255) | ((bArr[1] & 255) << 8);
            int i12 = (bArr[2] & 255) | ((bArr[3] & 255) << 8);
            int i13 = ((bArr[5] & 255) << 8) | (bArr[4] & 255);
            sportModeReturn.setMoreSports(true);
            sportModeReturn.setSportGroup1(i11);
            sportModeReturn.setSportGroup2(i12);
            sportModeReturn.setSportGroup3(i13);
        }
        return sportModeReturn;
    }

    private SportSupportStepsReturn sportModeSupportStepsReturnParse(byte[] bArr) {
        SportSupportStepsReturn sportSupportStepsReturn = new SportSupportStepsReturn();
        int i10 = (bArr[0] & 255) | ((bArr[1] & 255) << 8);
        int i11 = (bArr[2] & 255) | ((bArr[3] & 255) << 8);
        int i12 = ((bArr[5] & 255) << 8) | (bArr[4] & 255);
        sportSupportStepsReturn.setSportGroup1(i10);
        sportSupportStepsReturn.setSportGroup2(i11);
        sportSupportStepsReturn.setSportGroup3(i12);
        return sportSupportStepsReturn;
    }

    private SportReturn sportReturnParse(byte[] bArr) {
        if (bArr.length != 40) {
            return null;
        }
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        byte[] bArr4 = new byte[4];
        byte[] bArr5 = new byte[4];
        byte[] bArr6 = new byte[4];
        byte[] bArr7 = new byte[4];
        byte[] bArr8 = new byte[4];
        System.arraycopy(bArr, 0, bArr2, 0, 4);
        int i10 = bArr[5] & 255;
        System.arraycopy(bArr, 6, bArr3, 0, 4);
        System.arraycopy(bArr, 10, bArr4, 0, 4);
        System.arraycopy(bArr, 14, bArr5, 0, 4);
        System.arraycopy(bArr, 18, bArr6, 0, 4);
        System.arraycopy(bArr, 22, bArr7, 0, 4);
        System.arraycopy(bArr, 26, bArr8, 0, 4);
        long jBytes4ToLong = TypeConversion.bytes4ToLong(bArr2);
        long jBytes4ToLong2 = TypeConversion.bytes4ToLong(bArr3);
        int iBytes2Int = TypeConversion.bytes2Int(bArr4);
        int iBytes2Int2 = TypeConversion.bytes2Int(bArr5);
        int iBytes2Int3 = TypeConversion.bytes2Int(bArr6);
        int iBytes2Int4 = TypeConversion.bytes2Int(bArr7);
        int iBytes2Int5 = TypeConversion.bytes2Int(bArr8);
        int i11 = (bArr[30] & 255) | ((bArr[31] & 255) << 8);
        int i12 = (bArr[32] & 255) | ((bArr[33] & 255) << 8);
        int i13 = (bArr[34] & 255) | ((bArr[35] & 255) << 8);
        int i14 = (bArr[36] & 255) | ((bArr[37] & 255) << 8);
        int i15 = bArr[38] & 255;
        int i16 = bArr[39] & 255;
        SportReturn sportReturn = new SportReturn();
        sportReturn.setStartTimestamp(jBytes4ToLong);
        sportReturn.setEndTimestamp(jBytes4ToLong2);
        sportReturn.setMode(i10);
        sportReturn.setDuration(iBytes2Int);
        sportReturn.setStep(iBytes2Int2);
        sportReturn.setDistance(iBytes2Int3);
        sportReturn.setCalories(iBytes2Int4);
        sportReturn.setTime(iBytes2Int5);
        sportReturn.setAverageSpeed(i11);
        sportReturn.setAverageEveryKMTime(i12);
        sportReturn.setAveragePace(i13);
        sportReturn.setAverageStride(i14);
        sportReturn.setAverageHeartRate(i16);
        sportReturn.setMaximumHeartRate(i15);
        return sportReturn;
    }

    private ArrayList<SportSpeedReturn> sportSpeedReturnParse(byte[] bArr) {
        ArrayList<SportSpeedReturn> arrayList = new ArrayList<>();
        int i10 = 5;
        if (bArr.length >= 5) {
            byte[] bArr2 = new byte[4];
            System.arraycopy(bArr, 0, bArr2, 0, 4);
            long jBytes4ToLong = TypeConversion.bytes4ToLong(bArr2);
            int i11 = bArr[4] & 255;
            if (bArr.length == (i11 * 2) + 5) {
                for (int i12 = 0; i12 < i11; i12++) {
                    SportSpeedReturn sportSpeedReturn = new SportSpeedReturn();
                    int i13 = i10 + 1;
                    int i14 = bArr[i10] & 255;
                    i10 += 2;
                    int i15 = ((bArr[i13] & 255) << 8) | i14;
                    sportSpeedReturn.setStartTimestamp(jBytes4ToLong);
                    sportSpeedReturn.setTimes(i15);
                    arrayList.add(sportSpeedReturn);
                }
            }
        }
        return arrayList;
    }

    private int sportStateReturnParse(byte[] bArr) {
        if (bArr.length == 2) {
            return bArr[1];
        }
        return -1;
    }

    private StepsReturn stepsReturnParse(byte[] bArr) {
        if (bArr.length <= 4) {
            return null;
        }
        int i10 = bArr[0] & 255;
        int i11 = bArr[1] & 255;
        int i12 = bArr[2] & 255;
        int i13 = bArr[3] & 255;
        if (bArr.length != (i13 * 17) + 4) {
            return null;
        }
        StepsReturn stepsReturn = new StepsReturn();
        stepsReturn.setYear(i10);
        stepsReturn.setMonth(i11);
        stepsReturn.setDay(i12);
        ArrayList<StepsReturn.Step> arrayList = new ArrayList<>();
        int i14 = 4;
        for (int i15 = 0; i15 < i13; i15++) {
            StepsReturn.Step step = stepsReturn.new Step();
            int i16 = ((bArr[i14 + 1] & 255) << 8) | (bArr[i14] & 255);
            int i17 = bArr[i14 + 2] & 255;
            int i18 = (bArr[i14 + 3] & 255) | ((bArr[i14 + 4] & 255) << 8);
            byte[] bArr2 = new byte[4];
            byte[] bArr3 = new byte[4];
            byte[] bArr4 = new byte[4];
            System.arraycopy(bArr, i14 + 5, bArr2, 0, 4);
            System.arraycopy(bArr, i14 + 9, bArr3, 0, 4);
            System.arraycopy(bArr, i14 + 13, bArr4, 0, 4);
            int iBytes2Int = TypeConversion.bytes2Int(bArr2);
            int iBytes2Int2 = TypeConversion.bytes2Int(bArr3);
            int iBytes2Int3 = TypeConversion.bytes2Int(bArr4);
            step.setTimestamp(i16);
            step.setMode(i17);
            step.setTime(i18);
            step.setStep(iBytes2Int);
            step.setDistance(iBytes2Int2);
            step.setCal(iBytes2Int3);
            arrayList.add(step);
            i14 += 17;
        }
        stepsReturn.setStepList(arrayList);
        return stepsReturn;
    }

    private StressReturn stressReturnParse(byte[] bArr) {
        if (bArr.length <= 4) {
            return null;
        }
        int i10 = bArr[0] & 255;
        int i11 = bArr[1] & 255;
        int i12 = bArr[2] & 255;
        int i13 = bArr[3] & 255;
        if (bArr.length != (i13 * 4) + 4) {
            return null;
        }
        StressReturn stressReturn = new StressReturn();
        stressReturn.setYear(i10);
        stressReturn.setMonth(i11);
        stressReturn.setDay(i12);
        ArrayList<StressReturn.Stress> arrayList = new ArrayList<>();
        int i14 = 4;
        for (int i15 = 0; i15 < i13; i15++) {
            StressReturn.Stress stress = stressReturn.new Stress();
            int i16 = ((bArr[i14 + 1] & 255) << 8) | (bArr[i14] & 255);
            int i17 = i14 + 3;
            int i18 = bArr[i14 + 2] & 255;
            i14 += 4;
            int i19 = ((bArr[i17] & 255) << 8) | i18;
            stress.setTimestamp(i16);
            stress.setValue(i19);
            arrayList.add(stress);
        }
        stressReturn.setStressArrayList(arrayList);
        return stressReturn;
    }

    private SubHealthReturn subHealthReturnParse(byte[] bArr) {
        int i10;
        if (bArr.length < 2) {
            return null;
        }
        int i11 = bArr[0] & 255;
        if (i11 == 0 || i11 == 1 || i11 == 2) {
            i10 = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
        } else {
            i10 = bArr[1] & 255;
        }
        return new SubHealthReturn(i11, i10);
    }

    private int syncStateReturnParse(byte[] bArr) {
        if (bArr.length >= 1) {
            return bArr[0];
        }
        return 0;
    }

    private TempDetectReturn tempDetectReturnParse(byte[] bArr) {
        TempDetectReturn tempDetectReturn = new TempDetectReturn();
        if (bArr.length == 2) {
            boolean z10 = bArr[0] == 1;
            int i10 = bArr[1] & 255;
            tempDetectReturn.setEnable(z10);
            tempDetectReturn.setInterval(i10);
        }
        return tempDetectReturn;
    }

    private TempsReturn tempsReturnParse(byte[] bArr) {
        if (bArr.length <= 4) {
            return null;
        }
        int i10 = bArr[0] & 255;
        int i11 = bArr[1] & 255;
        int i12 = bArr[2] & 255;
        int i13 = bArr[3] & 255;
        if (bArr.length != (i13 * 8) + 4) {
            return null;
        }
        String strBin2HexStr = TypeConversion.bin2HexStr(bArr);
        TempsReturn tempsReturn = new TempsReturn();
        tempsReturn.setYear(i10);
        tempsReturn.setMonth(i11);
        tempsReturn.setDay(i12);
        tempsReturn.setDataStr(strBin2HexStr);
        ArrayList<TempsReturn.Temp> arrayList = new ArrayList<>();
        int i14 = 4;
        for (int i15 = 0; i15 < i13; i15++) {
            TempsReturn.Temp temp = tempsReturn.new Temp();
            byte[] bArr2 = new byte[4];
            System.arraycopy(bArr, i14, bArr2, 0, 4);
            int iBytes2Int = TypeConversion.bytes2Int(bArr2);
            short s10 = (short) ((bArr[i14 + 4] & 255) | ((bArr[i14 + 5] & 255) << 8));
            int i16 = i14 + 7;
            int i17 = bArr[i14 + 6] & 255;
            i14 += 8;
            short s11 = (short) (((bArr[i16] & 255) << 8) | i17);
            temp.setTimestamp(iBytes2Int);
            temp.setSurfaceValue(s10);
            temp.setValue(s11);
            arrayList.add(temp);
        }
        tempsReturn.setTempList(arrayList);
        return tempsReturn;
    }

    private CustomTheme themeCustomReturnParse(byte[] bArr) {
        if (bArr.length != 8) {
            return null;
        }
        CustomTheme customTheme = new CustomTheme();
        int i10 = (bArr[0] & 255) | ((bArr[1] & 255) << 8);
        int i11 = (bArr[2] & 255) | ((bArr[3] & 255) << 8);
        int i12 = (bArr[4] & 255) | ((bArr[5] & 255) << 8);
        int i13 = ((bArr[7] & 255) << 8) | (bArr[6] & 255);
        customTheme.setHeight(i11);
        customTheme.setWidth(i10);
        customTheme.setSupportCustom(i12);
        customTheme.setCustomState(i13);
        return customTheme;
    }

    private Theme themeReturnParse(byte[] bArr) {
        if (bArr.length != 2) {
            return null;
        }
        Theme theme = new Theme();
        int i10 = bArr[0] & 255;
        int i11 = bArr[1] & 255;
        theme.setCount(i10);
        theme.setDialIndex(i11);
        return theme;
    }

    private int[] translator(byte[] bArr) {
        if (bArr.length >= 3) {
            return new int[]{bArr[0], bArr[1], bArr[2]};
        }
        return bArr.length >= 2 ? new int[]{bArr[0], bArr[1]} : new int[]{bArr[0]};
    }

    private int upgradeStateParse(byte[] bArr) {
        if (bArr.length == 1) {
            return bArr[0] & 255;
        }
        return -1;
    }

    private UricAcidReturn uricAcidReturnParse(byte[] bArr) {
        if (bArr.length <= 4) {
            return null;
        }
        int i10 = bArr[0] & 255;
        int i11 = bArr[1] & 255;
        int i12 = bArr[2] & 255;
        int i13 = bArr[3] & 255;
        if (bArr.length != (i13 * 4) + 4) {
            return null;
        }
        String strBin2HexStr = TypeConversion.bin2HexStr(bArr);
        UricAcidReturn uricAcidReturn = new UricAcidReturn();
        uricAcidReturn.setYear(i10);
        uricAcidReturn.setMonth(i11);
        uricAcidReturn.setDay(i12);
        uricAcidReturn.setDataStr(strBin2HexStr);
        ArrayList<UricAcidReturn.UricAcid> arrayList = new ArrayList<>();
        int i14 = 4;
        for (int i15 = 0; i15 < i13; i15++) {
            UricAcidReturn.UricAcid uricAcid = uricAcidReturn.new UricAcid();
            int i16 = ((bArr[i14 + 1] & 255) << 8) | (bArr[i14] & 255);
            int i17 = i14 + 3;
            int i18 = bArr[i14 + 2] & 255;
            i14 += 4;
            int i19 = ((bArr[i17] & 255) << 8) | i18;
            uricAcid.setTimestamp(i16);
            uricAcid.setValue(i19);
            arrayList.add(uricAcid);
        }
        uricAcidReturn.setUricAcidList(arrayList);
        return uricAcidReturn;
    }

    private UserReturn userReturnParse(byte[] bArr) {
        if (bArr.length != 6) {
            return null;
        }
        UserReturn userReturn = new UserReturn();
        int i10 = bArr[0] & 255;
        int i11 = bArr[1] & 255;
        int i12 = bArr[2] & 255;
        int i13 = bArr[3] & 255;
        int i14 = ((bArr[5] & 255) << 8) | (bArr[4] & 255);
        userReturn.setSex(i10);
        userReturn.setAge(i11);
        userReturn.setStepSize(i12);
        userReturn.setHeight(i13);
        userReturn.setWeight(i14);
        return userReturn;
    }

    private VersionReturn versionReturnParse(byte[] bArr) {
        if (bArr.length != 28) {
            return null;
        }
        VersionReturn versionReturn = new VersionReturn();
        byte[] bArr2 = new byte[3];
        byte[] bArr3 = new byte[10];
        byte[] bArr4 = new byte[5];
        byte[] bArr5 = new byte[10];
        System.arraycopy(bArr, 0, bArr2, 0, 3);
        System.arraycopy(bArr, 3, bArr3, 0, 10);
        System.arraycopy(bArr, 13, bArr4, 0, 5);
        System.arraycopy(bArr, 18, bArr5, 0, 10);
        String strProcessBytesToString = processBytesToString(bArr2);
        String strProcessBytesToString2 = processBytesToString(bArr3);
        String strProcessBytesToString3 = processBytesToString(bArr4);
        String strProcessBytesToString4 = processBytesToString(bArr5);
        versionReturn.setPactVersion(strProcessBytesToString);
        versionReturn.setFirmwareVersion(strProcessBytesToString2);
        versionReturn.setUiVersion(strProcessBytesToString3);
        versionReturn.setReleaseDate(strProcessBytesToString4);
        return versionReturn;
    }

    private VideoDialInfoReturn videoDialInfoReturnParse(byte[] bArr) {
        VideoDialInfoReturn videoDialInfoReturn = new VideoDialInfoReturn();
        if (bArr.length >= 8) {
            videoDialInfoReturn.setWidth((bArr[0] & 255) | ((bArr[1] & 255) << 8));
            videoDialInfoReturn.setHeight((bArr[2] & 255) | ((bArr[3] & 255) << 8));
            videoDialInfoReturn.setBgSupportFlag((bArr[4] & 255) | ((bArr[5] & 255) << 8));
            videoDialInfoReturn.setBgStateFlag(((bArr[7] & 255) << 8) | (bArr[6] & 255));
        }
        return videoDialInfoReturn;
    }

    private WCDeviceReqEvent wechatEventReturnParse(byte[] bArr) {
        WCDeviceReqEvent wCDeviceReqEvent = new WCDeviceReqEvent();
        if (bArr.length >= 13) {
            wCDeviceReqEvent.setEventType(bArr[0] & 255);
            wCDeviceReqEvent.setChatAppType(bArr[1] & 255);
            lastWechatChatAppType = bArr[1] & 255;
            int i10 = (bArr[2] & 255) | ((bArr[3] & 255) << 8);
            wCDeviceReqEvent.setUserId(new String(bArr, 4, i10));
            byte[] bArr2 = new byte[8];
            System.arraycopy(bArr, i10 + 4, bArr2, 0, 8);
            wCDeviceReqEvent.setMsgSerNum(TypeConversion.bytes8ToLong(bArr2));
            wCDeviceReqEvent.setPlaying(bArr[i10 + 12] == 1);
            return wCDeviceReqEvent;
        }
        if (bArr.length >= 1) {
            wCDeviceReqEvent.setEventType(bArr[0] & 255);
            if (bArr.length >= 2) {
                if ((bArr[0] & 255) != 15 || bArr.length < 3) {
                    wCDeviceReqEvent.setChatAppType(bArr[1] & 255);
                    lastWechatChatAppType = bArr[1] & 255;
                    return wCDeviceReqEvent;
                }
                wCDeviceReqEvent.setChatAppType((bArr[1] & 255) | ((bArr[2] & 255) << 8));
                wCDeviceReqEvent.setVoiceDownloadPlaybackSupport(bArr.length >= 4 ? bArr[3] & 255 : -1);
                return wCDeviceReqEvent;
            }
            wCDeviceReqEvent.setChatAppType(lastWechatChatAppType);
        }
        return wCDeviceReqEvent;
    }

    private WCDeviceMsgBean wechatMsgReturnParse(byte[] bArr) {
        int i10;
        WCDeviceMsgBean wCDeviceMsgBean = new WCDeviceMsgBean();
        if (bArr != null && bArr.length >= 6) {
            wCDeviceMsgBean.setChatAppType(bArr[0]);
            wCDeviceMsgBean.setSendType(bArr[1]);
            int i11 = (bArr[2] & 255) | ((bArr[3] & 255) << 8);
            if (i11 > 0 && bArr.length >= (i10 = i11 + 4)) {
                byte[] bArr2 = new byte[i11];
                System.arraycopy(bArr, 4, bArr2, 0, i11);
                byte[] bArr3 = new byte[8];
                System.arraycopy(bArr, i10, bArr3, 0, 8);
                int i12 = ((bArr[i11 + 13] & 255) << 8) | (bArr[i11 + 12] & 255);
                byte[] bArr4 = new byte[i12];
                System.arraycopy(bArr, i11 + 14, bArr4, 0, i12);
                WCDeviceMsgBean.Text text = new WCDeviceMsgBean.Text();
                text.setContactId(new String(bArr2));
                text.setText(new String(bArr4));
                text.setMsgSerNum(TypeConversion.bytes8ToLong(bArr3));
                wCDeviceMsgBean.setText(text);
            }
        }
        return wCDeviceMsgBean;
    }

    private WCVoiceStateBean wechatVoiceReturnParse(byte[] bArr) {
        WCVoiceStateBean wCVoiceStateBean = new WCVoiceStateBean();
        if (bArr != null && bArr.length >= 3) {
            wCVoiceStateBean.setChatAppType(bArr[0] & 255);
            wCVoiceStateBean.setType(bArr[2]);
            wCVoiceStateBean.setState(bArr[3]);
            if (bArr[2] == 1 && bArr.length >= 7) {
                int i10 = (bArr[4] & 255) | ((bArr[5] & 255) << 8);
                if (i10 > 0 && bArr.length >= i10 + 7) {
                    byte[] bArr2 = new byte[i10];
                    System.arraycopy(bArr, 6, bArr2, 0, i10);
                    wCVoiceStateBean.setContactId(new String(bArr2));
                }
                byte[] bArr3 = new byte[8];
                System.arraycopy(bArr, i10 + 6, bArr3, 0, 8);
                wCVoiceStateBean.setMsgSerNum(TypeConversion.bytes8ToLong(bArr3));
            }
        }
        return wCVoiceStateBean;
    }

    public void commandParse(byte[] bArr, IReceiveListener iReceiveListener) {
        Object objValueOf;
        Log.d(TAG, "commandParse: data = " + TypeConversion.bin2HexStr(bArr));
        if (bArr.length <= 6) {
            Log.e(TAG, "Abnormal data length");
            return;
        }
        byte b10 = bArr[3];
        flagStatuParse(b10, bArr[2]);
        int length = bArr.length - 6;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 6, bArr2, 0, length);
        if (b10 == -123) {
            objValueOf = Integer.valueOf(mapReturnParse(bArr2));
        } else if (b10 == -122) {
            objValueOf = Integer.valueOf(geolReturnParse(bArr2));
        } else if (b10 == -32) {
            objValueOf = ChatAIRQParse(bArr2);
        } else if (b10 == -31) {
            objValueOf = Integer.valueOf(ChatAIVStream(bArr2));
        } else if (b10 != -1) {
            if (b10 == 0) {
                objValueOf = userReturnParse(bArr2);
            } else if (b10 == 1) {
                objValueOf = Integer.valueOf(goalReturnParse(bArr2));
            } else if (b10 == 3) {
                objValueOf = alarmClockReturnParse(bArr2);
            } else if (b10 == 4) {
                objValueOf = sedentaryReturnParse(bArr2);
            } else if (b10 == 5) {
                objValueOf = disturbReturnParse(bArr2);
            } else if (b10 != 7) {
                objValueOf = bArr2;
                if (b10 != 8) {
                    switch (b10) {
                        case ErrorCode.ERR_OUTPUT_EXCEPTION /* -128 */:
                            objValueOf = Byte.valueOf(bArr2[0]);
                            break;
                        case -127:
                            objValueOf = Integer.valueOf(cameraReturnParse(bArr2));
                            break;
                        case -126:
                            objValueOf = Integer.valueOf(musicReturnParse(bArr2));
                            break;
                        case -125:
                            objValueOf = Integer.valueOf(callReturnParse(bArr2));
                            break;
                        default:
                            switch (b10) {
                                case -120:
                                    objValueOf = translator(bArr2);
                                    break;
                                case -118:
                                    objValueOf = bootAnimation(bArr2);
                                    break;
                                case -117:
                                    objValueOf = Integer.valueOf(payAuthStatus(bArr2));
                                    break;
                                case -116:
                                    objValueOf = recordStateParse(bArr2);
                                    break;
                                case -115:
                                    objValueOf = interpretationParse(bArr2);
                                    break;
                                case -114:
                                    objValueOf = aiConfigReturnParse(bArr2);
                                    break;
                                case -113:
                                    objValueOf = scheduleStateParse(bArr2);
                                    break;
                                case -112:
                                    objValueOf = newRecordStateParse(bArr2);
                                    break;
                                case -57:
                                    objValueOf = badgeInfoReturnParse(bArr2);
                                    break;
                                case -42:
                                    objValueOf = Integer.valueOf(alarmRingNumberReturnParse(bArr2));
                                    break;
                                case -37:
                                    objValueOf = pictureSizeReturnParse(bArr2);
                                    break;
                                case -24:
                                    objValueOf = Integer.valueOf(AI_DIAL_CMD(bArr2));
                                    break;
                                case 23:
                                    objValueOf = Integer.valueOf(sportStateReturnParse(bArr2));
                                    break;
                                case 33:
                                    objValueOf = Integer.valueOf(syncStateReturnParse(bArr2));
                                    break;
                                case 34:
                                    objValueOf = stepsReturnParse(bArr2);
                                    break;
                                case 35:
                                    objValueOf = sleepsReturnParse(bArr2);
                                    break;
                                case 36:
                                    objValueOf = hrsReturnParse(bArr2, bArr);
                                    break;
                                case 37:
                                    objValueOf = pressuresReturnParse(bArr2);
                                    break;
                                case 38:
                                    objValueOf = oxygensReturnParse(bArr2);
                                    break;
                                case 39:
                                    objValueOf = batteryReturnParse(bArr2);
                                    break;
                                case 40:
                                    objValueOf = versionReturnParse(bArr2);
                                    break;
                                case 42:
                                case 51:
                                    objValueOf = collectStateReturnParse(bArr2);
                                    break;
                                case 46:
                                    objValueOf = sportReturnParse(bArr2);
                                    break;
                                case 47:
                                    objValueOf = sportHeartRateReturnParse(bArr2);
                                    break;
                                case 48:
                                    objValueOf = sportSpeedReturnParse(bArr2);
                                    break;
                                case 49:
                                    objValueOf = sportSpeedReturnParse(bArr2);
                                    break;
                                case 50:
                                    objValueOf = tempsReturnParse(bArr2);
                                    break;
                                case 54:
                                    objValueOf = bloodSugarReturnParse(bArr2);
                                    break;
                                case 55:
                                    objValueOf = uricAcidReturnParse(bArr2);
                                    break;
                                case 56:
                                    objValueOf = bloodFatReturnReturnParse(bArr2);
                                    break;
                                case 58:
                                    objValueOf = metReturnParse(bArr2);
                                    break;
                                case 59:
                                    objValueOf = stressReturnParse(bArr2);
                                    break;
                                case 60:
                                    objValueOf = subHealthReturnParse(bArr2);
                                    break;
                                case 64:
                                    objValueOf = Integer.valueOf(notifySwitchReturnParse(bArr2));
                                    break;
                                case 66:
                                    objValueOf = Integer.valueOf(notifyConfigReturnParse(bArr2));
                                    break;
                                case 67:
                                    objValueOf = Integer.valueOf(notifySwitchStateReturnParse(bArr2));
                                    break;
                                case 68:
                                    objValueOf = Integer.valueOf(notifyTypeParse(bArr2));
                                    break;
                                case 71:
                                    objValueOf = qrCodeConfigReturnParse(bArr2);
                                    break;
                                case PoiResult.Contents.HEAD_RESULT_MSG_FIELD_NUMBER /* 73 */:
                                    objValueOf = videoDialInfoReturnParse(bArr2);
                                    break;
                                case PoiResult.Contents.BAR_BUTTON_FIELD_NUMBER /* 75 */:
                                    objValueOf = massiveDialInfoParse(bArr2);
                                    break;
                                case PoiResult.Contents.FAV_NUM_FIELD_NUMBER /* 82 */:
                                    objValueOf = Integer.valueOf(contactsTotalReturnParse(bArr2));
                                    break;
                                case ExitType.UNEXP_FOREGROUND_CRASH /* 97 */:
                                    objValueOf = bindResponseParse(bArr2);
                                    break;
                                case 112:
                                    objValueOf = wechatEventReturnParse(bArr2);
                                    break;
                                case 115:
                                    objValueOf = bArr2[1] != 2 ? wechatMsgReturnParse(bArr2) : wechatVoiceReturnParse(bArr2);
                                    break;
                                default:
                                    switch (b10) {
                                        case 10:
                                            objValueOf = hrAlarmReturnParse(bArr2);
                                            break;
                                        case 11:
                                            objValueOf = hrDetectReturnParse(bArr2);
                                            break;
                                        case 12:
                                            objValueOf = functionReturnParse(bArr2);
                                            break;
                                        default:
                                            switch (b10) {
                                                case 16:
                                                    objValueOf = sportModeSupportStepsReturnParse(bArr2);
                                                    break;
                                                case 17:
                                                    objValueOf = qrCodeInfoReturnParse(bArr2);
                                                    break;
                                                case 18:
                                                    objValueOf = bloodPressureDetectReturnParse(bArr2);
                                                    break;
                                                case 19:
                                                    objValueOf = Boolean.valueOf(metricReturnParse(bArr2));
                                                    break;
                                                case 20:
                                                    objValueOf = Boolean.valueOf(drinkEnableReturnParse(bArr2));
                                                    break;
                                                case 21:
                                                    objValueOf = Boolean.valueOf(hourSystemReturnParse(bArr2));
                                                    break;
                                                default:
                                                    switch (b10) {
                                                        case 25:
                                                            objValueOf = themeReturnParse(bArr2);
                                                            break;
                                                        case 26:
                                                            objValueOf = themeCustomReturnParse(bArr2);
                                                            break;
                                                        case 27:
                                                            objValueOf = Integer.valueOf(dormantReturnParse(bArr2));
                                                            break;
                                                        case 28:
                                                            objValueOf = pushDialReturnParse(bArr2);
                                                            break;
                                                        case 29:
                                                            objValueOf = tempDetectReturnParse(bArr2);
                                                            break;
                                                        case 30:
                                                            objValueOf = sportModeReturnParse(bArr2);
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    objValueOf = Boolean.valueOf(raiseHandReturnParse(bArr2));
                }
            } else {
                objValueOf = bloodOxygenDetectReturnParse(bArr2);
            }
        } else if (length == 2) {
            ResponseState responseStateResponseStateParse = responseStateParse(bArr2);
            byte type = responseStateResponseStateParse.getType();
            objValueOf = responseStateResponseStateParse;
            if (type == -117) {
                PayCertificationApi.init(this.context, BTBluetoothManager.getInstance().getDevice().getName(), new IWrite() { // from class: com.qix.library.command.ReceiveCommandParse.1
                    @Override // com.android.mltcode.paycertificationapi.IWrite
                    public boolean onWrite(byte[] bArr3) {
                        ALog.m63852i(ReceiveCommandParse.TAG, "支付 -》 onWrite " + TypeConversion.bin2HexStr(bArr3));
                        ReceiveCommandParse.this.commandManager.command_a2d_set_pay(bArr3);
                        return true;
                    }
                });
                objValueOf = responseStateResponseStateParse;
            }
        } else {
            Log.e(TAG, "Abnormal data length");
            objValueOf = bArr2;
        }
        iReceiveListener.onReceiveData(b10, objValueOf);
        SendCommandManager.getInstance().receiveData_a2d(b10, objValueOf);
    }
}
