package p269d;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.InterfaceC1043n;
import androidx.lifecycle.LifecycleOwner;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15521p;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p630t1.InterfaceC18587a;
import p739xn.C20221e0;
import p765yn.C20786i;

/* JADX INFO: renamed from: d.w */
/* JADX INFO: loaded from: classes.dex */
public final class C12932w {

    /* JADX INFO: renamed from: a */
    public final Runnable f73203a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18587a<Boolean> f73204b;

    /* JADX INFO: renamed from: c */
    public final C20786i<AbstractC12931v> f73205c;

    /* JADX INFO: renamed from: d */
    public AbstractC12931v f73206d;

    /* JADX INFO: renamed from: e */
    public OnBackInvokedCallback f73207e;

    /* JADX INFO: renamed from: f */
    public OnBackInvokedDispatcher f73208f;

    /* JADX INFO: renamed from: g */
    public boolean f73209g;

    /* JADX INFO: renamed from: h */
    public boolean f73210h;

    /* JADX INFO: renamed from: d.w$a */
    public static final class a extends AbstractC15528u implements InterfaceC16567l<C12910b, C20221e0> {
        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m69810b(C12910b c12910b) {
            c12910b.getClass();
            C12932w.this.m69806n(c12910b);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ C20221e0 invoke(C12910b c12910b) {
            m69810b(c12910b);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: d.w$b */
    public static final class b extends AbstractC15528u implements InterfaceC16567l<C12910b, C20221e0> {
        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m69811b(C12910b c12910b) {
            c12910b.getClass();
            C12932w.this.m69805m(c12910b);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ C20221e0 invoke(C12910b c12910b) {
            m69811b(c12910b);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: d.w$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C20221e0> {
        public c() {
            super(0);
        }

        /* JADX INFO: renamed from: b */
        public final void m69812b() {
            C12932w.this.m69804l();
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m69812b();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: d.w$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C20221e0> {
        public d() {
            super(0);
        }

        /* JADX INFO: renamed from: b */
        public final void m69813b() {
            C12932w.this.m69803k();
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m69813b();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: d.w$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<C20221e0> {
        public e() {
            super(0);
        }

        /* JADX INFO: renamed from: b */
        public final void m69814b() {
            C12932w.this.m69804l();
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m69814b();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: d.w$f */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public static final f f73216a = new f();

        /* JADX INFO: renamed from: a */
        public static void m69815a(InterfaceC16556a interfaceC16556a) {
            interfaceC16556a.invoke();
        }

        /* JADX INFO: renamed from: b */
        public final OnBackInvokedCallback m69816b(final InterfaceC16556a<C20221e0> interfaceC16556a) {
            interfaceC16556a.getClass();
            return new OnBackInvokedCallback() { // from class: d.x
                public final void onBackInvoked() {
                    C12932w.f.m69815a(interfaceC16556a);
                }
            };
        }

        /* JADX INFO: renamed from: c */
        public final void m69817c(Object obj, int i10, Object obj2) {
            obj.getClass();
            obj2.getClass();
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i10, (OnBackInvokedCallback) obj2);
        }

        /* JADX INFO: renamed from: d */
        public final void m69818d(Object obj, Object obj2) {
            obj.getClass();
            obj2.getClass();
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* JADX INFO: renamed from: d.w$g */
    public static final class g {

        /* JADX INFO: renamed from: a */
        public static final g f73217a = new g();

        /* JADX INFO: renamed from: d.w$g$a */
        public static final class a implements OnBackAnimationCallback {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC16567l<C12910b, C20221e0> f73218a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC16567l<C12910b, C20221e0> f73219b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ InterfaceC16556a<C20221e0> f73220c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ InterfaceC16556a<C20221e0> f73221d;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC16567l<? super C12910b, C20221e0> interfaceC16567l, InterfaceC16567l<? super C12910b, C20221e0> interfaceC16567l2, InterfaceC16556a<C20221e0> interfaceC16556a, InterfaceC16556a<C20221e0> interfaceC16556a2) {
                this.f73218a = interfaceC16567l;
                this.f73219b = interfaceC16567l2;
                this.f73220c = interfaceC16556a;
                this.f73221d = interfaceC16556a2;
            }

            public void onBackCancelled() {
                this.f73221d.invoke();
            }

            public void onBackInvoked() {
                this.f73220c.invoke();
            }

            public void onBackProgressed(BackEvent backEvent) {
                backEvent.getClass();
                this.f73219b.invoke(new C12910b(backEvent));
            }

            public void onBackStarted(BackEvent backEvent) {
                backEvent.getClass();
                this.f73218a.invoke(new C12910b(backEvent));
            }
        }

        /* JADX INFO: renamed from: a */
        public final OnBackInvokedCallback m69819a(InterfaceC16567l<? super C12910b, C20221e0> interfaceC16567l, InterfaceC16567l<? super C12910b, C20221e0> interfaceC16567l2, InterfaceC16556a<C20221e0> interfaceC16556a, InterfaceC16556a<C20221e0> interfaceC16556a2) {
            interfaceC16567l.getClass();
            interfaceC16567l2.getClass();
            interfaceC16556a.getClass();
            interfaceC16556a2.getClass();
            return new a(interfaceC16567l, interfaceC16567l2, interfaceC16556a, interfaceC16556a2);
        }
    }

    /* JADX INFO: renamed from: d.w$h */
    public final class h implements InterfaceC1043n, InterfaceC12912c {

        /* JADX INFO: renamed from: a */
        public final AbstractC1035j f73222a;

        /* JADX INFO: renamed from: b */
        public final AbstractC12931v f73223b;

        /* JADX INFO: renamed from: c */
        public InterfaceC12912c f73224c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C12932w f73225d;

        public h(C12932w c12932w, AbstractC1035j abstractC1035j, AbstractC12931v abstractC12931v) {
            abstractC1035j.getClass();
            abstractC12931v.getClass();
            this.f73225d = c12932w;
            this.f73222a = abstractC1035j;
            this.f73223b = abstractC12931v;
            abstractC1035j.mo5293a(this);
        }

        @Override // p269d.InterfaceC12912c
        public void cancel() {
            this.f73222a.mo5296d(this);
            this.f73223b.m69790i(this);
            InterfaceC12912c interfaceC12912c = this.f73224c;
            if (interfaceC12912c != null) {
                interfaceC12912c.cancel();
            }
            this.f73224c = null;
        }

        @Override // androidx.lifecycle.InterfaceC1043n
        public void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
            lifecycleOwner.getClass();
            aVar.getClass();
            if (aVar == AbstractC1035j.a.ON_START) {
                this.f73224c = this.f73225d.m69802j(this.f73223b);
                return;
            }
            if (aVar != AbstractC1035j.a.ON_STOP) {
                if (aVar == AbstractC1035j.a.ON_DESTROY) {
                    cancel();
                }
            } else {
                InterfaceC12912c interfaceC12912c = this.f73224c;
                if (interfaceC12912c != null) {
                    interfaceC12912c.cancel();
                }
            }
        }
    }

    /* JADX INFO: renamed from: d.w$i */
    public final class i implements InterfaceC12912c {

        /* JADX INFO: renamed from: a */
        public final AbstractC12931v f73226a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C12932w f73227b;

        public i(C12932w c12932w, AbstractC12931v abstractC12931v) {
            abstractC12931v.getClass();
            this.f73227b = c12932w;
            this.f73226a = abstractC12931v;
        }

        @Override // p269d.InterfaceC12912c
        public void cancel() {
            this.f73227b.f73205c.remove(this.f73226a);
            if (C15526s.m79938b(this.f73227b.f73206d, this.f73226a)) {
                this.f73226a.mo4910c();
                this.f73227b.f73206d = null;
            }
            this.f73226a.m69790i(this);
            InterfaceC16556a<C20221e0> interfaceC16556aM69787b = this.f73226a.m69787b();
            if (interfaceC16556aM69787b != null) {
                interfaceC16556aM69787b.invoke();
            }
            this.f73226a.m69792k(null);
        }
    }

    /* JADX INFO: renamed from: d.w$j */
    public /* synthetic */ class j extends C15521p implements InterfaceC16556a<C20221e0> {
        public j(Object obj) {
            super(0, obj, C12932w.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        /* JADX INFO: renamed from: i */
        public final void m69820i() {
            ((C12932w) this.receiver).m69809q();
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m69820i();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: d.w$k */
    public /* synthetic */ class k extends C15521p implements InterfaceC16556a<C20221e0> {
        public k(Object obj) {
            super(0, obj, C12932w.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        }

        /* JADX INFO: renamed from: i */
        public final void m69821i() {
            ((C12932w) this.receiver).m69809q();
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m69821i();
            return C20221e0.f100007a;
        }
    }

    public C12932w(Runnable runnable, InterfaceC18587a<Boolean> interfaceC18587a) {
        this.f73203a = runnable;
        this.f73204b = interfaceC18587a;
        this.f73205c = new C20786i<>();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            this.f73207e = i10 >= 34 ? g.f73217a.m69819a(new a(), new b(), new c(), new d()) : f.f73216a.m69816b(new e());
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m69800h(LifecycleOwner lifecycleOwner, AbstractC12931v abstractC12931v) {
        lifecycleOwner.getClass();
        abstractC12931v.getClass();
        AbstractC1035j lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.mo5294b() == AbstractC1035j.b.DESTROYED) {
            return;
        }
        abstractC12931v.m69786a(new h(this, lifecycle, abstractC12931v));
        m69809q();
        abstractC12931v.m69792k(new j(this));
    }

    /* JADX INFO: renamed from: i */
    public final void m69801i(AbstractC12931v abstractC12931v) {
        abstractC12931v.getClass();
        m69802j(abstractC12931v);
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC12912c m69802j(AbstractC12931v abstractC12931v) {
        abstractC12931v.getClass();
        this.f73205c.add(abstractC12931v);
        i iVar = new i(this, abstractC12931v);
        abstractC12931v.m69786a(iVar);
        m69809q();
        abstractC12931v.m69792k(new k(this));
        return iVar;
    }

    /* JADX INFO: renamed from: k */
    public final void m69803k() {
        AbstractC12931v abstractC12931vPrevious;
        AbstractC12931v abstractC12931v = this.f73206d;
        if (abstractC12931v == null) {
            C20786i<AbstractC12931v> c20786i = this.f73205c;
            ListIterator<AbstractC12931v> listIterator = c20786i.listIterator(c20786i.size());
            do {
                if (!listIterator.hasPrevious()) {
                    abstractC12931vPrevious = null;
                    break;
                }
                abstractC12931vPrevious = listIterator.previous();
            } while (!abstractC12931vPrevious.m69788g());
            abstractC12931v = abstractC12931vPrevious;
        }
        this.f73206d = null;
        if (abstractC12931v != null) {
            abstractC12931v.mo4910c();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m69804l() {
        AbstractC12931v abstractC12931vPrevious;
        AbstractC12931v abstractC12931v = this.f73206d;
        if (abstractC12931v == null) {
            C20786i<AbstractC12931v> c20786i = this.f73205c;
            ListIterator<AbstractC12931v> listIterator = c20786i.listIterator(c20786i.size());
            do {
                if (!listIterator.hasPrevious()) {
                    abstractC12931vPrevious = null;
                    break;
                }
                abstractC12931vPrevious = listIterator.previous();
            } while (!abstractC12931vPrevious.m69788g());
            abstractC12931v = abstractC12931vPrevious;
        }
        this.f73206d = null;
        if (abstractC12931v != null) {
            abstractC12931v.mo4911d();
            return;
        }
        Runnable runnable = this.f73203a;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m69805m(C12910b c12910b) {
        AbstractC12931v abstractC12931vPrevious;
        AbstractC12931v abstractC12931v = this.f73206d;
        if (abstractC12931v == null) {
            C20786i<AbstractC12931v> c20786i = this.f73205c;
            ListIterator<AbstractC12931v> listIterator = c20786i.listIterator(c20786i.size());
            do {
                if (!listIterator.hasPrevious()) {
                    abstractC12931vPrevious = null;
                    break;
                }
                abstractC12931vPrevious = listIterator.previous();
            } while (!abstractC12931vPrevious.m69788g());
            abstractC12931v = abstractC12931vPrevious;
        }
        if (abstractC12931v != null) {
            abstractC12931v.mo4912e(c12910b);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m69806n(C12910b c12910b) {
        AbstractC12931v abstractC12931vPrevious;
        C20786i<AbstractC12931v> c20786i = this.f73205c;
        ListIterator<AbstractC12931v> listIterator = c20786i.listIterator(c20786i.size());
        do {
            if (!listIterator.hasPrevious()) {
                abstractC12931vPrevious = null;
                break;
            }
            abstractC12931vPrevious = listIterator.previous();
        } while (!abstractC12931vPrevious.m69788g());
        AbstractC12931v abstractC12931v = abstractC12931vPrevious;
        if (this.f73206d != null) {
            m69803k();
        }
        this.f73206d = abstractC12931v;
        if (abstractC12931v != null) {
            abstractC12931v.mo4913f(c12910b);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m69807o(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        onBackInvokedDispatcher.getClass();
        this.f73208f = onBackInvokedDispatcher;
        m69808p(this.f73210h);
    }

    /* JADX INFO: renamed from: p */
    public final void m69808p(boolean z10) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f73208f;
        OnBackInvokedCallback onBackInvokedCallback = this.f73207e;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        if (z10 && !this.f73209g) {
            f.f73216a.m69817c(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f73209g = true;
        } else {
            if (z10 || !this.f73209g) {
                return;
            }
            f.f73216a.m69818d(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f73209g = false;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m69809q() {
        boolean z10 = this.f73210h;
        C20786i<AbstractC12931v> c20786i = this.f73205c;
        boolean z11 = false;
        if (c20786i == null || !c20786i.isEmpty()) {
            Iterator<AbstractC12931v> it = c20786i.iterator();
            while (it.hasNext()) {
                if (it.next().m69788g()) {
                    z11 = true;
                    break;
                }
            }
        }
        this.f73210h = z11;
        if (z11 != z10) {
            InterfaceC18587a<Boolean> interfaceC18587a = this.f73204b;
            if (interfaceC18587a != null) {
                interfaceC18587a.accept(Boolean.valueOf(z11));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                m69808p(z11);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C12932w() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public C12932w(Runnable runnable) {
        this(runnable, null);
    }

    public /* synthetic */ C12932w(Runnable runnable, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : runnable);
    }
}
