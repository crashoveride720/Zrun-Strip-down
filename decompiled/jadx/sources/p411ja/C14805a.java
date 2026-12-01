package p411ja;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import com.drake.net.exception.NetException;
import com.drake.net.exception.URLParseException;
import java.util.concurrent.CancellationException;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p314eo.AbstractC13433d;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20796n;
import p766yo.InterfaceC20844g1;
import p766yo.InterfaceC20896s;
import p766yo.InterfaceC20904u;
import p766yo.InterfaceC20905u0;

/* JADX INFO: renamed from: ja.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C14805a<M> implements InterfaceC20905u0<M> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC20905u0<M> f80580a;

    /* JADX INFO: renamed from: ja.a$a */
    @InterfaceC13435f(m71960c = "com.drake.net.internal.NetDeferred", m71961f = "NetDeferred.kt", m71962l = {38}, m71963m = "await")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f80581h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f80582i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C14805a<M> f80583j;

        /* JADX INFO: renamed from: k */
        public int f80584k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C14805a<M> c14805a, InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
            this.f80583j = c14805a;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f80582i = obj;
            this.f80584k |= Integer.MIN_VALUE;
            return this.f80583j.mo76751o0(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C14805a(InterfaceC20905u0<? extends M> interfaceC20905u0) {
        interfaceC20905u0.getClass();
        this.f80580a = interfaceC20905u0;
    }

    @Override // p766yo.InterfaceC20820b2
    /* JADX INFO: renamed from: D */
    public Object mo76746D(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return this.f80580a.mo76746D(interfaceC2014e);
    }

    @Override // p766yo.InterfaceC20820b2
    /* JADX INFO: renamed from: F */
    public CancellationException mo76747F() {
        return this.f80580a.mo76747F();
    }

    @Override // bo.InterfaceC2018i.b, bo.InterfaceC2018i
    /* JADX INFO: renamed from: c */
    public InterfaceC2018i mo6501c(InterfaceC2018i.c<?> cVar) {
        cVar.getClass();
        return this.f80580a.mo6501c(cVar);
    }

    @Override // bo.InterfaceC2018i.b, bo.InterfaceC2018i
    /* JADX INFO: renamed from: d */
    public <R> R mo6502d(R r10, InterfaceC16571p<? super R, ? super InterfaceC2018i.b, ? extends R> interfaceC16571p) {
        interfaceC16571p.getClass();
        return (R) this.f80580a.mo6502d(r10, interfaceC16571p);
    }

    @Override // p766yo.InterfaceC20820b2, p020ap.InterfaceC1327w
    /* JADX INFO: renamed from: e */
    public void mo7028e(CancellationException cancellationException) {
        this.f80580a.mo7028e(cancellationException);
    }

    @Override // bo.InterfaceC2018i
    /* JADX INFO: renamed from: f1 */
    public InterfaceC2018i mo6503f1(InterfaceC2018i interfaceC2018i) {
        interfaceC2018i.getClass();
        return this.f80580a.mo6503f1(interfaceC2018i);
    }

    @Override // p766yo.InterfaceC20820b2
    /* JADX INFO: renamed from: g1 */
    public InterfaceC20896s mo76748g1(InterfaceC20904u interfaceC20904u) {
        interfaceC20904u.getClass();
        return this.f80580a.mo76748g1(interfaceC20904u);
    }

    @Override // bo.InterfaceC2018i.b
    public InterfaceC2018i.c<?> getKey() {
        return this.f80580a.getKey();
    }

    @Override // p766yo.InterfaceC20820b2
    /* JADX INFO: renamed from: h1 */
    public InterfaceC20844g1 mo76749h1(InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l) {
        interfaceC16567l.getClass();
        return this.f80580a.mo76749h1(interfaceC16567l);
    }

    @Override // p766yo.InterfaceC20820b2
    public boolean isActive() {
        return this.f80580a.isActive();
    }

    @Override // p766yo.InterfaceC20820b2
    public boolean isCancelled() {
        return this.f80580a.isCancelled();
    }

    @Override // bo.InterfaceC2018i.b, bo.InterfaceC2018i
    /* JADX INFO: renamed from: j */
    public <E extends InterfaceC2018i.b> E mo6504j(InterfaceC2018i.c<E> cVar) {
        cVar.getClass();
        return (E) this.f80580a.mo6504j(cVar);
    }

    @Override // p766yo.InterfaceC20905u0
    /* JADX INFO: renamed from: n */
    public M mo76750n() {
        return this.f80580a.mo76750n();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p766yo.InterfaceC20905u0
    /* JADX INFO: renamed from: o0 */
    public Object mo76751o0(InterfaceC2014e<? super M> interfaceC2014e) throws Exception {
        a aVar;
        String str;
        String str2;
        Exception e10;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f80584k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f80584k = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, interfaceC2014e);
            }
        } else {
            aVar = new a(this, interfaceC2014e);
        }
        Object obj = aVar.f80582i;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f80584k;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            stackTrace.getClass();
            StackTraceElement stackTraceElement = (StackTraceElement) C20796n.m97670L(stackTrace, 1);
            if (stackTraceElement != null) {
                str = " ...(" + stackTraceElement.getFileName() + ':' + stackTraceElement.getLineNumber() + ')';
            } else {
                str = null;
            }
            try {
                InterfaceC20905u0<M> interfaceC20905u0 = this.f80580a;
                aVar.f80581h = str;
                aVar.f80584k = 1;
                Object objMo76751o0 = interfaceC20905u0.mo76751o0(aVar);
                return objMo76751o0 == objM10689f ? objM10689f : objMo76751o0;
            } catch (Exception e11) {
                str2 = str;
                e10 = e11;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = (String) aVar.f80581h;
            try {
                C20234p.m95621b(obj);
                return obj;
            } catch (Exception e12) {
                e10 = e12;
            }
        }
        if (str2 != null && (e10 instanceof NetException)) {
            ((NetException) e10).setOccurred(str2);
        } else if (str2 != null && (e10 instanceof URLParseException)) {
            ((URLParseException) e10).setOccurred(str2);
        }
        throw e10;
    }

    @Override // p766yo.InterfaceC20820b2
    public boolean start() {
        return this.f80580a.start();
    }

    @Override // p766yo.InterfaceC20820b2
    /* JADX INFO: renamed from: x0 */
    public InterfaceC20844g1 mo76752x0(boolean z10, boolean z11, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l) {
        interfaceC16567l.getClass();
        return this.f80580a.mo76752x0(z10, z11, interfaceC16567l);
    }
}
