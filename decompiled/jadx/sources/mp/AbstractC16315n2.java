package mp;

import java.util.Iterator;
import kp.InterfaceC15559f;
import mp.AbstractC16305l2;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15833d;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: renamed from: mp.n2 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16315n2<Element, Array, Builder extends AbstractC16305l2<Array>> extends AbstractC16353w<Element, Array, Builder> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC15559f f85524b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC16315n2(InterfaceC14675b<Element> interfaceC14675b) {
        super(interfaceC14675b, null);
        interfaceC14675b.getClass();
        this.f85524b = new C16310m2(interfaceC14675b.getDescriptor());
    }

    @Override // mp.AbstractC16247a, p399ip.InterfaceC14674a
    public final Array deserialize(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        return m82154g(interfaceC15834e, null);
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: e */
    public final Iterator<Element> mo82152e(Array array) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // mp.AbstractC16353w, p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public final InterfaceC15559f getDescriptor() {
        return this.f85524b;
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public final Builder mo82149b() {
        return mo82158l(mo82191s());
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final int mo82150c(Builder builder) {
        builder.getClass();
        return builder.mo82162d();
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final void mo82151d(Builder builder, int i10) {
        builder.getClass();
        builder.mo82161b(i10);
    }

    /* JADX INFO: renamed from: s */
    public abstract Array mo82191s();

    @Override // mp.AbstractC16353w, p399ip.InterfaceC14685l
    public final void serialize(InterfaceC15835f interfaceC15835f, Array array) {
        interfaceC15835f.getClass();
        int iMo82153f = mo82153f(array);
        InterfaceC15559f interfaceC15559f = this.f85524b;
        InterfaceC15833d interfaceC15833dMo80913A = interfaceC15835f.mo80913A(interfaceC15559f, iMo82153f);
        mo82192v(interfaceC15833dMo80913A, array, iMo82153f);
        interfaceC15833dMo80913A.mo80920a(interfaceC15559f);
    }

    @Override // mp.AbstractC16353w
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final void mo82239o(Builder builder, int i10, Element element) {
        builder.getClass();
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final Array mo82159m(Builder builder) {
        builder.getClass();
        return (Array) builder.mo82160a();
    }

    /* JADX INFO: renamed from: v */
    public abstract void mo82192v(InterfaceC15833d interfaceC15833d, Array array, int i10);
}
