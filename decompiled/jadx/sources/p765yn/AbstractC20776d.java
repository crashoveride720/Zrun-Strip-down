package p765yn;

import com.baidu.p057b.p058a.C3530l;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p443ko.C15487a;
import p443ko.C15488b;
import p527oo.InterfaceC16999a;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: yn.d */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC20776d<E> extends AbstractC20772b<E> implements List<E>, InterfaceC16999a {

    /* JADX INFO: renamed from: a */
    public static final a f101994a = new a(null);

    /* JADX INFO: renamed from: yn.d$b */
    public class b implements Iterator<E>, InterfaceC16999a {

        /* JADX INFO: renamed from: a */
        public int f101995a;

        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final int m97579a() {
            return this.f101995a;
        }

        /* JADX INFO: renamed from: b */
        public final void m97580b(int i10) {
            this.f101995a = i10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f101995a < AbstractC20776d.this.size();
        }

        @Override // java.util.Iterator
        public E next() {
            if (!hasNext()) {
                C18109a0.m88300a();
                return null;
            }
            AbstractC20776d<E> abstractC20776d = AbstractC20776d.this;
            int i10 = this.f101995a;
            this.f101995a = i10 + 1;
            return abstractC20776d.get(i10);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: yn.d$c */
    public class c extends AbstractC20776d<E>.b implements ListIterator<E>, InterfaceC16999a {
        public c(int i10) {
            super();
            AbstractC20776d.f101994a.m97574c(i10, AbstractC20776d.this.size());
            m97580b(i10);
        }

        @Override // java.util.ListIterator
        public void add(E e10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return m97579a() > 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return m97579a();
        }

        @Override // java.util.ListIterator
        public E previous() {
            if (!hasPrevious()) {
                C18109a0.m88300a();
                return null;
            }
            AbstractC20776d<E> abstractC20776d = AbstractC20776d.this;
            m97580b(m97579a() - 1);
            return abstractC20776d.get(m97579a());
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return m97579a() - 1;
        }

        @Override // java.util.ListIterator
        public void set(E e10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: yn.d$d */
    public static final class d<E> extends AbstractC20776d<E> implements RandomAccess {

        /* JADX INFO: renamed from: b */
        public final AbstractC20776d<E> f101998b;

        /* JADX INFO: renamed from: c */
        public final int f101999c;

        /* JADX INFO: renamed from: d */
        public int f102000d;

        /* JADX WARN: Multi-variable type inference failed */
        public d(AbstractC20776d<? extends E> abstractC20776d, int i10, int i11) {
            abstractC20776d.getClass();
            this.f101998b = abstractC20776d;
            this.f101999c = i10;
            AbstractC20776d.f101994a.m97575d(i10, i11, abstractC20776d.size());
            this.f102000d = i11 - i10;
        }

        @Override // p765yn.AbstractC20772b
        /* JADX INFO: renamed from: g */
        public int mo73171g() {
            return this.f102000d;
        }

        @Override // p765yn.AbstractC20776d, java.util.List
        public E get(int i10) {
            AbstractC20776d.f101994a.m97573b(i10, this.f102000d);
            return this.f101998b.get(this.f101999c + i10);
        }

        @Override // p765yn.AbstractC20776d, java.util.List
        public List<E> subList(int i10, int i11) {
            AbstractC20776d.f101994a.m97575d(i10, i11, this.f102000d);
            AbstractC20776d<E> abstractC20776d = this.f101998b;
            int i12 = this.f101999c;
            return new d(abstractC20776d, i10 + i12, i12 + i11);
        }
    }

    @Override // java.util.List
    public void add(int i10, E e10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i10, Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            return f101994a.m97577f(this, (Collection) obj);
        }
        return false;
    }

    public abstract E get(int i10);

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        return f101994a.m97578g(this);
    }

    public int indexOf(Object obj) {
        Iterator<E> it = iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (C15526s.m79938b(it.next(), obj)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        return new b();
    }

    public int lastIndexOf(Object obj) {
        ListIterator<E> listIterator = listIterator(size());
        while (listIterator.hasPrevious()) {
            if (C15526s.m79938b(listIterator.previous(), obj)) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return new c(0);
    }

    @Override // java.util.List
    public E remove(int i10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public E set(int i10, E e10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List<E> subList(int i10, int i11) {
        return new d(this, i10, i11);
    }

    /* JADX INFO: renamed from: yn.d$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m97572a(int i10, int i11, int i12) {
            if (i10 < 0 || i11 > i12) {
                C15488b.m79853a("startIndex: ", i10, ", endIndex: ", i11, ", size: ", i12);
            } else {
                if (i10 <= i11) {
                    return;
                }
                C15487a.m79852a("startIndex: ", i10, " > endIndex: ", i11);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m97573b(int i10, int i11) {
            if (i10 < 0 || i10 >= i11) {
                C3530l.m15299a("index: ", i10, ", size: ", i11);
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m97574c(int i10, int i11) {
            if (i10 < 0 || i10 > i11) {
                C3530l.m15299a("index: ", i10, ", size: ", i11);
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m97575d(int i10, int i11, int i12) {
            if (i10 < 0 || i11 > i12) {
                C15488b.m79853a("fromIndex: ", i10, ", toIndex: ", i11, ", size: ", i12);
            } else {
                if (i10 <= i11) {
                    return;
                }
                C15487a.m79852a("fromIndex: ", i10, " > toIndex: ", i11);
            }
        }

        /* JADX INFO: renamed from: e */
        public final int m97576e(int i10, int i11) {
            int i12 = i10 + (i10 >> 1);
            if (i12 - i11 < 0) {
                i12 = i11;
            }
            if (i12 - 2147483639 > 0) {
                return i11 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            return i12;
        }

        /* JADX INFO: renamed from: f */
        public final boolean m97577f(Collection<?> collection, Collection<?> collection2) {
            collection.getClass();
            collection2.getClass();
            if (collection.size() != collection2.size()) {
                return false;
            }
            Iterator<?> it = collection2.iterator();
            Iterator<?> it2 = collection.iterator();
            while (it2.hasNext()) {
                if (!C15526s.m79938b(it2.next(), it.next())) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: g */
        public final int m97578g(Collection<?> collection) {
            collection.getClass();
            Iterator<?> it = collection.iterator();
            int iHashCode = 1;
            while (it.hasNext()) {
                Object next = it.next();
                iHashCode = (iHashCode * 31) + (next != null ? next.hashCode() : 0);
            }
            return iHashCode;
        }

        public a() {
        }
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int i10) {
        return new c(i10);
    }
}
