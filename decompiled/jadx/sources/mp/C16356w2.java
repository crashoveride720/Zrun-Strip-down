package mp;

import kp.AbstractC15558e;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: renamed from: mp.w2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16356w2 implements InterfaceC14675b<Short> {

    /* JADX INFO: renamed from: a */
    public static final C16356w2 f85584a = new C16356w2();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f f85585b = new C16320o2("kotlin.Short", AbstractC15558e.h.f83395a);

    @Override // p399ip.InterfaceC14674a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Short deserialize(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        return Short.valueOf(interfaceC15834e.mo80905r());
    }

    /* JADX INFO: renamed from: c */
    public void m82448c(InterfaceC15835f interfaceC15835f, short s10) {
        interfaceC15835f.getClass();
        interfaceC15835f.mo80934r(s10);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return f85585b;
    }

    @Override // p399ip.InterfaceC14685l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC15835f interfaceC15835f, Object obj) {
        m82448c(interfaceC15835f, ((Number) obj).shortValue());
    }
}
