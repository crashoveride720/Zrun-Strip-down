package p348g7;

import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.InterfaceC1022d;
import androidx.lifecycle.InterfaceC1047p;
import androidx.lifecycle.LifecycleOwner;
import bo.InterfaceC2014e;
import co.C2523b;
import co.C2524c;
import kotlin.jvm.internal.C15510j0;
import p314eo.AbstractC13433d;
import p314eo.C13437h;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p766yo.C20876n;
import p766yo.InterfaceC20867l;

/* JADX INFO: renamed from: g7.r */
/* JADX INFO: loaded from: classes.dex */
public final class C13895r {

    /* JADX INFO: renamed from: g7.r$a */
    @InterfaceC13435f(m71960c = "coil3.util.LifecyclesKt", m71961f = "lifecycles.kt", m71962l = {42}, m71963m = "awaitStarted")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f77205h;

        /* JADX INFO: renamed from: i */
        public Object f77206i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f77207j;

        /* JADX INFO: renamed from: k */
        public int f77208k;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f77207j = obj;
            this.f77208k |= Integer.MIN_VALUE;
            return C13895r.m73679a(null, this);
        }
    }

    /* JADX INFO: renamed from: g7.r$b */
    public static final class b implements InterfaceC1022d {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC20867l<C20221e0> f77209a;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC20867l<? super C20221e0> interfaceC20867l) {
            this.f77209a = interfaceC20867l;
        }

        @Override // androidx.lifecycle.InterfaceC1022d
        public void onStart(LifecycleOwner lifecycleOwner) {
            InterfaceC20867l<C20221e0> interfaceC20867l = this.f77209a;
            C20233o.a aVar = C20233o.f100018b;
            interfaceC20867l.resumeWith(C20233o.m95611b(C20221e0.f100007a));
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008e  */
    /* JADX WARN: Code duplicated, block: B:39:0x009a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, g7.r$b] */
    /* JADX INFO: renamed from: a */
    public static final Object m73679a(AbstractC1035j abstractC1035j, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        a aVar;
        AbstractC1035j abstractC1035j2;
        C15510j0 c15510j0;
        Throwable th2;
        InterfaceC1047p interfaceC1047p;
        InterfaceC1047p interfaceC1047p2;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f77208k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f77208k = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2014e);
            }
        } else {
            aVar = new a(interfaceC2014e);
        }
        Object obj = aVar.f77207j;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f77208k;
        if (i11 != 0) {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c15510j0 = (C15510j0) aVar.f77206i;
            abstractC1035j2 = (AbstractC1035j) aVar.f77205h;
            try {
                C20234p.m95621b(obj);
                interfaceC1047p2 = (InterfaceC1047p) c15510j0.f83335a;
                if (interfaceC1047p2 != null) {
                    abstractC1035j2.mo5296d(interfaceC1047p2);
                }
                return C20221e0.f100007a;
            } catch (Throwable th3) {
                th2 = th3;
                interfaceC1047p = (InterfaceC1047p) c15510j0.f83335a;
                if (interfaceC1047p != null) {
                    abstractC1035j2.mo5296d(interfaceC1047p);
                }
                throw th2;
            }
        }
        C20234p.m95621b(obj);
        if (abstractC1035j.mo5294b().m5305b(AbstractC1035j.b.STARTED)) {
            return C20221e0.f100007a;
        }
        C15510j0 c15510j1 = new C15510j0();
        try {
            aVar.f77205h = abstractC1035j;
            aVar.f77206i = c15510j1;
            aVar.f77208k = 1;
            C20876n c20876n = new C20876n(C2523b.m10686c(aVar), 1);
            c20876n.m97993G();
            ?? bVar = new b(c20876n);
            c15510j1.f83335a = bVar;
            abstractC1035j.mo5293a((InterfaceC1047p) bVar);
            Object objM97990A = c20876n.m97990A();
            if (objM97990A == C2524c.m10689f()) {
                C13437h.m71971c(aVar);
            }
            if (objM97990A == objM10689f) {
                return objM10689f;
            }
            abstractC1035j2 = abstractC1035j;
            c15510j0 = c15510j1;
            interfaceC1047p2 = (InterfaceC1047p) c15510j0.f83335a;
            if (interfaceC1047p2 != null) {
                abstractC1035j2.mo5296d(interfaceC1047p2);
            }
            return C20221e0.f100007a;
        } catch (Throwable th4) {
            abstractC1035j2 = abstractC1035j;
            c15510j0 = c15510j1;
            th2 = th4;
            interfaceC1047p = (InterfaceC1047p) c15510j0.f83335a;
            if (interfaceC1047p != null) {
                abstractC1035j2.mo5296d(interfaceC1047p);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m73680b(AbstractC1035j abstractC1035j, InterfaceC1047p interfaceC1047p) {
        abstractC1035j.mo5296d(interfaceC1047p);
        abstractC1035j.mo5293a(interfaceC1047p);
    }
}
