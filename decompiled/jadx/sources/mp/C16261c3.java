package mp;

import kp.C15554a;
import kp.C15564k;
import kp.InterfaceC15559f;
import no.InterfaceC16567l;
import p399ip.C14684k;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p739xn.C20221e0;
import p739xn.C20237s;

/* JADX INFO: renamed from: mp.c3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16261c3<A, B, C> implements InterfaceC14675b<C20237s<? extends A, ? extends B, ? extends C>> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC14675b<A> f85431a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC14675b<B> f85432b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC14675b<C> f85433c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC15559f f85434d;

    public C16261c3(InterfaceC14675b<A> interfaceC14675b, InterfaceC14675b<B> interfaceC14675b2, InterfaceC14675b<C> interfaceC14675b3) {
        interfaceC14675b.getClass();
        interfaceC14675b2.getClass();
        interfaceC14675b3.getClass();
        this.f85431a = interfaceC14675b;
        this.f85432b = interfaceC14675b2;
        this.f85433c = interfaceC14675b3;
        this.f85434d = C15564k.m80001c("kotlin.Triple", new InterfaceC15559f[0], new InterfaceC16567l() { // from class: mp.b3
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16261c3.m82232b(this.f85427a, (C15554a) obj);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static C20221e0 m82232b(C16261c3 c16261c3, C15554a c15554a) {
        c15554a.getClass();
        C15554a.m79972b(c15554a, "first", c16261c3.f85431a.getDescriptor(), null, false, 12, null);
        C15554a.m79972b(c15554a, "second", c16261c3.f85432b.getDescriptor(), null, false, 12, null);
        C15554a.m79972b(c15554a, "third", c16261c3.f85433c.getDescriptor(), null, false, 12, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: c */
    public final C20237s<A, B, C> m82233c(InterfaceC15832c interfaceC15832c) {
        Object objM80943t = InterfaceC15832c.m80943t(interfaceC15832c, getDescriptor(), 0, this.f85431a, null, 8, null);
        Object objM80943t2 = InterfaceC15832c.m80943t(interfaceC15832c, getDescriptor(), 1, this.f85432b, null, 8, null);
        Object objM80943t3 = InterfaceC15832c.m80943t(interfaceC15832c, getDescriptor(), 2, this.f85433c, null, 8, null);
        interfaceC15832c.mo80892a(getDescriptor());
        return new C20237s<>(objM80943t, objM80943t2, objM80943t3);
    }

    /* JADX INFO: renamed from: d */
    public final C20237s<A, B, C> m82234d(InterfaceC15832c interfaceC15832c) {
        InterfaceC15832c interfaceC15832c2;
        Object objM80943t = C16266d3.f85438a;
        Object objM80943t2 = C16266d3.f85438a;
        Object objM80943t3 = C16266d3.f85438a;
        while (true) {
            int iMo80945g = interfaceC15832c.mo80945g(getDescriptor());
            if (iMo80945g == -1) {
                interfaceC15832c.mo80892a(getDescriptor());
                if (objM80943t == C16266d3.f85438a) {
                    throw new C14684k("Element 'first' is missing");
                }
                if (objM80943t2 == C16266d3.f85438a) {
                    throw new C14684k("Element 'second' is missing");
                }
                if (objM80943t3 != C16266d3.f85438a) {
                    return new C20237s<>(objM80943t, objM80943t2, objM80943t3);
                }
                throw new C14684k("Element 'third' is missing");
            }
            if (iMo80945g == 0) {
                interfaceC15832c2 = interfaceC15832c;
                objM80943t = InterfaceC15832c.m80943t(interfaceC15832c2, getDescriptor(), 0, this.f85431a, null, 8, null);
            } else if (iMo80945g == 1) {
                interfaceC15832c2 = interfaceC15832c;
                objM80943t2 = InterfaceC15832c.m80943t(interfaceC15832c2, getDescriptor(), 1, this.f85432b, null, 8, null);
            } else {
                if (iMo80945g != 2) {
                    throw new C14684k("Unexpected index " + iMo80945g);
                }
                objM80943t3 = InterfaceC15832c.m80943t(interfaceC15832c, getDescriptor(), 2, this.f85433c, null, 8, null);
            }
            interfaceC15832c = interfaceC15832c2;
        }
    }

    @Override // p399ip.InterfaceC14674a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C20237s<A, B, C> deserialize(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(getDescriptor());
        return interfaceC15832cMo80893c.mo80902o() ? m82233c(interfaceC15832cMo80893c) : m82234d(interfaceC15832cMo80893c);
    }

    @Override // p399ip.InterfaceC14685l
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC15835f interfaceC15835f, C20237s<? extends A, ? extends B, ? extends C> c20237s) {
        interfaceC15835f.getClass();
        c20237s.getClass();
        InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(getDescriptor());
        interfaceC15833dMo80921c.mo80928k(getDescriptor(), 0, this.f85431a, c20237s.m95625d());
        interfaceC15833dMo80921c.mo80928k(getDescriptor(), 1, this.f85432b, c20237s.m95626e());
        interfaceC15833dMo80921c.mo80928k(getDescriptor(), 2, this.f85433c, c20237s.m95627f());
        interfaceC15833dMo80921c.mo80920a(getDescriptor());
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return this.f85434d;
    }
}
