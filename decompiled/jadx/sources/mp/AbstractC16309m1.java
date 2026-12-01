package mp;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.C15509j;
import kp.AbstractC15558e;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15835f;
import p490n6.C16412h0;
import p614rp.C18208a1;
import p765yn.C20795m0;
import to.C18908d;
import to.C18912h;

/* JADX INFO: renamed from: mp.m1 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16309m1<Key, Value, Collection, Builder extends Map<Key, Value>> extends AbstractC16247a<Map.Entry<? extends Key, ? extends Value>, Collection, Builder> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC14675b<Key> f85518a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC14675b<Value> f85519b;

    public AbstractC16309m1(InterfaceC14675b<Key> interfaceC14675b, InterfaceC14675b<Value> interfaceC14675b2) {
        super(null);
        this.f85518a = interfaceC14675b;
        this.f85519b = interfaceC14675b2;
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public abstract InterfaceC15559f getDescriptor();

    /* JADX INFO: renamed from: n */
    public final InterfaceC14675b<Key> m82350n() {
        return this.f85518a;
    }

    /* JADX INFO: renamed from: o */
    public final InterfaceC14675b<Value> m82351o() {
        return this.f85519b;
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final void mo82155h(InterfaceC15832c interfaceC15832c, Builder builder, int i10, int i11) {
        interfaceC15832c.getClass();
        builder.getClass();
        if (i11 < 0) {
            C16412h0.m82600a("Size must be known in advance when using READ_ALL");
            return;
        }
        C18908d c18908dM91903o = C18912h.m91903o(C18912h.m91904p(0, i11 * 2), 2);
        int iM91879e = c18908dM91903o.m91879e();
        int iM91880g = c18908dM91903o.m91880g();
        int iM91881h = c18908dM91903o.m91881h();
        if ((iM91881h <= 0 || iM91879e > iM91880g) && (iM91881h >= 0 || iM91880g > iM91879e)) {
            return;
        }
        while (true) {
            mo82156i(interfaceC15832c, i10 + iM91879e, builder, false);
            if (iM91879e == iM91880g) {
                return;
            } else {
                iM91879e += iM91881h;
            }
        }
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void mo82156i(InterfaceC15832c interfaceC15832c, int i10, Builder builder, boolean z10) {
        int iMo80945g;
        interfaceC15832c.getClass();
        builder.getClass();
        Object objM80943t = InterfaceC15832c.m80943t(interfaceC15832c, getDescriptor(), i10, this.f85518a, null, 8, null);
        if (z10) {
            iMo80945g = interfaceC15832c.mo80945g(getDescriptor());
            if (iMo80945g != i10 + 1) {
                C18208a1.m88517a("Value must follow key in a map, index for key: ", i10, ", returned index for value: ", iMo80945g);
                return;
            }
        } else {
            iMo80945g = i10 + 1;
        }
        int i11 = iMo80945g;
        builder.put(objM80943t, (!builder.containsKey(objM80943t) || (this.f85519b.getDescriptor().mo79985d() instanceof AbstractC15558e)) ? InterfaceC15832c.m80943t(interfaceC15832c, getDescriptor(), i11, this.f85519b, null, 8, null) : interfaceC15832c.mo80886F(getDescriptor(), i11, this.f85519b, C20795m0.m97643i(builder, objM80943t)));
    }

    @Override // p399ip.InterfaceC14685l
    public void serialize(InterfaceC15835f interfaceC15835f, Collection collection) {
        interfaceC15835f.getClass();
        int iMo82153f = mo82153f(collection);
        InterfaceC15559f descriptor = getDescriptor();
        InterfaceC15833d interfaceC15833dMo80913A = interfaceC15835f.mo80913A(descriptor, iMo82153f);
        Iterator<Map.Entry<? extends Key, ? extends Value>> itMo82152e = mo82152e(collection);
        int i10 = 0;
        while (itMo82152e.hasNext()) {
            Map.Entry<? extends Key, ? extends Value> next = itMo82152e.next();
            Key key = next.getKey();
            Value value = next.getValue();
            int i11 = i10 + 1;
            interfaceC15833dMo80913A.mo80928k(getDescriptor(), i10, m82350n(), key);
            i10 += 2;
            interfaceC15833dMo80913A.mo80928k(getDescriptor(), i11, m82351o(), value);
        }
        interfaceC15833dMo80913A.mo80920a(descriptor);
    }

    public /* synthetic */ AbstractC16309m1(InterfaceC14675b interfaceC14675b, InterfaceC14675b interfaceC14675b2, C15509j c15509j) {
        this(interfaceC14675b, interfaceC14675b2);
    }
}
