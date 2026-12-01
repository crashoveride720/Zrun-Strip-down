package mp;

import kp.AbstractC15558e;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: renamed from: mp.c0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16258c0 implements InterfaceC14675b<Double> {

    /* JADX INFO: renamed from: a */
    public static final C16258c0 f85428a = new C16258c0();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f f85429b = new C16320o2("kotlin.Double", AbstractC15558e.d.f83391a);

    @Override // p399ip.InterfaceC14674a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Double deserialize(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        return Double.valueOf(interfaceC15834e.mo80907u());
    }

    /* JADX INFO: renamed from: c */
    public void m82224c(InterfaceC15835f interfaceC15835f, double d10) {
        interfaceC15835f.getClass();
        interfaceC15835f.mo80922e(d10);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return f85429b;
    }

    @Override // p399ip.InterfaceC14685l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC15835f interfaceC15835f, Object obj) {
        m82224c(interfaceC15835f, ((Number) obj).doubleValue());
    }
}
