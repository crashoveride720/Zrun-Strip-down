package p267cp;

import bo.C2019j;
import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import java.util.ArrayList;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import p020ap.C1323s;
import p020ap.EnumC1304a;
import p020ap.InterfaceC1325u;
import p020ap.InterfaceC1327w;
import p035bp.C2030f;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20771a0;
import p766yo.C20881o0;
import p766yo.C20893r0;
import p766yo.EnumC20885p0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: cp.e */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12885e<T> implements InterfaceC12897q<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2018i f73075a;

    /* JADX INFO: renamed from: b */
    public final int f73076b;

    /* JADX INFO: renamed from: c */
    public final EnumC1304a f73077c;

    /* JADX INFO: renamed from: cp.e$a */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", m71961f = "ChannelFlow.kt", m71962l = {119}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f73078h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f73079i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC2028e<T> f73080j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ AbstractC12885e<T> f73081k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC2028e<? super T> interfaceC2028e, AbstractC12885e<T> abstractC12885e, InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f73080j = interfaceC2028e;
            this.f73081k = abstractC12885e;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            a aVar = new a(this.f73080j, this.f73081k, interfaceC2014e);
            aVar.f73079i = obj;
            return aVar;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f73078h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f73079i;
                InterfaceC2028e<T> interfaceC2028e = this.f73080j;
                InterfaceC1327w<T> interfaceC1327wMo8630n = this.f73081k.mo8630n(interfaceC20877n0);
                this.f73078h = 1;
                if (C2030f.m8709o(interfaceC2028e, interfaceC1327wMo8630n, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: cp.e$b */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.internal.ChannelFlow$collectToFun$1", m71961f = "ChannelFlow.kt", m71962l = {56}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC1325u<? super T>, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f73082h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f73083i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AbstractC12885e<T> f73084j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC12885e<T> abstractC12885e, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f73084j = abstractC12885e;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            b bVar = new b(this.f73084j, interfaceC2014e);
            bVar.f73083i = obj;
            return bVar;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f73082h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC1325u<? super T> interfaceC1325u = (InterfaceC1325u) this.f73083i;
                AbstractC12885e<T> abstractC12885e = this.f73084j;
                this.f73082h = 1;
                if (abstractC12885e.mo8627i(interfaceC1325u, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC1325u<? super T> interfaceC1325u, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC1325u, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public AbstractC12885e(InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a) {
        this.f73075a = interfaceC2018i;
        this.f73076b = i10;
        this.f73077c = enumC1304a;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ <T> Object m69717h(AbstractC12885e<T> abstractC12885e, InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM98021e = C20881o0.m98021e(new a(interfaceC2028e, abstractC12885e, null), interfaceC2014e);
        return objM98021e == C2524c.m10689f() ? objM98021e : C20221e0.f100007a;
    }

    @Override // p035bp.InterfaceC2026d
    /* JADX INFO: renamed from: a */
    public Object mo1397a(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return m69717h(this, interfaceC2028e, interfaceC2014e);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    @Override // p267cp.InterfaceC12897q
    /* JADX INFO: renamed from: c */
    public InterfaceC2026d<T> mo8668c(InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a) {
        InterfaceC2018i interfaceC2018iMo6503f1 = interfaceC2018i.mo6503f1(this.f73075a);
        if (enumC1304a == EnumC1304a.SUSPEND) {
            int i11 = this.f73076b;
            if (i11 != -3) {
                if (i10 == -3) {
                    i10 = i11;
                } else if (i11 != -2) {
                    if (i10 == -2) {
                        i10 = i11;
                    } else {
                        i10 += i11;
                        if (i10 < 0) {
                            i10 = Integer.MAX_VALUE;
                        }
                    }
                }
            }
            enumC1304a = this.f73077c;
        }
        return (C15526s.m79938b(interfaceC2018iMo6503f1, this.f73075a) && i10 == this.f73076b && enumC1304a == this.f73077c) ? this : mo8628j(interfaceC2018iMo6503f1, i10, enumC1304a);
    }

    /* JADX INFO: renamed from: g */
    public String mo8626g() {
        return null;
    }

    /* JADX INFO: renamed from: i */
    public abstract Object mo8627i(InterfaceC1325u<? super T> interfaceC1325u, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: j */
    public abstract AbstractC12885e<T> mo8628j(InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a);

    /* JADX INFO: renamed from: k */
    public InterfaceC2026d<T> mo8629k() {
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC16571p<InterfaceC1325u<? super T>, InterfaceC2014e<? super C20221e0>, Object> m69718l() {
        return new b(this, null);
    }

    /* JADX INFO: renamed from: m */
    public final int m69719m() {
        int i10 = this.f73076b;
        if (i10 == -3) {
            return -2;
        }
        return i10;
    }

    /* JADX INFO: renamed from: n */
    public InterfaceC1327w<T> mo8630n(InterfaceC20877n0 interfaceC20877n0) {
        return C1323s.m7142c(interfaceC20877n0, this.f73075a, m69719m(), this.f73077c, EnumC20885p0.ATOMIC, null, m69718l(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strMo8626g = mo8626g();
        if (strMo8626g != null) {
            arrayList.add(strMo8626g);
        }
        if (this.f73075a != C2019j.f9277a) {
            arrayList.add("context=" + this.f73075a);
        }
        if (this.f73076b != -3) {
            arrayList.add("capacity=" + this.f73076b);
        }
        if (this.f73077c != EnumC1304a.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.f73077c);
        }
        return C20893r0.m98038a(this) + '[' + C20771a0.m97542h0(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
