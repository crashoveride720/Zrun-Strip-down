package p766yo;

import bo.InterfaceC2014e;
import co.C2524c;
import kotlin.jvm.internal.C15510j0;
import no.InterfaceC16571p;
import p314eo.AbstractC13433d;
import p314eo.C13437h;
import p314eo.InterfaceC13435f;
import p315ep.C13444b;
import p614rp.C18248r0;
import p713wo.C19779a;
import p713wo.C19781c;
import p713wo.EnumC19782d;
import p739xn.C20234p;

/* JADX INFO: renamed from: yo.f3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20841f3 {

    /* JADX INFO: renamed from: yo.f3$a */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.TimeoutKt", m71961f = "Timeout.kt", m71962l = {102}, m71963m = "withTimeoutOrNull")
    public static final class a<T> extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public long f102046h;

        /* JADX INFO: renamed from: i */
        public Object f102047i;

        /* JADX INFO: renamed from: j */
        public Object f102048j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f102049k;

        /* JADX INFO: renamed from: l */
        public int f102050l;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f102049k = obj;
            this.f102050l |= Integer.MIN_VALUE;
            return C20841f3.m97835e(0L, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX WARN: Instruction removed from duplicated block: B:9:0x0018, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public static final C20831d3 m97831a(long j10, InterfaceC20913w0 interfaceC20913w0, InterfaceC20820b2 interfaceC20820b2) {
        String strM98066h0;
        InterfaceC20921y0 interfaceC20921y0 = interfaceC20913w0 instanceof InterfaceC20921y0 ? (InterfaceC20921y0) interfaceC20913w0 : null;
        if (interfaceC20921y0 != null) {
            C19779a.a aVar = C19779a.f98543b;
            strM98066h0 = interfaceC20921y0.m98066h0(C19781c.m94384t(j10, EnumC19782d.MILLISECONDS));
            if (strM98066h0 == null) {
                strM98066h0 = "Timed out waiting for " + j10 + " ms";
            }
        } else {
            strM98066h0 = "Timed out waiting for " + j10 + " ms";
        }
        return new C20831d3(strM98066h0, interfaceC20820b2);
    }

    /* JADX INFO: renamed from: b */
    public static final <U, T extends U> Object m97832b(RunnableC20836e3<U, ? super T> runnableC20836e3, InterfaceC16571p<? super InterfaceC20877n0, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p) {
        C20835e2.m97811e(runnableC20836e3, C20917x0.m98064c(runnableC20836e3.f74276d.getContext()).mo70890I0(runnableC20836e3.f102041e, runnableC20836e3, runnableC20836e3.getContext()));
        return C13444b.m71982e(runnableC20836e3, runnableC20836e3, interfaceC16571p);
    }

    /* JADX INFO: renamed from: c */
    public static final <T> Object m97833c(long j10, InterfaceC16571p<? super InterfaceC20877n0, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super T> interfaceC2014e) {
        if (j10 <= 0) {
            throw new C20831d3("Timed out immediately");
        }
        Object objM97832b = m97832b(new RunnableC20836e3(j10, interfaceC2014e), interfaceC16571p);
        if (objM97832b == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97832b;
    }

    /* JADX INFO: renamed from: d */
    public static final <T> Object m97834d(long j10, InterfaceC16571p<? super InterfaceC20877n0, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super T> interfaceC2014e) {
        return m97833c(C20917x0.m98065d(j10), interfaceC16571p, interfaceC2014e);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, yo.e3] */
    /* JADX INFO: renamed from: e */
    public static final <T> Object m97835e(long j10, InterfaceC16571p<? super InterfaceC20877n0, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super T> interfaceC2014e) {
        a aVar;
        C15510j0 c15510j0;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f102050l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f102050l = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2014e);
            }
        } else {
            aVar = new a(interfaceC2014e);
        }
        Object obj = aVar.f102049k;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f102050l;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            if (j10 <= 0) {
                return null;
            }
            C15510j0 c15510j1 = new C15510j0();
            try {
                aVar.f102047i = interfaceC16571p;
                aVar.f102048j = c15510j1;
                aVar.f102046h = j10;
                aVar.f102050l = 1;
                ?? r10 = (T) new RunnableC20836e3(j10, aVar);
                c15510j1.f83335a = r10;
                Object objM97832b = m97832b(r10, interfaceC16571p);
                if (objM97832b == C2524c.m10689f()) {
                    C13437h.m71971c(aVar);
                }
                return objM97832b == objM10689f ? objM10689f : objM97832b;
            } catch (C20831d3 e10) {
                e = e10;
                c15510j0 = c15510j1;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c15510j0 = (C15510j0) aVar.f102048j;
            try {
                C20234p.m95621b(obj);
                return obj;
            } catch (C20831d3 e11) {
                e = e11;
            }
        }
        if (e.f102035a == c15510j0.f83335a) {
            return null;
        }
        throw e;
    }
}
