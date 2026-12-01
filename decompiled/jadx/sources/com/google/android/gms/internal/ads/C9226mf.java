package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.baidu.navisdk.util.jar.style.DimenAttr;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.analytics.pro.C11759a0;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.mf */
/* JADX INFO: loaded from: classes4.dex */
public final class C9226mf {

    /* JADX INFO: renamed from: c */
    public static final Pattern f52587c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d */
    public static final Pattern f52588d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a */
    public final rq2 f52589a = new rq2();

    /* JADX INFO: renamed from: b */
    public final StringBuilder f52590b = new StringBuilder();

    /* JADX INFO: renamed from: b */
    public static void m52781b(rq2 rq2Var) {
        while (true) {
            for (boolean z10 = true; rq2Var.m55234C() > 0 && z10; z10 = false) {
                char c10 = (char) rq2Var.m55239H()[rq2Var.m55237F()];
                if (c10 == '\t' || c10 == '\n' || c10 == '\f' || c10 == '\r' || c10 == ' ') {
                    rq2Var.m55241J(1);
                } else {
                    int iM55237F = rq2Var.m55237F();
                    int iM55235D = rq2Var.m55235D();
                    byte[] bArrM55239H = rq2Var.m55239H();
                    if (iM55237F + 2 <= iM55235D) {
                        int i10 = iM55237F + 1;
                        if (bArrM55239H[iM55237F] == 47) {
                            int i11 = iM55237F + 2;
                            if (bArrM55239H[i10] == 42) {
                                while (true) {
                                    int i12 = i11 + 1;
                                    if (i12 >= iM55235D) {
                                        break;
                                    }
                                    if (((char) bArrM55239H[i11]) == '*' && ((char) bArrM55239H[i12]) == '/') {
                                        iM55235D = i11 + 2;
                                        i11 = iM55235D;
                                    } else {
                                        i11 = i12;
                                    }
                                }
                                rq2Var.m55241J(iM55235D - rq2Var.m55237F());
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            return;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m52782c(rq2 rq2Var, StringBuilder sb2) {
        m52781b(rq2Var);
        if (rq2Var.m55234C() == 0) {
            return null;
        }
        String strM52783d = m52783d(rq2Var, sb2);
        if (!strM52783d.isEmpty()) {
            return strM52783d;
        }
        char cM55249R = (char) rq2Var.m55249R();
        StringBuilder sb3 = new StringBuilder(String.valueOf(cM55249R).length());
        sb3.append(cM55249R);
        return sb3.toString();
    }

    /* JADX INFO: renamed from: d */
    public static String m52783d(rq2 rq2Var, StringBuilder sb2) {
        char c10;
        sb2.setLength(0);
        int iM55237F = rq2Var.m55237F();
        int iM55235D = rq2Var.m55235D();
        loop0: while (true) {
            boolean z10 = false;
            while (true) {
                if (iM55237F < iM55235D && !z10) {
                    c10 = (char) rq2Var.m55239H()[iM55237F];
                    if ((c10 >= 'A' && c10 <= 'Z') || ((c10 >= 'a' && c10 <= 'z') || ((c10 >= '0' && c10 <= '9') || c10 == '#' || c10 == '-' || c10 == '.' || c10 == '_'))) {
                        break;
                    }
                    z10 = true;
                } else {
                    break loop0;
                }
            }
            sb2.append(c10);
            iM55237F++;
        }
        rq2Var.m55241J(iM55237F - rq2Var.m55237F());
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:103:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:106:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:107:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:109:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:113:0x020f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0217  */
    /* JADX WARN: Code duplicated, block: B:118:0x021f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0227  */
    /* JADX WARN: Code duplicated, block: B:121:0x022c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0234  */
    /* JADX WARN: Code duplicated, block: B:124:0x0239  */
    /* JADX WARN: Code duplicated, block: B:126:0x0241  */
    /* JADX WARN: Code duplicated, block: B:128:0x0249  */
    /* JADX WARN: Code duplicated, block: B:129:0x024e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0256  */
    /* JADX WARN: Code duplicated, block: B:133:0x025e  */
    /* JADX WARN: Code duplicated, block: B:134:0x0263  */
    /* JADX WARN: Code duplicated, block: B:136:0x026b  */
    /* JADX WARN: Code duplicated, block: B:138:0x027b  */
    /* JADX WARN: Code duplicated, block: B:139:0x029d  */
    /* JADX WARN: Code duplicated, block: B:141:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:143:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:148:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:150:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:151:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:153:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:169:0x02e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x02e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x02eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x02eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x02eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x02eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x02eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x003d  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:96:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:98:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d4  */
    /* JADX INFO: renamed from: a */
    public final List m52784a(rq2 rq2Var) {
        String strTrim;
        String string;
        Matcher matcher;
        String strGroup;
        int iHashCode;
        boolean z10;
        StringBuilder sb2 = this.f52590b;
        int i10 = 0;
        sb2.setLength(0);
        int iM55237F = rq2Var.m55237F();
        while (!TextUtils.isEmpty(rq2Var.m55270n(StandardCharsets.UTF_8))) {
        }
        rq2 rq2Var2 = this.f52589a;
        rq2Var2.m55232A(rq2Var.m55239H(), rq2Var.m55237F());
        rq2Var2.m55238G(iM55237F);
        ArrayList arrayList = new ArrayList();
        while (true) {
            m52781b(rq2Var2);
            if (rq2Var2.m55234C() >= 5 && "::cue".equals(rq2Var2.m55267k(5, StandardCharsets.UTF_8))) {
                int iM55237F2 = rq2Var2.m55237F();
                String strM52782c = m52782c(rq2Var2, sb2);
                if (strM52782c == null) {
                    strTrim = null;
                } else if ("{".equals(strM52782c)) {
                    rq2Var2.m55238G(iM55237F2);
                    strTrim = "";
                } else {
                    if ("(".equals(strM52782c)) {
                        int iM55237F3 = rq2Var2.m55237F();
                        int iM55235D = rq2Var2.m55235D();
                        int i11 = i10;
                        while (iM55237F3 < iM55235D && i11 == 0) {
                            int i12 = iM55237F3 + 1;
                            i11 = ((char) rq2Var2.m55239H()[iM55237F3]) == ')' ? 1 : i10;
                            iM55237F3 = i12;
                        }
                        strTrim = rq2Var2.m55267k((iM55237F3 - 1) - rq2Var2.m55237F(), StandardCharsets.UTF_8).trim();
                    } else {
                        strTrim = null;
                    }
                    if (!")".equals(m52782c(rq2Var2, sb2))) {
                        strTrim = null;
                    }
                }
            } else {
                strTrim = null;
            }
            if (strTrim == null || !"{".equals(m52782c(rq2Var2, sb2))) {
                break;
            }
            C9264nf c9264nf = new C9264nf();
            if (!strTrim.isEmpty()) {
                int iIndexOf = strTrim.indexOf(91);
                if (iIndexOf != -1) {
                    Matcher matcher2 = f52587c.matcher(strTrim.substring(iIndexOf));
                    if (matcher2.matches()) {
                        String strGroup2 = matcher2.group(1);
                        strGroup2.getClass();
                        c9264nf.m53431e(strGroup2);
                    }
                    strTrim = strTrim.substring(i10, iIndexOf);
                }
                String str = m93.f52494a;
                String[] strArrSplit = strTrim.split("\\.", -1);
                String str2 = strArrSplit[i10];
                int iIndexOf2 = str2.indexOf(35);
                if (iIndexOf2 != -1) {
                    c9264nf.m53429c(str2.substring(i10, iIndexOf2));
                    c9264nf.m53428b(str2.substring(iIndexOf2 + 1));
                } else {
                    c9264nf.m53429c(str2);
                }
                int length = strArrSplit.length;
                if (length > 1) {
                    c9264nf.m53430d((String[]) Arrays.copyOfRange(strArrSplit, 1, length));
                }
            }
            int i13 = i10;
            String strM52782c2 = null;
            while (i13 == 0) {
                int iM55237F4 = rq2Var2.m55237F();
                strM52782c2 = m52782c(rq2Var2, sb2);
                int i14 = (strM52782c2 == null || "}".equals(strM52782c2)) ? 1 : i10;
                if (i14 == 0) {
                    rq2Var2.m55238G(iM55237F4);
                    m52781b(rq2Var2);
                    String strM52783d = m52783d(rq2Var2, sb2);
                    if (!strM52783d.isEmpty() && SystemInfoUtil.COLON.equals(m52782c(rq2Var2, sb2))) {
                        m52781b(rq2Var2);
                        StringBuilder sb3 = new StringBuilder();
                        int i15 = i10;
                        while (true) {
                            if (i15 != 0) {
                                string = sb3.toString();
                                break;
                            }
                            int iM55237F5 = rq2Var2.m55237F();
                            String strM52782c3 = m52782c(rq2Var2, sb2);
                            if (strM52782c3 == null) {
                                string = null;
                                break;
                            }
                            if ("}".equals(strM52782c3) || ";".equals(strM52782c3)) {
                                rq2Var2.m55238G(iM55237F5);
                                i15 = 1;
                            } else {
                                sb3.append(strM52782c3);
                            }
                        }
                        if (string != null && !string.isEmpty()) {
                            int iM55237F6 = rq2Var2.m55237F();
                            String strM52782c4 = m52782c(rq2Var2, sb2);
                            if (";".equals(strM52782c4)) {
                                if ("color".equals(strM52783d)) {
                                    c9264nf.m53441o(ct1.m47930b(string));
                                } else if ("background-color".equals(strM52783d)) {
                                    c9264nf.m53444r(ct1.m47930b(string));
                                } else if ("ruby-position".equals(strM52783d)) {
                                    if ("over".equals(string)) {
                                        c9264nf.m53450x(1);
                                    } else if ("under".equals(string)) {
                                        c9264nf.m53450x(2);
                                    }
                                } else if ("text-combine-upright".equals(strM52783d)) {
                                    if ("all".equals(string)) {
                                        z10 = true;
                                    } else {
                                        z10 = true;
                                    }
                                    c9264nf.m53452z(z10);
                                } else if ("text-decoration".equals(strM52783d)) {
                                    if ("underline".equals(string)) {
                                        c9264nf.m53435i(true);
                                    }
                                } else if ("font-family".equals(strM52783d)) {
                                    c9264nf.m53439m(string);
                                } else if ("font-weight".equals(strM52783d)) {
                                    if ("bold".equals(string)) {
                                        c9264nf.m53436j(true);
                                    }
                                } else if ("font-style".equals(strM52783d)) {
                                    if ("italic".equals(string)) {
                                        c9264nf.m53437k(true);
                                    }
                                } else if ("font-size".equals(strM52783d)) {
                                    matcher = f52588d.matcher(o54.m53735a(string));
                                    if (matcher.matches()) {
                                        strGroup = matcher.group(2);
                                        strGroup.getClass();
                                        iHashCode = strGroup.hashCode();
                                        if (iHashCode != 37) {
                                            if (iHashCode != 3240) {
                                                if (iHashCode == 3592) {
                                                }
                                                C11759a0.m64510a();
                                                return null;
                                            }
                                            if (strGroup.equals("em")) {
                                                C11759a0.m64510a();
                                                return null;
                                            }
                                            c9264nf.m53447u(2);
                                            String strGroup3 = matcher.group(1);
                                            strGroup3.getClass();
                                            c9264nf.m53446t(Float.parseFloat(strGroup3));
                                        } else {
                                            if (strGroup.equals("%")) {
                                                C11759a0.m64510a();
                                                return null;
                                            }
                                            c9264nf.m53447u(3);
                                            String strGroup4 = matcher.group(1);
                                            strGroup4.getClass();
                                            c9264nf.m53446t(Float.parseFloat(strGroup4));
                                        }
                                    } else {
                                        StringBuilder sb4 = new StringBuilder(string.length() + 22);
                                        sb4.append("Invalid font-size: '");
                                        sb4.append(string);
                                        sb4.append("'.");
                                        t82.m56035c("WebvttCssParser", sb4.toString());
                                    }
                                } else {
                                    continue;
                                }
                            } else if ("}".equals(strM52782c4)) {
                                rq2Var2.m55238G(iM55237F6);
                                if ("color".equals(strM52783d)) {
                                    c9264nf.m53441o(ct1.m47930b(string));
                                } else if ("background-color".equals(strM52783d)) {
                                    c9264nf.m53444r(ct1.m47930b(string));
                                } else if ("ruby-position".equals(strM52783d)) {
                                    if ("over".equals(string)) {
                                        c9264nf.m53450x(1);
                                    } else if ("under".equals(string)) {
                                        c9264nf.m53450x(2);
                                    }
                                } else if ("text-combine-upright".equals(strM52783d)) {
                                    if ("all".equals(string) || string.startsWith("digits")) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    c9264nf.m53452z(z10);
                                } else if ("text-decoration".equals(strM52783d)) {
                                    if ("underline".equals(string)) {
                                        c9264nf.m53435i(true);
                                    }
                                } else if ("font-family".equals(strM52783d)) {
                                    c9264nf.m53439m(string);
                                } else if ("font-weight".equals(strM52783d)) {
                                    if ("bold".equals(string)) {
                                        c9264nf.m53436j(true);
                                    }
                                } else if ("font-style".equals(strM52783d)) {
                                    if ("italic".equals(string)) {
                                        c9264nf.m53437k(true);
                                    }
                                } else if ("font-size".equals(strM52783d)) {
                                    matcher = f52588d.matcher(o54.m53735a(string));
                                    if (matcher.matches()) {
                                        StringBuilder sb5 = new StringBuilder(string.length() + 22);
                                        sb5.append("Invalid font-size: '");
                                        sb5.append(string);
                                        sb5.append("'.");
                                        t82.m56035c("WebvttCssParser", sb5.toString());
                                    } else {
                                        strGroup = matcher.group(2);
                                        strGroup.getClass();
                                        iHashCode = strGroup.hashCode();
                                        if (iHashCode != 37) {
                                            if (iHashCode != 3240) {
                                                if (iHashCode == 3592 || !strGroup.equals(DimenAttr.DIMEN_TYPE_PX)) {
                                                    C11759a0.m64510a();
                                                    return null;
                                                }
                                                c9264nf.m53447u(1);
                                                String strGroup5 = matcher.group(1);
                                                strGroup5.getClass();
                                                c9264nf.m53446t(Float.parseFloat(strGroup5));
                                            } else {
                                                if (strGroup.equals("em")) {
                                                    C11759a0.m64510a();
                                                    return null;
                                                }
                                                c9264nf.m53447u(2);
                                                String strGroup6 = matcher.group(1);
                                                strGroup6.getClass();
                                                c9264nf.m53446t(Float.parseFloat(strGroup6));
                                            }
                                        } else {
                                            if (strGroup.equals("%")) {
                                                C11759a0.m64510a();
                                                return null;
                                            }
                                            c9264nf.m53447u(3);
                                            String strGroup7 = matcher.group(1);
                                            strGroup7.getClass();
                                            c9264nf.m53446t(Float.parseFloat(strGroup7));
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i13 = i14;
                i10 = 0;
            }
            if ("}".equals(strM52782c2)) {
                arrayList.add(c9264nf);
            }
            i10 = 0;
        }
        return arrayList;
    }
}
