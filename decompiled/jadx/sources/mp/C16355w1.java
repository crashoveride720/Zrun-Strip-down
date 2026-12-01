package mp;

import java.lang.annotation.Annotation;
import java.util.List;
import kp.AbstractC15566m;
import kp.C15554a;
import kp.C15564k;
import kp.InterfaceC15559f;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p399ip.C14684k;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20803r;

/* JADX INFO: renamed from: mp.w1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16355w1<T> implements InterfaceC14675b<T> {

    /* JADX INFO: renamed from: a */
    public final T f85581a;

    /* JADX INFO: renamed from: b */
    public List<? extends Annotation> f85582b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC20227i f85583c;

    public C16355w1(final String str, T t10) {
        str.getClass();
        t10.getClass();
        this.f85581a = t10;
        this.f85582b = C20803r.m97725l();
        this.f85583c = C20228j.m95604b(EnumC20229k.PUBLICATION, new InterfaceC16556a() { // from class: mp.u1
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C16355w1.m82446c(str, this);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static C20221e0 m82445b(C16355w1 c16355w1, C15554a c15554a) {
        c15554a.getClass();
        c15554a.m79979h(c16355w1.f85582b);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC15559f m82446c(String str, final C16355w1 c16355w1) {
        return C15564k.m80002d(str, AbstractC15566m.d.f83421a, new InterfaceC15559f[0], new InterfaceC16567l() { // from class: mp.v1
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C16355w1.m82445b(this.f85576a, (C15554a) obj);
            }
        });
    }

    @Override // p399ip.InterfaceC14674a
    public T deserialize(InterfaceC15834e interfaceC15834e) {
        int iMo80945g;
        interfaceC15834e.getClass();
        InterfaceC15559f descriptor = getDescriptor();
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(descriptor);
        if (interfaceC15832cMo80893c.mo80902o() || (iMo80945g = interfaceC15832cMo80893c.mo80945g(getDescriptor())) == -1) {
            C20221e0 c20221e0 = C20221e0.f100007a;
            interfaceC15832cMo80893c.mo80892a(descriptor);
            return this.f85581a;
        }
        throw new C14684k("Unexpected index " + iMo80945g);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return (InterfaceC15559f) this.f85583c.getValue();
    }

    @Override // p399ip.InterfaceC14685l
    public void serialize(InterfaceC15835f interfaceC15835f, T t10) {
        interfaceC15835f.getClass();
        t10.getClass();
        interfaceC15835f.mo80921c(getDescriptor()).mo80920a(getDescriptor());
    }
}
