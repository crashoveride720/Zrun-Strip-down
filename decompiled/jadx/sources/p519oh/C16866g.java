package p519oh;

import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.qix.library.command.CommandCode;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import p580qg.C17688w;
import p732xg.EnumC20167d;

/* JADX INFO: renamed from: oh.g */
/* JADX INFO: loaded from: classes4.dex */
public final class C16866g {

    /* JADX INFO: renamed from: c */
    public static final byte[] f87289c;

    /* JADX INFO: renamed from: a */
    public static final byte[] f87287a = {48, 49, 50, CommandCode.COMMAND_REQ_TEMP_TEST, CommandCode.COMMAND_SET_ALIPAY_INFO, CommandCode.COMMAND_SET_PAYMENT_INFO, CommandCode.COMMAND_RET_BS_DATA, CommandCode.COMMAND_RET_UA_DATA, CommandCode.COMMAND_RET_BF_DATA, 57, CommandCode.COMMAND_RET_OXYGEN_DATA, 13, 9, 44, 58, CommandCode.COMMAND_RET_SLEEP_DATA, CommandCode.COMMAND_REQ_SPORT_DATA, 46, CommandCode.COMMAND_RET_HR_DATA, 47, CommandCode.COMMAND_SEND_WEATHER, CommandCode.COMMAND_RET_PRESSURE_DATA, CommandCode.COMMAND_SEND_HEALTH_DETECT, 61, 94, 0, CommandCode.COMMAND_SET_REAL_SYNCH, 0, 0, 0};

    /* JADX INFO: renamed from: b */
    public static final byte[] f87288b = {59, 60, 62, CommandCode.COMMAND_SET_NOTIFY, 91, 92, 93, 95, CommandCode.COMMAND_REQ_BIND, 126, CommandCode.COMMAND_RET_SYNCH_STATE, 13, 9, 44, 58, 10, CommandCode.COMMAND_REQ_SPORT_DATA, 46, CommandCode.COMMAND_RET_HR_DATA, 47, CommandCode.COMMAND_RET_STEP_DATA, 124, CommandCode.COMMAND_SEND_HEALTH_DETECT, CommandCode.COMMAND_RET_FIRMWA_DATA, CommandCode.COMMAND_REQ_DATA, 63, 123, 125, CommandCode.COMMAND_RET_BATTERY_DATA, 0};

    /* JADX INFO: renamed from: d */
    public static final byte[] f87290d = new byte[128];

    /* JADX INFO: renamed from: e */
    public static final Charset f87291e = StandardCharsets.ISO_8859_1;

    /* JADX INFO: renamed from: oh.g$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f87292a;

        static {
            int[] iArr = new int[EnumC16862c.values().length];
            f87292a = iArr;
            try {
                iArr[EnumC16862c.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87292a[EnumC16862c.BYTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87292a[EnumC16862c.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        byte[] bArr = new byte[128];
        f87289c = bArr;
        Arrays.fill(bArr, (byte) -1);
        int i10 = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr2 = f87287a;
            if (i11 >= bArr2.length) {
                break;
            }
            byte b10 = bArr2[i11];
            if (b10 > 0) {
                f87289c[b10] = (byte) i11;
            }
            i11++;
        }
        Arrays.fill(f87290d, (byte) -1);
        while (true) {
            byte[] bArr3 = f87288b;
            if (i10 >= bArr3.length) {
                return;
            }
            byte b11 = bArr3[i10];
            if (b11 > 0) {
                f87290d[b11] = (byte) i10;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m84243a(String str, int i10, Charset charset) throws C17688w {
        int i11;
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        int length = str.length();
        int i12 = i10;
        while (i12 < length) {
            char cCharAt = str.charAt(i12);
            int i13 = 0;
            while (i13 < 13 && m84253k(cCharAt) && (i11 = i12 + (i13 = i13 + 1)) < length) {
                cCharAt = str.charAt(i11);
            }
            if (i13 >= 13) {
                return i12 - i10;
            }
            char cCharAt2 = str.charAt(i12);
            if (!charsetEncoderNewEncoder.canEncode(cCharAt2)) {
                throw new C17688w("Non-encodable character detected: " + cCharAt2 + " (Unicode: " + ((int) cCharAt2) + ')');
            }
            i12++;
        }
        return i12 - i10;
    }

    /* JADX INFO: renamed from: b */
    public static int m84244b(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        int i11 = 0;
        if (i10 < length) {
            char cCharAt = charSequence.charAt(i10);
            while (m84253k(cCharAt) && i10 < length) {
                i11++;
                i10++;
                if (i10 < length) {
                    cCharAt = charSequence.charAt(i10);
                }
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: c */
    public static int m84245c(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        int i11 = i10;
        while (i11 < length) {
            char cCharAt = charSequence.charAt(i11);
            int i12 = 0;
            while (i12 < 13 && m84253k(cCharAt) && i11 < length) {
                i12++;
                i11++;
                if (i11 < length) {
                    cCharAt = charSequence.charAt(i11);
                }
            }
            if (i12 < 13) {
                if (i12 <= 0) {
                    if (!m84256n(charSequence.charAt(i11))) {
                        break;
                    }
                    i11++;
                }
            } else {
                return (i11 - i10) - i12;
            }
        }
        return i11 - i10;
    }

    /* JADX INFO: renamed from: d */
    public static void m84246d(byte[] bArr, int i10, int i11, int i12, StringBuilder sb2) {
        int i13;
        if (i11 == 1 && i12 == 0) {
            sb2.append((char) 913);
        } else if (i11 % 6 == 0) {
            sb2.append((char) 924);
        } else {
            sb2.append((char) 901);
        }
        if (i11 >= 6) {
            char[] cArr = new char[5];
            i13 = i10;
            while ((i10 + i11) - i13 >= 6) {
                long j10 = 0;
                for (int i14 = 0; i14 < 6; i14++) {
                    j10 = (j10 << 8) + ((long) (bArr[i13 + i14] & 255));
                }
                for (int i15 = 0; i15 < 5; i15++) {
                    cArr[i15] = (char) (j10 % 900);
                    j10 /= 900;
                }
                for (int i16 = 4; i16 >= 0; i16--) {
                    sb2.append(cArr[i16]);
                }
                i13 += 6;
            }
        } else {
            i13 = i10;
        }
        while (i13 < i10 + i11) {
            sb2.append((char) (bArr[i13] & 255));
            i13++;
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m84247e(String str, EnumC16862c enumC16862c, Charset charset) throws C17688w {
        EnumC20167d enumC20167dM95433a;
        StringBuilder sb2 = new StringBuilder(str.length());
        if (charset == null) {
            charset = f87291e;
        } else if (!f87291e.equals(charset) && (enumC20167dM95433a = EnumC20167d.m95433a(charset.name())) != null) {
            m84250h(enumC20167dM95433a.m95435c(), sb2);
        }
        int length = str.length();
        int i10 = a.f87292a[enumC16862c.ordinal()];
        if (i10 == 1) {
            m84249g(str, 0, length, sb2, 0);
        } else if (i10 == 2) {
            byte[] bytes = str.getBytes(charset);
            m84246d(bytes, 0, bytes.length, 1, sb2);
        } else if (i10 != 3) {
            int i11 = 0;
            int iM84249g = 0;
            int i12 = 0;
            while (i11 < length) {
                int iM84244b = m84244b(str, i11);
                if (iM84244b >= 13) {
                    sb2.append((char) 902);
                    m84248f(str, i11, iM84244b, sb2);
                    i11 += iM84244b;
                    iM84249g = 0;
                    i12 = 2;
                } else {
                    int iM84245c = m84245c(str, i11);
                    if (iM84245c >= 5 || iM84244b == length) {
                        if (i12 != 0) {
                            sb2.append((char) 900);
                            iM84249g = 0;
                            i12 = 0;
                        }
                        iM84249g = m84249g(str, i11, iM84245c, sb2, iM84249g);
                        i11 += iM84245c;
                    } else {
                        int iM84243a = m84243a(str, i11, charset);
                        if (iM84243a == 0) {
                            iM84243a = 1;
                        }
                        int i13 = iM84243a + i11;
                        byte[] bytes2 = str.substring(i11, i13).getBytes(charset);
                        if (bytes2.length == 1 && i12 == 0) {
                            m84246d(bytes2, 0, 1, 0, sb2);
                        } else {
                            m84246d(bytes2, 0, bytes2.length, i12, sb2);
                            i12 = 1;
                            iM84249g = 0;
                        }
                        i11 = i13;
                    }
                }
            }
        } else {
            sb2.append((char) 902);
            m84248f(str, 0, length, sb2);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: f */
    public static void m84248f(String str, int i10, int i11, StringBuilder sb2) {
        StringBuilder sb3 = new StringBuilder((i11 / 3) + 1);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(0L);
        int i12 = 0;
        while (i12 < i11) {
            sb3.setLength(0);
            int iMin = Math.min(44, i11 - i12);
            int i13 = i10 + i12;
            BigInteger bigInteger = new BigInteger("1".concat(str.substring(i13, i13 + iMin)));
            do {
                sb3.append((char) bigInteger.mod(bigIntegerValueOf).intValue());
                bigInteger = bigInteger.divide(bigIntegerValueOf);
            } while (!bigInteger.equals(bigIntegerValueOf2));
            for (int length = sb3.length() - 1; length >= 0; length--) {
                sb2.append(sb3.charAt(length));
            }
            i12 += iMin;
        }
    }

    /* JADX WARN: Code duplicated, block: B:73:0x00f4 A[EDGE_INSN: B:73:0x00f4->B:55:0x00f4 BREAK  A[LOOP:0: B:3:0x000f->B:90:0x000f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x000f A[SYNTHETIC] */
    /* JADX INFO: renamed from: g */
    public static int m84249g(CharSequence charSequence, int i10, int i11, StringBuilder sb2, int i12) {
        StringBuilder sb3 = new StringBuilder(i11);
        int i13 = i12;
        int i14 = 0;
        while (true) {
            int i15 = i10 + i14;
            char cCharAt = charSequence.charAt(i15);
            if (i13 == 0) {
                if (m84252j(cCharAt)) {
                    if (cCharAt == ' ') {
                        sb3.append((char) 26);
                    } else {
                        sb3.append((char) (cCharAt - 'A'));
                    }
                } else if (m84251i(cCharAt)) {
                    sb3.append((char) 27);
                    i13 = 1;
                } else if (m84254l(cCharAt)) {
                    sb3.append((char) 28);
                    i13 = 2;
                } else {
                    sb3.append((char) 29);
                    sb3.append((char) f87290d[cCharAt]);
                }
                i14++;
                if (i14 >= i11) {
                    break;
                    break;
                }
            } else {
                if (i13 != 1) {
                    if (i13 != 2) {
                        if (m84255m(cCharAt)) {
                            sb3.append((char) f87290d[cCharAt]);
                        } else {
                            sb3.append((char) 29);
                            i13 = 0;
                        }
                    } else if (m84254l(cCharAt)) {
                        sb3.append((char) f87289c[cCharAt]);
                    } else if (m84252j(cCharAt)) {
                        sb3.append((char) 28);
                        i13 = 0;
                    } else if (m84251i(cCharAt)) {
                        sb3.append((char) 27);
                        i13 = 1;
                    } else {
                        int i16 = i15 + 1;
                        if (i16 >= i11 || !m84255m(charSequence.charAt(i16))) {
                            sb3.append((char) 29);
                            sb3.append((char) f87290d[cCharAt]);
                        } else {
                            sb3.append((char) 25);
                            i13 = 3;
                        }
                    }
                } else if (m84251i(cCharAt)) {
                    if (cCharAt == ' ') {
                        sb3.append((char) 26);
                    } else {
                        sb3.append((char) (cCharAt - 'a'));
                    }
                } else if (m84252j(cCharAt)) {
                    sb3.append((char) 27);
                    sb3.append((char) (cCharAt - 'A'));
                } else if (m84254l(cCharAt)) {
                    sb3.append((char) 28);
                    i13 = 2;
                } else {
                    sb3.append((char) 29);
                    sb3.append((char) f87290d[cCharAt]);
                }
                i14++;
                if (i14 >= i11) {
                    break;
                }
            }
        }
        int length = sb3.length();
        char cCharAt2 = 0;
        for (int i17 = 0; i17 < length; i17++) {
            if (i17 % 2 != 0) {
                cCharAt2 = (char) ((cCharAt2 * 30) + sb3.charAt(i17));
                sb2.append(cCharAt2);
            } else {
                cCharAt2 = sb3.charAt(i17);
            }
        }
        if (length % 2 != 0) {
            sb2.append((char) ((cCharAt2 * 30) + 29));
        }
        return i13;
    }

    /* JADX INFO: renamed from: h */
    public static void m84250h(int i10, StringBuilder sb2) throws C17688w {
        if (i10 >= 0 && i10 < 900) {
            sb2.append((char) 927);
            sb2.append((char) i10);
        } else if (i10 < 810900) {
            sb2.append((char) 926);
            sb2.append((char) ((i10 / BNDynamicOverlay.Key.ACE_RECOMMEND_STALL_BUBBLE) - 1));
            sb2.append((char) (i10 % BNDynamicOverlay.Key.ACE_RECOMMEND_STALL_BUBBLE));
        } else {
            if (i10 >= 811800) {
                throw new C17688w("ECI number not in valid range from 0..811799, but was ".concat(String.valueOf(i10)));
            }
            sb2.append((char) 925);
            sb2.append((char) (810900 - i10));
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m84251i(char c10) {
        if (c10 != ' ') {
            return c10 >= 'a' && c10 <= 'z';
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m84252j(char c10) {
        if (c10 != ' ') {
            return c10 >= 'A' && c10 <= 'Z';
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m84253k(char c10) {
        return c10 >= '0' && c10 <= '9';
    }

    /* JADX INFO: renamed from: l */
    public static boolean m84254l(char c10) {
        return f87289c[c10] != -1;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m84255m(char c10) {
        return f87290d[c10] != -1;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m84256n(char c10) {
        if (c10 == '\t' || c10 == '\n' || c10 == '\r') {
            return true;
        }
        return c10 >= ' ' && c10 <= '~';
    }
}
