package p512oa;

import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.InterfaceC1043n;
import androidx.lifecycle.LifecycleOwner;
import bo.AbstractC2010a;
import bo.InterfaceC2018i;
import ca.C2158a;
import java.io.Closeable;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p601ra.C18028c;
import p614rp.C18237m;
import p739xn.C20221e0;
import p766yo.AbstractC20858j0;
import p766yo.C20834e1;
import p766yo.C20850h2;
import p766yo.C20923y2;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20863k0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: oa.a */
/* JADX INFO: loaded from: classes3.dex */
public class C16731a implements InterfaceC20877n0, Closeable {

    /* JADX INFO: renamed from: a */
    public final AbstractC20858j0 f86953a;

    /* JADX INFO: renamed from: b */
    public InterfaceC16571p<? super C16731a, ? super Throwable, C20221e0> f86954b;

    /* JADX INFO: renamed from: c */
    public InterfaceC16571p<? super C16731a, ? super Throwable, C20221e0> f86955c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC20863k0 f86956d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC20863k0 f86957e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC2018i f86958f;

    /* JADX INFO: renamed from: oa.a$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C20221e0> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ LifecycleOwner f86959f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ AbstractC1035j.a f86960g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ C16731a f86961h;

        /* JADX INFO: renamed from: oa.a$a$a, reason: collision with other inner class name */
        public static final class C21753a implements InterfaceC1043n {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AbstractC1035j.a f86962a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C16731a f86963b;

            public C21753a(AbstractC1035j.a aVar, C16731a c16731a) {
                this.f86962a = aVar;
                this.f86963b = c16731a;
            }

            @Override // androidx.lifecycle.InterfaceC1043n
            public void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
                lifecycleOwner.getClass();
                aVar.getClass();
                if (this.f86962a == aVar) {
                    C16731a.m83778d(this.f86963b, null, 1, null);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar, C16731a c16731a) {
            super(0);
            this.f86959f = lifecycleOwner;
            this.f86960g = aVar;
            this.f86961h = c16731a;
        }

        /* JADX INFO: renamed from: b */
        public final void m83787b() {
            AbstractC1035j lifecycle;
            LifecycleOwner lifecycleOwner = this.f86959f;
            if (lifecycleOwner == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) {
                return;
            }
            lifecycle.mo5293a(new C21753a(this.f86960g, this.f86961h));
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m83787b();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: oa.a$b */
    public static final class b extends AbstractC2010a implements InterfaceC20863k0 {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C16731a f86964b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC20863k0.a aVar, C16731a c16731a) {
            super(aVar);
            this.f86964b = c16731a;
        }

        @Override // p766yo.InterfaceC20863k0
        /* JADX INFO: renamed from: A0 */
        public void mo11678A0(InterfaceC2018i interfaceC2018i, Throwable th2) {
            this.f86964b.mo83782g(th2);
        }
    }

    public C16731a(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar, AbstractC20858j0 abstractC20858j0) {
        aVar.getClass();
        abstractC20858j0.getClass();
        this.f86953a = abstractC20858j0;
        C18028c.m87900c(new a(lifecycleOwner, aVar, this));
        b bVar = new b(InterfaceC20863k0.f102079o1, this);
        this.f86956d = bVar;
        this.f86957e = bVar;
        this.f86958f = abstractC20858j0.mo6503f1(bVar).mo6503f1(C20923y2.m98072b(null, 1, null));
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m83778d(C16731a c16731a, CancellationException cancellationException, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: cancel");
            return;
        }
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        c16731a.mo83780c(cancellationException);
    }

    /* JADX INFO: renamed from: D */
    public void mo83779D(Throwable th2) {
        th2.getClass();
        C2158a.m9159b(th2);
    }

    @Override // p766yo.InterfaceC20877n0
    /* JADX INFO: renamed from: Z */
    public InterfaceC2018i mo5312Z() {
        return this.f86958f;
    }

    /* JADX INFO: renamed from: c */
    public void mo83780c(CancellationException cancellationException) {
        InterfaceC20820b2 interfaceC20820b2 = (InterfaceC20820b2) mo5312Z().mo6504j(InterfaceC20820b2.f102024q1);
        if (interfaceC20820b2 != null) {
            interfaceC20820b2.mo7028e(cancellationException);
        } else {
            C20850h2.m97858a("Scope cannot be cancelled because it does not have a job: ", this);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m83778d(this, null, 1, null);
    }

    /* JADX INFO: renamed from: e */
    public C16731a m83781e(InterfaceC16571p<? super C16731a, ? super Throwable, C20221e0> interfaceC16571p) {
        interfaceC16571p.getClass();
        this.f86954b = interfaceC16571p;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void mo83782g(Throwable th2) {
        C20221e0 c20221e0;
        th2.getClass();
        InterfaceC16571p<? super C16731a, ? super Throwable, C20221e0> interfaceC16571p = this.f86954b;
        if (interfaceC16571p != null) {
            interfaceC16571p.invoke(this, th2);
            c20221e0 = C20221e0.f100007a;
        } else {
            c20221e0 = null;
        }
        if (c20221e0 == null) {
            mo83779D(th2);
        }
    }

    /* JADX INFO: renamed from: j */
    public C16731a m83783j(InterfaceC16571p<? super C16731a, ? super Throwable, C20221e0> interfaceC16571p) {
        interfaceC16571p.getClass();
        this.f86955c = interfaceC16571p;
        return this;
    }

    /* JADX INFO: renamed from: l */
    public void m83784l(Throwable th2) {
        InterfaceC16571p<? super C16731a, ? super Throwable, C20221e0> interfaceC16571p = this.f86955c;
        if (interfaceC16571p != null) {
            interfaceC16571p.invoke(this, th2);
        }
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC16571p<C16731a, Throwable, C20221e0> m83785m() {
        return this.f86954b;
    }

    /* JADX INFO: renamed from: n */
    public final InterfaceC20863k0 m83786n() {
        return this.f86957e;
    }

    public C16731a() {
        this(null, null, null, 7, null);
    }

    public /* synthetic */ C16731a(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar, AbstractC20858j0 abstractC20858j0, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : lifecycleOwner, (i10 & 2) != 0 ? AbstractC1035j.a.ON_DESTROY : aVar, (i10 & 4) != 0 ? C20834e1.m97805c() : abstractC20858j0);
    }
}
