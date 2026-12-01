package mp;

import kp.AbstractC15558e;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: renamed from: mp.x2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16360x2 implements InterfaceC14675b<String> {

    /* JADX INFO: renamed from: a */
    public static final C16360x2 f85588a = new C16360x2();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f f85589b = new C16320o2("kotlin.String", AbstractC15558e.i.f83396a);

    @Override // p399ip.InterfaceC14674a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String deserialize(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        return interfaceC15834e.mo80881A();
    }

    @Override // p399ip.InterfaceC14685l
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC15835f interfaceC15835f, String str) {
        interfaceC15835f.getClass();
        str.getClass();
        interfaceC15835f.mo80918G(str);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return f85589b;
    }
}
