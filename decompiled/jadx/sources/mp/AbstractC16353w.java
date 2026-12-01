package mp;

import java.util.Iterator;
import kotlin.jvm.internal.C15509j;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15835f;
import p490n6.C16412h0;

/* JADX INFO: renamed from: mp.w */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16353w<Element, Collection, Builder> extends AbstractC16247a<Element, Collection, Builder> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC14675b<Element> f85578a;

    public AbstractC16353w(InterfaceC14675b<Element> interfaceC14675b) {
        super(null);
        this.f85578a = interfaceC14675b;
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public abstract InterfaceC15559f getDescriptor();

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: h */
    public final void mo82155h(InterfaceC15832c interfaceC15832c, Builder builder, int i10, int i11) {
        interfaceC15832c.getClass();
        if (i11 < 0) {
            C16412h0.m82600a("Size must be known in advance when using READ_ALL");
            return;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            mo82156i(interfaceC15832c, i10 + i12, builder, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: i */
    public void mo82156i(InterfaceC15832c interfaceC15832c, int i10, Builder builder, boolean z10) {
        interfaceC15832c.getClass();
        mo82239o(builder, i10, InterfaceC15832c.m80943t(interfaceC15832c, getDescriptor(), i10, this.f85578a, null, 8, null));
    }

    /* JADX INFO: renamed from: o */
    public abstract void mo82239o(Builder builder, int i10, Element element);

    @Override // p399ip.InterfaceC14685l
    public void serialize(InterfaceC15835f interfaceC15835f, Collection collection) {
        interfaceC15835f.getClass();
        int iMo82153f = mo82153f(collection);
        InterfaceC15559f descriptor = getDescriptor();
        InterfaceC15833d interfaceC15833dMo80913A = interfaceC15835f.mo80913A(descriptor, iMo82153f);
        Iterator<Element> itMo82152e = mo82152e(collection);
        for (int i10 = 0; i10 < iMo82153f; i10++) {
            interfaceC15833dMo80913A.mo80928k(getDescriptor(), i10, this.f85578a, itMo82152e.next());
        }
        interfaceC15833dMo80913A.mo80920a(descriptor);
    }

    public /* synthetic */ AbstractC16353w(InterfaceC14675b interfaceC14675b, C15509j c15509j) {
        this(interfaceC14675b);
    }
}
