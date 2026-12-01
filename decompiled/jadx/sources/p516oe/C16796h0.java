package p516oe;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: renamed from: oe.h0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C16796h0 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public Context f87138a;

    /* JADX INFO: renamed from: b */
    public final AbstractC16793g0 f87139b;

    public C16796h0(AbstractC16793g0 abstractC16793g0) {
        this.f87139b = abstractC16793g0;
    }

    /* JADX INFO: renamed from: a */
    public final void m84081a(Context context) {
        this.f87138a = context;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m84082b() {
        try {
            Context context = this.f87138a;
            if (context != null) {
                context.unregisterReceiver(this);
            }
            this.f87138a = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f87139b.mo84003a();
            m84082b();
        }
    }
}
