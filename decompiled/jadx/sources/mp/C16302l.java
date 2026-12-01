package mp;

import kp.AbstractC15558e;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: renamed from: mp.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C16302l implements InterfaceC14675b<Byte> {

    /* JADX INFO: renamed from: a */
    public static final C16302l f85508a = new C16302l();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f f85509b = new C16320o2("kotlin.Byte", AbstractC15558e.b.f83389a);

    @Override // p399ip.InterfaceC14674a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Byte deserialize(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        return Byte.valueOf(interfaceC15834e.mo80887G());
    }

    /* JADX INFO: renamed from: c */
    public void m82339c(InterfaceC15835f interfaceC15835f, byte b10) {
        interfaceC15835f.getClass();
        interfaceC15835f.mo80924g(b10);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return f85509b;
    }

    @Override // p399ip.InterfaceC14685l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC15835f interfaceC15835f, Object obj) {
        m82339c(interfaceC15835f, ((Number) obj).byteValue());
    }
}
