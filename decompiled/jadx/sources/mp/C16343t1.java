package mp;

import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: renamed from: mp.t1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16343t1<T> implements InterfaceC14675b<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC14675b<T> f85565a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC15559f f85566b;

    public C16343t1(InterfaceC14675b<T> interfaceC14675b) {
        interfaceC14675b.getClass();
        this.f85565a = interfaceC14675b;
        this.f85566b = new C16335r2(interfaceC14675b.getDescriptor());
    }

    @Override // p399ip.InterfaceC14674a
    public T deserialize(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        return interfaceC15834e.mo80885E() ? (T) interfaceC15834e.mo80903p(this.f85565a) : (T) interfaceC15834e.mo80899l();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C16343t1.class == obj.getClass() && C15526s.m79938b(this.f85565a, ((C16343t1) obj).f85565a);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return this.f85566b;
    }

    public int hashCode() {
        return this.f85565a.hashCode();
    }

    @Override // p399ip.InterfaceC14685l
    public void serialize(InterfaceC15835f interfaceC15835f, T t10) {
        interfaceC15835f.getClass();
        if (t10 == null) {
            interfaceC15835f.mo80948p();
        } else {
            interfaceC15835f.mo80942z();
            interfaceC15835f.mo80933q(this.f85565a, t10);
        }
    }
}
