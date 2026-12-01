package com.umeng.analytics.pro;

/* JADX INFO: renamed from: com.umeng.analytics.pro.dj */
/* JADX INFO: loaded from: classes3.dex */
public class C11853dj {

    /* JADX INFO: renamed from: a */
    private static int f67343a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: a */
    public static void m65024a(AbstractC11850dg abstractC11850dg, byte b10, int i10) throws C11829cn {
        if (i10 <= 0) {
            throw new C11829cn("Maximum skip depth exceeded");
        }
        int i11 = 0;
        switch (b10) {
            case 2:
                abstractC11850dg.mo64979t();
                return;
            case 3:
                abstractC11850dg.mo64980u();
                return;
            case 4:
                abstractC11850dg.mo64984y();
                return;
            case 5:
            case 7:
            case 9:
            default:
                return;
            case 6:
                abstractC11850dg.mo64981v();
                return;
            case 8:
                abstractC11850dg.mo64982w();
                return;
            case 10:
                abstractC11850dg.mo64983x();
                return;
            case 11:
                abstractC11850dg.mo64942A();
                return;
            case 12:
                abstractC11850dg.mo64969j();
                while (true) {
                    byte b11 = abstractC11850dg.mo64971l().f67320b;
                    if (b11 == 0) {
                        abstractC11850dg.mo64970k();
                        return;
                    } else {
                        m65024a(abstractC11850dg, b11, i10 - 1);
                        abstractC11850dg.mo64972m();
                    }
                }
                break;
            case 13:
                C11847dd c11847ddMo64973n = abstractC11850dg.mo64973n();
                while (i11 < c11847ddMo64973n.f67326c) {
                    int i12 = i10 - 1;
                    m65024a(abstractC11850dg, c11847ddMo64973n.f67324a, i12);
                    m65024a(abstractC11850dg, c11847ddMo64973n.f67325b, i12);
                    i11++;
                }
                abstractC11850dg.mo64974o();
                return;
            case 14:
                C11854dk c11854dkMo64977r = abstractC11850dg.mo64977r();
                while (i11 < c11854dkMo64977r.f67345b) {
                    m65024a(abstractC11850dg, c11854dkMo64977r.f67344a, i10 - 1);
                    i11++;
                }
                abstractC11850dg.mo64978s();
                return;
            case 15:
                C11846dc c11846dcMo64975p = abstractC11850dg.mo64975p();
                while (i11 < c11846dcMo64975p.f67323b) {
                    m65024a(abstractC11850dg, c11846dcMo64975p.f67322a, i10 - 1);
                    i11++;
                }
                abstractC11850dg.mo64976q();
                return;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m65023a(AbstractC11850dg abstractC11850dg, byte b10) throws C11829cn {
        m65024a(abstractC11850dg, b10, f67343a);
    }

    /* JADX INFO: renamed from: a */
    public static void m65022a(int i10) {
        f67343a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC11852di m65021a(byte[] bArr, InterfaceC11852di interfaceC11852di) {
        if (bArr[0] > 16) {
            return new C11844da.a();
        }
        return (bArr.length <= 1 || (bArr[1] & 128) == 0) ? interfaceC11852di : new C11844da.a();
    }
}
