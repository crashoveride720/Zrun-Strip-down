package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.v8 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9555v8 {
    /* JADX INFO: renamed from: a */
    public static boolean m56862a(InterfaceC8845c6 interfaceC8845c6, boolean z10) throws IOException {
        int i10;
        rq2 rq2Var = new rq2(16);
        boolean z11 = true;
        while (true) {
            rq2Var.m55279z(8);
            if (!interfaceC8845c6.mo47649W0(rq2Var.m55239H(), 0, 8, true)) {
                return false;
            }
            long jM55256Y = rq2Var.m55256Y();
            int iM55258b = rq2Var.m55258b();
            if (jM55256Y != 1) {
                i10 = 8;
            } else {
                if (!interfaceC8845c6.mo47649W0(rq2Var.m55239H(), 8, 8, true)) {
                    return false;
                }
                rq2Var.m55236E(16);
                jM55256Y = rq2Var.m55266j();
                i10 = 16;
            }
            long j10 = i10;
            if (jM55256Y < j10) {
                return false;
            }
            int i11 = (int) (jM55256Y - j10);
            if (z11) {
                if (iM55258b != 1718909296 || i11 < 8) {
                    return false;
                }
                rq2Var.m55279z(4);
                interfaceC8845c6.mo47651Y0(rq2Var.m55239H(), 0, 4);
                if (rq2Var.m55258b() != 1751476579) {
                    return false;
                }
                if (!z10) {
                    return true;
                }
                interfaceC8845c6.mo47646S0(i11 - 4);
            } else {
                if (iM55258b == 1836086884) {
                    return true;
                }
                if (i11 != 0) {
                    interfaceC8845c6.mo47646S0(i11);
                }
            }
            z11 = false;
        }
    }
}
