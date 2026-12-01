package mp;

import kp.AbstractC15558e;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p740xo.C20245a;

/* JADX INFO: renamed from: mp.r3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16336r3 implements InterfaceC14675b<C20245a> {

    /* JADX INFO: renamed from: a */
    public static final C16336r3 f85554a = new C16336r3();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f f85555b = new C16320o2("kotlin.uuid.Uuid", AbstractC15558e.i.f83396a);

    @Override // p399ip.InterfaceC14674a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C20245a deserialize(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        return C20245a.f100047c.m95703c(interfaceC15834e.mo80881A());
    }

    @Override // p399ip.InterfaceC14685l
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC15835f interfaceC15835f, C20245a c20245a) {
        interfaceC15835f.getClass();
        c20245a.getClass();
        interfaceC15835f.mo80918G(c20245a.toString());
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return f85555b;
    }
}
