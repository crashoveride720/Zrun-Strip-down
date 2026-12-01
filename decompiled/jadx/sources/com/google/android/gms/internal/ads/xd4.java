package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class xd4 extends vd4 {
    public /* synthetic */ xd4(byte[] bArr) {
        super(null);
    }

    @Override // com.google.android.gms.internal.ads.vd4
    /* JADX INFO: renamed from: a */
    public final void mo56935a(ae4 ae4Var, Thread thread) {
        ae4Var.f42721a = thread;
    }

    @Override // com.google.android.gms.internal.ads.vd4
    /* JADX INFO: renamed from: b */
    public final void mo56936b(ae4 ae4Var, ae4 ae4Var2) {
        ae4Var.f42722b = ae4Var2;
    }

    @Override // com.google.android.gms.internal.ads.vd4
    /* JADX INFO: renamed from: c */
    public final boolean mo56937c(be4 be4Var, ae4 ae4Var, ae4 ae4Var2) {
        synchronized (be4Var) {
            try {
                if (be4Var.f44424c != ae4Var) {
                    return false;
                }
                be4Var.f44424c = ae4Var2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.vd4
    /* JADX INFO: renamed from: d */
    public final boolean mo56938d(be4 be4Var, qd4 qd4Var, qd4 qd4Var2) {
        synchronized (be4Var) {
            try {
                if (be4Var.f44423b != qd4Var) {
                    return false;
                }
                be4Var.f44423b = qd4Var2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.vd4
    /* JADX INFO: renamed from: e */
    public final ae4 mo56939e(be4 be4Var, ae4 ae4Var) {
        ae4 ae4Var2;
        synchronized (be4Var) {
            try {
                ae4Var2 = be4Var.f44424c;
                if (ae4Var2 != ae4Var) {
                    be4Var.f44424c = ae4Var;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return ae4Var2;
    }

    @Override // com.google.android.gms.internal.ads.vd4
    /* JADX INFO: renamed from: f */
    public final qd4 mo56940f(be4 be4Var, qd4 qd4Var) {
        qd4 qd4Var2;
        synchronized (be4Var) {
            try {
                qd4Var2 = be4Var.f44423b;
                if (qd4Var2 != qd4Var) {
                    be4Var.f44423b = qd4Var;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return qd4Var2;
    }

    @Override // com.google.android.gms.internal.ads.vd4
    /* JADX INFO: renamed from: g */
    public final boolean mo56941g(be4 be4Var, Object obj, Object obj2) {
        synchronized (be4Var) {
            try {
                if (be4Var.f44422a != obj) {
                    return false;
                }
                be4Var.f44422a = obj2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
