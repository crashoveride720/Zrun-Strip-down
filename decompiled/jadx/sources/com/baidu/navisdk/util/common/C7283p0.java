package com.baidu.navisdk.util.common;

import android.annotation.SuppressLint;
import android.text.Html;
import android.text.TextUtils;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11807bt;
import java.io.UnsupportedEncodingException;
import java.math.RoundingMode;
import java.net.URLEncoder;
import java.text.DecimalFormat;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.p0 */
/* JADX INFO: loaded from: classes3.dex */
public class C7283p0 {

    /* JADX INFO: renamed from: a */
    public static final String[] f34812a = {"m", "km", "米", "公里"};

    /* JADX INFO: renamed from: b */
    public static final String[] f34813b = {"m", C11807bt.f67029aM, "d", "分钟", "小时", "天"};

    /* JADX INFO: renamed from: c */
    private static DecimalFormat f34814c;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.common.p0$a */
    public enum a {
        EN(0),
        ZH(1);


        /* JADX INFO: renamed from: a */
        private int f34818a;

        a(int i10) {
            this.f34818a = i10;
        }

        /* JADX INFO: renamed from: a */
        public int m38231a() {
            return this.f34818a;
        }
    }

    @SuppressLint({"DefaultLocale"})
    /* JADX INFO: renamed from: a */
    public static void m38219a(int i10, a aVar, StringBuilder sb2) {
        int iM38231a = aVar.m38231a();
        if (iM38231a != 0) {
            iM38231a++;
        }
        if (i10 < 1000) {
            if (sb2 != null) {
                sb2.append(String.format("%d%s", Integer.valueOf(i10), f34812a[iM38231a]));
                return;
            }
            return;
        }
        if (sb2 != null) {
            int i11 = i10 / 1000;
            if (i11 >= 100) {
                sb2.append(String.format("%d%s", Integer.valueOf(i11), f34812a[iM38231a + 1]));
                return;
            }
            if (i10 % 1000 < 100) {
                sb2.append(String.format("%.0f%s", Double.valueOf(((double) i10) / 1000.0d), f34812a[iM38231a + 1]));
                return;
            }
            String strReplace = String.format("%.1f", Double.valueOf(((double) i10) / 1000.0d));
            if (strReplace.contains(".0")) {
                EnumC7268i enumC7268i = EnumC7268i.COMMON;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("formatDistance", "formatDistance: ".concat(strReplace));
                }
                strReplace = strReplace.replace(".0", "");
            }
            sb2.append(strReplace);
            sb2.append(f34812a[iM38231a + 1]);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m38224b(long j10) {
        String str;
        if (j10 < 60) {
            return "<1分钟";
        }
        long j11 = j10 / 3600;
        long j12 = (j10 % 3600) / 60;
        if (j10 % 60 >= 30) {
            j12++;
        }
        if (j12 > 59) {
            j11++;
            j12 = 0;
        }
        String string = "";
        if (j11 < 1) {
            str = "";
        } else {
            str = j11 + "小时";
        }
        if (j12 >= 1) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(j12);
            sb2.append(j11 < 1 ? "分钟" : "分");
            string = sb2.toString();
        }
        return str.concat(string);
    }

    /* JADX INFO: renamed from: c */
    public static String m38225c(int i10) {
        int iM38231a = a.ZH.m38231a();
        if (iM38231a != 0) {
            iM38231a++;
        }
        if (i10 < 1000) {
            return i10 + f34812a[iM38231a];
        }
        int i11 = i10 / 1000;
        if (i11 >= 100) {
            return i11 + f34812a[iM38231a + 1];
        }
        return new DecimalFormat(i10 % 1000 < 100 ? "#" : "#.#").format(((double) i10) / 1000.0d) + f34812a[iM38231a + 1];
    }

    /* JADX INFO: renamed from: d */
    public static String m38227d(int i10) {
        String[] strArr = {"零", "一", "二", "三", "四", "五", "六", "七", "八", "九"};
        String[] strArr2 = {"", "十", "百", "千", "万", "十", "百", "千", "亿", "十", "百", "千"};
        int i11 = 0;
        String str = "";
        while (i10 > 0) {
            str = strArr[i10 % 10] + strArr2[i11] + str;
            i10 /= 10;
            i11++;
        }
        String strReplaceAll = str.replaceAll("零[千百十]", "零").replaceAll("零+万", "万").replaceAll("零+亿", "亿").replaceAll("亿万", "亿零").replaceAll("零+", "零").replaceAll("零$", "");
        return strReplaceAll.startsWith("一十") ? strReplaceAll.replaceFirst("一十", "十") : strReplaceAll;
    }

    /* JADX INFO: renamed from: e */
    public static String m38229e(int i10) {
        switch (i10 % 10) {
            case 0:
                return "零";
            case 1:
                return "一";
            case 2:
                return "二";
            case 3:
                return "三";
            case 4:
                return "四";
            case 5:
                return "五";
            case 6:
                return "六";
            case 7:
                return "七";
            case 8:
                return "八";
            case 9:
                return "九";
            default:
                return "";
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m38230e(String str) {
        if (str == null) {
            return null;
        }
        return Html.fromHtml(Html.fromHtml(str.toLowerCase(Locale.getDefault()).replace("\\t", "&#x0009;").replace("\\r", "&#x000d;").replace("\\n", "&#x000a;")).toString()).toString().toUpperCase();
    }

    /* JADX INFO: renamed from: b */
    public static double m38221b(double d10, double d11, double d12, double d13) {
        double d14 = d12 - d10;
        double d15 = d13 - d11;
        return Math.sqrt((d14 * d14) + (d15 * d15));
    }

    /* JADX INFO: renamed from: b */
    public static String m38223b(int i10) {
        if (i10 <= 0) {
            return "未知";
        }
        if (i10 < 1000) {
            return m38227d(i10) + "米";
        }
        int i11 = (i10 % 1000) / 100;
        int i12 = i10 / 1000;
        if (i11 == 0) {
            return m38227d(i12) + "公里";
        }
        return m38227d(i12) + "点" + m38229e(i11) + "公里";
    }

    /* JADX INFO: renamed from: b */
    public static int m38222b(String str) {
        int i10 = 0;
        int i11 = 0;
        while (i10 < str.length()) {
            int i12 = i10 + 1;
            i11 = str.substring(i10, i12).matches("[一-龥]") ? i11 + 2 : i11 + 1;
            i10 = i12;
        }
        return i11;
    }

    /* JADX INFO: renamed from: c */
    public static String m38226c(String str) {
        try {
            return URLEncoder.encode(str, DataUtil.UTF8);
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m38228d(String str) {
        return str == null || str.length() == 0;
    }

    /* JADX INFO: renamed from: a */
    public static String m38211a(int i10, a aVar) {
        StringBuilder sb2 = new StringBuilder();
        m38219a(i10, aVar, sb2);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public static void m38218a(int i10, a aVar, StringBuffer stringBuffer) {
        int iM38231a = aVar.m38231a();
        if (iM38231a != 0) {
            iM38231a++;
        }
        if (i10 < 1000) {
            if (stringBuffer != null) {
                stringBuffer.append(i10);
                stringBuffer.append(f34812a[iM38231a]);
                return;
            }
            return;
        }
        if (stringBuffer != null) {
            int i11 = i10 / 1000;
            if (i11 >= 100) {
                stringBuffer.append(String.format("%d%s", Integer.valueOf(i11), f34812a[iM38231a + 1]));
                return;
            }
            if (i11 >= 10) {
                stringBuffer.append(String.format("%.0f%s", Double.valueOf(((double) i10) / 1000.0d), f34812a[iM38231a + 1]));
                return;
            }
            if (f34814c == null) {
                DecimalFormat decimalFormat = new DecimalFormat("#.#");
                f34814c = decimalFormat;
                decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
            }
            stringBuffer.append(String.format("%s%s", f34814c.format(((double) i10) / 1000.0d), f34812a[iM38231a + 1]));
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m38212a(int i10, StringBuilder sb2) {
        char c10;
        if (i10 >= 1000) {
            if (sb2 != null) {
                int i11 = i10 / 1000;
                if (i11 >= 100) {
                    sb2.append(i11);
                } else {
                    sb2.append(new DecimalFormat("#.#").format(((double) i10) / 1000.0d));
                }
            }
            c10 = 1;
        } else {
            if (sb2 != null) {
                sb2.append(i10);
            }
            c10 = 0;
        }
        return f34812a[c10];
    }

    /* JADX INFO: renamed from: a */
    public static double m38208a(double d10, double d11, double d12, double d13) {
        double d14 = d10 - d12;
        double d15 = d11 - d13;
        double dCos = d14 * Math.cos(((d11 + d13) / 2.0d) * 1.7453292519943294E-7d);
        return Math.sqrt(((dCos * dCos) + (d15 * d15)) * 1.1119104d);
    }

    /* JADX INFO: renamed from: a */
    public static String m38213a(long j10) {
        String str;
        if (j10 < 60) {
            return "小于1分钟";
        }
        long j11 = j10 / 3600;
        long j12 = (j10 % 3600) / 60;
        if (j10 % 60 >= 30) {
            j12++;
        }
        if (j12 > 59) {
            j11++;
            j12 = 0;
        }
        String string = "";
        if (j11 < 1) {
            str = "";
        } else {
            str = j11 + "小时";
        }
        if (j12 >= 1) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(j12);
            sb2.append(j11 < 1 ? "分钟" : "分");
            string = sb2.toString();
        }
        return str.concat(string);
    }

    /* JADX INFO: renamed from: a */
    public static void m38217a(int i10, int i11, StringBuilder sb2) {
        if (sb2 != null) {
            if (i10 < 60) {
                sb2.append("少于1分钟");
                return;
            }
            int i12 = (i10 / 3600) % 24;
            int i13 = (i10 / 60) % 60;
            if (i10 < 3600) {
                sb2.append(i13);
                sb2.append(f34813b[i11 + 1]);
                return;
            }
            if (i10 < 86400) {
                sb2.append(i12);
                sb2.append(f34813b[i11 + 2]);
                if (i13 > 0) {
                    sb2.append(i13);
                    sb2.append("分");
                    return;
                }
                return;
            }
            sb2.append(i10 / 86400);
            String[] strArr = f34813b;
            sb2.append(strArr[i11 + 3]);
            if (i12 > 0) {
                sb2.append(i12);
                sb2.append(strArr[i11 + 2]);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m38210a(int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        m38217a(i10, i11, sb2);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m38209a(int i10) {
        int i11 = i10 % 100;
        if (i11 < 10) {
            return m38229e(i11);
        }
        if (i11 == 10) {
            return "十";
        }
        StringBuilder sb2 = new StringBuilder();
        if (i11 >= 20) {
            sb2.append(m38229e(i11 / 10));
        }
        sb2.append("十");
        int i12 = i11 % 10;
        if (i12 != 0) {
            sb2.append(m38229e(i12));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m38214a(String str) {
        Matcher matcher = Pattern.compile("([一-龥]+)").matcher(str);
        return matcher.find() ? matcher.group(0) : str;
    }

    /* JADX INFO: renamed from: a */
    public static String m38216a(byte[] bArr, String str) {
        if (bArr != null) {
            if (str != null && str.length() != 0) {
                try {
                    return new String(bArr, 0, bArr.length, str);
                } catch (UnsupportedEncodingException unused) {
                    return new String(bArr, 0, bArr.length);
                }
            }
            C16412h0.m82600a("charset may not be null or empty");
            return null;
        }
        C16412h0.m82600a("Parameter may not be null");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m38220a(String[] strArr, String str) {
        if (strArr != null && strArr.length != 0 && !TextUtils.isEmpty(str)) {
            for (String str2 : strArr) {
                if (str.equals(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static String m38215a(String str, String str2, int i10, String str3) {
        int iIndexOf;
        if (TextUtils.isEmpty(str) || !str.contains(str2) || (iIndexOf = str.indexOf(str2)) <= i10 || iIndexOf >= str.length()) {
            return str;
        }
        return str.replace(str.substring(0, iIndexOf), str.substring(0, i10) + str3);
    }
}
