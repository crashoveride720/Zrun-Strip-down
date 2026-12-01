package kg;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p416jg.C14888k;
import p416jg.C14892o;
import p416jg.InterfaceC14884g;

/* JADX INFO: renamed from: kg.l0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C15378l0 {

    /* JADX INFO: renamed from: kg.l0$a */
    public static class a<F, T> extends AbstractList<T> implements RandomAccess, Serializable {

        /* JADX INFO: renamed from: a */
        public final List<F> f83044a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC14884g<? super F, ? extends T> f83045b;

        /* JADX INFO: renamed from: kg.l0$a$a, reason: collision with other inner class name */
        public class C21736a extends AbstractC15376k1<F, T> {
            public C21736a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // kg.AbstractC15373j1
            /* JADX INFO: renamed from: a */
            public T mo79548a(F f10) {
                return a.this.f83045b.apply(f10);
            }
        }

        public a(List<F> list, InterfaceC14884g<? super F, ? extends T> interfaceC14884g) {
            this.f83044a = (List) C14892o.m77294l(list);
            this.f83045b = (InterfaceC14884g) C14892o.m77294l(interfaceC14884g);
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i10) {
            return this.f83045b.apply(this.f83044a.get(i10));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f83044a.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i10) {
            return new C21736a(this.f83044a.listIterator(i10));
        }

        @Override // java.util.AbstractList, java.util.List
        public T remove(int i10) {
            return this.f83045b.apply(this.f83044a.remove(i10));
        }

        @Override // java.util.AbstractList
        public void removeRange(int i10, int i11) {
            this.f83044a.subList(i10, i11).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f83044a.size();
        }
    }

    /* JADX INFO: renamed from: kg.l0$b */
    public static class b<F, T> extends AbstractSequentialList<T> implements Serializable {

        /* JADX INFO: renamed from: a */
        public final List<F> f83047a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC14884g<? super F, ? extends T> f83048b;

        /* JADX INFO: renamed from: kg.l0$b$a */
        public class a extends AbstractC15376k1<F, T> {
            public a(ListIterator listIterator) {
                super(listIterator);
            }

            @Override // kg.AbstractC15373j1
            /* JADX INFO: renamed from: a */
            public T mo79548a(F f10) {
                return b.this.f83048b.apply(f10);
            }
        }

        public b(List<F> list, InterfaceC14884g<? super F, ? extends T> interfaceC14884g) {
            this.f83047a = (List) C14892o.m77294l(list);
            this.f83048b = (InterfaceC14884g) C14892o.m77294l(interfaceC14884g);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f83047a.isEmpty();
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i10) {
            return new a(this.f83047a.listIterator(i10));
        }

        @Override // java.util.AbstractList
        public void removeRange(int i10, int i11) {
            this.f83047a.subList(i10, i11).clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f83047a.size();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m79558a(List<?> list, Object obj) {
        if (obj == C14892o.m77294l(list)) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list2 = (List) obj;
        int size = list.size();
        if (size != list2.size()) {
            return false;
        }
        if (!(list instanceof RandomAccess) || !(list2 instanceof RandomAccess)) {
            return C15372j0.m79531f(list.iterator(), list2.iterator());
        }
        for (int i10 = 0; i10 < size; i10++) {
            if (!C14888k.m77276a(list.get(i10), list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static int m79559b(List<?> list, Object obj) {
        if (list instanceof RandomAccess) {
            return m79560c(list, obj);
        }
        ListIterator<?> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (C14888k.m77276a(obj, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public static int m79560c(List<?> list, Object obj) {
        int size = list.size();
        int i10 = 0;
        if (obj == null) {
            while (i10 < size) {
                if (list.get(i10) == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        while (i10 < size) {
            if (obj.equals(list.get(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static int m79561d(List<?> list, Object obj) {
        if (list instanceof RandomAccess) {
            return m79562e(list, obj);
        }
        ListIterator<?> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (C14888k.m77276a(obj, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public static int m79562e(List<?> list, Object obj) {
        if (obj == null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (list.get(size) == null) {
                    return size;
                }
            }
            return -1;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            if (obj.equals(list.get(size2))) {
                return size2;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    public static <E> ArrayList<E> m79563f() {
        return new ArrayList<>();
    }

    /* JADX INFO: renamed from: g */
    public static <E> ArrayList<E> m79564g(Iterator<? extends E> it) {
        ArrayList<E> arrayListM79563f = m79563f();
        C15372j0.m79526a(arrayListM79563f, it);
        return arrayListM79563f;
    }

    /* JADX INFO: renamed from: h */
    public static <F, T> List<T> m79565h(List<F> list, InterfaceC14884g<? super F, ? extends T> interfaceC14884g) {
        return list instanceof RandomAccess ? new a(list, interfaceC14884g) : new b(list, interfaceC14884g);
    }
}
