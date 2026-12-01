package p781zd;

import p657ud.C19070s;

/* JADX INFO: renamed from: zd.v0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21210v0 {

    /* JADX INFO: renamed from: a */
    public long f102929a;

    /* JADX INFO: renamed from: b */
    public long f102930b = Long.MIN_VALUE;

    /* JADX INFO: renamed from: c */
    public final Object f102931c = new Object();

    public C21210v0(long j10) {
        this.f102929a = j10;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m99007a() {
        synchronized (this.f102931c) {
            try {
                long jMo89627a = C19070s.m92449o().mo89627a();
                if (this.f102930b + this.f102929a > jMo89627a) {
                    return false;
                }
                this.f102930b = jMo89627a;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m99008b(long j10) {
        synchronized (this.f102931c) {
            this.f102929a = j10;
        }
    }
}
