package mp;

import kp.AbstractC15558e;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: renamed from: mp.l0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16303l0 implements InterfaceC14675b<Float> {

    /* JADX INFO: renamed from: a */
    public static final C16303l0 f85510a = new C16303l0();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f f85511b = new C16320o2("kotlin.Float", AbstractC15558e.e.f83392a);

    @Override // p399ip.InterfaceC14674a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Float deserialize(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        return Float.valueOf(interfaceC15834e.mo80906s());
    }

    /* JADX INFO: renamed from: c */
    public void m82341c(InterfaceC15835f interfaceC15835f, float f10) {
        interfaceC15835f.getClass();
        interfaceC15835f.mo80938v(f10);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return f85511b;
    }

    @Override // p399ip.InterfaceC14685l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC15835f interfaceC15835f, Object obj) {
        m82341c(interfaceC15835f, ((Number) obj).floatValue());
    }
}
