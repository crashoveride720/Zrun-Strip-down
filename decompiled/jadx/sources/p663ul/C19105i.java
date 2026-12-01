package p663ul;

import bo.InterfaceC2014e;
import ca.C2159b;
import cm.C2244b1;
import cm.C2247c1;
import cm.C2250d1;
import cm.C2256f1;
import co.C2524c;
import com.drake.net.exception.NetException;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.reflect.C15552r;
import ma.C15935b;
import ma.C15938e;
import ma.C15939f;
import ma.EnumC15937d;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import np.AbstractC16581b;
import np.C16589f;
import np.C16613x;
import okhttp3.Response;
import p034bl.C1635d;
import p278d8.C13028e;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p411ja.C14805a;
import p467lq.C15836a;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p766yo.AbstractC20858j0;
import p766yo.C20834e1;
import p766yo.C20835e2;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.C20923y2;
import p766yo.InterfaceC20863k0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: ul.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C19105i extends C1635d {

    /* JADX INFO: renamed from: c */
    public static final a f96839c = new a(null);

    /* JADX INFO: renamed from: b */
    public final AbstractC16581b f96840b = C16613x.m83265b(null, new InterfaceC16567l() { // from class: ul.h
        @Override // no.InterfaceC16567l
        public final Object invoke(Object obj) {
            return C19105i.m92542b((C16589f) obj);
        }
    }, 1, null);

    /* JADX INFO: renamed from: ul.i$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.repository.ScheduleRepository", m71961f = "ScheduleRepository.kt", m71962l = {32}, m71963m = "sendScheduleRequest-BWLJW6A")
    public static final class b extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f96841h;

        /* JADX INFO: renamed from: i */
        public Object f96842i;

        /* JADX INFO: renamed from: j */
        public Object f96843j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f96844k;

        /* JADX INFO: renamed from: m */
        public int f96846m;

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.f96844k = obj;
            this.f96846m |= Integer.MIN_VALUE;
            Object objM92543c = C19105i.this.m92543c(null, null, null, this);
            return objM92543c == C2524c.m10689f() ? objM92543c : C20233o.m95610a(objM92543c);
        }
    }

    /* JADX INFO: renamed from: b */
    public static C20221e0 m92542b(C16589f c16589f) {
        c16589f.getClass();
        c16589f.m83186e(true);
        return C20221e0.f100007a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m92543c(String str, String str2, String str3, InterfaceC2014e<? super C20233o<C2256f1>> interfaceC2014e) throws Throwable {
        b bVar;
        if (interfaceC2014e instanceof b) {
            bVar = (b) interfaceC2014e;
            int i10 = bVar.f96846m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f96846m = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC2014e);
            }
        } else {
            bVar = new b(interfaceC2014e);
        }
        Object objM97842g = bVar.f96844k;
        Object objM10689f = C2524c.m10689f();
        int i11 = bVar.f96846m;
        if (i11 == 0) {
            C20234p.m95621b(objM97842g);
            AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
            c cVar = new c(str2, str, str3, this, null);
            bVar.f96841h = C13441l.m71974a(str);
            bVar.f96842i = C13441l.m71974a(str2);
            bVar.f96843j = C13441l.m71974a(str3);
            bVar.f96846m = 1;
            objM97842g = C20842g.m97842g(abstractC20858j0M97804b, cVar, bVar);
            if (objM97842g == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objM97842g);
        }
        return ((C20233o) objM97842g).m95619j();
    }

    /* JADX INFO: renamed from: ul.i$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: ul.i$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.repository.ScheduleRepository$sendScheduleRequest$2", m71961f = "ScheduleRepository.kt", m71962l = {57}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20233o<? extends C2256f1>>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f96847h;

        /* JADX INFO: renamed from: i */
        public Object f96848i;

        /* JADX INFO: renamed from: j */
        public Object f96849j;

        /* JADX INFO: renamed from: k */
        public int f96850k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f96851l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ String f96852m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ String f96853n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ String f96854o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ C19105i f96855p;

        /* JADX INFO: renamed from: ul.i$c$a */
        @InterfaceC13435f(m71960c = "com.drake.net.NetCoroutineKt$Post$1", m71961f = "NetCoroutine.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C2256f1>, Object> {

            /* JADX INFO: renamed from: h */
            public int f96856h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f96857i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f96858j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object f96859k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC16567l f96860l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Object obj, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f96858j = str;
                this.f96859k = obj;
                this.f96860l = interfaceC16567l;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f96858j, this.f96859k, this.f96860l, interfaceC2014e);
                aVar.f96857i = obj;
                return aVar;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C2256f1> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f96856h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f96857i;
                C20835e2.m97812f(interfaceC20877n0.mo5312Z());
                C15935b c15935b = new C15935b();
                String str = this.f96858j;
                Object obj2 = this.f96859k;
                InterfaceC16567l interfaceC16567l = this.f96860l;
                c15935b.m81405u(str);
                c15935b.mo81404t(EnumC15937d.POST);
                c15935b.m81401q(interfaceC20877n0.mo5312Z().mo6504j(InterfaceC20863k0.f102079o1));
                c15935b.m81406v(obj2);
                if (interfaceC16567l != null) {
                    interfaceC16567l.invoke(c15935b);
                }
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15935b.m81395k(), C15512k0.m79901j(C2256f1.class));
                Response responseExecute = c15935b.m81394j().newCall(c15935b.mo81390f()).execute();
                try {
                    Object objMo73705a = C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79901j(C2256f1.class)), responseExecute);
                    if (objMo73705a != null) {
                        return (C2256f1) objMo73705a;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.zijun.zrun.model.ScheduleResponseModel");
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
        public c(String str, String str2, String str3, C19105i c19105i, InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f96852m = str;
            this.f96853n = str2;
            this.f96854o = str3;
            this.f96855p = c19105i;
        }

        /* JADX INFO: renamed from: j */
        public static C20221e0 m92544j(C2250d1 c2250d1, String str, C15935b c15935b) {
            AbstractC16581b.a aVar = AbstractC16581b.f86297d;
            aVar.m83166d();
            c15935b.m81407A(aVar.m83164b(C2250d1.Companion.serializer(), c2250d1));
            c15935b.m81402r("Content-Type", "application/json");
            c15935b.m81402r("Accept", "text/event-stream");
            c15935b.m81402r("Authorization", "Bearer " + str);
            return C20221e0.f100007a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            c cVar = new c(this.f96852m, this.f96853n, this.f96854o, this.f96855p, interfaceC2014e);
            cVar.f96851l = obj;
            return cVar;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20233o<C2256f1>> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM95611b;
            Object objMo76751o0;
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f96851l;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f96850k;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    final C2250d1 c2250d1 = new C2250d1("7416362418594562048", this.f96852m, new C2247c1(this.f96853n, this.f96854o), new C2244b1("429725", (String) null, 2, (C15509j) null), false);
                    C15836a.f84054a.m80962q(this.f96855p.m8335a()).mo80953a("发送日程请求: " + this.f96853n, new Object[0]);
                    final String str = "eb98cdd569d793d1befbe6061cc664d3:YjY3OTQ4MGQ4NTQ3N2VlYjM5MmZlNzUx";
                    C14805a c14805a = new C14805a(C20852i.m97863b(interfaceC20877n0, C20834e1.m97804b().mo6503f1(C20923y2.m98072b(null, 1, null)), null, new a("https://xingchen-api.xf-yun.com/workflow/v1/chat/completions", null, new InterfaceC16567l() { // from class: ul.j
                        @Override // no.InterfaceC16567l
                        public final Object invoke(Object obj2) {
                            return C19105i.c.m92544j(c2250d1, str, (C15935b) obj2);
                        }
                    }, null), 2, null));
                    this.f96851l = C13441l.m71974a(interfaceC20877n0);
                    this.f96847h = C13441l.m71974a(c2250d1);
                    this.f96848i = C13441l.m71974a("https://xingchen-api.xf-yun.com/workflow/v1/chat/completions");
                    this.f96849j = C13441l.m71974a("eb98cdd569d793d1befbe6061cc664d3:YjY3OTQ4MGQ4NTQ3N2VlYjM5MmZlNzUx");
                    this.f96850k = 1;
                    objMo76751o0 = c14805a.mo76751o0(this);
                    if (objMo76751o0 == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    objMo76751o0 = obj;
                }
                C2256f1 c2256f1 = (C2256f1) objMo76751o0;
                C15836a.f84054a.m80962q(this.f96855p.m8335a()).mo80953a("日程响应: " + c2256f1, new Object[0]);
                objM95611b = C20233o.m95611b(c2256f1);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(this.f96855p.m8335a()).mo80955c(e10, "日程请求失败", new Object[0]);
                C20233o.a aVar = C20233o.f100018b;
                objM95611b = C20233o.m95611b(C20234p.m95620a(e10));
            }
            return C20233o.m95610a(objM95611b);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20233o<? extends C2256f1>> interfaceC2014e) {
            return invoke2(interfaceC20877n0, (InterfaceC2014e<? super C20233o<C2256f1>>) interfaceC2014e);
        }
    }
}
