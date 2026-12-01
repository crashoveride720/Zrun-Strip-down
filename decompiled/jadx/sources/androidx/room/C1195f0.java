package androidx.room;

import bo.InterfaceC2014e;
import bo.InterfaceC2015f;
import bo.InterfaceC2018i;
import co.C2523b;
import co.C2524c;
import java.util.concurrent.RejectedExecutionException;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.C13437h;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p766yo.C20816a3;
import p766yo.C20842g;
import p766yo.C20876n;
import p766yo.InterfaceC20867l;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: androidx.room.f0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1195f0 {

    /* JADX INFO: renamed from: androidx.room.f0$a */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC20867l<R> f5574a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC1189c0 f5575b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super R>, Object> f5576c;

        /* JADX INFO: renamed from: androidx.room.f0$a$a, reason: collision with other inner class name */
        @InterfaceC13435f(m71960c = "androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1", m71961f = "RoomDatabase.android.kt", m71962l = {2087}, m71963m = "invokeSuspend")
        public static final class C21426a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f5577h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f5578i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AbstractC1189c0 f5579j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceC20867l<R> f5580k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super R>, Object> f5581l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C21426a(AbstractC1189c0 abstractC1189c0, InterfaceC20867l<? super R> interfaceC20867l, InterfaceC16571p<? super InterfaceC20877n0, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super C21426a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f5579j = abstractC1189c0;
                this.f5580k = interfaceC20867l;
                this.f5581l = interfaceC16571p;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                C21426a c21426a = new C21426a(this.f5579j, this.f5580k, this.f5581l, interfaceC2014e);
                c21426a.f5578i = obj;
                return c21426a;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((C21426a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                InterfaceC2014e interfaceC2014e;
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f5577h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2018i.b bVarMo6504j = ((InterfaceC20877n0) this.f5578i).mo5312Z().mo6504j(InterfaceC2015f.f9275h1);
                    bVarMo6504j.getClass();
                    InterfaceC2018i interfaceC2018iM6493c = C1195f0.m6493c(this.f5579j, (InterfaceC2015f) bVarMo6504j);
                    InterfaceC2014e interfaceC2014e2 = this.f5580k;
                    C20233o.a aVar = C20233o.f100018b;
                    InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super R>, Object> interfaceC16571p = this.f5581l;
                    this.f5578i = interfaceC2014e2;
                    this.f5577h = 1;
                    obj = C20842g.m97842g(interfaceC2018iM6493c, interfaceC16571p, this);
                    if (obj == objM10689f) {
                        return objM10689f;
                    }
                    interfaceC2014e = interfaceC2014e2;
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    interfaceC2014e = (InterfaceC2014e) this.f5578i;
                    C20234p.m95621b(obj);
                }
                interfaceC2014e.resumeWith(C20233o.m95611b(obj));
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC20867l<? super R> interfaceC20867l, AbstractC1189c0 abstractC1189c0, InterfaceC16571p<? super InterfaceC20877n0, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16571p) {
            this.f5574a = interfaceC20867l;
            this.f5575b = abstractC1189c0;
            this.f5576c = interfaceC16571p;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                C20842g.m97840e(this.f5574a.getContext().mo6501c(InterfaceC2015f.f9275h1), new C21426a(this.f5575b, this.f5574a, this.f5576c, null));
            } catch (Throwable th2) {
                this.f5574a.mo75284l(th2);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: androidx.room.f0$b */
    @InterfaceC13435f(m71960c = "androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1", m71961f = "RoomDatabase.android.kt", m71962l = {2058}, m71963m = "invokeSuspend")
    public static final class b<R> extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super R>, Object> {

        /* JADX INFO: renamed from: h */
        public int f5582h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f5583i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16567l<InterfaceC2014e<? super R>, Object> f5584j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC16567l<? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16567l, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f5584j = interfaceC16567l;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            b bVar = new b(this.f5584j, interfaceC2014e);
            bVar.f5583i = obj;
            return bVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super R> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f5582h;
            if (i10 != 0) {
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    return obj;
                }
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            if (((InterfaceC20877n0) this.f5583i).mo5312Z().mo6504j(C1217q0.f5668b) == null) {
                C18248r0.m88772a("Expected a TransactionElement in the CoroutineContext but none was found.");
                return null;
            }
            InterfaceC16567l<InterfaceC2014e<? super R>, Object> interfaceC16567l = this.f5584j;
            this.f5582h = 1;
            Object objInvoke = interfaceC16567l.invoke(this);
            return objInvoke == objM10689f ? objM10689f : objInvoke;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final <R> Object m6492b(AbstractC1189c0 abstractC1189c0, InterfaceC16567l<? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16567l, InterfaceC2014e<? super R> interfaceC2014e) {
        if ((!abstractC1189c0.inCompatibilityMode() || !abstractC1189c0.isOpenInternal$room_runtime() || !abstractC1189c0.inTransaction()) && interfaceC2014e.getContext().mo6504j(C1197g0.f5585a) != null) {
            return C1191d0.m6483e(abstractC1189c0, interfaceC16567l, interfaceC2014e);
        }
        return interfaceC16567l.invoke(interfaceC2014e);
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC2018i m6493c(AbstractC1189c0 abstractC1189c0, InterfaceC2015f interfaceC2015f) {
        InterfaceC2018i interfaceC2018iMo6503f1 = interfaceC2015f.mo6503f1(new C1217q0(interfaceC2015f));
        return interfaceC2018iMo6503f1.mo6503f1(C20816a3.m97768a(abstractC1189c0.getSuspendingTransactionContext(), interfaceC2018iMo6503f1));
    }

    /* JADX INFO: renamed from: d */
    public static final <R> Object m6494d(AbstractC1189c0 abstractC1189c0, InterfaceC16571p<? super InterfaceC20877n0, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super R> interfaceC2014e) {
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        try {
            abstractC1189c0.getTransactionExecutor().execute(new a(c20876n, abstractC1189c0, interfaceC16571p));
        } catch (RejectedExecutionException e10) {
            c20876n.mo75284l(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e10));
        }
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A;
    }

    /* JADX INFO: renamed from: e */
    public static final <R> Object m6495e(AbstractC1189c0 abstractC1189c0, InterfaceC16567l<? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16567l, InterfaceC2014e<? super R> interfaceC2014e) {
        b bVar = new b(interfaceC16567l, null);
        C1217q0 c1217q0 = (C1217q0) interfaceC2014e.getContext().mo6504j(C1217q0.f5668b);
        InterfaceC2015f interfaceC2015fM6590a = c1217q0 != null ? c1217q0.m6590a() : null;
        return interfaceC2015fM6590a != null ? C20842g.m97842g(interfaceC2015fM6590a, bVar, interfaceC2014e) : m6494d(abstractC1189c0, bVar, interfaceC2014e);
    }
}
