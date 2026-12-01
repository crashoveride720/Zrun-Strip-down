package mp;

import java.util.HashSet;
import java.util.Set;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;

/* JADX INFO: renamed from: mp.q0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16328q0<E> extends AbstractC16357x<E, Set<? extends E>, HashSet<E>> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC15559f f85538b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16328q0(InterfaceC14675b<E> interfaceC14675b) {
        super(interfaceC14675b);
        interfaceC14675b.getClass();
        this.f85538b = new C16323p0(interfaceC14675b.getDescriptor());
    }

    @Override // mp.AbstractC16353w, p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return this.f85538b;
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public HashSet<E> mo82149b() {
        return new HashSet<>();
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public int mo82150c(HashSet<E> hashSet) {
        hashSet.getClass();
        return hashSet.size();
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void mo82151d(HashSet<E> hashSet, int i10) {
        hashSet.getClass();
    }

    @Override // mp.AbstractC16353w
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void mo82239o(HashSet<E> hashSet, int i10, E e10) {
        hashSet.getClass();
        hashSet.add(e10);
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public HashSet<E> mo82158l(Set<? extends E> set) {
        set.getClass();
        HashSet<E> hashSet = set instanceof HashSet ? (HashSet) set : null;
        return hashSet == null ? new HashSet<>(set) : hashSet;
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public Set<E> mo82159m(HashSet<E> hashSet) {
        hashSet.getClass();
        return hashSet;
    }
}
