package androidx.camera.view;

import androidx.camera.view.C0693a;
import androidx.lifecycle.C1014a0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p002a1.C0064c;
import p022b0.AbstractC1391m;
import p022b0.InterfaceC1364f0;
import p022b0.InterfaceC1368g0;
import p022b0.InterfaceC1431w;
import p022b0.InterfaceC1437x1;
import p270d0.C12936a;
import p293e0.C13228d;
import p293e0.C13238n;
import p293e0.InterfaceC13225a;
import p293e0.InterfaceC13227c;
import p483n.InterfaceC16370a;
import p518og.InterfaceFutureC16850n;
import p742y.C20303h1;
import p742y.InterfaceC20336r;

/* JADX INFO: renamed from: androidx.camera.view.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0693a implements InterfaceC1437x1.a<InterfaceC1368g0.a> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC1364f0 f2975a;

    /* JADX INFO: renamed from: b */
    public final C1014a0<PreviewView.EnumC0692e> f2976b;

    /* JADX INFO: renamed from: c */
    public PreviewView.EnumC0692e f2977c;

    /* JADX INFO: renamed from: d */
    public final AbstractC0695c f2978d;

    /* JADX INFO: renamed from: e */
    public InterfaceFutureC16850n<Void> f2979e;

    /* JADX INFO: renamed from: f */
    public boolean f2980f = false;

    /* JADX INFO: renamed from: androidx.camera.view.a$a */
    public class a implements InterfaceC13227c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f2981a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC20336r f2982b;

        public a(List list, InterfaceC20336r interfaceC20336r) {
            this.f2981a = list;
            this.f2982b = interfaceC20336r;
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: a */
        public void mo190a(Throwable th2) {
            C0693a.this.f2979e = null;
            if (this.f2981a.isEmpty()) {
                return;
            }
            Iterator it = this.f2981a.iterator();
            while (it.hasNext()) {
                ((InterfaceC1364f0) this.f2982b).mo7277c((AbstractC1391m) it.next());
            }
            this.f2981a.clear();
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            C0693a.this.f2979e = null;
        }
    }

    /* JADX INFO: renamed from: androidx.camera.view.a$b */
    public class b extends AbstractC1391m {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C0064c.a f2984a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC20336r f2985b;

        public b(C0064c.a aVar, InterfaceC20336r interfaceC20336r) {
            this.f2984a = aVar;
            this.f2985b = interfaceC20336r;
        }

        @Override // p022b0.AbstractC1391m
        /* JADX INFO: renamed from: b */
        public void mo3109b(int i10, InterfaceC1431w interfaceC1431w) {
            this.f2984a.m264c(null);
            ((InterfaceC1364f0) this.f2985b).mo7277c(this);
        }
    }

    public C0693a(InterfaceC1364f0 interfaceC1364f0, C1014a0<PreviewView.EnumC0692e> c1014a0, AbstractC0695c abstractC0695c) {
        this.f2975a = interfaceC1364f0;
        this.f2976b = c1014a0;
        this.f2978d = abstractC0695c;
        synchronized (this) {
            this.f2977c = c1014a0.getValue();
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m3194b(C0693a c0693a, InterfaceC20336r interfaceC20336r, List list, C0064c.a aVar) {
        c0693a.getClass();
        b bVar = c0693a.new b(aVar, interfaceC20336r);
        list.add(bVar);
        ((InterfaceC1364f0) interfaceC20336r).mo7281k(C12936a.m69824a(), bVar);
        return "waitForCaptureResult";
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Void m3196d(C0693a c0693a, Void r10) {
        c0693a.getClass();
        c0693a.m3202i(PreviewView.EnumC0692e.STREAMING);
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m3198e() {
        InterfaceFutureC16850n<Void> interfaceFutureC16850n = this.f2979e;
        if (interfaceFutureC16850n != null) {
            interfaceFutureC16850n.cancel(false);
            this.f2979e = null;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m3199f() {
        m3198e();
    }

    @Override // p022b0.InterfaceC1437x1.a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void mo3197a(InterfaceC1368g0.a aVar) {
        if (aVar == InterfaceC1368g0.a.CLOSING || aVar == InterfaceC1368g0.a.CLOSED || aVar == InterfaceC1368g0.a.RELEASING || aVar == InterfaceC1368g0.a.RELEASED) {
            m3202i(PreviewView.EnumC0692e.IDLE);
            if (this.f2980f) {
                this.f2980f = false;
                m3198e();
                return;
            }
            return;
        }
        if ((aVar == InterfaceC1368g0.a.OPENING || aVar == InterfaceC1368g0.a.OPEN || aVar == InterfaceC1368g0.a.PENDING_OPEN) && !this.f2980f) {
            m3201h(this.f2975a);
            this.f2980f = true;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m3201h(InterfaceC20336r interfaceC20336r) {
        m3202i(PreviewView.EnumC0692e.IDLE);
        ArrayList arrayList = new ArrayList();
        C13228d c13228dM70992d = C13228d.m70989a(m3203j(interfaceC20336r, arrayList)).m70993f(new InterfaceC13225a() { // from class: t0.b
            @Override // p293e0.InterfaceC13225a
            public final InterfaceFutureC16850n apply(Object obj) {
                return this.f94369a.f2978d.mo3232i();
            }
        }, C12936a.m69824a()).m70992d(new InterfaceC16370a() { // from class: t0.c
            @Override // p483n.InterfaceC16370a
            public final Object apply(Object obj) {
                return C0693a.m3196d(this.f94370a, (Void) obj);
            }
        }, C12936a.m69824a());
        this.f2979e = c13228dM70992d;
        C13238n.m71003j(c13228dM70992d, new a(arrayList, interfaceC20336r), C12936a.m69824a());
    }

    /* JADX INFO: renamed from: i */
    public void m3202i(PreviewView.EnumC0692e enumC0692e) {
        synchronized (this) {
            try {
                if (this.f2977c.equals(enumC0692e)) {
                    return;
                }
                this.f2977c = enumC0692e;
                C20303h1.m95784a("StreamStateObserver", "Update Preview stream state to " + enumC0692e);
                this.f2976b.postValue(enumC0692e);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceFutureC16850n<Void> m3203j(final InterfaceC20336r interfaceC20336r, final List<AbstractC1391m> list) {
        return C0064c.m261a(new C0064c.c() { // from class: t0.d
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar) {
                return C0693a.m3194b(this.f94371a, interfaceC20336r, list, aVar);
            }
        });
    }

    @Override // p022b0.InterfaceC1437x1.a
    public void onError(Throwable th2) {
        m3199f();
        m3202i(PreviewView.EnumC0692e.IDLE);
    }
}
