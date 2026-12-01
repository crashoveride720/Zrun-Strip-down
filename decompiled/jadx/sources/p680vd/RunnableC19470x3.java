package p680vd;

import ae.C0195o;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: renamed from: vd.x3 */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC19470x3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BinderC19476y3 f97911a;

    public RunnableC19470x3(BinderC19476y3 binderC19476y3) {
        Objects.requireNonNull(binderC19476y3);
        this.f97911a = binderC19476y3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC19482z3 binderC19482z3 = this.f97911a.f97914a;
        if (binderC19482z3.m93635b6() != null) {
            try {
                binderC19482z3.m93635b6().mo48519b(1);
            } catch (RemoteException e10) {
                C0195o.m908g("Could not notify onAdFailedToLoad event.", e10);
            }
        }
    }
}
