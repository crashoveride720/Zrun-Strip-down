package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class cq5 {

    /* JADX INFO: renamed from: a */
    public final String f45454a;

    /* JADX INFO: renamed from: b */
    public int f45455b;

    /* JADX INFO: renamed from: c */
    public long f45456c;

    /* JADX INFO: renamed from: d */
    public iy5 f45457d;

    /* JADX INFO: renamed from: e */
    public boolean f45458e;

    /* JADX INFO: renamed from: f */
    public boolean f45459f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ dq5 f45460g;

    public cq5(dq5 dq5Var, String str, int i10, iy5 iy5Var) {
        Objects.requireNonNull(dq5Var);
        this.f45460g = dq5Var;
        this.f45454a = str;
        this.f45455b = i10;
        this.f45456c = iy5Var == null ? -1L : iy5Var.f50143d;
        if (iy5Var == null || !iy5Var.m50982b()) {
            return;
        }
        this.f45457d = iy5Var;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m47886a(AbstractC9653xv abstractC9653xv, AbstractC9653xv abstractC9653xv2) {
        int i10 = this.f45455b;
        if (i10 < abstractC9653xv.mo47985a()) {
            dq5 dq5Var = this.f45460g;
            abstractC9653xv.mo47403b(i10, dq5Var.m48326i(), 0L);
            int i11 = dq5Var.m48326i().f59365m;
            while (true) {
                if (i11 > dq5Var.m48326i().f59366n) {
                    i10 = -1;
                    break;
                }
                int iMo47405e = abstractC9653xv2.mo47405e(abstractC9653xv.mo47406f(i11));
                if (iMo47405e != -1) {
                    i10 = abstractC9653xv2.mo47404d(iMo47405e, dq5Var.m48327j(), false).f58076c;
                    break;
                }
                i11++;
            }
        } else if (i10 >= abstractC9653xv2.mo47985a()) {
            i10 = -1;
            break;
        }
        this.f45455b = i10;
        if (i10 == -1) {
            return false;
        }
        iy5 iy5Var = this.f45457d;
        return iy5Var == null || abstractC9653xv2.mo47405e(iy5Var.f50140a) != -1;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m47887b(int i10, iy5 iy5Var) {
        if (iy5Var != null) {
            long j10 = iy5Var.f50143d;
            if (j10 != -1) {
                iy5 iy5Var2 = this.f45457d;
                if (iy5Var2 == null) {
                    return !iy5Var.m50982b() && j10 == this.f45456c;
                }
                return j10 == iy5Var2.f50143d && iy5Var.f50141b == iy5Var2.f50141b && iy5Var.f50142c == iy5Var2.f50142c;
            }
        }
        return i10 == this.f45455b;
    }

    /* JADX INFO: renamed from: c */
    public final void m47888c(int i10, iy5 iy5Var) {
        if (this.f45456c == -1 && i10 == this.f45455b && iy5Var != null) {
            dq5 dq5Var = this.f45460g;
            long j10 = iy5Var.f50143d;
            if (j10 >= dq5Var.m48325h()) {
                this.f45456c = j10;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m47889d(vn5 vn5Var) {
        iy5 iy5Var = vn5Var.f58661d;
        if (iy5Var == null) {
            return this.f45455b != vn5Var.f58660c;
        }
        long j10 = this.f45456c;
        if (j10 == -1) {
            return false;
        }
        long j11 = iy5Var.f50143d;
        if (j11 > j10) {
            return true;
        }
        if (this.f45457d == null) {
            return false;
        }
        AbstractC9653xv abstractC9653xv = vn5Var.f58659b;
        int iMo47405e = abstractC9653xv.mo47405e(iy5Var.f50140a);
        int iMo47405e2 = abstractC9653xv.mo47405e(this.f45457d.f50140a);
        iy5 iy5Var2 = this.f45457d;
        if (j11 < iy5Var2.f50143d || iMo47405e < iMo47405e2) {
            return false;
        }
        if (iMo47405e > iMo47405e2) {
            return true;
        }
        if (!iy5Var.m50982b()) {
            int i10 = iy5Var.f50144e;
            return i10 == -1 || i10 > iy5Var2.f50141b;
        }
        int i11 = iy5Var.f50141b;
        int i12 = iy5Var.f50142c;
        int i13 = iy5Var2.f50141b;
        if (i11 <= i13) {
            return i11 == i13 && i12 > iy5Var2.f50142c;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String m47890e() {
        return this.f45454a;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int m47891f() {
        return this.f45455b;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ long m47892g() {
        return this.f45456c;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ iy5 m47893h() {
        return this.f45457d;
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ boolean m47894i() {
        return this.f45458e;
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ void m47895j(boolean z10) {
        this.f45458e = true;
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean m47896k() {
        return this.f45459f;
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ void m47897l(boolean z10) {
        this.f45459f = true;
    }
}
