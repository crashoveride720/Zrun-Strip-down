package p346g5;

import android.database.SQLException;
import androidx.room.InterfaceC1223t0;
import androidx.room.InterfaceC1225u0;
import bo.InterfaceC2014e;
import co.C2524c;
import java.util.concurrent.atomic.AtomicInteger;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p451l5.C15632a;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p465lo.C15829a;
import p508o6.C16666h;
import p614rp.C18248r0;
import p739xn.C20220e;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: g5.l */
/* JADX INFO: loaded from: classes.dex */
public final class C13862l implements InterfaceC1225u0, InterfaceC13867q {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16571p<InterfaceC16567l<? super InterfaceC2014e<Object>, ? extends Object>, InterfaceC2014e<Object>, Object> f77083a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC15633b f77084b;

    /* JADX INFO: renamed from: c */
    public AtomicInteger f77085c;

    /* JADX INFO: renamed from: d */
    public InterfaceC1225u0.a f77086d;

    /* JADX INFO: renamed from: g5.l$a */
    public final class a<T> implements InterfaceC1223t0<T>, InterfaceC13867q {
        public a() {
        }

        @Override // p346g5.InterfaceC13867q
        /* JADX INFO: renamed from: c */
        public InterfaceC15633b mo73577c() {
            return C13862l.this.mo73577c();
        }

        @Override // androidx.room.InterfaceC1224u
        /* JADX INFO: renamed from: d */
        public <R> Object mo6611d(String str, InterfaceC16567l<? super InterfaceC15635d, ? extends R> interfaceC16567l, InterfaceC2014e<? super R> interfaceC2014e) {
            return C13862l.this.mo6611d(str, interfaceC16567l, interfaceC2014e);
        }
    }

    /* JADX INFO: renamed from: g5.l$b */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f77088a;

        static {
            int[] iArr = new int[InterfaceC1225u0.a.values().length];
            try {
                iArr[InterfaceC1225u0.a.DEFERRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC1225u0.a.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InterfaceC1225u0.a.EXCLUSIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f77088a = iArr;
        }
    }

    /* JADX INFO: renamed from: g5.l$c */
    @InterfaceC13435f(m71960c = "androidx.room.coroutines.PassthroughConnection", m71961f = "PassthroughConnectionPool.kt", m71962l = {127}, m71963m = "transaction")
    public static final class c<R> extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public int f77089h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f77090i;

        /* JADX INFO: renamed from: k */
        public int f77092k;

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f77090i = obj;
            this.f77092k |= Integer.MIN_VALUE;
            return C13862l.this.m73579g(null, null, this);
        }
    }

    /* JADX INFO: renamed from: g5.l$d */
    @InterfaceC13435f(m71960c = "androidx.room.coroutines.PassthroughConnection", m71961f = "PassthroughConnectionPool.kt", m71962l = {89, 91}, m71963m = "usePrepared")
    public static final class d<R> extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f77093h;

        /* JADX INFO: renamed from: i */
        public Object f77094i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f77095j;

        /* JADX INFO: renamed from: l */
        public int f77097l;

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f77095j = obj;
            this.f77097l |= Integer.MIN_VALUE;
            return C13862l.this.mo6611d(null, null, this);
        }
    }

    /* JADX INFO: renamed from: g5.l$e */
    @InterfaceC13435f(m71960c = "androidx.room.coroutines.PassthroughConnection$usePrepared$2", m71961f = "PassthroughConnectionPool.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super Object>, Object> {

        /* JADX INFO: renamed from: h */
        public int f77098h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f77100j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC16567l<InterfaceC15635d, R> f77101k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(String str, InterfaceC16567l<? super InterfaceC15635d, ? extends R> interfaceC16567l, InterfaceC2014e<? super e> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f77100j = str;
            this.f77101k = interfaceC16567l;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C13862l.this.new e(this.f77100j, this.f77101k, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Exception {
            C2524c.m10689f();
            if (this.f77098h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            InterfaceC15635d interfaceC15635dMo73562t1 = C13862l.this.m73578f().mo73562t1(this.f77100j);
            try {
                Object objInvoke = this.f77101k.invoke(interfaceC15635dMo73562t1);
                C15829a.m80880a(interfaceC15635dMo73562t1, null);
                return objInvoke;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15829a.m80880a(interfaceC15635dMo73562t1, th2);
                    throw th3;
                }
            }
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<Object> interfaceC2014e) {
            return ((e) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: g5.l$f */
    @InterfaceC13435f(m71960c = "androidx.room.coroutines.PassthroughConnection$withTransaction$2", m71961f = "PassthroughConnectionPool.kt", m71962l = {103}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super Object>, Object> {

        /* JADX INFO: renamed from: h */
        public int f77102h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC1225u0.a f77104j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC16571p<InterfaceC1223t0<R>, InterfaceC2014e<? super R>, Object> f77105k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(InterfaceC1225u0.a aVar, InterfaceC16571p<? super InterfaceC1223t0<R>, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super f> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f77104j = aVar;
            this.f77105k = interfaceC16571p;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C13862l.this.new f(this.f77104j, this.f77105k, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Exception {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f77102h;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    return obj;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C13862l c13862l = C13862l.this;
            InterfaceC1225u0.a aVar = this.f77104j;
            InterfaceC16571p<InterfaceC1223t0<R>, InterfaceC2014e<? super R>, Object> interfaceC16571p = this.f77105k;
            this.f77102h = 1;
            Object objM73579g = c13862l.m73579g(aVar, interfaceC16571p, this);
            return objM73579g == objM10689f ? objM10689f : objM73579g;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<Object> interfaceC2014e) {
            return ((f) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C13862l(InterfaceC16571p<? super InterfaceC16567l<? super InterfaceC2014e<Object>, ? extends Object>, ? super InterfaceC2014e<Object>, ? extends Object> interfaceC16571p, InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        this.f77083a = interfaceC16571p;
        this.f77084b = interfaceC15633b;
        this.f77085c = new AtomicInteger(0);
    }

    @Override // androidx.room.InterfaceC1225u0
    /* JADX INFO: renamed from: a */
    public Object mo6612a(InterfaceC2014e<? super Boolean> interfaceC2014e) {
        return C13431b.m71954a(this.f77086d != null || this.f77084b.mo73561t());
    }

    @Override // androidx.room.InterfaceC1225u0
    /* JADX INFO: renamed from: b */
    public <R> Object mo6613b(InterfaceC1225u0.a aVar, InterfaceC16571p<? super InterfaceC1223t0<R>, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super R> interfaceC2014e) {
        InterfaceC16571p<InterfaceC16567l<? super InterfaceC2014e<Object>, ? extends Object>, InterfaceC2014e<Object>, Object> interfaceC16571p2 = this.f77083a;
        if (interfaceC16571p2 == null) {
            return m73579g(aVar, interfaceC16571p, interfaceC2014e);
        }
        Object objInvoke = interfaceC16571p2.invoke(new f(aVar, interfaceC16571p, null), interfaceC2014e);
        C2524c.m10689f();
        return objInvoke;
    }

    @Override // p346g5.InterfaceC13867q
    /* JADX INFO: renamed from: c */
    public InterfaceC15633b mo73577c() {
        return this.f77084b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.room.InterfaceC1224u
    /* JADX INFO: renamed from: d */
    public <R> Object mo6611d(String str, InterfaceC16567l<? super InterfaceC15635d, ? extends R> interfaceC16567l, InterfaceC2014e<? super R> interfaceC2014e) throws Exception {
        d dVar;
        InterfaceC16571p<InterfaceC16567l<? super InterfaceC2014e<Object>, ? extends Object>, InterfaceC2014e<Object>, Object> interfaceC16571p;
        if (interfaceC2014e instanceof d) {
            dVar = (d) interfaceC2014e;
            int i10 = dVar.f77097l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f77097l = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC2014e);
            }
        } else {
            dVar = new d(interfaceC2014e);
        }
        Object objMo6612a = dVar.f77095j;
        Object objM10689f = C2524c.m10689f();
        int i11 = dVar.f77097l;
        if (i11 == 0) {
            C20234p.m95621b(objMo6612a);
            dVar.f77093h = str;
            dVar.f77094i = interfaceC16567l;
            dVar.f77097l = 1;
            objMo6612a = mo6612a(dVar);
            if (objMo6612a != objM10689f) {
            }
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C20234p.m95621b(objMo6612a);
                return objMo6612a;
            }
            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        interfaceC16567l = (InterfaceC16567l) dVar.f77094i;
        str = (String) dVar.f77093h;
        C20234p.m95621b(objMo6612a);
        if (((Boolean) objMo6612a).booleanValue() && (interfaceC16571p = this.f77083a) != null) {
            e eVar = new e(str, interfaceC16567l, null);
            dVar.f77093h = null;
            dVar.f77094i = null;
            dVar.f77097l = 2;
            Object objInvoke = interfaceC16571p.invoke(eVar, dVar);
            return objInvoke == objM10689f ? objM10689f : objInvoke;
        }
        InterfaceC15635d interfaceC15635dMo73562t1 = this.f77084b.mo73562t1(str);
        try {
            R rInvoke = interfaceC16567l.invoke(interfaceC15635dMo73562t1);
            C15829a.m80880a(interfaceC15635dMo73562t1, null);
            return rInvoke;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15829a.m80880a(interfaceC15635dMo73562t1, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC15633b m73578f() {
        return this.f77084b;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00c2 A[Catch: SQLException -> 0x00c5, TryCatch #0 {SQLException -> 0x00c5, blocks: (B:57:0x00ba, B:59:0x00c2, B:62:0x00c7), top: B:68:0x00ba }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final <R> Object m73579g(InterfaceC1225u0.a aVar, InterfaceC16571p<? super InterfaceC1223t0<R>, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super R> interfaceC2014e) throws Exception {
        c cVar;
        InterfaceC13853c.a aVar2;
        if (interfaceC2014e instanceof c) {
            cVar = (c) interfaceC2014e;
            int i10 = cVar.f77092k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f77092k = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC2014e);
            }
        } else {
            cVar = new c(interfaceC2014e);
        }
        Object objInvoke = cVar.f77090i;
        Object objM10689f = C2524c.m10689f();
        int i11 = cVar.f77092k;
        int i12 = 1;
        try {
            if (i11 == 0) {
                C20234p.m95621b(objInvoke);
                int i13 = b.f77088a[aVar.ordinal()];
                if (i13 == 1) {
                    C15632a.m80246a(this.f77084b, "BEGIN DEFERRED TRANSACTION");
                } else if (i13 == 2) {
                    C15632a.m80246a(this.f77084b, "BEGIN IMMEDIATE TRANSACTION");
                } else {
                    if (i13 != 3) {
                        C16666h.m83504a();
                        return null;
                    }
                    C15632a.m80246a(this.f77084b, "BEGIN EXCLUSIVE TRANSACTION");
                }
                if (this.f77085c.incrementAndGet() > 0) {
                    this.f77086d = aVar;
                }
                a aVar3 = new a();
                cVar.f77089h = 1;
                cVar.f77092k = 1;
                objInvoke = interfaceC16571p.invoke(aVar3, cVar);
                if (objInvoke == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i12 = cVar.f77089h;
                C20234p.m95621b(objInvoke);
            }
            if (this.f77085c.decrementAndGet() == 0) {
                this.f77086d = null;
            }
            InterfaceC15633b interfaceC15633b = this.f77084b;
            if (i12 != 0) {
                C15632a.m80246a(interfaceC15633b, "END TRANSACTION");
                return objInvoke;
            }
            C15632a.m80246a(interfaceC15633b, "ROLLBACK TRANSACTION");
            return objInvoke;
        } catch (Throwable th2) {
            try {
                if (th2 instanceof InterfaceC13853c.a) {
                    Object objM73546a = th2.m73546a();
                    if (this.f77085c.decrementAndGet() == 0) {
                        this.f77086d = null;
                    }
                    C15632a.m80246a(this.f77084b, "ROLLBACK TRANSACTION");
                    return objM73546a;
                }
                try {
                    throw th2;
                } catch (Throwable th3) {
                    aVar2 = th2;
                    th = th3;
                    if (this.f77085c.decrementAndGet() == 0) {
                        this.f77086d = null;
                    }
                    C15632a.m80246a(this.f77084b, "ROLLBACK TRANSACTION");
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                aVar2 = null;
            }
            try {
                if (this.f77085c.decrementAndGet() == 0) {
                    this.f77086d = null;
                }
                C15632a.m80246a(this.f77084b, "ROLLBACK TRANSACTION");
                throw th;
            } catch (SQLException e10) {
                if (aVar2 == null) {
                    throw e10;
                }
                C20220e.m95598a(aVar2, e10);
                throw th;
            }
        }
    }
}
