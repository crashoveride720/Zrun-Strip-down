package np;

import kotlin.jvm.internal.C15512k0;
import kp.AbstractC15558e;
import kp.C15564k;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p528op.C17041u;

/* JADX INFO: renamed from: np.j0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16598j0 implements InterfaceC14675b<AbstractC16596i0> {

    /* JADX INFO: renamed from: a */
    public static final C16598j0 f86351a = new C16598j0();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f f86352b = C15564k.m80003e("kotlinx.serialization.json.JsonPrimitive", AbstractC15558e.i.f83396a, new InterfaceC15559f[0], null, 8, null);

    @Override // p399ip.InterfaceC14674a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC16596i0 deserialize(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        AbstractC16597j abstractC16597jMo83219j = C16609t.m83256d(interfaceC15834e).mo83219j();
        if (abstractC16597jMo83219j instanceof AbstractC16596i0) {
            return (AbstractC16596i0) abstractC16597jMo83219j;
        }
        throw C17041u.m84624e(-1, "Unexpected JSON element, expected JsonPrimitive, had " + C15512k0.m79893b(abstractC16597jMo83219j.getClass()), abstractC16597jMo83219j.toString());
    }

    @Override // p399ip.InterfaceC14685l
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC15835f interfaceC15835f, AbstractC16596i0 abstractC16596i0) {
        interfaceC15835f.getClass();
        abstractC16596i0.getClass();
        C16609t.m83260h(interfaceC15835f);
        if (abstractC16596i0 instanceof C16584c0) {
            interfaceC15835f.mo80933q(C16586d0.f86304a, C16584c0.INSTANCE);
        } else {
            interfaceC15835f.mo80933q(C16615z.f86360a, (C16614y) abstractC16596i0);
        }
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return f86352b;
    }
}
