package p512oa;

import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.LifecycleOwner;
import bo.C2019j;
import bo.InterfaceC2014e;
import ca.C2158a;
import ca.C2159b;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.AbstractC20858j0;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20923y2;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: oa.b */
/* JADX INFO: loaded from: classes3.dex */
public class C16732b extends C16731a {

    /* JADX INFO: renamed from: g */
    public InterfaceC16571p<? super InterfaceC20877n0, ? super InterfaceC2014e<? super C20221e0>, ? extends Object> f86965g;

    /* JADX INFO: renamed from: h */
    public boolean f86966h;

    /* JADX INFO: renamed from: i */
    public boolean f86967i;

    /* JADX INFO: renamed from: j */
    public boolean f86968j;

    /* JADX INFO: renamed from: k */
    public boolean f86969k;

    /* JADX INFO: renamed from: oa.b$a */
    @InterfaceC13435f(m71960c = "com.drake.net.scope.NetCoroutineScope$launch$1", m71961f = "NetCoroutineScope.kt", m71962l = {71, 81}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f86970h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f86971i;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> f86973k;

        /* JADX INFO: renamed from: oa.b$a$a, reason: collision with other inner class name */
        @InterfaceC13435f(m71960c = "com.drake.net.scope.NetCoroutineScope$launch$1$1", m71961f = "NetCoroutineScope.kt", m71962l = {PoiResult.Contents.HEAD_RESULT_MSG_FIELD_NUMBER}, m71963m = "invokeSuspend")
        public static final class C21754a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f86974h;

            /* JADX INFO: renamed from: i */
            public int f86975i;

            /* JADX INFO: renamed from: j */
            public /* synthetic */ Object f86976j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ C16732b f86977k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21754a(C16732b c16732b, InterfaceC2014e<? super C21754a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f86977k = c16732b;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                C21754a c21754a = new C21754a(this.f86977k, interfaceC2014e);
                c21754a.f86976j = obj;
                return c21754a;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((C21754a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [int] */
            /* JADX WARN: Type inference failed for: r1v1 */
            /* JADX WARN: Type inference failed for: r1v4 */
            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C16732b c16732b;
                C16732b c16732b2;
                Object objM10689f = C2524c.m10689f();
                ?? r10 = this.f86975i;
                boolean z10 = true;
                try {
                    if (r10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f86976j;
                        C16732b c16732b3 = this.f86977k;
                        InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> interfaceC16571pM83788F = c16732b3.m83788F();
                        c16732b = c16732b3;
                        if (interfaceC16571pM83788F != null) {
                            this.f86976j = c16732b3;
                            this.f86974h = c16732b3;
                            this.f86975i = 1;
                            if (interfaceC16571pM83788F.invoke(interfaceC20877n0, this) == objM10689f) {
                                return objM10689f;
                            }
                            c16732b2 = c16732b3;
                        }
                        c16732b.m83794f0(z10);
                        C16732b c16732b4 = this.f86977k;
                        c16732b4.m83793e0(c16732b4.m83791a0());
                        return C20221e0.f100007a;
                    }
                    if (r10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C16732b c16732b5 = (C16732b) this.f86974h;
                    C20234p.m95621b(obj);
                    c16732b2 = c16732b5;
                    r10 = c16732b2;
                    c16732b = r10;
                } catch (Exception unused) {
                    z10 = false;
                    c16732b = r10;
                }
                c16732b.m83794f0(z10);
                C16732b c16732b6 = this.f86977k;
                c16732b6.m83793e0(c16732b6.m83791a0());
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC16571p<? super InterfaceC20877n0, ? super InterfaceC2014e<? super C20221e0>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f86973k = interfaceC16571p;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            a aVar = C16732b.this.new a(this.f86973k, interfaceC2014e);
            aVar.f86971i = obj;
            return aVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x005b, code lost:
        
            if (r7.invoke(r1, r6) == r0) goto L19;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC20877n0 interfaceC20877n0;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f86970h;
            if (i10 != 0) {
                if (i10 == 1) {
                    interfaceC20877n0 = (InterfaceC20877n0) this.f86971i;
                    C20234p.m95621b(obj);
                } else {
                    if (i10 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
            }
            C20234p.m95621b(obj);
            interfaceC20877n0 = (InterfaceC20877n0) this.f86971i;
            C16732b.this.m83795h0();
            if (C16732b.this.m83788F() != null && C16732b.this.m83790W()) {
                C21754a c21754a = new C21754a(C16732b.this, null);
                this.f86971i = interfaceC20877n0;
                this.f86970h = 1;
                if (C20923y2.m98073c(c21754a, this) != objM10689f) {
                }
            }
            return objM10689f;
            InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> interfaceC16571p = this.f86973k;
            this.f86971i = null;
            this.f86970h = 2;
        }
    }

    /* JADX INFO: renamed from: oa.b$b */
    public static final class b extends AbstractC15528u implements InterfaceC16567l<Throwable, C20221e0> {
        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: b */
        public final void m83796b(Throwable th2) {
            C16732b.this.m83784l(th2);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ C20221e0 invoke(Throwable th2) {
            m83796b(th2);
            return C20221e0.f100007a;
        }
    }

    public /* synthetic */ C16732b(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar, AbstractC20858j0 abstractC20858j0, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? null : lifecycleOwner, (i10 & 2) != 0 ? AbstractC1035j.a.ON_DESTROY : aVar, (i10 & 4) != 0 ? C20834e1.m97805c() : abstractC20858j0);
    }

    @Override // p512oa.C16731a
    /* JADX INFO: renamed from: D */
    public void mo83779D(Throwable th2) {
        th2.getClass();
        C2159b.f9801a.m9167d().onError(th2);
    }

    /* JADX INFO: renamed from: F */
    public final InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> m83788F() {
        return this.f86965g;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m83789P() {
        if (m83791a0()) {
            return this.f86968j;
        }
        return false;
    }

    /* JADX INFO: renamed from: W */
    public final boolean m83790W() {
        return this.f86966h;
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m83791a0() {
        if (this.f86965g != null) {
            return this.f86967i;
        }
        return false;
    }

    @Override // p512oa.C16731a
    /* JADX INFO: renamed from: c */
    public void mo83780c(CancellationException cancellationException) {
        C2158a.m9158a(m83786n());
        super.mo83780c(cancellationException);
    }

    /* JADX INFO: renamed from: c0 */
    public C16732b m83792c0(InterfaceC16571p<? super InterfaceC20877n0, ? super InterfaceC2014e<? super C20221e0>, ? extends Object> interfaceC16571p) {
        interfaceC16571p.getClass();
        C20852i.m97865d(this, C2019j.f9277a, null, new a(interfaceC16571p, null), 2, null).mo76749h1(new b());
        return this;
    }

    /* JADX INFO: renamed from: e0 */
    public void m83793e0(boolean z10) {
        this.f86966h = false;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m83794f0(boolean z10) {
        this.f86967i = z10;
    }

    @Override // p512oa.C16731a
    /* JADX INFO: renamed from: g */
    public void mo83782g(Throwable th2) {
        th2.getClass();
        InterfaceC16571p<C16731a, Throwable, C20221e0> interfaceC16571pM83785m = m83785m();
        if (interfaceC16571pM83785m != null) {
            interfaceC16571pM83785m.invoke(this, th2);
        } else {
            if (m83789P()) {
                return;
            }
            mo83779D(th2);
        }
    }

    /* JADX INFO: renamed from: h0 */
    public void m83795h0() {
    }

    public C16732b() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16732b(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar, AbstractC20858j0 abstractC20858j0) {
        super(lifecycleOwner, aVar, abstractC20858j0);
        aVar.getClass();
        abstractC20858j0.getClass();
        this.f86966h = true;
        this.f86969k = true;
    }
}
