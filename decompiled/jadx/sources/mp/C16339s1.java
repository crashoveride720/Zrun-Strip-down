package mp;

import kp.InterfaceC15559f;
import p399ip.C14684k;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: renamed from: mp.s1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16339s1 implements InterfaceC14675b {

    /* JADX INFO: renamed from: a */
    public static final C16339s1 f85557a = new C16339s1();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f f85558b = C16334r1.f85548a;

    @Override // p399ip.InterfaceC14674a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Void deserialize(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        throw new C14684k("'kotlin.Nothing' does not have instances");
    }

    @Override // p399ip.InterfaceC14685l
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC15835f interfaceC15835f, Void r10) {
        interfaceC15835f.getClass();
        r10.getClass();
        throw new C14684k("'kotlin.Nothing' cannot be serialized");
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return f85558b;
    }
}
