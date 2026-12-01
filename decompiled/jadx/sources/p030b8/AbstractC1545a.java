package p030b8;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p490n6.C16412h0;

/* JADX INFO: renamed from: b8.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1545a {

    /* JADX INFO: renamed from: f */
    public static InterfaceC1548d f7153f;

    /* JADX INFO: renamed from: a */
    public static final Set<String> f7148a = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: b */
    public static final Set<String> f7149b = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: c */
    public static final Set<String> f7150c = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: d */
    public static final Set<String> f7151d = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: e */
    public static boolean f7152e = false;

    /* JADX INFO: renamed from: g */
    public static boolean f7154g = false;

    /* JADX INFO: renamed from: h */
    public static boolean f7155h = true;

    /* JADX INFO: renamed from: i */
    public static boolean f7156i = true;

    /* JADX INFO: renamed from: a */
    public static int m8142a(StringBuilder sb2, String str, int i10, StackTraceElement stackTraceElement, boolean z10, boolean z11, String str2) {
        if (i10 <= 0) {
            return 0;
        }
        if (f7153f == null) {
            C16412h0.m82600a("Stack trace element serializer not initialized.");
            return 0;
        }
        sb2.append(str2);
        if (i10 == 1) {
            sb2.append(f7153f.mo8162b(stackTraceElement, z10, z11));
            return 0;
        }
        sb2.append(String.format("%s%s ... %d more", f7153f.mo8161a(stackTraceElement), str, Integer.valueOf(i10 - 1)));
        if (!z11) {
            return 0;
        }
        sb2.append(f7153f.mo8163c(stackTraceElement));
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m8143b(String str, Set<String> set) {
        return m8144c(str, set) != null;
    }

    /* JADX INFO: renamed from: c */
    public static String m8144c(String str, Set<String> set) {
        for (String str2 : set) {
            if (str.startsWith(str2)) {
                return str2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static StackTraceElement[] m8145d(C1550f c1550f, int i10) {
        ArrayList arrayList = new ArrayList();
        if (c1550f != null) {
            C1549e[] c1549eArrM8168d = c1550f.m8168d();
            for (int i11 = 0; i11 < c1549eArrM8168d.length && i11 < i10; i11++) {
                arrayList.add(c1549eArrM8168d[i11].m8164a());
            }
        }
        return (StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]);
    }

    /* JADX INFO: renamed from: e */
    public static StackTraceElement[] m8146e(C1550f c1550f, Set<String> set, Set<String> set2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (c1550f != null) {
            for (C1549e c1549e : c1550f.m8168d()) {
                String className = c1549e.m8164a().getClassName();
                if (!m8152k(className)) {
                    if (m8143b(className, set)) {
                        arrayList.addAll(arrayList2);
                        arrayList.add(c1549e.m8164a());
                    } else if (!m8143b(className, set2)) {
                        arrayList2.add(c1549e.m8164a());
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.addAll(arrayList2);
        }
        return (StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]);
    }

    /* JADX INFO: renamed from: f */
    public static String m8147f(C1550f c1550f) {
        return m8149h(c1550f, f7148a, f7149b, f7150c, 0, f7152e, f7154g);
    }

    /* JADX INFO: renamed from: g */
    public static String m8148g(C1550f c1550f, String str, boolean z10, boolean z11, Set<String> set, Set<String> set2, Set<String> set3, int i10, boolean z12, boolean z13, boolean z14, boolean z15) {
        Set<String> set4;
        Set<String> set5;
        StackTraceElement[] stackTraceElementArrM8146e;
        StackTraceElement stackTraceElement;
        StringBuilder sb2 = new StringBuilder();
        if (c1550f == null) {
            return "";
        }
        String strM8166b = c1550f.m8166b();
        if (i10 > 0) {
            stackTraceElementArrM8146e = m8145d(c1550f, i10);
            set4 = set;
            set5 = set3;
        } else {
            set4 = set;
            set5 = set3;
            stackTraceElementArrM8146e = m8146e(c1550f, set4, set5);
        }
        StackTraceElement[] stackTraceElementArr = stackTraceElementArrM8146e;
        String strM8167c = c1550f.m8167c();
        if (m8152k(strM8167c)) {
            strM8167c = c1550f.m8167c();
        }
        if (z10) {
            sb2.append(System.lineSeparator());
            sb2.append(str);
            sb2.append("Caused by: ");
        } else if (z11) {
            sb2.append(System.lineSeparator());
            sb2.append(str);
            sb2.append("Suppressed: ");
        }
        sb2.append(strM8166b);
        if (!m8152k(strM8167c)) {
            sb2.append(": ");
            sb2.append(strM8167c);
        }
        int length = stackTraceElementArr.length;
        int i11 = 0;
        String str2 = null;
        int i12 = 0;
        StackTraceElement stackTraceElement2 = null;
        while (i11 < length) {
            StackTraceElement stackTraceElement3 = stackTraceElementArr[i11];
            String strM8144c = m8144c(stackTraceElement3.getClassName(), set2);
            if (strM8144c == null) {
                String str3 = str2;
                int i13 = i12;
                StackTraceElement stackTraceElement4 = stackTraceElement2;
                int iM8142a = m8142a(sb2, str3, i13, stackTraceElement4, z14, z13, str);
                sb2.append(System.lineSeparator());
                sb2.append(str);
                sb2.append("\tat ");
                if (f7153f == null) {
                    C16412h0.m82600a("Stack trace element serializer not initialized.");
                    return null;
                }
                sb2.append(str);
                sb2.append(f7153f.mo8162b(stackTraceElement3, z14, z13));
                stackTraceElement = stackTraceElement4;
                str2 = null;
                i12 = iM8142a;
            } else if (strM8144c.equals(str2)) {
                str2 = str2;
                stackTraceElement = stackTraceElement2;
                i12++;
            } else {
                stackTraceElement = stackTraceElement3;
                m8142a(sb2, str2, i12, stackTraceElement2, z14, z13, str);
                sb2.append(System.lineSeparator());
                sb2.append(str);
                sb2.append("\tat ");
                i12 = 1;
                str2 = strM8144c;
            }
            i11++;
            stackTraceElement2 = stackTraceElement;
        }
        m8142a(sb2, str2, i12, stackTraceElement2, z14, z13, str);
        C1550f[] c1550fArrM8169e = c1550f.m8169e();
        if (c1550fArrM8169e != null && c1550fArrM8169e.length > 0 && z15) {
            int i14 = 0;
            for (int length2 = c1550fArrM8169e.length; i14 < length2; length2 = length2) {
                C1550f[] c1550fArr = c1550fArrM8169e;
                sb2.append(m8148g(c1550fArr[i14], str + "\t", false, true, set4, set2, set5, i10, z12, z13, z14, z15));
                i14++;
                set4 = set;
                set5 = set3;
                c1550fArrM8169e = c1550fArr;
            }
        }
        C1550f c1550fM8165a = c1550f.m8165a();
        if (c1550fM8165a != null && !m8143b(strM8166b, f7151d) && !z12) {
            sb2.append(m8148g(c1550fM8165a, str, true, false, set, set2, set3, i10, z12, z13, z14, z15));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: h */
    public static String m8149h(C1550f c1550f, Set<String> set, Set<String> set2, Set<String> set3, int i10, boolean z10, boolean z11) {
        return m8150i(c1550f, set, set2, set3, i10, z10, z11, f7155h);
    }

    /* JADX INFO: renamed from: i */
    public static String m8150i(C1550f c1550f, Set<String> set, Set<String> set2, Set<String> set3, int i10, boolean z10, boolean z11, boolean z12) {
        return m8151j(c1550f, false, false, set, set2, set3, i10, z10, z11, z12, f7156i);
    }

    /* JADX INFO: renamed from: j */
    public static String m8151j(C1550f c1550f, boolean z10, boolean z11, Set<String> set, Set<String> set2, Set<String> set3, int i10, boolean z12, boolean z13, boolean z14, boolean z15) {
        return m8148g(c1550f, "", z10, z11, set, set2, set3, i10, z12, z13, z14, z15);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m8152k(String str) {
        return str == null || str.trim().length() == 0;
    }

    /* JADX INFO: renamed from: l */
    public static String m8153l(Class<?> cls) {
        String string;
        int iLastIndexOf;
        if (cls == null) {
            return null;
        }
        try {
            URL resource = cls.getClassLoader().getResource(cls.getName().replace('.', '/') + ".class");
            if (resource == null || (iLastIndexOf = (string = resource.toString()).lastIndexOf(33)) <= 0) {
                return null;
            }
            String strSubstring = string.substring(0, iLastIndexOf);
            int iLastIndexOf2 = strSubstring.lastIndexOf(47);
            if (iLastIndexOf2 > 0) {
                strSubstring = strSubstring.substring(iLastIndexOf2 + 1);
            }
            int iLastIndexOf3 = strSubstring.lastIndexOf(92);
            return iLastIndexOf3 > 0 ? strSubstring.substring(iLastIndexOf3 + 1) : strSubstring;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public static String m8154m(String str, String str2) {
        boolean z10 = str != null;
        boolean z11 = str2 != null;
        if (!z10 && !z11) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(" [");
        if (z10) {
            sb2.append(str);
        }
        if (z11) {
            if (!z10) {
                sb2.append(str2);
            } else if (!str.contains(str2)) {
                sb2.append(SystemInfoUtil.COLON);
                sb2.append(str2);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: n */
    public static String m8155n(String str) {
        int iLastIndexOf;
        return (str != null && (iLastIndexOf = str.lastIndexOf(".")) >= 0) ? str.substring(0, iLastIndexOf) : "";
    }

    /* JADX INFO: renamed from: o */
    public static void m8156o(String str) {
        f7148a.add(str);
    }

    /* JADX INFO: renamed from: p */
    public static void m8157p(InterfaceC1548d interfaceC1548d) {
        f7153f = interfaceC1548d;
    }

    /* JADX INFO: renamed from: q */
    public static String m8158q(InterfaceC1547c interfaceC1547c, Class<?> cls, String str) {
        try {
            Package r10 = cls.getPackage();
            if (r10 != null) {
                return r10.getImplementationVersion();
            }
            Package packageMo8160a = interfaceC1547c.mo8160a(cls.getClassLoader(), str);
            if (packageMo8160a != null) {
                return packageMo8160a.getImplementationVersion();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
