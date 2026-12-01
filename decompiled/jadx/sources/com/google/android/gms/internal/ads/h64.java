package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class h64 {

    /* JADX INFO: renamed from: a */
    public final boolean f49122a;

    /* JADX WARN: Code duplicated, block: B:12:0x004a  */
    public h64(ma4 ma4Var, k94 k94Var) throws j84 {
        int i10 = k94Var.f51251a;
        boolean z10 = false;
        g64.m49630a(i10 == 6 || i10 == 3);
        int iMin = Math.min(4, k94Var.f51252b.remaining());
        byte[] bArr = new byte[iMin];
        k94Var.f51252b.asReadOnlyBuffer().get(bArr);
        gl2 gl2Var = new gl2(bArr, iMin);
        mb4.m52765c(ma4Var.f52511a);
        if (!gl2Var.m49765i()) {
            int iM49766j = gl2Var.m49766j(2);
            boolean zM49765i = gl2Var.m49765i();
            mb4.m52765c(ma4Var.f52512b);
            if (zM49765i) {
                boolean zM49765i2 = (iM49766j == 3 || iM49766j == 0) ? true : gl2Var.m49765i();
                gl2Var.m49763g();
                mb4.m52765c(!ma4Var.f52514d);
                if (gl2Var.m49765i()) {
                    mb4.m52765c(!ma4Var.f52515e);
                    gl2Var.m49763g();
                }
                mb4.m52765c(ma4Var.f52513c);
                if (iM49766j != 3) {
                    gl2Var.m49763g();
                }
                gl2Var.m49764h(ma4Var.f52516f);
                if (iM49766j != 2 && iM49766j != 0 && !zM49765i2) {
                    gl2Var.m49764h(3);
                }
                if (iM49766j == 3 || iM49766j == 0 || gl2Var.m49766j(8) != 0) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
        }
        this.f49122a = z10;
    }

    /* JADX INFO: renamed from: b */
    public static h64 m50183b(ma4 ma4Var, k94 k94Var) {
        try {
            return new h64(ma4Var, k94Var);
        } catch (j84 unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m50184a() {
        return this.f49122a;
    }
}
