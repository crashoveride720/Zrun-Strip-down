package p035bp;

import bo.InterfaceC2014e;
import co.C2524c;
import p267cp.C12902v;
import p314eo.AbstractC13433d;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: bp.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2020a<T> implements InterfaceC2026d<T> {

    /* JADX INFO: renamed from: bp.a$a */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.AbstractFlow", m71961f = "Flow.kt", m71962l = {226}, m71963m = "collect")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f9278h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f9279i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AbstractC2020a<T> f9280j;

        /* JADX INFO: renamed from: k */
        public int f9281k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC2020a<T> abstractC2020a, InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
            this.f9280j = abstractC2020a;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f9279i = obj;
            this.f9281k |= Integer.MIN_VALUE;
            return this.f9280j.mo1397a(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p035bp.InterfaceC2026d
    /* JADX INFO: renamed from: a */
    public final Object mo1397a(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        a aVar;
        Throwable th2;
        C12902v c12902v;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f9281k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f9281k = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, interfaceC2014e);
            }
        } else {
            aVar = new a(this, interfaceC2014e);
        }
        Object obj = aVar.f9279i;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f9281k;
        if (i11 != 0) {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c12902v = (C12902v) aVar.f9278h;
            try {
                C20234p.m95621b(obj);
                c12902v.releaseIntercepted();
                return C20221e0.f100007a;
            } catch (Throwable th3) {
                th2 = th3;
                c12902v.releaseIntercepted();
                throw th2;
            }
        }
        C20234p.m95621b(obj);
        C12902v c12902v2 = new C12902v(interfaceC2028e, aVar.getContext());
        try {
            aVar.f9278h = c12902v2;
            aVar.f9281k = 1;
            if (mo8624g(c12902v2, aVar) == objM10689f) {
                return objM10689f;
            }
            c12902v = c12902v2;
            c12902v.releaseIntercepted();
            return C20221e0.f100007a;
        } catch (Throwable th4) {
            th2 = th4;
            c12902v = c12902v2;
            c12902v.releaseIntercepted();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public abstract Object mo8624g(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2014e<? super C20221e0> interfaceC2014e);
}
