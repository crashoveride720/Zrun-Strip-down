package p335fh;

import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import java.text.DecimalFormat;
import p614rp.C18246q0;
import p732xg.C20168e;

/* JADX INFO: renamed from: fh.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C13684b {

    /* JADX INFO: renamed from: a */
    public static final String[] f76498a = {"\nABCDEFGHIJKLMNOPQRSTUVWXYZ\ufffa\u001c\u001d\u001e\ufffb ￼\"#$%&'()*+,-./0123456789:\ufff1\ufff2\ufff3\ufff4\ufff8", "`abcdefghijklmnopqrstuvwxyz\ufffa\u001c\u001d\u001e\ufffb{￼}~\u007f;<=>?[\\]^_ ,./:@!|￼\ufff5\ufff6￼\ufff0\ufff2\ufff3\ufff4\ufff7", "ÀÁÂÃÄÅÆÇÈÉÊËÌÍÎÏÐÑÒÓÔÕÖ×ØÙÚ\ufffa\u001c\u001d\u001eÛÜÝÞßª¬±²³µ¹º¼½¾\u0080\u0081\u0082\u0083\u0084\u0085\u0086\u0087\u0088\u0089\ufff7 \ufff9\ufff3\ufff4\ufff8", "àáâãäåæçèéêëìíîïðñòóôõö÷øùú\ufffa\u001c\u001d\u001e\ufffbûüýþÿ¡¨«¯°´·¸»¿\u008a\u008b\u008c\u008d\u008e\u008f\u0090\u0091\u0092\u0093\u0094\ufff7 \ufff2\ufff9\ufff4\ufff8", "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\ufffa￼￼\u001b\ufffb\u001c\u001d\u001e\u001f\u009f ¢£¤¥¦§©\u00ad®¶\u0095\u0096\u0097\u0098\u0099\u009a\u009b\u009c\u009d\u009e\ufff7 \ufff2\ufff3\ufff9\ufff8", "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?"};

    /* JADX INFO: renamed from: a */
    public static C20168e m73016a(byte[] bArr, int i10) {
        String strM73023h;
        StringBuilder sb2 = new StringBuilder(144);
        if (i10 == 2 || i10 == 3) {
            if (i10 == 2) {
                strM73023h = new DecimalFormat("0000000000".substring(0, m73022g(bArr))).format(m73021f(bArr));
            } else {
                strM73023h = m73023h(bArr);
            }
            DecimalFormat decimalFormat = new DecimalFormat("000");
            String str = decimalFormat.format(m73018c(bArr));
            String str2 = decimalFormat.format(m73024i(bArr));
            sb2.append(m73020e(bArr, 10, 84));
            if (sb2.toString().startsWith("[)>\u001e01\u001d")) {
                sb2.insert(9, strM73023h + (char) 29 + str + (char) 29 + str2 + (char) 29);
            } else {
                sb2.insert(0, strM73023h + (char) 29 + str + (char) 29 + str2 + (char) 29);
            }
        } else if (i10 == 4) {
            sb2.append(m73020e(bArr, 1, 93));
        } else if (i10 == 5) {
            sb2.append(m73020e(bArr, 1, 77));
        }
        return new C20168e(bArr, sb2.toString(), null, String.valueOf(i10));
    }

    /* JADX INFO: renamed from: b */
    public static int m73017b(int i10, byte[] bArr) {
        int i11 = i10 - 1;
        return ((1 << (5 - (i11 % 6))) & bArr[i11 / 6]) == 0 ? 0 : 1;
    }

    /* JADX INFO: renamed from: c */
    public static int m73018c(byte[] bArr) {
        return m73019d(bArr, new byte[]{CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_SEND_WEATHER, 44, CommandCode.COMMAND_REQ_SPORT_DATA, 46, 47, 48, CommandCode.COMMAND_RET_PRESSURE_DATA, CommandCode.COMMAND_RET_OXYGEN_DATA});
    }

    /* JADX INFO: renamed from: d */
    public static int m73019d(byte[] bArr, byte[] bArr2) {
        if (bArr2.length == 0) {
            C18246q0.m88765a();
            return 0;
        }
        int iM73017b = 0;
        for (int i10 = 0; i10 < bArr2.length; i10++) {
            iM73017b += m73017b(bArr2[i10], bArr) << ((bArr2.length - i10) - 1);
        }
        return iM73017b;
    }

    /* JADX INFO: renamed from: e */
    public static String m73020e(byte[] bArr, int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        int i12 = i10;
        int i13 = -1;
        int i14 = 0;
        int i15 = 0;
        while (i12 < i10 + i11) {
            char cCharAt = f76498a[i14].charAt(bArr[i12]);
            switch (cCharAt) {
                case 65520:
                case 65521:
                case 65522:
                case 65523:
                case 65524:
                    i15 = i14;
                    i14 = cCharAt - 65520;
                    i13 = 1;
                    break;
                case 65525:
                    i13 = 2;
                    i15 = i14;
                    i14 = 0;
                    break;
                case 65526:
                    i13 = 3;
                    i15 = i14;
                    i14 = 0;
                    break;
                case 65527:
                    i13 = -1;
                    i14 = 0;
                    break;
                case 65528:
                    i13 = -1;
                    i14 = 1;
                    break;
                case 65529:
                    i13 = -1;
                    break;
                case 65530:
                default:
                    sb2.append(cCharAt);
                    break;
                case 65531:
                    int i16 = (bArr[i12 + 1] << BTConstants.NOTIFY_TYPE_MEITUAN) + (bArr[i12 + 2] << 18) + (bArr[i12 + 3] << 12) + (bArr[i12 + 4] << 6);
                    i12 += 5;
                    sb2.append(new DecimalFormat("000000000").format(i16 + bArr[i12]));
                    break;
            }
            int i17 = i13 - 1;
            if (i13 == 0) {
                i14 = i15;
            }
            i12++;
            i13 = i17;
        }
        while (sb2.length() > 0 && sb2.charAt(sb2.length() - 1) == 65532) {
            sb2.setLength(sb2.length() - 1);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: f */
    public static int m73021f(byte[] bArr) {
        return m73019d(bArr, new byte[]{CommandCode.COMMAND_RET_SYNCH_STATE, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_RET_SLEEP_DATA, CommandCode.COMMAND_RET_HR_DATA, 25, 26, CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_TEMP_DETECT, CommandCode.COMMAND_SET_SPORT_MODE, 19, 20, 21, 22, BTConstants.NOTIFY_TYPE_XMLY, BTConstants.NOTIFY_TYPE_MEITUAN, 13, 14, 15, 16, 17, 18, 7, 8, 9, 10, 11, 12, 1, 2});
    }

    /* JADX INFO: renamed from: g */
    public static int m73022g(byte[] bArr) {
        return m73019d(bArr, new byte[]{CommandCode.COMMAND_RET_BATTERY_DATA, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_SEND_HEALTH_DETECT, BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_SET_REAL_SYNCH});
    }

    /* JADX INFO: renamed from: h */
    public static String m73023h(byte[] bArr) {
        String[] strArr = f76498a;
        return String.valueOf(new char[]{strArr[0].charAt(m73019d(bArr, new byte[]{CommandCode.COMMAND_RET_BATTERY_DATA, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_REQ_DATA, CommandCode.COMMAND_SEND_HEALTH_DETECT, BTConstants.NOTIFY_TYPE_OTHER, CommandCode.COMMAND_SET_REAL_SYNCH})), strArr[0].charAt(m73019d(bArr, new byte[]{CommandCode.COMMAND_RET_SYNCH_STATE, CommandCode.COMMAND_RET_STEP_DATA, CommandCode.COMMAND_RET_SLEEP_DATA, CommandCode.COMMAND_RET_HR_DATA, 25, 26})), strArr[0].charAt(m73019d(bArr, new byte[]{CommandCode.COMMAND_SET_BRIGHT_SCREEN, CommandCode.COMMAND_SET_PUSH_DIAL, CommandCode.COMMAND_SET_TEMP_DETECT, CommandCode.COMMAND_SET_SPORT_MODE, 19, 20})), strArr[0].charAt(m73019d(bArr, new byte[]{21, 22, BTConstants.NOTIFY_TYPE_XMLY, BTConstants.NOTIFY_TYPE_MEITUAN, 13, 14})), strArr[0].charAt(m73019d(bArr, new byte[]{15, 16, 17, 18, 7, 8})), strArr[0].charAt(m73019d(bArr, new byte[]{9, 10, 11, 12, 1, 2}))});
    }

    /* JADX INFO: renamed from: i */
    public static int m73024i(byte[] bArr) {
        return m73019d(bArr, new byte[]{CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_RET_BF_DATA, 57, 58, 59, 60, 49, 50, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_SET_ALIPAY_INFO});
    }
}
