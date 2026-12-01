package p756yd;

import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import java.util.concurrent.Callable;
import p657ud.C19070s;

/* JADX INFO: renamed from: yd.b0 */
/* JADX INFO: loaded from: classes3.dex */
public final class CallableC20624b0 implements Callable {

    /* JADX INFO: renamed from: a */
    public final long f101463a;

    public CallableC20624b0(long j10) {
        this.f101463a = j10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        if (AdOverlayInfoParcel.zzz.remove(Long.valueOf(this.f101463a)) == null) {
            return null;
        }
        C19070s.m92446l().m57511l(new Exception("Key was non-null in AdOverlayObjectsCleanupTask"), "AdOverlayObjectsCleanupTask");
        return null;
    }
}
