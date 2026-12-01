package p022b0;

import android.os.SystemClock;
import p742y.C20295f1;
import p742y.C20351w;
import p742y.InterfaceC20341s1;

/* JADX INFO: renamed from: b0.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1376i0 implements InterfaceC20341s1.b {

    /* JADX INFO: renamed from: a */
    public final int f6345a;

    /* JADX INFO: renamed from: b */
    public final int f6346b;

    /* JADX INFO: renamed from: c */
    public final long f6347c;

    /* JADX INFO: renamed from: d */
    public final Throwable f6348d;

    public C1376i0(long j10, int i10, Throwable th2) {
        this.f6347c = SystemClock.elapsedRealtime() - j10;
        this.f6346b = i10;
        if (th2 instanceof C1404p0.b) {
            this.f6345a = 2;
            this.f6348d = th2;
            return;
        }
        if (!(th2 instanceof C20295f1)) {
            this.f6345a = 0;
            this.f6348d = th2;
            return;
        }
        Throwable cause = th2.getCause();
        th2 = cause != null ? cause : th2;
        this.f6348d = th2;
        if (th2 instanceof C20351w) {
            this.f6345a = 2;
        } else if (th2 instanceof IllegalArgumentException) {
            this.f6345a = 1;
        } else {
            this.f6345a = 0;
        }
    }

    @Override // p742y.InterfaceC20341s1.b
    /* JADX INFO: renamed from: a */
    public long mo7337a() {
        return this.f6347c;
    }

    @Override // p742y.InterfaceC20341s1.b
    public Throwable getCause() {
        return this.f6348d;
    }

    @Override // p742y.InterfaceC20341s1.b
    public int getStatus() {
        return this.f6345a;
    }
}
