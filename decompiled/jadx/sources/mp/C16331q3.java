package mp;

import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p739xn.C20221e0;

/* JADX INFO: renamed from: mp.q3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16331q3 implements InterfaceC14675b<C20221e0> {

    /* JADX INFO: renamed from: b */
    public static final C16331q3 f85543b = new C16331q3();

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16355w1<C20221e0> f85544a = new C16355w1<>("kotlin.Unit", C20221e0.f100007a);

    /* JADX INFO: renamed from: b */
    public void m82411b(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        this.f85544a.deserialize(interfaceC15834e);
    }

    @Override // p399ip.InterfaceC14685l
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC15835f interfaceC15835f, C20221e0 c20221e0) {
        interfaceC15835f.getClass();
        c20221e0.getClass();
        this.f85544a.serialize(interfaceC15835f, c20221e0);
    }

    @Override // p399ip.InterfaceC14674a
    public /* bridge */ /* synthetic */ Object deserialize(InterfaceC15834e interfaceC15834e) {
        m82411b(interfaceC15834e);
        return C20221e0.f100007a;
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return this.f85544a.getDescriptor();
    }
}
