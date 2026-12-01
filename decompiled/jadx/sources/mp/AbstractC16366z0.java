package mp;

import kotlin.jvm.internal.C15509j;
import kp.InterfaceC15559f;
import p399ip.C14684k;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: renamed from: mp.z0 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16366z0<K, V, R> implements InterfaceC14675b<R> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC14675b<K> f85599a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC14675b<V> f85600b;

    public AbstractC16366z0(InterfaceC14675b<K> interfaceC14675b, InterfaceC14675b<V> interfaceC14675b2) {
        this.f85599a = interfaceC14675b;
        this.f85600b = interfaceC14675b2;
    }

    /* JADX INFO: renamed from: b */
    public abstract K mo82314b(R r10);

    /* JADX INFO: renamed from: c */
    public final InterfaceC14675b<K> m82458c() {
        return this.f85599a;
    }

    /* JADX INFO: renamed from: d */
    public abstract V mo82315d(R r10);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p399ip.InterfaceC14674a
    public R deserialize(InterfaceC15834e interfaceC15834e) {
        R r10;
        interfaceC15834e.getClass();
        InterfaceC15559f descriptor = getDescriptor();
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(descriptor);
        if (interfaceC15832cMo80893c.mo80902o()) {
            r10 = (R) mo82316f(InterfaceC15832c.m80943t(interfaceC15832cMo80893c, getDescriptor(), 0, m82458c(), null, 8, null), InterfaceC15832c.m80943t(interfaceC15832cMo80893c, getDescriptor(), 1, m82459e(), null, 8, null));
        } else {
            Object objM80943t = C16266d3.f85438a;
            Object objM80943t2 = C16266d3.f85438a;
            while (true) {
                int iMo80945g = interfaceC15832cMo80893c.mo80945g(getDescriptor());
                if (iMo80945g == -1) {
                    if (objM80943t == C16266d3.f85438a) {
                        throw new C14684k("Element 'key' is missing");
                    }
                    if (objM80943t2 == C16266d3.f85438a) {
                        throw new C14684k("Element 'value' is missing");
                    }
                    r10 = (R) mo82316f(objM80943t, objM80943t2);
                    break;
                }
                if (iMo80945g == 0) {
                    objM80943t = InterfaceC15832c.m80943t(interfaceC15832cMo80893c, getDescriptor(), 0, m82458c(), null, 8, null);
                } else {
                    if (iMo80945g != 1) {
                        throw new C14684k("Invalid index: " + iMo80945g);
                    }
                    objM80943t2 = InterfaceC15832c.m80943t(interfaceC15832cMo80893c, getDescriptor(), 1, m82459e(), null, 8, null);
                }
            }
        }
        interfaceC15832cMo80893c.mo80892a(descriptor);
        return r10;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC14675b<V> m82459e() {
        return this.f85600b;
    }

    /* JADX INFO: renamed from: f */
    public abstract R mo82316f(K k10, V v10);

    @Override // p399ip.InterfaceC14685l
    public void serialize(InterfaceC15835f interfaceC15835f, R r10) {
        interfaceC15835f.getClass();
        InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(getDescriptor());
        interfaceC15833dMo80921c.mo80928k(getDescriptor(), 0, this.f85599a, mo82314b(r10));
        interfaceC15833dMo80921c.mo80928k(getDescriptor(), 1, this.f85600b, mo82315d(r10));
        interfaceC15833dMo80921c.mo80920a(getDescriptor());
    }

    public /* synthetic */ AbstractC16366z0(InterfaceC14675b interfaceC14675b, InterfaceC14675b interfaceC14675b2, C15509j c15509j) {
        this(interfaceC14675b, interfaceC14675b2);
    }
}
