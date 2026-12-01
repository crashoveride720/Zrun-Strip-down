package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Arrays;
import p614rp.C18246q0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.k6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9142k6 {
    /* JADX INFO: renamed from: a */
    public static C9524ue m51664a(InterfaceC8845c6 interfaceC8845c6, boolean z10, boolean z11) throws IOException {
        C9524ue c9524ueM57255a = new C9591w6().m57255a(interfaceC8845c6, !z10 ? C9556v9.f58378a : null, 0);
        if (c9524ueM57255a == null || c9524ueM57255a.m56542a() == 0) {
            return null;
        }
        return c9524ueM57255a;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m51665b(InterfaceC8845c6 interfaceC8845c6, C9105j6 c9105j6, boolean z10) throws IOException {
        interfaceC8845c6.mo47642K0();
        gl2 gl2Var = new gl2(new byte[4], 4);
        interfaceC8845c6.mo47651Y0(gl2Var.f48403a, 0, 4);
        boolean zM49765i = gl2Var.m49765i();
        int iM49766j = gl2Var.m49766j(7);
        int iM49766j2 = gl2Var.m49766j(24) + 4;
        if (iM49766j == 0) {
            byte[] bArr = new byte[38];
            interfaceC8845c6.mo47650X0(bArr, 0, 38);
            c9105j6.f50649a = new C9292o6(bArr, 4);
            return zM49765i;
        }
        C9292o6 c9292o6 = c9105j6.f50649a;
        if (c9292o6 == null) {
            C18246q0.m88765a();
            return false;
        }
        if (iM49766j == 3) {
            rq2 rq2Var = new rq2(iM49766j2);
            interfaceC8845c6.mo47650X0(rq2Var.m55239H(), 0, iM49766j2);
            c9105j6.f50649a = c9292o6.m53747e(m51666c(rq2Var));
            return zM49765i;
        }
        if (iM49766j == 4) {
            rq2 rq2Var2 = new rq2(iM49766j2);
            interfaceC8845c6.mo47650X0(rq2Var2.m55239H(), 0, iM49766j2);
            rq2Var2.m55241J(4);
            c9105j6.f50649a = new C9292o6(c9292o6.f53678a, c9292o6.f53679b, c9292o6.f53680c, c9292o6.f53681d, c9292o6.f53682e, c9292o6.f53684g, c9292o6.f53685h, c9292o6.f53687j, c9292o6.f53688k, c9292o6.m53746d(C9368q7.m54618b(Arrays.asList(jm4.m51409b(rq2Var2, false, false).f48385a))));
            return zM49765i;
        }
        if (iM49766j != 6) {
            interfaceC8845c6.mo47654c(iM49766j2);
            return zM49765i;
        }
        rq2 rq2Var3 = new rq2(iM49766j2);
        interfaceC8845c6.mo47650X0(rq2Var3.m55239H(), 0, iM49766j2);
        rq2Var3.m55241J(4);
        c9105j6.f50649a = new C9292o6(c9292o6.f53678a, c9292o6.f53679b, c9292o6.f53680c, c9292o6.f53681d, c9292o6.f53682e, c9292o6.f53684g, c9292o6.f53685h, c9292o6.f53687j, c9292o6.f53688k, c9292o6.m53746d(new C9524ue(m94.m52736s(C9108j9.m51185b(rq2Var3)))));
        return zM49765i;
    }

    /* JADX INFO: renamed from: c */
    public static C9255n6 m51666c(rq2 rq2Var) {
        rq2Var.m55241J(1);
        int iM55254W = rq2Var.m55254W();
        long jM55237F = rq2Var.m55237F();
        long j10 = iM55254W;
        int i10 = iM55254W / 18;
        long[] jArrCopyOf = new long[i10];
        long[] jArrCopyOf2 = new long[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            long jM55260d = rq2Var.m55260d();
            if (jM55260d == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i11);
                break;
            }
            jArrCopyOf[i11] = jM55260d;
            jArrCopyOf2[i11] = rq2Var.m55260d();
            rq2Var.m55241J(2);
        }
        rq2Var.m55241J((int) ((jM55237F + j10) - ((long) rq2Var.m55237F())));
        return new C9255n6(jArrCopyOf, jArrCopyOf2);
    }
}
