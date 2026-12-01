package p456ld;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: renamed from: ld.g0 */
/* JADX INFO: loaded from: classes3.dex */
public class C15691g0 implements InterfaceC15684d {
    @Override // p456ld.InterfaceC15684d
    /* JADX INFO: renamed from: a */
    public long mo80480a() {
        return SystemClock.elapsedRealtime();
    }

    @Override // p456ld.InterfaceC15684d
    /* JADX INFO: renamed from: c */
    public long mo80481c() {
        return SystemClock.uptimeMillis();
    }

    @Override // p456ld.InterfaceC15684d
    /* JADX INFO: renamed from: d */
    public InterfaceC15706o mo80482d(Looper looper, Handler.Callback callback) {
        return new C15693h0(new Handler(looper, callback));
    }

    @Override // p456ld.InterfaceC15684d
    /* JADX INFO: renamed from: e */
    public void mo80483e() {
    }
}
