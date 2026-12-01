package p328fa;

import android.os.SystemClock;

/* JADX INFO: renamed from: fa.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C13634a {

    /* JADX INFO: renamed from: a */
    public long f76189a;

    /* JADX INFO: renamed from: b */
    public long f76190b;

    /* JADX INFO: renamed from: c */
    public long f76191c;

    /* JADX INFO: renamed from: d */
    public long f76192d;

    /* JADX INFO: renamed from: e */
    public boolean f76193e;

    /* JADX INFO: renamed from: f */
    public final long f76194f = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: a */
    public final boolean m72707a() {
        return this.f76193e;
    }

    /* JADX INFO: renamed from: b */
    public final int m72708b() {
        if (!this.f76193e) {
            long j10 = this.f76189a;
            long j11 = this.f76190b;
            if (j10 != j11) {
                if (j11 <= 0) {
                    return 0;
                }
                return (int) ((j10 * ((long) 100)) / j11);
            }
        }
        return 100;
    }

    /* JADX INFO: renamed from: c */
    public final void m72709c(long j10) {
        this.f76189a = j10;
    }

    /* JADX INFO: renamed from: d */
    public final void m72710d(boolean z10) {
        this.f76193e = z10;
    }

    /* JADX INFO: renamed from: e */
    public final void m72711e(long j10) {
        this.f76191c = j10;
    }

    /* JADX INFO: renamed from: f */
    public final void m72712f(long j10) {
        this.f76192d = j10;
    }

    /* JADX INFO: renamed from: g */
    public final void m72713g(long j10) {
        this.f76190b = j10;
    }

    public String toString() {
        return "Progress(currentByteCount=" + this.f76189a + ", totalByteCount=" + this.f76190b + ", finish=" + this.f76193e + ')';
    }
}
