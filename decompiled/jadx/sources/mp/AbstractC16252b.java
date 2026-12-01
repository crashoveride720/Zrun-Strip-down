package mp;

import kotlin.jvm.internal.C15510j0;
import kotlin.reflect.InterfaceC15538d;
import kp.InterfaceC15559f;
import p399ip.C14681h;
import p399ip.C14684k;
import p399ip.InterfaceC14674a;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14685l;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p490n6.C16412h0;
import p614rp.C18230i0;

/* JADX INFO: renamed from: mp.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16252b<T> implements InterfaceC14675b<T> {
    /* JADX INFO: renamed from: c */
    public final T m82187c(InterfaceC15832c interfaceC15832c) {
        return (T) InterfaceC15832c.m80943t(interfaceC15832c, getDescriptor(), 1, C14681h.m76320a(this, interfaceC15832c, interfaceC15832c.mo80888H(getDescriptor(), 0)), null, 8, null);
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC14674a<T> m82188d(InterfaceC15832c interfaceC15832c, String str) {
        interfaceC15832c.getClass();
        return interfaceC15832c.mo80944b().mo85540e(mo76319f(), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p399ip.InterfaceC14674a
    public final T deserialize(InterfaceC15834e interfaceC15834e) {
        T t10;
        interfaceC15834e.getClass();
        InterfaceC15559f descriptor = getDescriptor();
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(descriptor);
        C15510j0 c15510j0 = new C15510j0();
        if (interfaceC15832cMo80893c.mo80902o()) {
            t10 = (T) m82187c(interfaceC15832cMo80893c);
        } else {
            Object objM80943t = null;
            while (true) {
                int iMo80945g = interfaceC15832cMo80893c.mo80945g(getDescriptor());
                if (iMo80945g == -1) {
                    if (objM80943t != null) {
                        t10 = (T) objM80943t;
                        break;
                    }
                    C18230i0.m88597a("Polymorphic value has not been read for class ", (String) c15510j0.f83335a);
                    return null;
                }
                if (iMo80945g != 0) {
                    T t11 = c15510j0.f83335a;
                    if (iMo80945g != 1) {
                        StringBuilder sb2 = new StringBuilder("Invalid index in polymorphic deserialization of ");
                        String str = (String) t11;
                        if (str == null) {
                            str = "unknown class";
                        }
                        sb2.append(str);
                        sb2.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                        sb2.append(iMo80945g);
                        throw new C14684k(sb2.toString());
                    }
                    if (t11 == 0) {
                        C16412h0.m82600a("Cannot read polymorphic value before its type token");
                        return null;
                    }
                    c15510j0.f83335a = t11;
                    objM80943t = InterfaceC15832c.m80943t(interfaceC15832cMo80893c, getDescriptor(), iMo80945g, C14681h.m76320a(this, interfaceC15832cMo80893c, (String) t11), null, 8, null);
                } else {
                    c15510j0.f83335a = (T) interfaceC15832cMo80893c.mo80888H(getDescriptor(), iMo80945g);
                }
            }
        }
        interfaceC15832cMo80893c.mo80892a(descriptor);
        return t10;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC14685l<T> m82189e(InterfaceC15835f interfaceC15835f, T t10) {
        interfaceC15835f.getClass();
        t10.getClass();
        return interfaceC15835f.mo80947b().mo85541f(mo76319f(), t10);
    }

    /* JADX INFO: renamed from: f */
    public abstract InterfaceC15538d<T> mo76319f();

    @Override // p399ip.InterfaceC14685l
    public final void serialize(InterfaceC15835f interfaceC15835f, T t10) {
        interfaceC15835f.getClass();
        t10.getClass();
        InterfaceC14685l<? super T> interfaceC14685lM76321b = C14681h.m76321b(this, interfaceC15835f, t10);
        InterfaceC15559f descriptor = getDescriptor();
        InterfaceC15833d interfaceC15833dMo80921c = interfaceC15835f.mo80921c(descriptor);
        interfaceC15833dMo80921c.mo80917F(getDescriptor(), 0, interfaceC14685lM76321b.getDescriptor().mo79990i());
        interfaceC15833dMo80921c.mo80928k(getDescriptor(), 1, interfaceC14685lM76321b, t10);
        interfaceC15833dMo80921c.mo80920a(descriptor);
    }
}
