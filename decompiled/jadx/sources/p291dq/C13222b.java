package p291dq;

import bo.InterfaceC2014e;
import co.C2524c;
import iq.InterfaceC14698b;
import p035bp.AbstractC2020a;
import p035bp.InterfaceC2028e;
import p314eo.AbstractC13433d;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p767yp.C20928a;
import p792zp.InterfaceC21380a;

/* JADX INFO: renamed from: dq.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C13222b<T> extends AbstractC2020a<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC21380a f74346a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC14698b<T> f74347b;

    /* JADX INFO: renamed from: dq.b$a */
    @InterfaceC13435f(m71960c = "rxhttp.wrapper.coroutines.CallFlow", m71961f = "CallFlow.kt", m71962l = {34, 34}, m71963m = "collectSafely")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f74348h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f74349i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C13222b<T> f74350j;

        /* JADX INFO: renamed from: k */
        public int f74351k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C13222b<T> c13222b, InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
            this.f74350j = c13222b;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f74349i = obj;
            this.f74351k |= Integer.MIN_VALUE;
            return this.f74350j.mo8624g(null, this);
        }
    }

    public C13222b(InterfaceC21380a interfaceC21380a, InterfaceC14698b<T> interfaceC14698b) {
        interfaceC21380a.getClass();
        interfaceC14698b.getClass();
        this.f74346a = interfaceC21380a;
        this.f74347b = interfaceC14698b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        if (r6.emit(r7, r0) == r1) goto L21;
     */
    @Override // p035bp.AbstractC2020a
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo8624g(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        a aVar;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f74351k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f74351k = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, interfaceC2014e);
            }
        } else {
            aVar = new a(this, interfaceC2014e);
        }
        Object objM70980a = aVar.f74349i;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f74351k;
        if (i11 == 0) {
            C20234p.m95621b(objM70980a);
            C13221a c13221aM98081a = C20928a.m98081a(this.f74346a, this.f74347b);
            aVar.f74348h = interfaceC2028e;
            aVar.f74351k = 1;
            objM70980a = c13221aM98081a.m70980a(aVar);
            if (objM70980a != objM10689f) {
            }
            return objM10689f;
        }
        if (i11 == 1) {
            interfaceC2028e = (InterfaceC2028e) aVar.f74348h;
            C20234p.m95621b(objM70980a);
        } else {
            if (i11 != 2) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objM70980a);
        }
        return C20221e0.f100007a;
        aVar.f74348h = null;
        aVar.f74351k = 2;
    }
}
