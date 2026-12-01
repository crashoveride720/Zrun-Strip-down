package p346g5;

import androidx.room.InterfaceC1225u0;
import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15634c;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p766yo.C20842g;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: g5.n */
/* JADX INFO: loaded from: classes.dex */
public final class C13864n implements InterfaceC13853c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15634c f77107a;

    /* JADX INFO: renamed from: b */
    public final String f77108b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC16571p<InterfaceC16567l<? super InterfaceC2014e<Object>, ? extends Object>, InterfaceC2014e<Object>, Object> f77109c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC20227i<InterfaceC15633b> f77110d;

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: g5.n$b */
    @InterfaceC13435f(m71960c = "androidx.room.coroutines.PassthroughConnectionPool$useConnection$2", m71961f = "PassthroughConnectionPool.kt", m71962l = {59}, m71963m = "invokeSuspend")
    public static final class b<R> extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super R>, Object> {

        /* JADX INFO: renamed from: h */
        public int f77113h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC16571p<InterfaceC1225u0, InterfaceC2014e<? super R>, Object> f77114i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C13862l f77115j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC16571p<? super InterfaceC1225u0, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16571p, C13862l c13862l, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f77114i = interfaceC16571p;
            this.f77115j = c13862l;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new b(this.f77114i, this.f77115j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super R> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f77113h;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    return obj;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            InterfaceC16571p<InterfaceC1225u0, InterfaceC2014e<? super R>, Object> interfaceC16571p = this.f77114i;
            C13862l c13862l = this.f77115j;
            this.f77113h = 1;
            Object objInvoke = interfaceC16571p.invoke(c13862l, this);
            return objInvoke == objM10689f ? objM10689f : objInvoke;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C13864n(InterfaceC15634c interfaceC15634c, String str, InterfaceC16571p<? super InterfaceC16567l<? super InterfaceC2014e<Object>, ? extends Object>, ? super InterfaceC2014e<Object>, ? extends Object> interfaceC16571p) {
        interfaceC15634c.getClass();
        str.getClass();
        this.f77107a = interfaceC15634c;
        this.f77108b = str;
        this.f77109c = interfaceC16571p;
        this.f77110d = C20228j.m95603a(new InterfaceC16556a() { // from class: g5.m
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C13864n.m73582c(this.f77106a);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC15633b m73582c(C13864n c13864n) {
        return c13864n.f77107a.mo6436a(c13864n.f77108b);
    }

    @Override // p346g5.InterfaceC13853c, java.lang.AutoCloseable
    public void close() {
        if (this.f77110d.isInitialized()) {
            this.f77110d.getValue().close();
        }
    }

    @Override // p346g5.InterfaceC13853c
    /* JADX INFO: renamed from: i1 */
    public <R> Object mo73545i1(boolean z10, InterfaceC16571p<? super InterfaceC1225u0, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super R> interfaceC2014e) {
        a aVar = (a) interfaceC2014e.getContext().mo6504j(a.f77111b);
        C13862l c13862lM73583a = aVar != null ? aVar.m73583a() : null;
        if (c13862lM73583a != null) {
            return interfaceC16571p.invoke(c13862lM73583a, interfaceC2014e);
        }
        C13862l c13862l = new C13862l(this.f77109c, this.f77110d.getValue());
        return C20842g.m97842g(new a(c13862l), new b(interfaceC16571p, c13862l, null), interfaceC2014e);
    }

    /* JADX INFO: renamed from: g5.n$a */
    public static final class a implements InterfaceC2018i.b {

        /* JADX INFO: renamed from: b */
        public static final C21709a f77111b = new C21709a(null);

        /* JADX INFO: renamed from: a */
        public final C13862l f77112a;

        public a(C13862l c13862l) {
            c13862l.getClass();
            this.f77112a = c13862l;
        }

        /* JADX INFO: renamed from: a */
        public final C13862l m73583a() {
            return this.f77112a;
        }

        @Override // bo.InterfaceC2018i.b, bo.InterfaceC2018i
        /* JADX INFO: renamed from: c */
        public InterfaceC2018i mo6501c(InterfaceC2018i.c<?> cVar) {
            return InterfaceC2018i.b.a.m8622c(this, cVar);
        }

        @Override // bo.InterfaceC2018i.b, bo.InterfaceC2018i
        /* JADX INFO: renamed from: d */
        public <R> R mo6502d(R r10, InterfaceC16571p<? super R, ? super InterfaceC2018i.b, ? extends R> interfaceC16571p) {
            return (R) InterfaceC2018i.b.a.m8620a(this, r10, interfaceC16571p);
        }

        @Override // bo.InterfaceC2018i
        /* JADX INFO: renamed from: f1 */
        public InterfaceC2018i mo6503f1(InterfaceC2018i interfaceC2018i) {
            return InterfaceC2018i.b.a.m8623d(this, interfaceC2018i);
        }

        @Override // bo.InterfaceC2018i.b
        public InterfaceC2018i.c<a> getKey() {
            return f77111b;
        }

        @Override // bo.InterfaceC2018i.b, bo.InterfaceC2018i
        /* JADX INFO: renamed from: j */
        public <E extends InterfaceC2018i.b> E mo6504j(InterfaceC2018i.c<E> cVar) {
            return (E) InterfaceC2018i.b.a.m8621b(this, cVar);
        }

        /* JADX INFO: renamed from: g5.n$a$a, reason: collision with other inner class name */
        public static final class C21709a implements InterfaceC2018i.c<a> {
            public /* synthetic */ C21709a(C15509j c15509j) {
                this();
            }

            public C21709a() {
            }
        }
    }
}
