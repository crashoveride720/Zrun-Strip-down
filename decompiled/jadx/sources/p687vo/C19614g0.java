package p687vo;

import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.analytics.pro.C11843d0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import p614rp.C18211b1;
import p666uo.C19138v;
import p666uo.InterfaceC19125i;
import p739xn.C20232n;
import p739xn.C20238t;
import p765yn.C20771a0;
import p765yn.C20792l;
import p765yn.C20796n;
import p765yn.C20802q;
import p765yn.C20804s;
import to.C18908d;
import to.C18910f;
import to.C18912h;

/* JADX INFO: renamed from: vo.g0 */
/* JADX INFO: loaded from: classes5.dex */
public class C19614g0 extends C19606c0 {

    /* JADX INFO: renamed from: vo.g0$a */
    public static final class a implements InterfaceC19125i<String> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ CharSequence f98174a;

        public a(CharSequence charSequence) {
            this.f98174a = charSequence;
        }

        @Override // p666uo.InterfaceC19125i
        public Iterator<String> iterator() {
            return new C19615h(this.f98174a);
        }
    }

    /* JADX INFO: renamed from: A0 */
    public static /* synthetic */ InterfaceC19125i m93864A0(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return m93934y0(charSequence, cArr, i10, z10, i11);
    }

    /* JADX INFO: renamed from: B0 */
    public static /* synthetic */ InterfaceC19125i m93865B0(CharSequence charSequence, String[] strArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return m93935z0(charSequence, strArr, i10, z10, i11);
    }

    /* JADX INFO: renamed from: C0 */
    public static final C20232n m93866C0(char[] cArr, boolean z10, CharSequence charSequence, int i10) {
        charSequence.getClass();
        int iM93921n0 = m93921n0(charSequence, cArr, i10, z10);
        if (iM93921n0 < 0) {
            return null;
        }
        return C20238t.m95628a(Integer.valueOf(iM93921n0), 1);
    }

    /* JADX INFO: renamed from: D0 */
    public static final C20232n m93867D0(List list, boolean z10, CharSequence charSequence, int i10) {
        charSequence.getClass();
        C20232n<Integer, String> c20232nM93905f0 = m93905f0(charSequence, list, i10, z10, false);
        if (c20232nM93905f0 != null) {
            return C20238t.m95628a(c20232nM93905f0.m95608c(), Integer.valueOf(c20232nM93905f0.m95609d().length()));
        }
        return null;
    }

    /* JADX INFO: renamed from: E0 */
    public static final boolean m93868E0(CharSequence charSequence, int i10, CharSequence charSequence2, int i11, int i12, boolean z10) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i11 < 0 || i10 < 0 || i10 > charSequence.length() - i12 || i11 > charSequence2.length() - i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (!C19603b.m93800d(charSequence.charAt(i10 + i13), charSequence2.charAt(i11 + i13), z10)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: F0 */
    public static String m93869F0(String str, CharSequence charSequence) {
        str.getClass();
        charSequence.getClass();
        return m93883T0(str, charSequence, false, 2, null) ? str.substring(charSequence.length()) : str;
    }

    /* JADX INFO: renamed from: G0 */
    public static String m93870G0(String str, CharSequence charSequence) {
        str.getClass();
        charSequence.getClass();
        return m93903e0(str, charSequence, false, 2, null) ? str.substring(0, str.length() - charSequence.length()) : str;
    }

    /* JADX INFO: renamed from: H0 */
    public static String m93871H0(String str, CharSequence charSequence) {
        str.getClass();
        charSequence.getClass();
        return m93872I0(str, charSequence, charSequence);
    }

    /* JADX INFO: renamed from: I0 */
    public static final String m93872I0(String str, CharSequence charSequence, CharSequence charSequence2) {
        str.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        return (str.length() >= charSequence.length() + charSequence2.length() && m93883T0(str, charSequence, false, 2, null) && m93903e0(str, charSequence2, false, 2, null)) ? str.substring(charSequence.length(), str.length() - charSequence2.length()) : str;
    }

    /* JADX INFO: renamed from: J0 */
    public static CharSequence m93873J0(CharSequence charSequence, int i10, int i11, CharSequence charSequence2) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i11 < i10) {
            C19608d0.m93836a("End index (", i11, ") is less than start index (", i10);
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(charSequence, 0, i10);
        sb2.append(charSequence2);
        sb2.append(charSequence, i11, charSequence.length());
        return sb2;
    }

    /* JADX INFO: renamed from: K0 */
    public static final void m93874K0(int i10) {
        if (i10 >= 0) {
            return;
        }
        C18211b1.m88531a("Limit must be non-negative, but was ", i10);
    }

    /* JADX INFO: renamed from: L0 */
    public static final List<String> m93875L0(CharSequence charSequence, char[] cArr, boolean z10, int i10) {
        charSequence.getClass();
        cArr.getClass();
        if (cArr.length == 1) {
            return m93877N0(charSequence, String.valueOf(cArr[0]), z10, i10);
        }
        Iterable iterableM92604u = C19138v.m92604u(m93864A0(charSequence, cArr, 0, z10, i10, 2, null));
        ArrayList arrayList = new ArrayList(C20804s.m97735v(iterableM92604u, 10));
        Iterator it = iterableM92604u.iterator();
        while (it.hasNext()) {
            arrayList.add(m93884U0(charSequence, (C18910f) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: M0 */
    public static final List<String> m93876M0(CharSequence charSequence, String[] strArr, boolean z10, int i10) {
        charSequence.getClass();
        strArr.getClass();
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return m93877N0(charSequence, str, z10, i10);
            }
        }
        Iterable iterableM92604u = C19138v.m92604u(m93865B0(charSequence, strArr, 0, z10, i10, 2, null));
        ArrayList arrayList = new ArrayList(C20804s.m97735v(iterableM92604u, 10));
        Iterator it = iterableM92604u.iterator();
        while (it.hasNext()) {
            arrayList.add(m93884U0(charSequence, (C18910f) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: N0 */
    public static final List<String> m93877N0(CharSequence charSequence, String str, boolean z10, int i10) {
        m93874K0(i10);
        int length = 0;
        int iM93911i0 = m93911i0(charSequence, str, 0, z10);
        if (iM93911i0 == -1 || i10 == 1) {
            return C20802q.m97718e(charSequence.toString());
        }
        boolean z11 = i10 > 0;
        ArrayList arrayList = new ArrayList(z11 ? C18912h.m91896h(i10, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iM93911i0).toString());
            length = str.length() + iM93911i0;
            if (z11 && arrayList.size() == i10 - 1) {
                break;
            }
            iM93911i0 = m93911i0(charSequence, str, length, z10);
        } while (iM93911i0 != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    /* JADX INFO: renamed from: O0 */
    public static /* synthetic */ List m93878O0(CharSequence charSequence, char[] cArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return m93875L0(charSequence, cArr, z10, i10);
    }

    /* JADX INFO: renamed from: P0 */
    public static /* synthetic */ List m93879P0(CharSequence charSequence, String[] strArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return m93876M0(charSequence, strArr, z10, i10);
    }

    /* JADX INFO: renamed from: Q0 */
    public static final boolean m93880Q0(CharSequence charSequence, char c10, boolean z10) {
        charSequence.getClass();
        return charSequence.length() > 0 && C19603b.m93800d(charSequence.charAt(0), c10, z10);
    }

    /* JADX INFO: renamed from: R0 */
    public static final boolean m93881R0(CharSequence charSequence, CharSequence charSequence2, boolean z10) {
        charSequence.getClass();
        charSequence2.getClass();
        return (!z10 && (charSequence instanceof String) && (charSequence2 instanceof String)) ? C19606c0.m93828U((String) charSequence, (String) charSequence2, false, 2, null) : m93868E0(charSequence, 0, charSequence2, 0, charSequence2.length(), z10);
    }

    /* JADX INFO: renamed from: S0 */
    public static /* synthetic */ boolean m93882S0(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m93880Q0(charSequence, c10, z10);
    }

    /* JADX INFO: renamed from: T0 */
    public static /* synthetic */ boolean m93883T0(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m93881R0(charSequence, charSequence2, z10);
    }

    /* JADX INFO: renamed from: U0 */
    public static final String m93884U0(CharSequence charSequence, C18910f c18910f) {
        charSequence.getClass();
        c18910f.getClass();
        return charSequence.subSequence(c18910f.m91887r().intValue(), c18910f.m91886q().intValue() + 1).toString();
    }

    /* JADX INFO: renamed from: V0 */
    public static String m93886V0(String str, char c10, String str2) {
        str.getClass();
        str2.getClass();
        int iM93917l0 = m93917l0(str, c10, 0, false, 6, null);
        return iM93917l0 == -1 ? str2 : str.substring(iM93917l0 + 1, str.length());
    }

    /* JADX INFO: renamed from: W0 */
    public static String m93888W0(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        int iM93919m0 = m93919m0(str, str2, 0, false, 6, null);
        return iM93919m0 == -1 ? str3 : str.substring(iM93919m0 + str2.length(), str.length());
    }

    /* JADX INFO: renamed from: X */
    public static final boolean m93889X(CharSequence charSequence, char c10, boolean z10) {
        charSequence.getClass();
        return m93917l0(charSequence, c10, 0, z10, 2, null) >= 0;
    }

    /* JADX INFO: renamed from: X0 */
    public static /* synthetic */ String m93890X0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return m93886V0(str, c10, str2);
    }

    /* JADX INFO: renamed from: Y */
    public static boolean m93891Y(CharSequence charSequence, CharSequence charSequence2, boolean z10) {
        charSequence.getClass();
        charSequence2.getClass();
        if (charSequence2 instanceof String) {
            return m93919m0(charSequence, (String) charSequence2, 0, z10, 2, null) >= 0;
        }
        return m93915k0(charSequence, charSequence2, 0, charSequence.length(), z10, false, 16, null) >= 0;
    }

    /* JADX INFO: renamed from: Y0 */
    public static /* synthetic */ String m93892Y0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return m93888W0(str, str2, str3);
    }

    /* JADX INFO: renamed from: Z */
    public static /* synthetic */ boolean m93893Z(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m93889X(charSequence, c10, z10);
    }

    /* JADX INFO: renamed from: Z0 */
    public static String m93894Z0(String str, char c10, String str2) {
        str.getClass();
        str2.getClass();
        int iM93927r0 = m93927r0(str, c10, 0, false, 6, null);
        return iM93927r0 == -1 ? str2 : str.substring(iM93927r0 + 1, str.length());
    }

    /* JADX INFO: renamed from: a0 */
    public static /* synthetic */ boolean m93895a0(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m93891Y(charSequence, charSequence2, z10);
    }

    /* JADX INFO: renamed from: a1 */
    public static final String m93896a1(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        int iM93928s0 = m93928s0(str, str2, 0, false, 6, null);
        return iM93928s0 == -1 ? str3 : str.substring(iM93928s0 + str2.length(), str.length());
    }

    /* JADX INFO: renamed from: b0 */
    public static final boolean m93897b0(CharSequence charSequence, char c10, boolean z10) {
        charSequence.getClass();
        return charSequence.length() > 0 && C19603b.m93800d(charSequence.charAt(m93907g0(charSequence)), c10, z10);
    }

    /* JADX INFO: renamed from: b1 */
    public static /* synthetic */ String m93898b1(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return m93894Z0(str, c10, str2);
    }

    /* JADX INFO: renamed from: c0 */
    public static final boolean m93899c0(CharSequence charSequence, CharSequence charSequence2, boolean z10) {
        charSequence.getClass();
        charSequence2.getClass();
        return (!z10 && (charSequence instanceof String) && (charSequence2 instanceof String)) ? C19606c0.m93814G((String) charSequence, (String) charSequence2, false, 2, null) : m93868E0(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z10);
    }

    /* JADX INFO: renamed from: c1 */
    public static /* synthetic */ String m93900c1(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return m93896a1(str, str2, str3);
    }

    /* JADX INFO: renamed from: d0 */
    public static /* synthetic */ boolean m93901d0(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m93897b0(charSequence, c10, z10);
    }

    /* JADX INFO: renamed from: d1 */
    public static final String m93902d1(String str, char c10, String str2) {
        str.getClass();
        str2.getClass();
        int iM93917l0 = m93917l0(str, c10, 0, false, 6, null);
        return iM93917l0 == -1 ? str2 : str.substring(0, iM93917l0);
    }

    /* JADX INFO: renamed from: e0 */
    public static /* synthetic */ boolean m93903e0(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m93899c0(charSequence, charSequence2, z10);
    }

    /* JADX INFO: renamed from: e1 */
    public static final String m93904e1(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        int iM93919m0 = m93919m0(str, str2, 0, false, 6, null);
        return iM93919m0 == -1 ? str3 : str.substring(0, iM93919m0);
    }

    /* JADX INFO: renamed from: f0 */
    public static final C20232n<Integer, String> m93905f0(CharSequence charSequence, Collection<String> collection, int i10, boolean z10, boolean z11) {
        CharSequence charSequence2;
        Object next;
        boolean z12;
        Object next2;
        if (!z10 && collection.size() == 1) {
            String str = (String) C20771a0.m97551q0(collection);
            int iM93919m0 = !z11 ? m93919m0(charSequence, str, i10, false, 4, null) : m93928s0(charSequence, str, i10, false, 4, null);
            if (iM93919m0 < 0) {
                return null;
            }
            return C20238t.m95628a(Integer.valueOf(iM93919m0), str);
        }
        CharSequence charSequence3 = charSequence;
        C18908d c18910f = !z11 ? new C18910f(C18912h.m91892d(i10, 0), charSequence3.length()) : C18912h.m91902n(C18912h.m91896h(i10, m93907g0(charSequence3)), 0);
        if (charSequence3 instanceof String) {
            int iM91879e = c18910f.m91879e();
            int iM91880g = c18910f.m91880g();
            int iM91881h = c18910f.m91881h();
            if ((iM91881h > 0 && iM91879e <= iM91880g) || (iM91881h < 0 && iM91880g <= iM91879e)) {
                int i11 = iM91879e;
                while (true) {
                    Iterator<T> it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z12 = z10;
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        String str2 = (String) next2;
                        z12 = z10;
                        if (C19606c0.m93818K(str2, 0, (String) charSequence3, i11, str2.length(), z12)) {
                            break;
                        }
                        z10 = z12;
                    }
                    String str3 = (String) next2;
                    if (str3 != null) {
                        return C20238t.m95628a(Integer.valueOf(i11), str3);
                    }
                    if (i11 != iM91880g) {
                        i11 += iM91881h;
                        z10 = z12;
                    }
                }
            }
        } else {
            boolean z13 = z10;
            int iM91879e2 = c18910f.m91879e();
            int iM91880g2 = c18910f.m91880g();
            int iM91881h2 = c18910f.m91881h();
            if ((iM91881h2 > 0 && iM91879e2 <= iM91880g2) || (iM91881h2 < 0 && iM91880g2 <= iM91879e2)) {
                int i12 = iM91879e2;
                while (true) {
                    Iterator<T> it2 = collection.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            charSequence2 = charSequence3;
                            next = null;
                            break;
                        }
                        next = it2.next();
                        String str4 = (String) next;
                        boolean z14 = z13;
                        charSequence2 = charSequence3;
                        z13 = z14;
                        if (m93868E0(str4, 0, charSequence2, i12, str4.length(), z14)) {
                            break;
                        }
                        charSequence3 = charSequence2;
                    }
                    String str5 = (String) next;
                    if (str5 != null) {
                        return C20238t.m95628a(Integer.valueOf(i12), str5);
                    }
                    if (i12 != iM91880g2) {
                        i12 += iM91881h2;
                        charSequence3 = charSequence2;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f1 */
    public static /* synthetic */ String m93906f1(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return m93902d1(str, c10, str2);
    }

    /* JADX INFO: renamed from: g0 */
    public static final int m93907g0(CharSequence charSequence) {
        charSequence.getClass();
        return charSequence.length() - 1;
    }

    /* JADX INFO: renamed from: g1 */
    public static /* synthetic */ String m93908g1(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return m93904e1(str, str2, str3);
    }

    /* JADX INFO: renamed from: h0 */
    public static final int m93909h0(CharSequence charSequence, char c10, int i10, boolean z10) {
        charSequence.getClass();
        return (z10 || !(charSequence instanceof String)) ? m93921n0(charSequence, new char[]{c10}, i10, z10) : ((String) charSequence).indexOf(c10, i10);
    }

    /* JADX INFO: renamed from: h1 */
    public static String m93910h1(String str, char c10, String str2) {
        str.getClass();
        str2.getClass();
        int iM93927r0 = m93927r0(str, c10, 0, false, 6, null);
        return iM93927r0 == -1 ? str2 : str.substring(0, iM93927r0);
    }

    /* JADX INFO: renamed from: i0 */
    public static final int m93911i0(CharSequence charSequence, String str, int i10, boolean z10) {
        charSequence.getClass();
        str.getClass();
        return (z10 || !(charSequence instanceof String)) ? m93915k0(charSequence, str, i10, charSequence.length(), z10, false, 16, null) : ((String) charSequence).indexOf(str, i10);
    }

    /* JADX INFO: renamed from: i1 */
    public static final String m93912i1(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        int iM93928s0 = m93928s0(str, str2, 0, false, 6, null);
        return iM93928s0 == -1 ? str3 : str.substring(0, iM93928s0);
    }

    /* JADX INFO: renamed from: j0 */
    public static final int m93913j0(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11) {
        C18908d c18910f = !z11 ? new C18910f(C18912h.m91892d(i10, 0), C18912h.m91896h(i11, charSequence.length())) : C18912h.m91902n(C18912h.m91896h(i10, m93907g0(charSequence)), C18912h.m91892d(i11, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iM91879e = c18910f.m91879e();
            int iM91880g = c18910f.m91880g();
            int iM91881h = c18910f.m91881h();
            if ((iM91881h <= 0 || iM91879e > iM91880g) && (iM91881h >= 0 || iM91880g > iM91879e)) {
                return -1;
            }
            int i12 = iM91879e;
            while (true) {
                String str = (String) charSequence2;
                boolean z12 = z10;
                if (C19606c0.m93818K(str, 0, (String) charSequence, i12, str.length(), z12)) {
                    return i12;
                }
                if (i12 == iM91880g) {
                    return -1;
                }
                i12 += iM91881h;
                z10 = z12;
            }
        } else {
            boolean z13 = z10;
            int iM91879e2 = c18910f.m91879e();
            int iM91880g2 = c18910f.m91880g();
            int iM91881h2 = c18910f.m91881h();
            if ((iM91881h2 <= 0 || iM91879e2 > iM91880g2) && (iM91881h2 >= 0 || iM91880g2 > iM91879e2)) {
                return -1;
            }
            int i13 = iM91879e2;
            while (true) {
                boolean z14 = z13;
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                z13 = z14;
                if (m93868E0(charSequence4, 0, charSequence3, i13, charSequence2.length(), z14)) {
                    return i13;
                }
                if (i13 == iM91880g2) {
                    return -1;
                }
                i13 += iM91881h2;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        }
    }

    /* JADX INFO: renamed from: j1 */
    public static /* synthetic */ String m93914j1(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return m93910h1(str, c10, str2);
    }

    /* JADX INFO: renamed from: k0 */
    public static /* synthetic */ int m93915k0(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            z11 = false;
        }
        return m93913j0(charSequence, charSequence2, i10, i11, z10, z11);
    }

    /* JADX INFO: renamed from: k1 */
    public static /* synthetic */ String m93916k1(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return m93912i1(str, str2, str3);
    }

    /* JADX INFO: renamed from: l0 */
    public static /* synthetic */ int m93917l0(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return m93909h0(charSequence, c10, i10, z10);
    }

    /* JADX INFO: renamed from: l1 */
    public static Boolean m93918l1(String str) {
        str.getClass();
        if (C15526s.m79938b(str, SpeechSynthesizer.PARAM_OPEN_UPLOG)) {
            return Boolean.TRUE;
        }
        if (C15526s.m79938b(str, SpeechSynthesizer.PARAM_CLOSE_UPLOG)) {
            return Boolean.FALSE;
        }
        return null;
    }

    /* JADX INFO: renamed from: m0 */
    public static /* synthetic */ int m93919m0(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return m93911i0(charSequence, str, i10, z10);
    }

    /* JADX INFO: renamed from: m1 */
    public static CharSequence m93920m1(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean zM93796c = C19601a.m93796c(charSequence.charAt(!z10 ? i10 : length));
            if (z10) {
                if (!zM93796c) {
                    break;
                }
                length--;
            } else if (zM93796c) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return charSequence.subSequence(i10, length + 1);
    }

    /* JADX INFO: renamed from: n0 */
    public static final int m93921n0(CharSequence charSequence, char[] cArr, int i10, boolean z10) {
        charSequence.getClass();
        cArr.getClass();
        if (!z10 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(C20796n.m97688d0(cArr), i10);
        }
        int iM91892d = C18912h.m91892d(i10, 0);
        int iM93907g0 = m93907g0(charSequence);
        if (iM91892d > iM93907g0) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(iM91892d);
            for (char c10 : cArr) {
                if (C19603b.m93800d(c10, cCharAt, z10)) {
                    return iM91892d;
                }
            }
            if (iM91892d == iM93907g0) {
                return -1;
            }
            iM91892d++;
        }
    }

    /* JADX INFO: renamed from: n1 */
    public static String m93922n1(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        cArr.getClass();
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i10 = length - 1;
            if (!C20796n.m97704z(cArr, str.charAt(length))) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i10 < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i10;
        }
        return charSequenceSubSequence.toString();
    }

    /* JADX INFO: renamed from: o0 */
    public static boolean m93923o0(CharSequence charSequence) {
        charSequence.getClass();
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (!C19601a.m93796c(charSequence.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o1 */
    public static String m93924o1(String str, char... cArr) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        cArr.getClass();
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!C20796n.m97704z(cArr, str.charAt(i10))) {
                charSequenceSubSequence = str.subSequence(i10, str.length());
                return charSequenceSubSequence.toString();
            }
        }
        charSequenceSubSequence = "";
        return charSequenceSubSequence.toString();
    }

    /* JADX INFO: renamed from: p0 */
    public static final int m93925p0(CharSequence charSequence, char c10, int i10, boolean z10) {
        charSequence.getClass();
        return (z10 || !(charSequence instanceof String)) ? m93929t0(charSequence, new char[]{c10}, i10, z10) : ((String) charSequence).lastIndexOf(c10, i10);
    }

    /* JADX INFO: renamed from: q0 */
    public static final int m93926q0(CharSequence charSequence, String str, int i10, boolean z10) {
        charSequence.getClass();
        str.getClass();
        return (z10 || !(charSequence instanceof String)) ? m93913j0(charSequence, str, i10, 0, z10, true) : ((String) charSequence).lastIndexOf(str, i10);
    }

    /* JADX INFO: renamed from: r0 */
    public static /* synthetic */ int m93927r0(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = m93907g0(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return m93925p0(charSequence, c10, i10, z10);
    }

    /* JADX INFO: renamed from: s0 */
    public static /* synthetic */ int m93928s0(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = m93907g0(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return m93926q0(charSequence, str, i10, z10);
    }

    /* JADX INFO: renamed from: t0 */
    public static final int m93929t0(CharSequence charSequence, char[] cArr, int i10, boolean z10) {
        charSequence.getClass();
        cArr.getClass();
        if (!z10 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(C20796n.m97688d0(cArr), i10);
        }
        for (int iM91896h = C18912h.m91896h(i10, m93907g0(charSequence)); -1 < iM91896h; iM91896h--) {
            char cCharAt = charSequence.charAt(iM91896h);
            for (char c10 : cArr) {
                if (C19603b.m93800d(c10, cCharAt, z10)) {
                    return iM91896h;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: u0 */
    public static final InterfaceC19125i<String> m93930u0(CharSequence charSequence) {
        charSequence.getClass();
        return new a(charSequence);
    }

    /* JADX INFO: renamed from: v0 */
    public static List<String> m93931v0(CharSequence charSequence) {
        charSequence.getClass();
        return C19138v.m92601I(m93930u0(charSequence));
    }

    /* JADX INFO: renamed from: w0 */
    public static final CharSequence m93932w0(CharSequence charSequence, int i10, char c10) {
        charSequence.getClass();
        if (i10 < 0) {
            C11843d0.m64994a("Desired length ", i10, " is less than zero.");
            return null;
        }
        if (i10 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb2 = new StringBuilder(i10);
        int length = i10 - charSequence.length();
        int i11 = 1;
        if (1 <= length) {
            while (true) {
                sb2.append(c10);
                if (i11 == length) {
                    break;
                }
                i11++;
            }
        }
        sb2.append(charSequence);
        return sb2;
    }

    /* JADX INFO: renamed from: x0 */
    public static String m93933x0(String str, int i10, char c10) {
        str.getClass();
        return m93932w0(str, i10, c10).toString();
    }

    /* JADX INFO: renamed from: y0 */
    public static final InterfaceC19125i<C18910f> m93934y0(CharSequence charSequence, final char[] cArr, int i10, final boolean z10, int i11) {
        m93874K0(i11);
        return new C19607d(charSequence, i10, i11, new InterfaceC16571p() { // from class: vo.e0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C19614g0.m93866C0(cArr, z10, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    /* JADX INFO: renamed from: z0 */
    public static final InterfaceC19125i<C18910f> m93935z0(CharSequence charSequence, String[] strArr, int i10, final boolean z10, int i11) {
        m93874K0(i11);
        final List listM97616c = C20792l.m97616c(strArr);
        return new C19607d(charSequence, i10, i11, new InterfaceC16571p() { // from class: vo.f0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C19614g0.m93867D0(listM97616c, z10, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }
}
