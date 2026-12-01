package p663ul;

import bo.InterfaceC2014e;
import ca.C2159b;
import cm.C2299w;
import co.C2524c;
import com.drake.net.exception.NetException;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C15512k0;
import kotlin.reflect.C15552r;
import ma.C15935b;
import ma.C15938e;
import ma.C15939f;
import ma.EnumC15937d;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import okhttp3.Response;
import p278d8.C13028e;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p411ja.C14805a;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20835e2;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.C20923y2;
import p766yo.InterfaceC20863k0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: ul.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C19103g {

    /* JADX INFO: renamed from: ul.g$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.repository.DialPreviewRepository$getClockDialPreviewList$2", m71961f = "DialPreviewRepository.kt", m71962l = {23}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C2299w>, Object> {

        /* JADX INFO: renamed from: h */
        public int f96831h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f96832i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f96833j;

        /* JADX INFO: renamed from: ul.g$a$a, reason: collision with other inner class name */
        @InterfaceC13435f(m71960c = "com.drake.net.NetCoroutineKt$Post$1", m71961f = "NetCoroutine.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class C21781a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C2299w>, Object> {

            /* JADX INFO: renamed from: h */
            public int f96834h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f96835i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f96836j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object f96837k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC16567l f96838l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21781a(String str, Object obj, InterfaceC16567l interfaceC16567l, InterfaceC2014e interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f96836j = str;
                this.f96837k = obj;
                this.f96838l = interfaceC16567l;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                C21781a c21781a = new C21781a(this.f96836j, this.f96837k, this.f96838l, interfaceC2014e);
                c21781a.f96835i = obj;
                return c21781a;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C2299w> interfaceC2014e) {
                return ((C21781a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f96834h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f96835i;
                C20835e2.m97812f(interfaceC20877n0.mo5312Z());
                C15935b c15935b = new C15935b();
                String str = this.f96836j;
                Object obj2 = this.f96837k;
                InterfaceC16567l interfaceC16567l = this.f96838l;
                c15935b.m81405u(str);
                c15935b.mo81404t(EnumC15937d.POST);
                c15935b.m81401q(interfaceC20877n0.mo5312Z().mo6504j(InterfaceC20863k0.f102079o1));
                c15935b.m81406v(obj2);
                if (interfaceC16567l != null) {
                    interfaceC16567l.invoke(c15935b);
                }
                C2159b.f9801a.m9171h();
                C15938e.m81425d(c15935b.m81395k(), C15512k0.m79901j(C2299w.class));
                Response responseExecute = c15935b.m81394j().newCall(c15935b.mo81390f()).execute();
                try {
                    Object objMo73705a = C15939f.m81427a(responseExecute.request()).mo73705a(C15552r.m79966f(C15512k0.m79901j(C2299w.class)), responseExecute);
                    if (objMo73705a != null) {
                        return (C2299w) objMo73705a;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.zijun.zrun.model.DialPreviewResponse");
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
        public a(String str, InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f96833j = str;
        }

        /* JADX INFO: renamed from: j */
        public static C20221e0 m92541j(String str, C15935b c15935b) {
            c15935b.m81412F("adaptNum", str);
            return C20221e0.f100007a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            a aVar = new a(this.f96833j, interfaceC2014e);
            aVar.f96832i = obj;
            return aVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C2299w> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f96832i;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f96831h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                final String str = this.f96833j;
                C14805a c14805a = new C14805a(C20852i.m97863b(interfaceC20877n0, C20834e1.m97804b().mo6503f1(C20923y2.m98072b(null, 1, null)), null, new C21781a("https://www.zgntec.com/hy-cloud/app/clockdial/preview", null, new InterfaceC16567l() { // from class: ul.f
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj2) {
                        return C19103g.a.m92541j(str, (C15935b) obj2);
                    }
                }, null), 2, null));
                this.f96832i = C13441l.m71974a(interfaceC20877n0);
                this.f96831h = 1;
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
            return (C2299w) obj;
        }
    }

    /* JADX INFO: renamed from: a */
    public final Object m92540a(String str, InterfaceC2014e<? super C2299w> interfaceC2014e) {
        return C20842g.m97842g(C20834e1.m97804b(), new a(str, null), interfaceC2014e);
    }
}
