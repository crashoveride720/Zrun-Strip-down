package p687vo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import no.InterfaceC16567l;
import p490n6.C16412h0;
import p666uo.C19138v;
import p765yn.C20771a0;
import p765yn.C20803r;
import p765yn.C20804s;

/* JADX INFO: renamed from: vo.v */
/* JADX INFO: loaded from: classes5.dex */
public class C19633v extends C19629r {
    /* JADX INFO: renamed from: e */
    public static final InterfaceC16567l<String, String> m93996e(final String str) {
        return str.length() == 0 ? new InterfaceC16567l() { // from class: vo.t
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C19633v.m93997f((String) obj);
            }
        } : new InterfaceC16567l() { // from class: vo.u
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C19633v.m93998g(str, (String) obj);
            }
        };
    }

    /* JADX INFO: renamed from: f */
    public static final String m93997f(String str) {
        str.getClass();
        return str;
    }

    /* JADX INFO: renamed from: g */
    public static final String m93998g(String str, String str2) {
        str2.getClass();
        return str + str2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0019  */
    /* JADX WARN: Code duplicated, block: B:13:0x001e A[RETURN] */
    /* JADX INFO: renamed from: h */
    public static final int m93999h(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            if (!C19601a.m93796c(str.charAt(i10))) {
                if (i10 == -1) {
                    return str.length();
                }
                return i10;
            }
            i10++;
        }
        i10 = -1;
        if (i10 == -1) {
            return str.length();
        }
        return i10;
    }

    /* JADX INFO: renamed from: i */
    public static final String m94000i(String str, final String str2) {
        str.getClass();
        str2.getClass();
        return C19138v.m92597E(C19138v.m92599G(C19614g0.m93930u0(str), new InterfaceC16567l() { // from class: vo.s
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C19633v.m94002k(str2, (String) obj);
            }
        }), "\n", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ String m94001j(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = "    ";
        }
        return m94000i(str, str2);
    }

    /* JADX INFO: renamed from: k */
    public static final String m94002k(String str, String str2) {
        str2.getClass();
        if (C19614g0.m93923o0(str2)) {
            return str2.length() < str.length() ? str : str2;
        }
        return str + str2;
    }

    /* JADX INFO: renamed from: l */
    public static final String m94003l(String str, String str2) {
        String strInvoke;
        str.getClass();
        str2.getClass();
        List<String> listM93931v0 = C19614g0.m93931v0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM93931v0) {
            if (!C19614g0.m93923o0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C20804s.m97735v(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(m93999h((String) it.next())));
        }
        Integer num = (Integer) C20771a0.m97547m0(arrayList2);
        int i10 = 0;
        int iIntValue = num != null ? num.intValue() : 0;
        int length = str.length() + (str2.length() * listM93931v0.size());
        InterfaceC16567l<String, String> interfaceC16567lM93996e = m93996e(str2);
        int iM97727n = C20803r.m97727n(listM93931v0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listM93931v0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            String str3 = (String) obj2;
            if ((i10 == 0 || i10 == iM97727n) && C19614g0.m93923o0(str3)) {
                str3 = null;
            } else {
                String strM93937p1 = C19618i0.m93937p1(str3, iIntValue);
                if (strM93937p1 != null && (strInvoke = interfaceC16567lM93996e.invoke(strM93937p1)) != null) {
                    str3 = strInvoke;
                }
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            i10 = i11;
        }
        return ((StringBuilder) C20771a0.m97539e0(arrayList3, new StringBuilder(length), (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null)).toString();
    }

    /* JADX INFO: renamed from: m */
    public static final String m94004m(String str, String str2, String str3) {
        String str4;
        String strInvoke;
        str.getClass();
        str2.getClass();
        str3.getClass();
        if (C19614g0.m93923o0(str3)) {
            C16412h0.m82600a("marginPrefix must be non-blank string.");
            return null;
        }
        List<String> listM93931v0 = C19614g0.m93931v0(str);
        int length = str.length() + (str2.length() * listM93931v0.size());
        InterfaceC16567l<String, String> interfaceC16567lM93996e = m93996e(str2);
        int iM97727n = C20803r.m97727n(listM93931v0);
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : listM93931v0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            String str5 = (String) obj;
            String strSubstring = null;
            if ((i10 == 0 || i10 == iM97727n) && C19614g0.m93923o0(str5)) {
                str4 = str3;
                str5 = null;
            } else {
                int length2 = str5.length();
                int i12 = 0;
                while (true) {
                    if (i12 >= length2) {
                        i12 = -1;
                        break;
                    }
                    if (!C19601a.m93796c(str5.charAt(i12))) {
                        break;
                    }
                    i12++;
                }
                if (i12 == -1) {
                    str4 = str3;
                } else {
                    int i13 = i12;
                    str4 = str3;
                    if (C19606c0.m93827T(str5, str4, i13, false, 4, null)) {
                        int length3 = str4.length() + i13;
                        str5.getClass();
                        strSubstring = str5.substring(length3);
                    }
                }
                if (strSubstring != null && (strInvoke = interfaceC16567lM93996e.invoke(strSubstring)) != null) {
                    str5 = strInvoke;
                }
            }
            if (str5 != null) {
                arrayList.add(str5);
            }
            i10 = i11;
            str3 = str4;
        }
        return ((StringBuilder) C20771a0.m97539e0(arrayList, new StringBuilder(length), (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null)).toString();
    }

    /* JADX INFO: renamed from: n */
    public static String m94005n(String str) {
        str.getClass();
        return m94003l(str, "");
    }

    /* JADX INFO: renamed from: o */
    public static final String m94006o(String str, String str2) {
        str.getClass();
        str2.getClass();
        return m94004m(str, "", str2);
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ String m94007p(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = "|";
        }
        return m94006o(str, str2);
    }
}
