package p789zl;

import com.baidu.p055ar.base.MsgField;
import com.blankj.utilcode.util.C8191c;
import com.umeng.analytics.pro.C11807bt;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Locale;
import kotlin.jvm.internal.C15526s;
import p687vo.C19614g0;

/* JADX INFO: renamed from: zl.c0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C21278c0 {

    /* JADX INFO: renamed from: a */
    public static final C21278c0 f103090a = new C21278c0();

    /* JADX INFO: renamed from: b */
    public static final int[] f103091b = {1601, 1637, 1833, 2078, 2274, MsgField.MSG_ON_DOWNLOAD_SO, 2433, 2594, 2787, 3106, 3212, 3472, 3635, 3722, 3730, 3858, 4027, 4086, 4390, 4558, 4684, 4925, 5249, 5600};

    /* JADX INFO: renamed from: c */
    public static final String[] f103092c = {C11807bt.f67018aB, "b", C11807bt.f67028aL, "d", "e", "f", "g", C11807bt.f67029aM, "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", C11807bt.f67031aO, "w", "x", "y", "z"};

    /* JADX INFO: renamed from: a */
    public final String m99181a(String str, String str2, String str3) {
        try {
            Charset charsetForName = Charset.forName(str2);
            charsetForName.getClass();
            byte[] bytes = str.getBytes(charsetForName);
            bytes.getClass();
            Charset charsetForName2 = Charset.forName(str3);
            charsetForName2.getClass();
            return new String(bytes, charsetForName2);
        } catch (UnsupportedEncodingException e10) {
            System.out.println((Object) ("字符串编码转换异常：" + e10.getMessage()));
            return str;
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m99182b(String str) {
        str.getClass();
        if (C19614g0.m93920m1(str).toString().length() == 0) {
            return "";
        }
        String strM99181a = m99181a(str, "GB2312", "ISO8859-1");
        if (strM99181a.length() <= 1) {
            return strM99181a;
        }
        int iCharAt = ((strM99181a.charAt(0) - 160) * 100) + (strM99181a.charAt(1) - 160);
        if (1600 > iCharAt || iCharAt >= 5590) {
            return m99181a(strM99181a, "ISO8859-1", "GB2312").substring(0, 1);
        }
        for (int i10 = 0; i10 < 23; i10++) {
            int[] iArr = f103091b;
            if (iCharAt >= iArr[i10] && iCharAt < iArr[i10 + 1]) {
                return f103092c[i10];
            }
        }
        return strM99181a;
    }

    /* JADX INFO: renamed from: c */
    public final int m99183c() {
        Locale localeM43374c = C8191c.m43374c();
        if (C15526s.m79938b(localeM43374c.getLanguage(), "zh")) {
            return !C15526s.m79938b(localeM43374c.getCountry(), "CN") ? 2 : 0;
        }
        String language = localeM43374c.getLanguage();
        if (language == null) {
            return 1;
        }
        switch (language.hashCode()) {
            case 3121:
                return !language.equals("ar") ? 1 : 9;
            case 3141:
                return !language.equals("bg") ? 1 : 26;
            case 3184:
                return !language.equals("cs") ? 1 : 22;
            case 3201:
                return !language.equals("de") ? 1 : 7;
            case 3239:
                return !language.equals("el") ? 1 : 12;
            case 3246:
                return !language.equals("es") ? 1 : 18;
            case 3259:
                return !language.equals("fa") ? 1 : 16;
            case 3276:
                return !language.equals("fr") ? 1 : 6;
            case 3329:
                return !language.equals("hi") ? 1 : 19;
            case 3365:
                return !language.equals("in") ? 1 : 24;
            case 3371:
                return !language.equals("it") ? 1 : 10;
            case 3374:
                return !language.equals("iw") ? 1 : 17;
            case 3383:
                return !language.equals("ja") ? 1 : 3;
            case 3428:
                return !language.equals("ko") ? 1 : 4;
            case 3494:
                return !language.equals("ms") ? 1 : 21;
            case 3500:
                return !language.equals("my") ? 1 : 25;
            case 3518:
                return !language.equals("nl") ? 1 : 15;
            case 3580:
                return !language.equals(C11807bt.f67022aF) ? 1 : 11;
            case 3588:
                return !language.equals("pt") ? 1 : 13;
            case 3651:
                return !language.equals("ru") ? 1 : 8;
            case 3672:
                return !language.equals("sk") ? 1 : 23;
            case 3700:
                return !language.equals("th") ? 1 : 5;
            case 3710:
                return !language.equals("tr") ? 1 : 14;
            case 3734:
                return !language.equals("uk") ? 1 : 27;
            case 3763:
                return !language.equals("vi") ? 1 : 20;
            default:
                return 1;
        }
    }
}
