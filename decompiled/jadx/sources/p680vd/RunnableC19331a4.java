package p680vd;

import ae.C0195o;
import android.os.RemoteException;
import java.util.Objects;

/* JADX INFO: renamed from: vd.a4 */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC19331a4 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BinderC19338b4 f97747a;

    public RunnableC19331a4(BinderC19338b4 binderC19338b4) {
        Objects.requireNonNull(binderC19338b4);
        this.f97747a = binderC19338b4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BinderC19338b4 binderC19338b4 = this.f97747a;
        if (binderC19338b4.m93472a6() != null) {
            try {
                binderC19338b4.m93472a6().mo48519b(1);
            } catch (RemoteException e10) {
                C0195o.m908g("Could not notify onAdFailedToLoad event.", e10);
            }
        }
    }
}
