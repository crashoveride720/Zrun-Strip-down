package mp;

import kp.AbstractC15558e;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p713wo.C19785g;

/* JADX INFO: renamed from: mp.t0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16342t0 implements InterfaceC14675b<C19785g> {

    /* JADX INFO: renamed from: a */
    public static final C16342t0 f85563a = new C16342t0();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f f85564b = new C16320o2("kotlin.time.Instant", AbstractC15558e.i.f83396a);

    @Override // p399ip.InterfaceC14674a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C19785g deserialize(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        return C19785g.f98560c.m94401e(interfaceC15834e.mo80881A());
    }

    @Override // p399ip.InterfaceC14685l
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC15835f interfaceC15835f, C19785g c19785g) {
        interfaceC15835f.getClass();
        c19785g.getClass();
        interfaceC15835f.mo80918G(c19785g.toString());
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return f85564b;
    }
}
