package kg;

import java.util.Comparator;
import java.util.NavigableSet;
import p416jg.C14892o;

/* JADX INFO: renamed from: kg.h0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC15366h0<E> extends AbstractC15357e0<E> implements NavigableSet<E>, InterfaceC15367h1<E> {

    /* JADX INFO: renamed from: c */
    public final transient Comparator<? super E> f83020c;

    /* JADX INFO: renamed from: d */
    public transient AbstractC15366h0<E> f83021d;

    public AbstractC15366h0(Comparator<? super E> comparator) {
        this.f83020c = comparator;
    }

    /* JADX INFO: renamed from: H */
    public static <E> C15349b1<E> m79498H(Comparator<? super E> comparator) {
        return AbstractC15400v0.m79694d().equals(comparator) ? (C15349b1<E>) C15349b1.f82943f : new C15349b1<>(AbstractC15407z.m79719C(), comparator);
    }

    /* JADX INFO: renamed from: S */
    public static int m79499S(Comparator<?> comparator, Object obj, Object obj2) {
        return comparator.compare(obj, obj2);
    }

    /* JADX INFO: renamed from: F */
    public abstract AbstractC15366h0<E> mo79356F();

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public AbstractC15366h0<E> descendingSet() {
        AbstractC15366h0<E> abstractC15366h0 = this.f83021d;
        if (abstractC15366h0 != null) {
            return abstractC15366h0;
        }
        AbstractC15366h0<E> abstractC15366h0Mo79356F = mo79356F();
        this.f83021d = abstractC15366h0Mo79356F;
        abstractC15366h0Mo79356F.f83021d = this;
        return abstractC15366h0Mo79356F;
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public AbstractC15366h0<E> headSet(E e10) {
        return headSet(e10, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public AbstractC15366h0<E> headSet(E e10, boolean z10) {
        return mo79357K(C14892o.m77294l(e10), z10);
    }

    /* JADX INFO: renamed from: K */
    public abstract AbstractC15366h0<E> mo79357K(E e10, boolean z10);

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public AbstractC15366h0<E> subSet(E e10, E e11) {
        return subSet(e10, true, e11, false);
    }

    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public AbstractC15366h0<E> subSet(E e10, boolean z10, E e11, boolean z11) {
        C14892o.m77294l(e10);
        C14892o.m77294l(e11);
        C14892o.m77286d(this.f83020c.compare(e10, e11) <= 0);
        return mo79358N(e10, z10, e11, z11);
    }

    /* JADX INFO: renamed from: N */
    public abstract AbstractC15366h0<E> mo79358N(E e10, boolean z10, E e11, boolean z11);

    @Override // java.util.NavigableSet, java.util.SortedSet
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public AbstractC15366h0<E> tailSet(E e10) {
        return tailSet(e10, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.NavigableSet
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public AbstractC15366h0<E> tailSet(E e10, boolean z10) {
        return mo79359Q(C14892o.m77294l(e10), z10);
    }

    /* JADX INFO: renamed from: Q */
    public abstract AbstractC15366h0<E> mo79359Q(E e10, boolean z10);

    /* JADX INFO: renamed from: R */
    public int m79507R(Object obj, Object obj2) {
        return m79499S(this.f83020c, obj, obj2);
    }

    @Override // java.util.SortedSet, kg.InterfaceC15367h1
    public Comparator<? super E> comparator() {
        return this.f83020c;
    }

    public abstract E first();

    public abstract E last();

    @Override // java.util.NavigableSet
    @Deprecated
    public final E pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    @Deprecated
    public final E pollLast() {
        throw new UnsupportedOperationException();
    }
}
