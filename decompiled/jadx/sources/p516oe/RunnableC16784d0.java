package p516oe;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: renamed from: oe.d0 */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC16784d0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ConnectionResult f87103a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C16787e0 f87104b;

    public RunnableC16784d0(C16787e0 c16787e0, ConnectionResult connectionResult) {
        this.f87104b = c16787e0;
        this.f87103a = connectionResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16787e0 c16787e0 = this.f87104b;
        C16775a0 c16775a0 = (C16775a0) c16787e0.f87131f.f87120l.get(c16787e0.f87127b);
        if (c16775a0 == null) {
            return;
        }
        if (!this.f87103a.isSuccess()) {
            c16775a0.m83973E(this.f87103a, null);
            return;
        }
        this.f87104b.f87130e = true;
        boolean zMo45609d = this.f87104b.f87126a.mo45609d();
        C16787e0 c16787e1 = this.f87104b;
        if (zMo45609d) {
            c16787e1.m84066h();
            return;
        }
        try {
            c16787e1.f87126a.m45611f(null, c16787e1.f87126a.mo45610e());
        } catch (SecurityException e10) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e10);
            this.f87104b.f87126a.disconnect("Failed to get service from broker.");
            c16775a0.m83973E(new ConnectionResult(10), null);
        }
    }
}
