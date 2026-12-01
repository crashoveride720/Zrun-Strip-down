package p029b7;

import android.view.View;
import bo.InterfaceC2014e;
import co.C2524c;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p348g7.C13884g0;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20906u1;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import p766yo.InterfaceC20905u0;

/* JADX INFO: renamed from: b7.x */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC1543x implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a */
    public final View f7141a;

    /* JADX INFO: renamed from: b */
    public C1541v f7142b;

    /* JADX INFO: renamed from: c */
    public InterfaceC20820b2 f7143c;

    /* JADX INFO: renamed from: d */
    public C1542w f7144d;

    /* JADX INFO: renamed from: e */
    public boolean f7145e;

    /* JADX INFO: renamed from: b7.x$a */
    @InterfaceC13435f(m71960c = "coil3.request.ViewTargetRequestManager$dispose$1", m71961f = "ViewTargetRequestManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f7146h;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return ViewOnAttachStateChangeListenerC1543x.this.new a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f7146h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            ViewOnAttachStateChangeListenerC1543x.this.m8140c(null);
            return C20221e0.f100007a;
        }
    }

    public ViewOnAttachStateChangeListenerC1543x(View view) {
        this.f7141a = view;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m8138a() {
        try {
            InterfaceC20820b2 interfaceC20820b2 = this.f7143c;
            if (interfaceC20820b2 != null) {
                InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
            }
            this.f7143c = C20852i.m97865d(C20906u1.f102128a, C20834e1.m97805c().mo97983C1(), null, new a(null), 2, null);
            this.f7142b = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized C1541v m8139b(InterfaceC20905u0<? extends InterfaceC1531l> interfaceC20905u0) {
        C1541v c1541v = this.f7142b;
        if (c1541v != null && C13884g0.m73657i() && this.f7145e) {
            this.f7145e = false;
            c1541v.m8135a(interfaceC20905u0);
            return c1541v;
        }
        InterfaceC20820b2 interfaceC20820b2 = this.f7143c;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.f7143c = null;
        C1541v c1541v2 = new C1541v(this.f7141a, interfaceC20905u0);
        this.f7142b = c1541v2;
        return c1541v2;
    }

    /* JADX INFO: renamed from: c */
    public final void m8140c(C1542w c1542w) {
        C1542w c1542w2 = this.f7144d;
        if (c1542w2 != null) {
            c1542w2.m8136f();
        }
        this.f7144d = c1542w;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        C1542w c1542w = this.f7144d;
        if (c1542w == null) {
            return;
        }
        this.f7145e = true;
        c1542w.m8137g();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        C1542w c1542w = this.f7144d;
        if (c1542w != null) {
            c1542w.m8136f();
        }
    }
}
