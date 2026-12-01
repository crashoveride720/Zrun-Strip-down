package p516oe;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.C8646c;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.concurrent.atomic.AtomicReference;
import p629t0.C18570g;
import ye.HandlerC20663f;

/* JADX INFO: renamed from: oe.c1 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractDialogInterfaceOnCancelListenerC16782c1 extends C16792g implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: b */
    public volatile boolean f87099b;

    /* JADX INFO: renamed from: c */
    public final AtomicReference<C16835z0> f87100c;

    /* JADX INFO: renamed from: d */
    public final Handler f87101d;

    /* JADX INFO: renamed from: e */
    public final C8646c f87102e;

    @VisibleForTesting
    public AbstractDialogInterfaceOnCancelListenerC16782c1(InterfaceC16795h interfaceC16795h, C8646c c8646c) {
        super(interfaceC16795h);
        this.f87100c = new AtomicReference<>(null);
        this.f87101d = new HandlerC20663f(Looper.getMainLooper());
        this.f87102e = c8646c;
    }

    /* JADX INFO: renamed from: p */
    public static final int m84015p(C16835z0 c16835z0) {
        if (c16835z0 == null) {
            return -1;
        }
        return c16835z0.m84136a();
    }

    @Override // p516oe.C16792g
    /* JADX INFO: renamed from: e */
    public final void mo84018e(int i10, int i11, Intent intent) {
        C16835z0 c16835z0 = this.f87100c.get();
        if (i10 != 1) {
            if (i10 == 2) {
                int iMo45648g = this.f87102e.mo45648g(m84074b());
                if (iMo45648g == 0) {
                    m84026o();
                    return;
                } else {
                    if (c16835z0 == null) {
                        return;
                    }
                    if (c16835z0.m84137b().getErrorCode() == 18 && iMo45648g == 18) {
                        return;
                    }
                }
            }
        } else if (i11 == -1) {
            m84026o();
            return;
        } else if (i11 == 0) {
            if (c16835z0 == null) {
                return;
            }
            m84023l(new ConnectionResult(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, c16835z0.m84137b().toString()), m84015p(c16835z0));
            return;
        }
        if (c16835z0 != null) {
            m84023l(c16835z0.m84137b(), c16835z0.m84136a());
        }
    }

    @Override // p516oe.C16792g
    /* JADX INFO: renamed from: f */
    public final void mo84019f(Bundle bundle) {
        super.mo84019f(bundle);
        if (bundle != null) {
            this.f87100c.set(bundle.getBoolean("resolving_error", false) ? new C16835z0(new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // p516oe.C16792g
    /* JADX INFO: renamed from: i */
    public final void mo84020i(Bundle bundle) {
        super.mo84020i(bundle);
        C16835z0 c16835z0 = this.f87100c.get();
        if (c16835z0 == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", c16835z0.m84136a());
        bundle.putInt("failed_status", c16835z0.m84137b().getErrorCode());
        bundle.putParcelable("failed_resolution", c16835z0.m84137b().getResolution());
    }

    @Override // p516oe.C16792g
    /* JADX INFO: renamed from: j */
    public void mo84021j() {
        super.mo84021j();
        this.f87099b = true;
    }

    @Override // p516oe.C16792g
    /* JADX INFO: renamed from: k */
    public void mo84022k() {
        super.mo84022k();
        this.f87099b = false;
    }

    /* JADX INFO: renamed from: l */
    public final void m84023l(ConnectionResult connectionResult, int i10) {
        this.f87100c.set(null);
        mo84024m(connectionResult, i10);
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo84024m(ConnectionResult connectionResult, int i10);

    /* JADX INFO: renamed from: n */
    public abstract void mo84025n();

    /* JADX INFO: renamed from: o */
    public final void m84026o() {
        this.f87100c.set(null);
        mo84025n();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        m84023l(new ConnectionResult(13, null), m84015p(this.f87100c.get()));
    }

    /* JADX INFO: renamed from: s */
    public final void m84027s(ConnectionResult connectionResult, int i10) {
        C16835z0 c16835z0 = new C16835z0(connectionResult, i10);
        if (C18570g.m89983a(this.f87100c, null, c16835z0)) {
            this.f87101d.post(new RunnableC16779b1(this, c16835z0));
        }
    }
}
