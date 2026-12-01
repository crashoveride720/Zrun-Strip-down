package kg;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;
import p416jg.C14892o;
import p416jg.C14894q;
import p416jg.InterfaceC14893p;

/* JADX INFO: renamed from: kg.f1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C15361f1 {

    /* JADX INFO: Add missing generic type declarations: [E] */
    /* JADX INFO: renamed from: kg.f1$a */
    public class a<E> extends e<E> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Set f83007a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Set f83008b;

        /* JADX INFO: renamed from: kg.f1$a$a, reason: collision with other inner class name */
        public class C21734a extends AbstractC15347b<E> {

            /* JADX INFO: renamed from: c */
            public final Iterator<E> f83009c;

            public C21734a() {
                this.f83009c = a.this.f83007a.iterator();
            }

            @Override // kg.AbstractC15347b
            /* JADX INFO: renamed from: a */
            public E mo79328a() {
                while (this.f83009c.hasNext()) {
                    E next = this.f83009c.next();
                    if (a.this.f83008b.contains(next)) {
                        return next;
                    }
                }
                return m79329b();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Set set, Set set2) {
            super(null);
            this.f83007a = set;
            this.f83008b = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f83007a.contains(obj) && this.f83008b.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return this.f83007a.containsAll(collection) && this.f83008b.containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AbstractC15379l1<E> iterator() {
            return new C21734a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return Collections.disjoint(this.f83008b, this.f83007a);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator<E> it = this.f83007a.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (this.f83008b.contains(it.next())) {
                    i10++;
                }
            }
            return i10;
        }
    }

    /* JADX INFO: renamed from: kg.f1$b */
    public static class b<E> extends C15377l.a<E> implements Set<E> {
        public b(Set<E> set, InterfaceC14893p<? super E> interfaceC14893p) {
            super(set, interfaceC14893p);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return C15361f1.m79463a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return C15361f1.m79466d(this);
        }
    }

    /* JADX INFO: renamed from: kg.f1$c */
    public static class c<E> extends b<E> implements SortedSet<E> {
        public c(SortedSet<E> sortedSet, InterfaceC14893p<? super E> interfaceC14893p) {
            super(sortedSet, interfaceC14893p);
        }

        @Override // java.util.SortedSet
        public Comparator<? super E> comparator() {
            return ((SortedSet) this.f83042a).comparator();
        }

        @Override // java.util.SortedSet
        public E first() {
            return (E) C15372j0.m79536k(this.f83042a.iterator(), this.f83043b);
        }

        @Override // java.util.SortedSet
        public SortedSet<E> headSet(E e10) {
            return new c(((SortedSet) this.f83042a).headSet(e10), this.f83043b);
        }

        @Override // java.util.SortedSet
        public E last() {
            SortedSet sortedSetHeadSet = (SortedSet) this.f83042a;
            while (true) {
                E e10 = (Object) sortedSetHeadSet.last();
                if (this.f83043b.apply(e10)) {
                    return e10;
                }
                sortedSetHeadSet = sortedSetHeadSet.headSet(e10);
            }
        }

        @Override // java.util.SortedSet
        public SortedSet<E> subSet(E e10, E e11) {
            return new c(((SortedSet) this.f83042a).subSet(e10, e11), this.f83043b);
        }

        @Override // java.util.SortedSet
        public SortedSet<E> tailSet(E e10) {
            return new c(((SortedSet) this.f83042a).tailSet(e10), this.f83043b);
        }
    }

    /* JADX INFO: renamed from: kg.f1$d */
    public static abstract class d<E> extends AbstractSet<E> {
        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            return C15361f1.m79471i(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            return super.retainAll((Collection) C14892o.m77294l(collection));
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m79463a(Set<?> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size() && set.containsAll(set2)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static <E> Set<E> m79464b(Set<E> set, InterfaceC14893p<? super E> interfaceC14893p) {
        if (set instanceof SortedSet) {
            return m79465c((SortedSet) set, interfaceC14893p);
        }
        if (!(set instanceof b)) {
            return new b((Set) C14892o.m77294l(set), (InterfaceC14893p) C14892o.m77294l(interfaceC14893p));
        }
        b bVar = (b) set;
        return new b((Set) bVar.f83042a, C14894q.m77303b(bVar.f83043b, interfaceC14893p));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static <E> SortedSet<E> m79465c(SortedSet<E> sortedSet, InterfaceC14893p<? super E> interfaceC14893p) {
        if (!(sortedSet instanceof b)) {
            return new c((SortedSet) C14892o.m77294l(sortedSet), (InterfaceC14893p) C14892o.m77294l(interfaceC14893p));
        }
        b bVar = (b) sortedSet;
        return new c((SortedSet) bVar.f83042a, C14894q.m77303b(bVar.f83043b, interfaceC14893p));
    }

    /* JADX INFO: renamed from: d */
    public static int m79466d(Set<?> set) {
        Iterator<?> it = set.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i10 = ~(~(i10 + (next != null ? next.hashCode() : 0)));
        }
        return i10;
    }

    /* JADX INFO: renamed from: e */
    public static <E> e<E> m79467e(Set<E> set, Set<?> set2) {
        C14892o.m77295m(set, "set1");
        C14892o.m77295m(set2, "set2");
        return new a(set, set2);
    }

    /* JADX INFO: renamed from: f */
    public static <E> HashSet<E> m79468f() {
        return new HashSet<>();
    }

    /* JADX INFO: renamed from: g */
    public static <E> HashSet<E> m79469g(int i10) {
        return new HashSet<>(C15384n0.m79632a(i10));
    }

    /* JADX INFO: renamed from: h */
    public static <E> Set<E> m79470h() {
        return Collections.newSetFromMap(C15384n0.m79638g());
    }

    /* JADX INFO: renamed from: i */
    public static boolean m79471i(Set<?> set, Collection<?> collection) {
        C14892o.m77294l(collection);
        if (collection instanceof InterfaceC15392r0) {
            collection = ((InterfaceC15392r0) collection).m79675l();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? m79472j(set, collection.iterator()) : C15372j0.m79542q(set.iterator(), collection);
    }

    /* JADX INFO: renamed from: j */
    public static boolean m79472j(Set<?> set, Iterator<?> it) {
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= set.remove(it.next());
        }
        return zRemove;
    }

    /* JADX INFO: renamed from: kg.f1$e */
    public static abstract class e<E> extends AbstractSet<E> {
        public /* synthetic */ e(C15358e1 c15358e1) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean add(E e10) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean addAll(Collection<? extends E> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        public e() {
        }
    }
}
