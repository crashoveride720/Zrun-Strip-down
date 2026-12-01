package p291dq;

import bo.InterfaceC2014e;
import co.C2524c;
import iq.InterfaceC14698b;
import okhttp3.Call;
import p314eo.AbstractC13433d;
import p314eo.InterfaceC13435f;
import p444kq.C15579m;
import p444kq.C15582p;
import p614rp.C18248r0;
import p739xn.C20234p;
import p792zp.InterfaceC21380a;

/* JADX INFO: renamed from: dq.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C13221a<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21380a f74340a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC14698b<T> f74341b;

    /* JADX INFO: renamed from: dq.a$a */
    @InterfaceC13435f(m71960c = "rxhttp.wrapper.coroutines.CallAwait", m71961f = "CallAwait.kt", m71962l = {28}, m71963m = "await")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f74342h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f74343i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C13221a<T> f74344j;

        /* JADX INFO: renamed from: k */
        public int f74345k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C13221a<T> c13221a, InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
            this.f74344j = c13221a;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f74343i = obj;
            this.f74345k |= Integer.MIN_VALUE;
            return this.f74344j.m70980a(this);
        }
    }

    public C13221a(InterfaceC21380a interfaceC21380a, InterfaceC14698b<T> interfaceC14698b) {
        interfaceC21380a.getClass();
        interfaceC14698b.getClass();
        this.f74340a = interfaceC21380a;
        this.f74341b = interfaceC14698b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public Object m70980a(InterfaceC2014e<? super T> interfaceC2014e) throws Throwable {
        a aVar;
        Call call;
        Throwable th2;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f74345k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f74345k = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, interfaceC2014e);
            }
        } else {
            aVar = new a(this, interfaceC2014e);
        }
        Object obj = aVar.f74343i;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f74345k;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            try {
                Call callNewCall = this.f74340a.newCall();
                InterfaceC14698b<T> interfaceC14698b = this.f74341b;
                aVar.f74342h = callNewCall;
                aVar.f74345k = 1;
                Object objM80071a = C15582p.m80071a(callNewCall, interfaceC14698b, aVar);
                return objM80071a == objM10689f ? objM10689f : objM80071a;
            } catch (Throwable th3) {
                call = null;
                th2 = th3;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            call = (Call) aVar.f74342h;
            try {
                C20234p.m95621b(obj);
                return obj;
            } catch (Throwable th4) {
                th2 = th4;
            }
        }
        C15579m.m80058l(call, th2);
        throw th2;
    }
}
