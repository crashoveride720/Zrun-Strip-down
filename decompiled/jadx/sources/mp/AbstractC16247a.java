package mp;

import java.util.Iterator;
import kotlin.jvm.internal.C15509j;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15832c;
import p466lp.InterfaceC15834e;
import p614rp.C18237m;

/* JADX INFO: renamed from: mp.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16247a<Element, Collection, Builder> implements InterfaceC14675b<Collection> {
    public /* synthetic */ AbstractC16247a(C15509j c15509j) {
        this();
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m82148j(AbstractC16247a abstractC16247a, InterfaceC15832c interfaceC15832c, int i10, Object obj, boolean z10, int i11, Object obj2) {
        if (obj2 != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: readElement");
            return;
        }
        if ((i11 & 8) != 0) {
            z10 = true;
        }
        abstractC16247a.mo82156i(interfaceC15832c, i10, obj, z10);
    }

    /* JADX INFO: renamed from: b */
    public abstract Builder mo82149b();

    /* JADX INFO: renamed from: c */
    public abstract int mo82150c(Builder builder);

    /* JADX INFO: renamed from: d */
    public abstract void mo82151d(Builder builder, int i10);

    @Override // p399ip.InterfaceC14674a
    public Collection deserialize(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        return m82154g(interfaceC15834e, null);
    }

    /* JADX INFO: renamed from: e */
    public abstract Iterator<Element> mo82152e(Collection collection);

    /* JADX INFO: renamed from: f */
    public abstract int mo82153f(Collection collection);

    /* JADX INFO: renamed from: g */
    public final Collection m82154g(InterfaceC15834e interfaceC15834e, Collection collection) {
        Builder builderMo82149b;
        interfaceC15834e.getClass();
        if (collection == null || (builderMo82149b = mo82158l(collection)) == null) {
            builderMo82149b = mo82149b();
        }
        Builder builder = builderMo82149b;
        int iMo82150c = mo82150c(builder);
        InterfaceC15832c interfaceC15832cMo80893c = interfaceC15834e.mo80893c(getDescriptor());
        if (!interfaceC15832cMo80893c.mo80902o()) {
            while (true) {
                int iMo80945g = interfaceC15832cMo80893c.mo80945g(getDescriptor());
                if (iMo80945g == -1) {
                    break;
                }
                m82148j(this, interfaceC15832cMo80893c, iMo82150c + iMo80945g, builder, false, 8, null);
            }
        } else {
            mo82155h(interfaceC15832cMo80893c, builder, iMo82150c, m82157k(interfaceC15832cMo80893c, builder));
        }
        interfaceC15832cMo80893c.mo80892a(getDescriptor());
        return mo82159m(builder);
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo82155h(InterfaceC15832c interfaceC15832c, Builder builder, int i10, int i11);

    /* JADX INFO: renamed from: i */
    public abstract void mo82156i(InterfaceC15832c interfaceC15832c, int i10, Builder builder, boolean z10);

    /* JADX INFO: renamed from: k */
    public final int m82157k(InterfaceC15832c interfaceC15832c, Builder builder) {
        int iMo80895f = interfaceC15832c.mo80895f(getDescriptor());
        mo82151d(builder, iMo80895f);
        return iMo80895f;
    }

    /* JADX INFO: renamed from: l */
    public abstract Builder mo82158l(Collection collection);

    /* JADX INFO: renamed from: m */
    public abstract Collection mo82159m(Builder builder);

    public AbstractC16247a() {
    }
}
