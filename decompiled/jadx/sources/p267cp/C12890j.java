package p267cp;

import bo.C2019j;
import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import java.util.Iterator;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16571p;
import p020ap.C1323s;
import p020ap.EnumC1304a;
import p020ap.InterfaceC1325u;
import p020ap.InterfaceC1327w;
import p035bp.InterfaceC2026d;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: cp.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C12890j<T> extends AbstractC12885e<T> {

    /* JADX INFO: renamed from: d */
    public final Iterable<InterfaceC2026d<T>> f73108d;

    /* JADX INFO: renamed from: cp.j$a */
    @InterfaceC13435f(m71960c = "kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge$collectTo$2$1", m71961f = "Merge.kt", m71962l = {92}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f73109h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC2026d<T> f73110i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C12906z<T> f73111j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC2026d<? extends T> interfaceC2026d, C12906z<T> c12906z, InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f73110i = interfaceC2026d;
            this.f73111j = c12906z;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new a(this.f73110i, this.f73111j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f73109h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<T> interfaceC2026d = this.f73110i;
                C12906z<T> c12906z = this.f73111j;
                this.f73109h = 1;
                if (interfaceC2026d.mo1397a(c12906z, this) == objM10689f) {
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

    public /* synthetic */ C12890j(Iterable iterable, InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a, int i11, C15509j c15509j) {
        this(iterable, (i11 & 2) != 0 ? C2019j.f9277a : interfaceC2018i, (i11 & 4) != 0 ? -2 : i10, (i11 & 8) != 0 ? EnumC1304a.SUSPEND : enumC1304a);
    }

    @Override // p267cp.AbstractC12885e
    /* JADX INFO: renamed from: i */
    public Object mo8627i(InterfaceC1325u<? super T> interfaceC1325u, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        C12906z c12906z = new C12906z(interfaceC1325u);
        Iterator<InterfaceC2026d<T>> it = this.f73108d.iterator();
        while (it.hasNext()) {
            C20852i.m97865d(interfaceC1325u, null, null, new a(it.next(), c12906z, null), 3, null);
        }
        return C20221e0.f100007a;
    }

    @Override // p267cp.AbstractC12885e
    /* JADX INFO: renamed from: j */
    public AbstractC12885e<T> mo8628j(InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a) {
        return new C12890j(this.f73108d, interfaceC2018i, i10, enumC1304a);
    }

    @Override // p267cp.AbstractC12885e
    /* JADX INFO: renamed from: n */
    public InterfaceC1327w<T> mo8630n(InterfaceC20877n0 interfaceC20877n0) {
        return C1323s.m7141b(interfaceC20877n0, this.f73075a, this.f73076b, m69718l());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C12890j(Iterable<? extends InterfaceC2026d<? extends T>> iterable, InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a) {
        super(interfaceC2018i, i10, enumC1304a);
        this.f73108d = iterable;
    }
}
