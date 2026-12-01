package p035bp;

import bo.C2019j;
import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.C15509j;
import p020ap.EnumC1304a;
import p020ap.InterfaceC1325u;
import p020ap.InterfaceC1327w;
import p267cp.AbstractC12885e;
import p267cp.C12906z;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: bp.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C2022b<T> extends AbstractC12885e<T> {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f9282f = AtomicIntegerFieldUpdater.newUpdater(C2022b.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;

    /* JADX INFO: renamed from: d */
    public final InterfaceC1327w<T> f9283d;

    /* JADX INFO: renamed from: e */
    public final boolean f9284e;

    public /* synthetic */ C2022b(InterfaceC1327w interfaceC1327w, boolean z10, InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a, int i11, C15509j c15509j) {
        this(interfaceC1327w, z10, (i11 & 4) != 0 ? C2019j.f9277a : interfaceC2018i, (i11 & 8) != 0 ? -3 : i10, (i11 & 16) != 0 ? EnumC1304a.SUSPEND : enumC1304a);
    }

    @Override // p267cp.AbstractC12885e, p035bp.InterfaceC2026d
    /* JADX INFO: renamed from: a */
    public Object mo1397a(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        if (this.f73076b != -3) {
            Object objMo1397a = super.mo1397a(interfaceC2028e, interfaceC2014e);
            return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
        }
        m8631p();
        Object objM8731d = C2034h.m8731d(interfaceC2028e, this.f9283d, this.f9284e, interfaceC2014e);
        return objM8731d == C2524c.m10689f() ? objM8731d : C20221e0.f100007a;
    }

    @Override // p267cp.AbstractC12885e
    /* JADX INFO: renamed from: g */
    public String mo8626g() {
        return "channel=" + this.f9283d;
    }

    @Override // p267cp.AbstractC12885e
    /* JADX INFO: renamed from: i */
    public Object mo8627i(InterfaceC1325u<? super T> interfaceC1325u, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        Object objM8731d = C2034h.m8731d(new C12906z(interfaceC1325u), this.f9283d, this.f9284e, interfaceC2014e);
        return objM8731d == C2524c.m10689f() ? objM8731d : C20221e0.f100007a;
    }

    @Override // p267cp.AbstractC12885e
    /* JADX INFO: renamed from: j */
    public AbstractC12885e<T> mo8628j(InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a) {
        return new C2022b(this.f9283d, this.f9284e, interfaceC2018i, i10, enumC1304a);
    }

    @Override // p267cp.AbstractC12885e
    /* JADX INFO: renamed from: k */
    public InterfaceC2026d<T> mo8629k() {
        return new C2022b(this.f9283d, this.f9284e, null, 0, null, 28, null);
    }

    @Override // p267cp.AbstractC12885e
    /* JADX INFO: renamed from: n */
    public InterfaceC1327w<T> mo8630n(InterfaceC20877n0 interfaceC20877n0) {
        m8631p();
        return this.f73076b == -3 ? this.f9283d : super.mo8630n(interfaceC20877n0);
    }

    /* JADX INFO: renamed from: p */
    public final void m8631p() {
        if (this.f9284e && f9282f.getAndSet(this, 1) == 1) {
            C18248r0.m88772a("ReceiveChannel.consumeAsFlow can be collected just once");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2022b(InterfaceC1327w<? extends T> interfaceC1327w, boolean z10, InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a) {
        super(interfaceC2018i, i10, enumC1304a);
        this.f9283d = interfaceC1327w;
        this.f9284e = z10;
    }
}
