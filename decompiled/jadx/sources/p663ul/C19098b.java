package p663ul;

import bo.InterfaceC2014e;
import ca.C2159b;
import co.C2524c;
import com.drake.net.exception.NetException;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.zrun.model.ClassifyClockDialResponse;
import com.zijun.zrun.model.DetailedDialResponse;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C15512k0;
import kotlin.reflect.C15552r;
import ma.C15935b;
import ma.C15938e;
import ma.C15939f;
import ma.EnumC15937d;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import okhttp3.Response;
import p034bl.C1635d;
import p278d8.C13028e;
import p303ea.EnumC13322a;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p411ja.C14805a;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.C20238t;
import p765yn.C20795m0;
import p766yo.C20834e1;
import p766yo.C20835e2;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.C20923y2;
import p766yo.InterfaceC20863k0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: ul.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C19098b extends C1635d {

    /* JADX INFO: renamed from: ul.b$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.repository.ClockDialRepository$getClassifyClockDialList$2", m71961f = "ClockDialRepository.kt", m71962l = {64}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super ClassifyClockDialResponse>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f96782h;

        /* JADX INFO: renamed from: i */
        public int f96783i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f96784j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f96785k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ String f96786l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ String f96787m;

        /* JADX INFO: renamed from: ul.b$a$a, reason: collision with other inner class name */
        @InterfaceC13435f(m71960c = "com.drake.net.NetCoroutineKt$Post$1", m71961f = "NetCoroutine.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class C21780a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super ClassifyClockDialResponse>, Object> {

            /* JADX INFO: renamed from: h */
            public int f96788h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f96789i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f96790j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object f96791k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC16567l f96792l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21780a(String str, Object obj, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f96790j = str;
                this.f96791k = obj;
                this.f96792l = interfaceC16567l;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                C21780a c21780a = new C21780a(this.f96790j, this.f96791k, this.f96792l, interfaceC2014e);
                c21780a.f96789i = obj;
                return c21780a;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super ClassifyClockDialResponse> interfaceC2014e) {
                return ((C21780a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f96788h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f96789i;
                C20835e2.m97812f(interfaceC20877n0.mo5312Z());
                C15935b c15935b = new C15935b();
                String str = this.f96790j;
                Object obj2 = this.f96791k;
                InterfaceC16567l interfaceC16567l = this.f96792l;
                c15935b.m81405u(str);
                c15935b.mo81404t(EnumC15937d.POST);
                c15935b.m81401q(interfaceC20877n0.mo5312Z().mo6504j(InterfaceC20863k0.f102079o1));
                c15935b.m81406v(obj2);
                if (interfaceC16567l != null) {
                    interfaceC16567l.invoke(c15935b);
                }
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15935b.m81395k(), C15512k0.m79901j(ClassifyClockDialResponse.class));
                Response responseExecute = c15935b.m81394j().newCall(c15935b.mo81390f()).execute();
                try {
                    Object objMo73705a = C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79901j(ClassifyClockDialResponse.class)), responseExecute);
                    if (objMo73705a != null) {
                        return (ClassifyClockDialResponse) objMo73705a;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.zijun.zrun.model.ClassifyClockDialResponse");
                } catch (NetException e10) {
                    throw e10;
                } catch (CancellationException e11) {
                    throw e11;
                } catch (Throwable th2) {
                    C13028e.m70183a(responseExecute, "An unexpected error occurred in the converter", th2, 8);
                    return null;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, String str3, InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f96785k = str;
            this.f96786l = str2;
            this.f96787m = str3;
        }

        /* JADX INFO: renamed from: j */
        public static C20221e0 m92536j(Map map, C15935b c15935b) {
            c15935b.m81408B(map);
            c15935b.m81396l(EnumC13322a.REQUEST_THEN_READ);
            c15935b.m81397m(7L, TimeUnit.DAYS);
            return C20221e0.f100007a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            a aVar = new a(this.f96785k, this.f96786l, this.f96787m, interfaceC2014e);
            aVar.f96784j = obj;
            return aVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super ClassifyClockDialResponse> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f96784j;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f96783i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                final Map mapM97645k = C20795m0.m97645k(C20238t.m95628a("adaptNum", this.f96785k), C20238t.m95628a(C11807bt.f67003N, this.f96786l), C20238t.m95628a("platform", this.f96787m));
                C14805a c14805a = new C14805a(C20852i.m97863b(interfaceC20877n0, C20834e1.m97804b().mo6503f1(C20923y2.m98072b(null, 1, null)), null, new C21780a("https://www.zgntec.com/hy-cloud/app/clockdial/picture2", null, new InterfaceC16567l() { // from class: ul.a
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj2) {
                        return C19098b.a.m92536j(mapM97645k, (C15935b) obj2);
                    }
                }, null), 2, null));
                this.f96784j = C13441l.m71974a(interfaceC20877n0);
                this.f96782h = C13441l.m71974a(mapM97645k);
                this.f96783i = 1;
                obj = c14805a.mo76751o0(this);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return (ClassifyClockDialResponse) obj;
        }
    }

    /* JADX INFO: renamed from: ul.b$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.repository.ClockDialRepository$getDetailedStandardDialList$2", m71961f = "ClockDialRepository.kt", m71962l = {106}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super DetailedDialResponse>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f96793h;

        /* JADX INFO: renamed from: i */
        public int f96794i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f96795j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ List<Map<String, String>> f96796k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ String f96797l;

        /* JADX INFO: renamed from: ul.b$b$a */
        @InterfaceC13435f(m71960c = "com.drake.net.NetCoroutineKt$Post$1", m71961f = "NetCoroutine.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super DetailedDialResponse>, Object> {

            /* JADX INFO: renamed from: h */
            public int f96798h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f96799i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f96800j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object f96801k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC16567l f96802l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Object obj, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f96800j = str;
                this.f96801k = obj;
                this.f96802l = interfaceC16567l;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f96800j, this.f96801k, this.f96802l, interfaceC2014e);
                aVar.f96799i = obj;
                return aVar;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super DetailedDialResponse> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f96798h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f96799i;
                C20835e2.m97812f(interfaceC20877n0.mo5312Z());
                C15935b c15935b = new C15935b();
                String str = this.f96800j;
                Object obj2 = this.f96801k;
                InterfaceC16567l interfaceC16567l = this.f96802l;
                c15935b.m81405u(str);
                c15935b.mo81404t(EnumC15937d.POST);
                c15935b.m81401q(interfaceC20877n0.mo5312Z().mo6504j(InterfaceC20863k0.f102079o1));
                c15935b.m81406v(obj2);
                if (interfaceC16567l != null) {
                    interfaceC16567l.invoke(c15935b);
                }
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15935b.m81395k(), C15512k0.m79901j(DetailedDialResponse.class));
                Response responseExecute = c15935b.m81394j().newCall(c15935b.mo81390f()).execute();
                try {
                    Object objMo73705a = C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79901j(DetailedDialResponse.class)), responseExecute);
                    if (objMo73705a != null) {
                        return (DetailedDialResponse) objMo73705a;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.zijun.zrun.model.DetailedDialResponse");
                } catch (NetException e10) {
                    throw e10;
                } catch (CancellationException e11) {
                    throw e11;
                } catch (Throwable th2) {
                    C13028e.m70183a(responseExecute, "An unexpected error occurred in the converter", th2, 8);
                    return null;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends Map<String, String>> list, String str, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f96796k = list;
            this.f96797l = str;
        }

        /* JADX INFO: renamed from: j */
        public static C20221e0 m92537j(Map map, C15935b c15935b) {
            c15935b.m81408B(map);
            return C20221e0.f100007a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            b bVar = new b(this.f96796k, this.f96797l, interfaceC2014e);
            bVar.f96795j = obj;
            return bVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super DetailedDialResponse> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f96795j;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f96794i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                final Map mapM97645k = C20795m0.m97645k(C20238t.m95628a("detailedNum", this.f96796k), C20238t.m95628a(C11807bt.f67003N, this.f96797l));
                C14805a c14805a = new C14805a(C20852i.m97863b(interfaceC20877n0, C20834e1.m97804b().mo6503f1(C20923y2.m98072b(null, 1, null)), null, new a("https://www.zgntec.com/hy-cloud/app/clockdial/detailedStandard", null, new InterfaceC16567l() { // from class: ul.c
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj2) {
                        return C19098b.b.m92537j(mapM97645k, (C15935b) obj2);
                    }
                }, null), 2, null));
                this.f96795j = C13441l.m71974a(interfaceC20877n0);
                this.f96793h = C13441l.m71974a(mapM97645k);
                this.f96794i = 1;
                obj = c14805a.mo76751o0(this);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return (DetailedDialResponse) obj;
        }
    }

    /* JADX INFO: renamed from: ul.b$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.repository.ClockDialRepository$getDetailedVipDialList$2", m71961f = "ClockDialRepository.kt", m71962l = {125}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super DetailedDialResponse>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f96803h;

        /* JADX INFO: renamed from: i */
        public int f96804i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f96805j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f96806k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ String f96807l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ String f96808m;

        /* JADX INFO: renamed from: ul.b$c$a */
        @InterfaceC13435f(m71960c = "com.drake.net.NetCoroutineKt$Post$1", m71961f = "NetCoroutine.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super DetailedDialResponse>, Object> {

            /* JADX INFO: renamed from: h */
            public int f96809h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f96810i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f96811j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object f96812k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC16567l f96813l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Object obj, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f96811j = str;
                this.f96812k = obj;
                this.f96813l = interfaceC16567l;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f96811j, this.f96812k, this.f96813l, interfaceC2014e);
                aVar.f96810i = obj;
                return aVar;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super DetailedDialResponse> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f96809h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f96810i;
                C20835e2.m97812f(interfaceC20877n0.mo5312Z());
                C15935b c15935b = new C15935b();
                String str = this.f96811j;
                Object obj2 = this.f96812k;
                InterfaceC16567l interfaceC16567l = this.f96813l;
                c15935b.m81405u(str);
                c15935b.mo81404t(EnumC15937d.POST);
                c15935b.m81401q(interfaceC20877n0.mo5312Z().mo6504j(InterfaceC20863k0.f102079o1));
                c15935b.m81406v(obj2);
                if (interfaceC16567l != null) {
                    interfaceC16567l.invoke(c15935b);
                }
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15935b.m81395k(), C15512k0.m79901j(DetailedDialResponse.class));
                Response responseExecute = c15935b.m81394j().newCall(c15935b.mo81390f()).execute();
                try {
                    Object objMo73705a = C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79901j(DetailedDialResponse.class)), responseExecute);
                    if (objMo73705a != null) {
                        return (DetailedDialResponse) objMo73705a;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.zijun.zrun.model.DetailedDialResponse");
                } catch (NetException e10) {
                    throw e10;
                } catch (CancellationException e11) {
                    throw e11;
                } catch (Throwable th2) {
                    C13028e.m70183a(responseExecute, "An unexpected error occurred in the converter", th2, 8);
                    return null;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, String str2, String str3, InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f96806k = str;
            this.f96807l = str2;
            this.f96808m = str3;
        }

        /* JADX INFO: renamed from: j */
        public static C20221e0 m92538j(Map map, C15935b c15935b) {
            c15935b.m81408B(map);
            return C20221e0.f100007a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            c cVar = new c(this.f96806k, this.f96807l, this.f96808m, interfaceC2014e);
            cVar.f96805j = obj;
            return cVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super DetailedDialResponse> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f96805j;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f96804i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                final Map mapM97645k = C20795m0.m97645k(C20238t.m95628a("deviceNum", this.f96806k), C20238t.m95628a("dialId", this.f96807l), C20238t.m95628a(C11807bt.f67003N, this.f96808m));
                C14805a c14805a = new C14805a(C20852i.m97863b(interfaceC20877n0, C20834e1.m97804b().mo6503f1(C20923y2.m98072b(null, 1, null)), null, new a("https://www.zgntec.com/hy-cloud/app/clockdial/detailedVIP", null, new InterfaceC16567l() { // from class: ul.d
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj2) {
                        return C19098b.c.m92538j(mapM97645k, (C15935b) obj2);
                    }
                }, null), 2, null));
                this.f96805j = C13441l.m71974a(interfaceC20877n0);
                this.f96803h = C13441l.m71974a(mapM97645k);
                this.f96804i = 1;
                obj = c14805a.mo76751o0(this);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return (DetailedDialResponse) obj;
        }
    }

    /* JADX INFO: renamed from: ul.b$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.repository.ClockDialRepository$getVipClockDialList$2", m71961f = "ClockDialRepository.kt", m71962l = {89}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super ClassifyClockDialResponse>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f96814h;

        /* JADX INFO: renamed from: i */
        public int f96815i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f96816j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f96817k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ String f96818l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ String f96819m;

        /* JADX INFO: renamed from: ul.b$d$a */
        @InterfaceC13435f(m71960c = "com.drake.net.NetCoroutineKt$Post$1", m71961f = "NetCoroutine.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super ClassifyClockDialResponse>, Object> {

            /* JADX INFO: renamed from: h */
            public int f96820h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f96821i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f96822j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object f96823k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC16567l f96824l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Object obj, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f96822j = str;
                this.f96823k = obj;
                this.f96824l = interfaceC16567l;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f96822j, this.f96823k, this.f96824l, interfaceC2014e);
                aVar.f96821i = obj;
                return aVar;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super ClassifyClockDialResponse> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f96820h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f96821i;
                C20835e2.m97812f(interfaceC20877n0.mo5312Z());
                C15935b c15935b = new C15935b();
                String str = this.f96822j;
                Object obj2 = this.f96823k;
                InterfaceC16567l interfaceC16567l = this.f96824l;
                c15935b.m81405u(str);
                c15935b.mo81404t(EnumC15937d.POST);
                c15935b.m81401q(interfaceC20877n0.mo5312Z().mo6504j(InterfaceC20863k0.f102079o1));
                c15935b.m81406v(obj2);
                if (interfaceC16567l != null) {
                    interfaceC16567l.invoke(c15935b);
                }
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15935b.m81395k(), C15512k0.m79901j(ClassifyClockDialResponse.class));
                Response responseExecute = c15935b.m81394j().newCall(c15935b.mo81390f()).execute();
                try {
                    Object objMo73705a = C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79901j(ClassifyClockDialResponse.class)), responseExecute);
                    if (objMo73705a != null) {
                        return (ClassifyClockDialResponse) objMo73705a;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.zijun.zrun.model.ClassifyClockDialResponse");
                } catch (NetException e10) {
                    throw e10;
                } catch (CancellationException e11) {
                    throw e11;
                } catch (Throwable th2) {
                    C13028e.m70183a(responseExecute, "An unexpected error occurred in the converter", th2, 8);
                    return null;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, String str2, String str3, InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f96817k = str;
            this.f96818l = str2;
            this.f96819m = str3;
        }

        /* JADX INFO: renamed from: j */
        public static C20221e0 m92539j(String str, String str2, String str3, C15935b c15935b) {
            c15935b.m81412F("dialType", str);
            c15935b.m81412F("adaptNum", str2);
            c15935b.m81412F(C11807bt.f67003N, str3);
            c15935b.m81410D("isDev", Boolean.FALSE);
            return C20221e0.f100007a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            d dVar = new d(this.f96817k, this.f96818l, this.f96819m, interfaceC2014e);
            dVar.f96816j = obj;
            return dVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super ClassifyClockDialResponse> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f96816j;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f96815i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                Map mapM97645k = C20795m0.m97645k(C20238t.m95628a("adaptNum", this.f96817k), C20238t.m95628a(C11807bt.f67003N, this.f96818l), C20238t.m95628a("isDev", C13431b.m71954a(false)), C20238t.m95628a("dialType", this.f96819m));
                final String str = this.f96819m;
                final String str2 = this.f96817k;
                final String str3 = this.f96818l;
                C14805a c14805a = new C14805a(C20852i.m97863b(interfaceC20877n0, C20834e1.m97804b().mo6503f1(C20923y2.m98072b(null, 1, null)), null, new a("https://www.zgntec.com/hy-cloud/app/clockdial/picture3", null, new InterfaceC16567l() { // from class: ul.e
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj2) {
                        return C19098b.d.m92539j(str, str2, str3, (C15935b) obj2);
                    }
                }, null), 2, null));
                this.f96816j = C13441l.m71974a(interfaceC20877n0);
                this.f96814h = C13441l.m71974a(mapM97645k);
                this.f96815i = 1;
                obj = c14805a.mo76751o0(this);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return (ClassifyClockDialResponse) obj;
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m92531c(C19098b c19098b, String str, String str2, String str3, InterfaceC2014e interfaceC2014e, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "zh";
        }
        if ((i10 & 4) != 0) {
            str3 = "01";
        }
        return c19098b.m92532b(str, str2, str3, interfaceC2014e);
    }

    /* JADX INFO: renamed from: b */
    public final Object m92532b(String str, String str2, String str3, InterfaceC2014e<? super ClassifyClockDialResponse> interfaceC2014e) {
        return C20842g.m97842g(C20834e1.m97804b(), new a(str, str2, str3, null), interfaceC2014e);
    }

    /* JADX INFO: renamed from: d */
    public final Object m92533d(List<? extends Map<String, String>> list, String str, InterfaceC2014e<? super DetailedDialResponse> interfaceC2014e) {
        return C20842g.m97842g(C20834e1.m97804b(), new b(list, str, null), interfaceC2014e);
    }

    /* JADX INFO: renamed from: e */
    public final Object m92534e(String str, String str2, String str3, InterfaceC2014e<? super DetailedDialResponse> interfaceC2014e) {
        return C20842g.m97842g(C20834e1.m97804b(), new c(str, str2, str3, null), interfaceC2014e);
    }

    /* JADX INFO: renamed from: f */
    public final Object m92535f(String str, String str2, String str3, InterfaceC2014e<? super ClassifyClockDialResponse> interfaceC2014e) {
        return C20842g.m97842g(C20834e1.m97804b(), new d(str, str2, str3, null), interfaceC2014e);
    }
}
