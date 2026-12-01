package p631t2;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: renamed from: t2.l0 */
/* JADX INFO: loaded from: classes.dex */
public class C18621l0 implements InterfaceC18614i {
    @Override // p631t2.InterfaceC18614i
    /* JADX INFO: renamed from: a */
    public long mo90077a() {
        return SystemClock.elapsedRealtime();
    }

    @Override // p631t2.InterfaceC18614i
    /* JADX INFO: renamed from: b */
    public long mo90078b() {
        return System.currentTimeMillis();
    }

    @Override // p631t2.InterfaceC18614i
    /* JADX INFO: renamed from: c */
    public long mo90079c() {
        return SystemClock.uptimeMillis();
    }

    @Override // p631t2.InterfaceC18614i
    /* JADX INFO: renamed from: d */
    public InterfaceC18634s mo90080d(Looper looper, Handler.Callback callback) {
        return new C18623m0(new Handler(looper, callback));
    }

    @Override // p631t2.InterfaceC18614i
    /* JADX INFO: renamed from: e */
    public void mo90081e() {
    }

    @Override // p631t2.InterfaceC18614i
    public long nanoTime() {
        return System.nanoTime();
    }
}
