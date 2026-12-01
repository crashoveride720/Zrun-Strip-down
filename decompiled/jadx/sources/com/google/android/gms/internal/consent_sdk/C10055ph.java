package com.google.android.gms.internal.consent_sdk;

import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.ph */
/* JADX INFO: loaded from: classes4.dex */
public final class C10055ph {

    /* JADX INFO: renamed from: a */
    public static final AbstractC9793ci f62020a;

    static {
        int i10 = C9992me.f61934a;
        f62020a = new C9835ei();
    }

    /* JADX INFO: renamed from: A */
    public static void m59253A(int i10, List list, InterfaceC10056pi interfaceC10056pi, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC10056pi.mo59090s(i10, list, z10);
    }

    /* JADX INFO: renamed from: B */
    public static void m59254B(int i10, List list, InterfaceC10056pi interfaceC10056pi, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC10056pi.mo59074c(i10, list, z10);
    }

    /* JADX INFO: renamed from: C */
    public static void m59255C(int i10, List list, InterfaceC10056pi interfaceC10056pi, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC10056pi.mo59078g(i10, list, z10);
    }

    /* JADX INFO: renamed from: D */
    public static void m59256D(int i10, List list, InterfaceC10056pi interfaceC10056pi, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC10056pi.mo59093v(i10, list, z10);
    }

    /* JADX INFO: renamed from: E */
    public static void m59257E(int i10, List list, InterfaceC10056pi interfaceC10056pi, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC10056pi.mo59081j(i10, list, z10);
    }

    /* JADX INFO: renamed from: a */
    public static void m59258a(int i10, List list, InterfaceC10056pi interfaceC10056pi, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC10056pi.mo59063B(i10, list, z10);
    }

    /* JADX INFO: renamed from: b */
    public static void m59259b(int i10, List list, InterfaceC10056pi interfaceC10056pi, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC10056pi.mo59067F(i10, list, z10);
    }

    /* JADX INFO: renamed from: c */
    public static void m59260c(int i10, List list, InterfaceC10056pi interfaceC10056pi, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC10056pi.mo59095x(i10, list, z10);
    }

    /* JADX INFO: renamed from: d */
    public static void m59261d(int i10, List list, InterfaceC10056pi interfaceC10056pi, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC10056pi.mo59084m(i10, list, z10);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m59262e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    @Deprecated
    /* JADX INFO: renamed from: f */
    public static int m59263f(int i10, InterfaceC9792ch interfaceC9792ch, InterfaceC10015nh interfaceC10015nh) {
        int iM59001d = AbstractC9853ff.m59001d(i10 << 3);
        return iM59001d + iM59001d + ((AbstractC9952ke) interfaceC9792ch).mo59175c(interfaceC10015nh);
    }

    /* JADX INFO: renamed from: g */
    public static int m59264g(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C10253zf)) {
            int iM59002e = 0;
            while (i10 < size) {
                iM59002e += AbstractC9853ff.m59002e(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iM59002e;
        }
        C10253zf c10253zf = (C10253zf) list;
        int iM59002e2 = 0;
        while (i10 < size) {
            iM59002e2 += AbstractC9853ff.m59002e(c10253zf.m59502g(i10));
            i10++;
        }
        return iM59002e2;
    }

    /* JADX INFO: renamed from: h */
    public static int m59265h(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC9853ff.m59001d(i10 << 3) + 4);
    }

    /* JADX INFO: renamed from: i */
    public static int m59266i(List list) {
        return list.size() * 4;
    }

    /* JADX INFO: renamed from: j */
    public static int m59267j(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC9853ff.m59001d(i10 << 3) + 8);
    }

    /* JADX INFO: renamed from: k */
    public static int m59268k(List list) {
        return list.size() * 8;
    }

    /* JADX INFO: renamed from: l */
    public static int m59269l(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C10253zf)) {
            int iM59002e = 0;
            while (i10 < size) {
                iM59002e += AbstractC9853ff.m59002e(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iM59002e;
        }
        C10253zf c10253zf = (C10253zf) list;
        int iM59002e2 = 0;
        while (i10 < size) {
            iM59002e2 += AbstractC9853ff.m59002e(c10253zf.m59502g(i10));
            i10++;
        }
        return iM59002e2;
    }

    /* JADX INFO: renamed from: m */
    public static int m59270m(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C10074qg)) {
            int iM59002e = 0;
            while (i10 < size) {
                iM59002e += AbstractC9853ff.m59002e(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iM59002e;
        }
        C10074qg c10074qg = (C10074qg) list;
        int iM59002e2 = 0;
        while (i10 < size) {
            iM59002e2 += AbstractC9853ff.m59002e(c10074qg.m59298g(i10));
            i10++;
        }
        return iM59002e2;
    }

    /* JADX INFO: renamed from: n */
    public static int m59271n(int i10, Object obj, InterfaceC10015nh interfaceC10015nh) {
        int iM59001d;
        int iMo59175c;
        int iM59001d2;
        int i11 = i10 << 3;
        if (obj instanceof C9994mg) {
            iM59001d = AbstractC9853ff.m59001d(i11);
            iMo59175c = ((C9994mg) obj).m59199a();
            iM59001d2 = AbstractC9853ff.m59001d(iMo59175c);
        } else {
            iM59001d = AbstractC9853ff.m59001d(i11);
            iMo59175c = ((AbstractC9952ke) obj).mo59175c(interfaceC10015nh);
            iM59001d2 = AbstractC9853ff.m59001d(iMo59175c);
        }
        return iM59001d + iM59001d2 + iMo59175c;
    }

    /* JADX INFO: renamed from: o */
    public static int m59272o(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C10253zf)) {
            int iM59001d = 0;
            while (i10 < size) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                iM59001d += AbstractC9853ff.m59001d((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i10++;
            }
            return iM59001d;
        }
        C10253zf c10253zf = (C10253zf) list;
        int iM59001d2 = 0;
        while (i10 < size) {
            int iM59502g = c10253zf.m59502g(i10);
            iM59001d2 += AbstractC9853ff.m59001d((iM59502g >> 31) ^ (iM59502g + iM59502g));
            i10++;
        }
        return iM59001d2;
    }

    /* JADX INFO: renamed from: p */
    public static int m59273p(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C10074qg)) {
            int iM59002e = 0;
            while (i10 < size) {
                long jLongValue = ((Long) list.get(i10)).longValue();
                iM59002e += AbstractC9853ff.m59002e((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i10++;
            }
            return iM59002e;
        }
        C10074qg c10074qg = (C10074qg) list;
        int iM59002e2 = 0;
        while (i10 < size) {
            long jM59298g = c10074qg.m59298g(i10);
            iM59002e2 += AbstractC9853ff.m59002e((jM59298g >> 63) ^ (jM59298g + jM59298g));
            i10++;
        }
        return iM59002e2;
    }

    /* JADX INFO: renamed from: q */
    public static int m59274q(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C10253zf)) {
            int iM59001d = 0;
            while (i10 < size) {
                iM59001d += AbstractC9853ff.m59001d(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iM59001d;
        }
        C10253zf c10253zf = (C10253zf) list;
        int iM59001d2 = 0;
        while (i10 < size) {
            iM59001d2 += AbstractC9853ff.m59001d(c10253zf.m59502g(i10));
            i10++;
        }
        return iM59001d2;
    }

    /* JADX INFO: renamed from: r */
    public static int m59275r(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C10074qg)) {
            int iM59002e = 0;
            while (i10 < size) {
                iM59002e += AbstractC9853ff.m59002e(((Long) list.get(i10)).longValue());
                i10++;
            }
            return iM59002e;
        }
        C10074qg c10074qg = (C10074qg) list;
        int iM59002e2 = 0;
        while (i10 < size) {
            iM59002e2 += AbstractC9853ff.m59002e(c10074qg.m59298g(i10));
            i10++;
        }
        return iM59002e2;
    }

    /* JADX INFO: renamed from: s */
    public static AbstractC9793ci m59276s() {
        return f62020a;
    }

    /* JADX INFO: renamed from: t */
    public static void m59277t(AbstractC10013nf abstractC10013nf, Object obj, Object obj2) {
        if (((AbstractC10193wf) obj2).zzb.f62044a.isEmpty()) {
            return;
        }
        throw null;
    }

    /* JADX INFO: renamed from: u */
    public static void m59278u(AbstractC9793ci abstractC9793ci, Object obj, Object obj2) {
        AbstractC10233yf abstractC10233yf = (AbstractC10233yf) obj;
        C9814di c9814diM58961e = abstractC10233yf.zzc;
        C9814di c9814di = ((AbstractC10233yf) obj2).zzc;
        if (!C9814di.m58960c().equals(c9814di)) {
            if (C9814di.m58960c().equals(c9814diM58961e)) {
                c9814diM58961e = C9814di.m58961e(c9814diM58961e, c9814di);
            } else {
                c9814diM58961e.m58964d(c9814di);
            }
        }
        abstractC10233yf.zzc = c9814diM58961e;
    }

    /* JADX INFO: renamed from: v */
    public static void m59279v(int i10, List list, InterfaceC10056pi interfaceC10056pi, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC10056pi.mo59079h(i10, list, z10);
    }

    /* JADX INFO: renamed from: w */
    public static void m59280w(int i10, List list, InterfaceC10056pi interfaceC10056pi, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC10056pi.mo59068G(i10, list, z10);
    }

    /* JADX INFO: renamed from: x */
    public static void m59281x(int i10, List list, InterfaceC10056pi interfaceC10056pi, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC10056pi.mo59092u(i10, list, z10);
    }

    /* JADX INFO: renamed from: y */
    public static void m59282y(int i10, List list, InterfaceC10056pi interfaceC10056pi, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC10056pi.mo59062A(i10, list, z10);
    }

    /* JADX INFO: renamed from: z */
    public static void m59283z(int i10, List list, InterfaceC10056pi interfaceC10056pi, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        interfaceC10056pi.mo59085n(i10, list, z10);
    }
}
