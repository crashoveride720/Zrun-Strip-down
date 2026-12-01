package p035bp;

import bo.InterfaceC2014e;
import co.C2524c;
import p020ap.C1318n;
import p020ap.InterfaceC1313i;
import p020ap.InterfaceC1327w;
import p314eo.AbstractC13433d;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;

/* JADX INFO: renamed from: bp.h */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C2034h {

    /* JADX INFO: renamed from: bp.h$a */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", m71961f = "Channels.kt", m71962l = {32, 33}, m71963m = "emitAllImpl$FlowKt__ChannelsKt")
    public static final class a<T> extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f9331h;

        /* JADX INFO: renamed from: i */
        public Object f9332i;

        /* JADX INFO: renamed from: j */
        public Object f9333j;

        /* JADX INFO: renamed from: k */
        public boolean f9334k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f9335l;

        /* JADX INFO: renamed from: m */
        public int f9336m;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f9335l = obj;
            this.f9336m |= Integer.MIN_VALUE;
            return C2034h.m8731d(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final <T> InterfaceC2026d<T> m8729b(InterfaceC1327w<? extends T> interfaceC1327w) {
        return new C2022b(interfaceC1327w, true, null, 0, null, 28, null);
    }

    /* JADX INFO: renamed from: c */
    public static final <T> Object m8730c(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC1327w<? extends T> interfaceC1327w, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        Object objM8731d = m8731d(interfaceC2028e, interfaceC1327w, true, interfaceC2014e);
        return objM8731d == C2524c.m10689f() ? objM8731d : C20221e0.f100007a;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0071  */
    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    /* JADX WARN: Code duplicated, block: B:30:0x007e A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #0 {all -> 0x003c, blocks: (B:13:0x0036, B:24:0x0061, B:28:0x0076, B:30:0x007e, B:20:0x0053, B:23:0x005d), top: B:42:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0095  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0090, code lost:
    
        if (r2.emit(r9, r0) == r1) goto L32;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0090 -> B:14:0x0039). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m8731d(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC1327w<? extends T> interfaceC1327w, boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        a aVar;
        InterfaceC1313i<? extends T> it;
        InterfaceC1313i<? extends T> interfaceC1313i;
        InterfaceC2028e<? super T> interfaceC2028e2;
        Object objMo7060b;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i10 = aVar.f9336m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f9336m = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2014e);
            }
        } else {
            aVar = new a(interfaceC2014e);
        }
        Object obj = aVar.f9335l;
        Object objM10689f = C2524c.m10689f();
        int i11 = aVar.f9336m;
        try {
            if (i11 == 0) {
                C20234p.m95621b(obj);
                C2030f.m8711q(interfaceC2028e);
                it = interfaceC1327w.iterator();
                aVar.f9331h = interfaceC2028e;
                aVar.f9332i = interfaceC1327w;
                aVar.f9333j = it;
                aVar.f9334k = z10;
                aVar.f9336m = 1;
                objMo7060b = it.mo7060b(aVar);
                if (objMo7060b == objM10689f) {
                    interfaceC2028e2 = interfaceC2028e;
                    interfaceC1313i = it;
                    obj = objMo7060b;
                    if (!((Boolean) obj).booleanValue()) {
                        if (z10) {
                            C1318n.m7135a(interfaceC1327w, null);
                        }
                        return C20221e0.f100007a;
                    }
                    T next = interfaceC1313i.next();
                    aVar.f9331h = interfaceC2028e2;
                    aVar.f9332i = interfaceC1327w;
                    aVar.f9333j = interfaceC1313i;
                    aVar.f9334k = z10;
                    aVar.f9336m = 2;
                }
                return objM10689f;
            }
            if (i11 == 1) {
                z10 = aVar.f9334k;
                interfaceC1313i = (InterfaceC1313i) aVar.f9333j;
                interfaceC1327w = (InterfaceC1327w) aVar.f9332i;
                interfaceC2028e2 = (InterfaceC2028e) aVar.f9331h;
                C20234p.m95621b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    if (z10) {
                        C1318n.m7135a(interfaceC1327w, null);
                    }
                    return C20221e0.f100007a;
                }
                T next2 = interfaceC1313i.next();
                aVar.f9331h = interfaceC2028e2;
                aVar.f9332i = interfaceC1327w;
                aVar.f9333j = interfaceC1313i;
                aVar.f9334k = z10;
                aVar.f9336m = 2;
            } else {
                if (i11 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z10 = aVar.f9334k;
                interfaceC1313i = (InterfaceC1313i) aVar.f9333j;
                interfaceC1327w = (InterfaceC1327w) aVar.f9332i;
                interfaceC2028e2 = (InterfaceC2028e) aVar.f9331h;
                C20234p.m95621b(obj);
            }
            it = interfaceC1313i;
            interfaceC2028e = interfaceC2028e2;
            aVar.f9331h = interfaceC2028e;
            aVar.f9332i = interfaceC1327w;
            aVar.f9333j = it;
            aVar.f9334k = z10;
            aVar.f9336m = 1;
            objMo7060b = it.mo7060b(aVar);
            if (objMo7060b == objM10689f) {
                interfaceC2028e2 = interfaceC2028e;
                interfaceC1313i = it;
                obj = objMo7060b;
                if (!((Boolean) obj).booleanValue()) {
                    if (z10) {
                        C1318n.m7135a(interfaceC1327w, null);
                    }
                    return C20221e0.f100007a;
                }
                T next3 = interfaceC1313i.next();
                aVar.f9331h = interfaceC2028e2;
                aVar.f9332i = interfaceC1327w;
                aVar.f9333j = interfaceC1313i;
                aVar.f9334k = z10;
                aVar.f9336m = 2;
            }
            return objM10689f;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                if (z10) {
                    C1318n.m7135a(interfaceC1327w, th2);
                }
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static final <T> InterfaceC2026d<T> m8732e(InterfaceC1327w<? extends T> interfaceC1327w) {
        return new C2022b(interfaceC1327w, false, null, 0, null, 28, null);
    }
}
