package mp;

import java.util.LinkedHashSet;
import java.util.Set;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;

/* JADX INFO: renamed from: mp.d1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16264d1<E> extends AbstractC16357x<E, Set<? extends E>, LinkedHashSet<E>> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC15559f f85437b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16264d1(InterfaceC14675b<E> interfaceC14675b) {
        super(interfaceC14675b);
        interfaceC14675b.getClass();
        this.f85437b = new C16259c1(interfaceC14675b.getDescriptor());
    }

    @Override // mp.AbstractC16353w, p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return this.f85437b;
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public LinkedHashSet<E> mo82149b() {
        return new LinkedHashSet<>();
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public int mo82150c(LinkedHashSet<E> linkedHashSet) {
        linkedHashSet.getClass();
        return linkedHashSet.size();
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void mo82151d(LinkedHashSet<E> linkedHashSet, int i10) {
        linkedHashSet.getClass();
    }

    @Override // mp.AbstractC16353w
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void mo82239o(LinkedHashSet<E> linkedHashSet, int i10, E e10) {
        linkedHashSet.getClass();
        linkedHashSet.add(e10);
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public LinkedHashSet<E> mo82158l(Set<? extends E> set) {
        set.getClass();
        LinkedHashSet<E> linkedHashSet = set instanceof LinkedHashSet ? (LinkedHashSet) set : null;
        return linkedHashSet == null ? new LinkedHashSet<>(set) : linkedHashSet;
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public Set<E> mo82159m(LinkedHashSet<E> linkedHashSet) {
        linkedHashSet.getClass();
        return linkedHashSet;
    }
}
