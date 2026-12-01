package np;

import kp.AbstractC15565l;
import kp.C15564k;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p528op.C17036q;

/* JADX INFO: renamed from: np.d0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16586d0 implements InterfaceC14675b<C16584c0> {

    /* JADX INFO: renamed from: a */
    public static final C16586d0 f86304a = new C16586d0();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f f86305b = C15564k.m80003e("kotlinx.serialization.json.JsonNull", AbstractC15565l.b.f83417a, new InterfaceC15559f[0], null, 8, null);

    @Override // p399ip.InterfaceC14674a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C16584c0 deserialize(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        C16609t.m83259g(interfaceC15834e);
        if (interfaceC15834e.mo80885E()) {
            throw new C17036q("Expected 'null' literal");
        }
        interfaceC15834e.mo80899l();
        return C16584c0.INSTANCE;
    }

    @Override // p399ip.InterfaceC14685l
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC15835f interfaceC15835f, C16584c0 c16584c0) {
        interfaceC15835f.getClass();
        c16584c0.getClass();
        C16609t.m83260h(interfaceC15835f);
        interfaceC15835f.mo80948p();
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return f86305b;
    }
}
