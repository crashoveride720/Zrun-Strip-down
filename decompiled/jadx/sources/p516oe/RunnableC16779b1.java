package p516oe;

import android.app.Dialog;
import android.app.PendingIntent;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.internal.C8690k;

/* JADX INFO: renamed from: oe.b1 */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC16779b1 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final C16835z0 f87090a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractDialogInterfaceOnCancelListenerC16782c1 f87091b;

    public RunnableC16779b1(AbstractDialogInterfaceOnCancelListenerC16782c1 abstractDialogInterfaceOnCancelListenerC16782c1, C16835z0 c16835z0) {
        this.f87091b = abstractDialogInterfaceOnCancelListenerC16782c1;
        this.f87090a = c16835z0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f87091b.f87099b) {
            ConnectionResult connectionResultM84137b = this.f87090a.m84137b();
            boolean zHasResolution = connectionResultM84137b.hasResolution();
            AbstractDialogInterfaceOnCancelListenerC16782c1 abstractDialogInterfaceOnCancelListenerC16782c1 = this.f87091b;
            if (zHasResolution) {
                abstractDialogInterfaceOnCancelListenerC16782c1.f87135a.startActivityForResult(GoogleApiActivity.m45599a(abstractDialogInterfaceOnCancelListenerC16782c1.m84074b(), (PendingIntent) C8690k.m45797i(connectionResultM84137b.getResolution()), this.f87090a.m84136a(), false), 1);
                return;
            }
            if (abstractDialogInterfaceOnCancelListenerC16782c1.f87102e.mo45645b(abstractDialogInterfaceOnCancelListenerC16782c1.m84074b(), connectionResultM84137b.getErrorCode(), null) != null) {
                AbstractDialogInterfaceOnCancelListenerC16782c1 abstractDialogInterfaceOnCancelListenerC16782c2 = this.f87091b;
                abstractDialogInterfaceOnCancelListenerC16782c2.f87102e.m45661v(abstractDialogInterfaceOnCancelListenerC16782c2.m84074b(), this.f87091b.f87135a, connectionResultM84137b.getErrorCode(), 2, this.f87091b);
                return;
            }
            int errorCode = connectionResultM84137b.getErrorCode();
            AbstractDialogInterfaceOnCancelListenerC16782c1 abstractDialogInterfaceOnCancelListenerC16782c3 = this.f87091b;
            if (errorCode != 18) {
                abstractDialogInterfaceOnCancelListenerC16782c3.m84023l(connectionResultM84137b, this.f87090a.m84136a());
                return;
            }
            Dialog dialogM45656q = abstractDialogInterfaceOnCancelListenerC16782c3.f87102e.m45656q(abstractDialogInterfaceOnCancelListenerC16782c3.m84074b(), this.f87091b);
            AbstractDialogInterfaceOnCancelListenerC16782c1 abstractDialogInterfaceOnCancelListenerC16782c4 = this.f87091b;
            abstractDialogInterfaceOnCancelListenerC16782c4.f87102e.m45657r(abstractDialogInterfaceOnCancelListenerC16782c4.m84074b().getApplicationContext(), new C16776a1(this, dialogM45656q));
        }
    }
}
