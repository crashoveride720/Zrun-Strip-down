package p516oe;

import android.app.Activity;
import com.google.android.gms.common.C8646c;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.C8690k;
import com.google.android.gms.common.util.VisibleForTesting;
import p743y0.C20365c;

/* JADX INFO: renamed from: oe.r */
/* JADX INFO: loaded from: classes3.dex */
public final class C16818r extends AbstractDialogInterfaceOnCancelListenerC16782c1 {

    /* JADX INFO: renamed from: f */
    public final C20365c<C16777b<?>> f87185f;

    /* JADX INFO: renamed from: g */
    public final C16786e f87186g;

    @VisibleForTesting
    public C16818r(InterfaceC16795h interfaceC16795h, C16786e c16786e, C8646c c8646c) {
        super(interfaceC16795h, c8646c);
        this.f87185f = new C20365c<>();
        this.f87186g = c16786e;
        this.f87135a.mo84079f("ConnectionlessLifecycleHelper", this);
    }

    /* JADX INFO: renamed from: u */
    public static void m84123u(Activity activity, C16786e c16786e, C16777b<?> c16777b) {
        InterfaceC16795h interfaceC16795hM84071c = C16792g.m84071c(activity);
        C16818r c16818r = (C16818r) interfaceC16795hM84071c.mo84078d("ConnectionlessLifecycleHelper", C16818r.class);
        if (c16818r == null) {
            c16818r = new C16818r(interfaceC16795hM84071c, c16786e, C8646c.m45644m());
        }
        C8690k.m45798j(c16777b, "ApiKey cannot be null");
        c16818r.f87185f.add(c16777b);
        c16786e.m84050c(c16818r);
    }

    @Override // p516oe.C16792g
    /* JADX INFO: renamed from: h */
    public final void mo84076h() {
        super.mo84076h();
        m84125v();
    }

    @Override // p516oe.AbstractDialogInterfaceOnCancelListenerC16782c1, p516oe.C16792g
    /* JADX INFO: renamed from: j */
    public final void mo84021j() {
        super.mo84021j();
        m84125v();
    }

    @Override // p516oe.AbstractDialogInterfaceOnCancelListenerC16782c1, p516oe.C16792g
    /* JADX INFO: renamed from: k */
    public final void mo84022k() {
        super.mo84022k();
        this.f87186g.m84051d(this);
    }

    @Override // p516oe.AbstractDialogInterfaceOnCancelListenerC16782c1
    /* JADX INFO: renamed from: m */
    public final void mo84024m(ConnectionResult connectionResult, int i10) {
        this.f87186g.m84047F(connectionResult, i10);
    }

    @Override // p516oe.AbstractDialogInterfaceOnCancelListenerC16782c1
    /* JADX INFO: renamed from: n */
    public final void mo84025n() {
        this.f87186g.m84048a();
    }

    /* JADX INFO: renamed from: t */
    public final C20365c<C16777b<?>> m84124t() {
        return this.f87185f;
    }

    /* JADX INFO: renamed from: v */
    public final void m84125v() {
        if (this.f87185f.isEmpty()) {
            return;
        }
        this.f87186g.m84050c(this);
    }
}
