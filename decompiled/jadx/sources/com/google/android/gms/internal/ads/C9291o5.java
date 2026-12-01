package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.o5 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9291o5 {
    /* JADX INFO: renamed from: a */
    public static void m53731a(long j10, rq2 rq2Var, InterfaceC9293o7[] interfaceC9293o7Arr) {
        int iM55258b;
        while (true) {
            if (rq2Var.m55234C() <= 1) {
                return;
            }
            int iM53733c = m53733c(rq2Var);
            int iM53733c2 = m53733c(rq2Var);
            int iM55237F = rq2Var.m55237F() + iM53733c2;
            if (iM53733c2 == -1 || iM53733c2 > rq2Var.m55234C()) {
                t82.m56035c("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iM55237F = rq2Var.m55235D();
            } else if (iM53733c == 4 && iM53733c2 >= 8) {
                int iM55249R = rq2Var.m55249R();
                int iM55250S = rq2Var.m55250S();
                if (iM55250S == 49) {
                    iM55258b = rq2Var.m55258b();
                    iM55250S = 49;
                } else {
                    iM55258b = 0;
                }
                int iM55249R2 = rq2Var.m55249R();
                if (iM55250S == 47) {
                    rq2Var.m55241J(1);
                    iM55250S = 47;
                }
                boolean z10 = iM55249R == 181 && (iM55250S == 49 || iM55250S == 47) && iM55249R2 == 3;
                if (iM55250S == 49) {
                    z10 &= iM55258b == 1195456820;
                }
                if (z10) {
                    m53732b(j10, rq2Var, interfaceC9293o7Arr);
                }
            }
            rq2Var.m55238G(iM55237F);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m53732b(long j10, rq2 rq2Var, InterfaceC9293o7[] interfaceC9293o7Arr) {
        int iM55249R = rq2Var.m55249R();
        if ((iM55249R & 64) != 0) {
            int i10 = iM55249R & 31;
            rq2Var.m55241J(1);
            int iM55237F = rq2Var.m55237F();
            for (InterfaceC9293o7 interfaceC9293o7 : interfaceC9293o7Arr) {
                int i11 = i10 * 3;
                rq2Var.m55238G(iM55237F);
                interfaceC9293o7.mo49521a(rq2Var, i11);
                g64.m49637h(j10 != -9223372036854775807L);
                interfaceC9293o7.mo47479e(j10, 1, i11, 0, null);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m53733c(rq2 rq2Var) {
        int i10 = 0;
        while (rq2Var.m55234C() != 0) {
            int iM55249R = rq2Var.m55249R();
            i10 += iM55249R;
            if (iM55249R != 255) {
                return i10;
            }
        }
        return -1;
    }
}
