package p620s4;

import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.analytics.pro.C11759a0;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p416jg.C14880c;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18618k;
import p631t2.C18642w;
import p631t2.C18643w0;

/* JADX INFO: renamed from: s4.b */
/* JADX INFO: loaded from: classes.dex */
public final class C18355b {

    /* JADX INFO: renamed from: c */
    public static final Pattern f93705c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d */
    public static final Pattern f93706d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a */
    public final C18615i0 f93707a = new C18615i0();

    /* JADX INFO: renamed from: b */
    public final StringBuilder f93708b = new StringBuilder();

    /* JADX INFO: renamed from: b */
    public static boolean m89062b(C18615i0 c18615i0) {
        int iM90120g = c18615i0.m90120g();
        int iM90121j = c18615i0.m90121j();
        byte[] bArrM90119f = c18615i0.m90119f();
        if (iM90120g + 2 > iM90121j) {
            return false;
        }
        int i10 = iM90120g + 1;
        if (bArrM90119f[iM90120g] != 47) {
            return false;
        }
        int i11 = iM90120g + 2;
        if (bArrM90119f[i10] != 42) {
            return false;
        }
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= iM90121j) {
                c18615i0.m90114b0(iM90121j - c18615i0.m90120g());
                return true;
            }
            if (((char) bArrM90119f[i11]) == '*' && ((char) bArrM90119f[i12]) == '/') {
                i11 += 2;
                iM90121j = i11;
            } else {
                i11 = i12;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m89063c(C18615i0 c18615i0) {
        char cM89070k = m89070k(c18615i0, c18615i0.m90120g());
        if (cM89070k != '\t' && cM89070k != '\n' && cM89070k != '\f' && cM89070k != '\r' && cM89070k != ' ') {
            return false;
        }
        c18615i0.m90114b0(1);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static void m89064e(String str, C18356c c18356c) {
        Matcher matcher = f93706d.matcher(C14880c.m77251e(str));
        if (!matcher.matches()) {
            C18642w.m90344i("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        String str2 = (String) C18598a.m90016e(matcher.group(2));
        str2.getClass();
        switch (str2) {
            case "%":
                c18356c.m89097t(3);
                break;
            case "em":
                c18356c.m89097t(2);
                break;
            case "px":
                c18356c.m89097t(1);
                break;
            default:
                C11759a0.m64510a();
                return;
        }
        c18356c.m89096s(Float.parseFloat((String) C18598a.m90016e(matcher.group(1))));
    }

    /* JADX INFO: renamed from: f */
    public static String m89065f(C18615i0 c18615i0, StringBuilder sb2) {
        boolean z10 = false;
        sb2.setLength(0);
        int iM90120g = c18615i0.m90120g();
        int iM90121j = c18615i0.m90121j();
        while (iM90120g < iM90121j && !z10) {
            char c10 = (char) c18615i0.m90119f()[iM90120g];
            if ((c10 < 'A' || c10 > 'Z') && ((c10 < 'a' || c10 > 'z') && !((c10 >= '0' && c10 <= '9') || c10 == '#' || c10 == '-' || c10 == '.' || c10 == '_'))) {
                z10 = true;
            } else {
                iM90120g++;
                sb2.append(c10);
            }
        }
        c18615i0.m90114b0(iM90120g - c18615i0.m90120g());
        return sb2.toString();
    }

    /* JADX INFO: renamed from: g */
    public static String m89066g(C18615i0 c18615i0, StringBuilder sb2) {
        m89073n(c18615i0);
        if (c18615i0.m90111a() == 0) {
            return null;
        }
        String strM89065f = m89065f(c18615i0, sb2);
        if (!strM89065f.isEmpty()) {
            return strM89065f;
        }
        return "" + ((char) c18615i0.m90096L());
    }

    /* JADX INFO: renamed from: h */
    public static String m89067h(C18615i0 c18615i0, StringBuilder sb2) {
        StringBuilder sb3 = new StringBuilder();
        boolean z10 = false;
        while (!z10) {
            int iM90120g = c18615i0.m90120g();
            String strM89066g = m89066g(c18615i0, sb2);
            if (strM89066g == null) {
                return null;
            }
            if ("}".equals(strM89066g) || ";".equals(strM89066g)) {
                c18615i0.m90112a0(iM90120g);
                z10 = true;
            } else {
                sb3.append(strM89066g);
            }
        }
        return sb3.toString();
    }

    /* JADX INFO: renamed from: i */
    public static String m89068i(C18615i0 c18615i0, StringBuilder sb2) {
        m89073n(c18615i0);
        if (c18615i0.m90111a() < 5 || !"::cue".equals(c18615i0.m90093I(5))) {
            return null;
        }
        int iM90120g = c18615i0.m90120g();
        String strM89066g = m89066g(c18615i0, sb2);
        if (strM89066g == null) {
            return null;
        }
        if ("{".equals(strM89066g)) {
            c18615i0.m90112a0(iM90120g);
            return "";
        }
        String strM89071l = "(".equals(strM89066g) ? m89071l(c18615i0) : null;
        if (")".equals(m89066g(c18615i0, sb2))) {
            return strM89071l;
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static void m89069j(C18615i0 c18615i0, C18356c c18356c, StringBuilder sb2) {
        m89073n(c18615i0);
        String strM89065f = m89065f(c18615i0, sb2);
        if (!strM89065f.isEmpty() && SystemInfoUtil.COLON.equals(m89066g(c18615i0, sb2))) {
            m89073n(c18615i0);
            String strM89067h = m89067h(c18615i0, sb2);
            if (strM89067h == null || strM89067h.isEmpty()) {
                return;
            }
            int iM90120g = c18615i0.m90120g();
            String strM89066g = m89066g(c18615i0, sb2);
            if (!";".equals(strM89066g)) {
                if (!"}".equals(strM89066g)) {
                    return;
                } else {
                    c18615i0.m90112a0(iM90120g);
                }
            }
            if ("color".equals(strM89065f)) {
                c18356c.m89094q(C18618k.m90174b(strM89067h));
                return;
            }
            if ("background-color".equals(strM89065f)) {
                c18356c.m89091n(C18618k.m90174b(strM89067h));
                return;
            }
            boolean z10 = true;
            if ("ruby-position".equals(strM89065f)) {
                if ("over".equals(strM89067h)) {
                    c18356c.m89099v(1);
                    return;
                } else {
                    if ("under".equals(strM89067h)) {
                        c18356c.m89099v(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(strM89065f)) {
                if (!"all".equals(strM89067h) && !strM89067h.startsWith("digits")) {
                    z10 = false;
                }
                c18356c.m89093p(z10);
                return;
            }
            if ("text-decoration".equals(strM89065f)) {
                if ("underline".equals(strM89067h)) {
                    c18356c.m89077A(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(strM89065f)) {
                c18356c.m89095r(strM89067h);
                return;
            }
            if ("font-weight".equals(strM89065f)) {
                if ("bold".equals(strM89067h)) {
                    c18356c.m89092o(true);
                }
            } else if ("font-style".equals(strM89065f)) {
                if ("italic".equals(strM89067h)) {
                    c18356c.m89098u(true);
                }
            } else if ("font-size".equals(strM89065f)) {
                m89064e(strM89067h, c18356c);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static char m89070k(C18615i0 c18615i0, int i10) {
        return (char) c18615i0.m90119f()[i10];
    }

    /* JADX INFO: renamed from: l */
    public static String m89071l(C18615i0 c18615i0) {
        int iM90120g = c18615i0.m90120g();
        int iM90121j = c18615i0.m90121j();
        boolean z10 = false;
        while (iM90120g < iM90121j && !z10) {
            int i10 = iM90120g + 1;
            z10 = ((char) c18615i0.m90119f()[iM90120g]) == ')';
            iM90120g = i10;
        }
        return c18615i0.m90093I((iM90120g - 1) - c18615i0.m90120g()).trim();
    }

    /* JADX INFO: renamed from: m */
    public static void m89072m(C18615i0 c18615i0) {
        while (!TextUtils.isEmpty(c18615i0.m90134w())) {
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m89073n(C18615i0 c18615i0) {
        while (true) {
            for (boolean z10 = true; c18615i0.m90111a() > 0 && z10; z10 = false) {
                if (!m89063c(c18615i0) && !m89062b(c18615i0)) {
                }
            }
            return;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m89074a(C18356c c18356c, String str) {
        if (str.isEmpty()) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = f93705c.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                c18356c.m89103z((String) C18598a.m90016e(matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrM90404a1 = C18643w0.m90404a1(str, "\\.");
        String str2 = strArrM90404a1[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            c18356c.m89102y(str2.substring(0, iIndexOf2));
            c18356c.m89101x(str2.substring(iIndexOf2 + 1));
        } else {
            c18356c.m89102y(str2);
        }
        if (strArrM90404a1.length > 1) {
            c18356c.m89100w((String[]) C18643w0.m90383Q0(strArrM90404a1, 1, strArrM90404a1.length));
        }
    }

    /* JADX INFO: renamed from: d */
    public List<C18356c> m89075d(C18615i0 c18615i0) {
        this.f93708b.setLength(0);
        int iM90120g = c18615i0.m90120g();
        m89072m(c18615i0);
        this.f93707a.m90109Y(c18615i0.m90119f(), c18615i0.m90120g());
        this.f93707a.m90112a0(iM90120g);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strM89068i = m89068i(this.f93707a, this.f93708b);
            if (strM89068i == null || !"{".equals(m89066g(this.f93707a, this.f93708b))) {
                break;
            }
            C18356c c18356c = new C18356c();
            m89074a(c18356c, strM89068i);
            String str = null;
            boolean z10 = false;
            while (!z10) {
                int iM90120g2 = this.f93707a.m90120g();
                String strM89066g = m89066g(this.f93707a, this.f93708b);
                boolean z11 = strM89066g == null || "}".equals(strM89066g);
                if (!z11) {
                    this.f93707a.m90112a0(iM90120g2);
                    m89069j(this.f93707a, c18356c, this.f93708b);
                }
                str = strM89066g;
                z10 = z11;
            }
            if ("}".equals(str)) {
                arrayList.add(c18356c);
            }
        }
        return arrayList;
    }
}
