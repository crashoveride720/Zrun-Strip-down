package mp;

import kp.AbstractC15558e;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: renamed from: mp.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C16287i implements InterfaceC14675b<Boolean> {

    /* JADX INFO: renamed from: a */
    public static final C16287i f85485a = new C16287i();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f f85486b = new C16320o2("kotlin.Boolean", AbstractC15558e.a.f83388a);

    @Override // p399ip.InterfaceC14674a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean deserialize(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        return Boolean.valueOf(interfaceC15834e.mo80908v());
    }

    /* JADX INFO: renamed from: c */
    public void m82299c(InterfaceC15835f interfaceC15835f, boolean z10) {
        interfaceC15835f.getClass();
        interfaceC15835f.mo80936t(z10);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return f85486b;
    }

    @Override // p399ip.InterfaceC14685l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC15835f interfaceC15835f, Object obj) {
        m82299c(interfaceC15835f, ((Boolean) obj).booleanValue());
    }
}
