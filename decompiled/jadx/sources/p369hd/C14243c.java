package p369hd;

import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.analytics.pro.C11759a0;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p416jg.C14880c;
import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15688f;
import p456ld.C15703m0;
import p456ld.C15710s;

/* JADX INFO: renamed from: hd.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C14243c {

    /* JADX INFO: renamed from: c */
    public static final Pattern f78706c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* JADX INFO: renamed from: d */
    public static final Pattern f78707d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: a */
    public final C15681b0 f78708a = new C15681b0();

    /* JADX INFO: renamed from: b */
    public final StringBuilder f78709b = new StringBuilder();

    /* JADX INFO: renamed from: b */
    public static boolean m74884b(C15681b0 c15681b0) {
        int iM80440e = c15681b0.m80440e();
        int iM80441f = c15681b0.m80441f();
        byte[] bArrM80439d = c15681b0.m80439d();
        if (iM80440e + 2 > iM80441f) {
            return false;
        }
        int i10 = iM80440e + 1;
        if (bArrM80439d[iM80440e] != 47) {
            return false;
        }
        int i11 = iM80440e + 2;
        if (bArrM80439d[i10] != 42) {
            return false;
        }
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= iM80441f) {
                c15681b0.m80435Q(iM80441f - c15681b0.m80440e());
                return true;
            }
            if (((char) bArrM80439d[i11]) == '*' && ((char) bArrM80439d[i12]) == '/') {
                i11 += 2;
                iM80441f = i11;
            } else {
                i11 = i12;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m74885c(C15681b0 c15681b0) {
        char cM74892k = m74892k(c15681b0, c15681b0.m80440e());
        if (cM74892k != '\t' && cM74892k != '\n' && cM74892k != '\f' && cM74892k != '\r' && cM74892k != ' ') {
            return false;
        }
        c15681b0.m80435Q(1);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static void m74886e(String str, C14244d c14244d) {
        Matcher matcher = f78707d.matcher(C14880c.m77251e(str));
        if (!matcher.matches()) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 22);
            sb2.append("Invalid font-size: '");
            sb2.append(str);
            sb2.append("'.");
            C15710s.m80717i("WebvttCssParser", sb2.toString());
            return;
        }
        String str2 = (String) C15678a.m80393e(matcher.group(2));
        str2.getClass();
        switch (str2) {
            case "%":
                c14244d.m74919t(3);
                break;
            case "em":
                c14244d.m74919t(2);
                break;
            case "px":
                c14244d.m74919t(1);
                break;
            default:
                C11759a0.m64510a();
                return;
        }
        c14244d.m74918s(Float.parseFloat((String) C15678a.m80393e(matcher.group(1))));
    }

    /* JADX INFO: renamed from: f */
    public static String m74887f(C15681b0 c15681b0, StringBuilder sb2) {
        boolean z10 = false;
        sb2.setLength(0);
        int iM80440e = c15681b0.m80440e();
        int iM80441f = c15681b0.m80441f();
        while (iM80440e < iM80441f && !z10) {
            char c10 = (char) c15681b0.m80439d()[iM80440e];
            if ((c10 < 'A' || c10 > 'Z') && ((c10 < 'a' || c10 > 'z') && !((c10 >= '0' && c10 <= '9') || c10 == '#' || c10 == '-' || c10 == '.' || c10 == '_'))) {
                z10 = true;
            } else {
                iM80440e++;
                sb2.append(c10);
            }
        }
        c15681b0.m80435Q(iM80440e - c15681b0.m80440e());
        return sb2.toString();
    }

    /* JADX INFO: renamed from: g */
    public static String m74888g(C15681b0 c15681b0, StringBuilder sb2) {
        m74895n(c15681b0);
        if (c15681b0.m80436a() == 0) {
            return null;
        }
        String strM74887f = m74887f(c15681b0, sb2);
        if (!"".equals(strM74887f)) {
            return strM74887f;
        }
        char cM80422D = (char) c15681b0.m80422D();
        StringBuilder sb3 = new StringBuilder(1);
        sb3.append(cM80422D);
        return sb3.toString();
    }

    /* JADX INFO: renamed from: h */
    public static String m74889h(C15681b0 c15681b0, StringBuilder sb2) {
        StringBuilder sb3 = new StringBuilder();
        boolean z10 = false;
        while (!z10) {
            int iM80440e = c15681b0.m80440e();
            String strM74888g = m74888g(c15681b0, sb2);
            if (strM74888g == null) {
                return null;
            }
            if ("}".equals(strM74888g) || ";".equals(strM74888g)) {
                c15681b0.m80434P(iM80440e);
                z10 = true;
            } else {
                sb3.append(strM74888g);
            }
        }
        return sb3.toString();
    }

    /* JADX INFO: renamed from: i */
    public static String m74890i(C15681b0 c15681b0, StringBuilder sb2) {
        m74895n(c15681b0);
        if (c15681b0.m80436a() < 5 || !"::cue".equals(c15681b0.m80419A(5))) {
            return null;
        }
        int iM80440e = c15681b0.m80440e();
        String strM74888g = m74888g(c15681b0, sb2);
        if (strM74888g == null) {
            return null;
        }
        if ("{".equals(strM74888g)) {
            c15681b0.m80434P(iM80440e);
            return "";
        }
        String strM74893l = "(".equals(strM74888g) ? m74893l(c15681b0) : null;
        if (")".equals(m74888g(c15681b0, sb2))) {
            return strM74893l;
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static void m74891j(C15681b0 c15681b0, C14244d c14244d, StringBuilder sb2) {
        m74895n(c15681b0);
        String strM74887f = m74887f(c15681b0, sb2);
        if (!"".equals(strM74887f) && SystemInfoUtil.COLON.equals(m74888g(c15681b0, sb2))) {
            m74895n(c15681b0);
            String strM74889h = m74889h(c15681b0, sb2);
            if (strM74889h == null || "".equals(strM74889h)) {
                return;
            }
            int iM80440e = c15681b0.m80440e();
            String strM74888g = m74888g(c15681b0, sb2);
            if (!";".equals(strM74888g)) {
                if (!"}".equals(strM74888g)) {
                    return;
                } else {
                    c15681b0.m80434P(iM80440e);
                }
            }
            if ("color".equals(strM74887f)) {
                c14244d.m74916q(C15688f.m80495b(strM74889h));
                return;
            }
            if ("background-color".equals(strM74887f)) {
                c14244d.m74913n(C15688f.m80495b(strM74889h));
                return;
            }
            boolean z10 = true;
            if ("ruby-position".equals(strM74887f)) {
                if ("over".equals(strM74889h)) {
                    c14244d.m74921v(1);
                    return;
                } else {
                    if ("under".equals(strM74889h)) {
                        c14244d.m74921v(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(strM74887f)) {
                if (!"all".equals(strM74889h) && !strM74889h.startsWith("digits")) {
                    z10 = false;
                }
                c14244d.m74915p(z10);
                return;
            }
            if ("text-decoration".equals(strM74887f)) {
                if ("underline".equals(strM74889h)) {
                    c14244d.m74899A(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(strM74887f)) {
                c14244d.m74917r(strM74889h);
                return;
            }
            if ("font-weight".equals(strM74887f)) {
                if ("bold".equals(strM74889h)) {
                    c14244d.m74914o(true);
                }
            } else if ("font-style".equals(strM74887f)) {
                if ("italic".equals(strM74889h)) {
                    c14244d.m74920u(true);
                }
            } else if ("font-size".equals(strM74887f)) {
                m74886e(strM74889h, c14244d);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static char m74892k(C15681b0 c15681b0, int i10) {
        return (char) c15681b0.m80439d()[i10];
    }

    /* JADX INFO: renamed from: l */
    public static String m74893l(C15681b0 c15681b0) {
        int iM80440e = c15681b0.m80440e();
        int iM80441f = c15681b0.m80441f();
        boolean z10 = false;
        while (iM80440e < iM80441f && !z10) {
            int i10 = iM80440e + 1;
            z10 = ((char) c15681b0.m80439d()[iM80440e]) == ')';
            iM80440e = i10;
        }
        return c15681b0.m80419A((iM80440e - 1) - c15681b0.m80440e()).trim();
    }

    /* JADX INFO: renamed from: m */
    public static void m74894m(C15681b0 c15681b0) {
        while (!TextUtils.isEmpty(c15681b0.m80451p())) {
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m74895n(C15681b0 c15681b0) {
        while (true) {
            for (boolean z10 = true; c15681b0.m80436a() > 0 && z10; z10 = false) {
                if (!m74885c(c15681b0) && !m74884b(c15681b0)) {
                }
            }
            return;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m74896a(C14244d c14244d, String str) {
        if ("".equals(str)) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = f78706c.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                c14244d.m74925z((String) C15678a.m80393e(matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrM80586F0 = C15703m0.m80586F0(str, "\\.");
        String str2 = strArrM80586F0[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            c14244d.m74924y(str2.substring(0, iIndexOf2));
            c14244d.m74923x(str2.substring(iIndexOf2 + 1));
        } else {
            c14244d.m74924y(str2);
        }
        if (strArrM80586F0.length > 1) {
            c14244d.m74922w((String[]) C15703m0.m80576A0(strArrM80586F0, 1, strArrM80586F0.length));
        }
    }

    /* JADX INFO: renamed from: d */
    public List<C14244d> m74897d(C15681b0 c15681b0) {
        this.f78709b.setLength(0);
        int iM80440e = c15681b0.m80440e();
        m74894m(c15681b0);
        this.f78708a.m80432N(c15681b0.m80439d(), c15681b0.m80440e());
        this.f78708a.m80434P(iM80440e);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strM74890i = m74890i(this.f78708a, this.f78709b);
            if (strM74890i == null || !"{".equals(m74888g(this.f78708a, this.f78709b))) {
                break;
            }
            C14244d c14244d = new C14244d();
            m74896a(c14244d, strM74890i);
            String str = null;
            boolean z10 = false;
            while (!z10) {
                int iM80440e2 = this.f78708a.m80440e();
                String strM74888g = m74888g(this.f78708a, this.f78709b);
                boolean z11 = strM74888g == null || "}".equals(strM74888g);
                if (!z11) {
                    this.f78708a.m80434P(iM80440e2);
                    m74891j(this.f78708a, c14244d, this.f78709b);
                }
                str = strM74888g;
                z10 = z11;
            }
            if ("}".equals(str)) {
                arrayList.add(c14244d);
            }
        }
        return arrayList;
    }
}
