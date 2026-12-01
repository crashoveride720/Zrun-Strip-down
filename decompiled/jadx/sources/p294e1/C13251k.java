package p294e1;

import p023b1.C1450d;

/* JADX INFO: renamed from: e1.k */
/* JADX INFO: loaded from: classes.dex */
public class C13251k {

    /* JADX INFO: renamed from: a */
    public static boolean[] f74639a = new boolean[3];

    /* JADX INFO: renamed from: a */
    public static void m71293a(C13246f c13246f, C1450d c1450d, C13245e c13245e) {
        c13245e.f74535t = -1;
        c13245e.f74537u = -1;
        C13245e.b bVar = c13246f.f74500b0[0];
        C13245e.b bVar2 = C13245e.b.WRAP_CONTENT;
        if (bVar != bVar2 && c13245e.f74500b0[0] == C13245e.b.MATCH_PARENT) {
            int i10 = c13245e.f74483Q.f74437g;
            int iM71116Y = c13246f.m71116Y() - c13245e.f74487S.f74437g;
            C13244d c13244d = c13245e.f74483Q;
            c13244d.f74439i = c1450d.m7710q(c13244d);
            C13244d c13244d2 = c13245e.f74487S;
            c13244d2.f74439i = c1450d.m7710q(c13244d2);
            c1450d.m7699f(c13245e.f74483Q.f74439i, i10);
            c1450d.m7699f(c13245e.f74487S.f74439i, iM71116Y);
            c13245e.f74535t = 2;
            c13245e.m71107T0(i10, iM71116Y);
        }
        if (c13246f.f74500b0[1] == bVar2 || c13245e.f74500b0[1] != C13245e.b.MATCH_PARENT) {
            return;
        }
        int i11 = c13245e.f74485R.f74437g;
        int iM71184z = c13246f.m71184z() - c13245e.f74489T.f74437g;
        C13244d c13244d3 = c13245e.f74485R;
        c13244d3.f74439i = c1450d.m7710q(c13244d3);
        C13244d c13244d4 = c13245e.f74489T;
        c13244d4.f74439i = c1450d.m7710q(c13244d4);
        c1450d.m7699f(c13245e.f74485R.f74439i, i11);
        c1450d.m7699f(c13245e.f74489T.f74439i, iM71184z);
        if (c13245e.f74524n0 > 0 || c13245e.m71114X() == 8) {
            C13244d c13244d5 = c13245e.f74491U;
            c13244d5.f74439i = c1450d.m7710q(c13244d5);
            c1450d.m7699f(c13245e.f74491U.f74439i, c13245e.f74524n0 + i11);
        }
        c13245e.f74537u = 2;
        c13245e.m71147k1(i11, iM71184z);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m71294b(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}
