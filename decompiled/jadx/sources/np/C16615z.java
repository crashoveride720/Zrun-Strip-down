package np;

import jp.C15114a;
import kotlin.jvm.internal.C15512k0;
import kp.AbstractC15558e;
import kp.C15564k;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p528op.C17041u;
import p687vo.C19602a0;
import p687vo.C19604b0;
import p687vo.C19614g0;
import p687vo.C19622k0;
import p739xn.C20243y;

/* JADX INFO: renamed from: np.z */
/* JADX INFO: loaded from: classes5.dex */
public final class C16615z implements InterfaceC14675b<C16614y> {

    /* JADX INFO: renamed from: a */
    public static final C16615z f86360a = new C16615z();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f f86361b = C15564k.m80000b("kotlinx.serialization.json.JsonLiteral", AbstractC15558e.i.f83396a);

    @Override // p399ip.InterfaceC14674a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C16614y deserialize(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        AbstractC16597j abstractC16597jMo83219j = C16609t.m83256d(interfaceC15834e).mo83219j();
        if (abstractC16597jMo83219j instanceof C16614y) {
            return (C16614y) abstractC16597jMo83219j;
        }
        throw C17041u.m84624e(-1, "Unexpected JSON element, expected JsonLiteral, had " + C15512k0.m79893b(abstractC16597jMo83219j.getClass()), abstractC16597jMo83219j.toString());
    }

    @Override // p399ip.InterfaceC14685l
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC15835f interfaceC15835f, C16614y c16614y) {
        interfaceC15835f.getClass();
        c16614y.getClass();
        C16609t.m83260h(interfaceC15835f);
        if (c16614y.mo83175i()) {
            interfaceC15835f.mo80918G(c16614y.mo83174e());
            return;
        }
        if (c16614y.m83266j() != null) {
            interfaceC15835f.mo80937u(c16614y.m83266j()).mo80918G(c16614y.mo83174e());
            return;
        }
        Long lM93804x = C19604b0.m93804x(c16614y.mo83174e());
        if (lM93804x != null) {
            interfaceC15835f.mo80931n(lM93804x.longValue());
            return;
        }
        C20243y c20243yM93956h = C19622k0.m93956h(c16614y.mo83174e());
        if (c20243yM93956h != null) {
            interfaceC15835f.mo80937u(C15114a.m78150H(C20243y.f100042b).getDescriptor()).mo80931n(c20243yM93956h.m95680f());
            return;
        }
        Double dM93798s = C19602a0.m93798s(c16614y.mo83174e());
        if (dM93798s != null) {
            interfaceC15835f.mo80922e(dM93798s.doubleValue());
            return;
        }
        Boolean boolM93918l1 = C19614g0.m93918l1(c16614y.mo83174e());
        if (boolM93918l1 != null) {
            interfaceC15835f.mo80936t(boolM93918l1.booleanValue());
        } else {
            interfaceC15835f.mo80918G(c16614y.mo83174e());
        }
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return f86361b;
    }
}
