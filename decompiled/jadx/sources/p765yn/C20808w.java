package p765yn;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import kotlin.jvm.internal.C15520o0;
import no.InterfaceC16567l;

/* JADX INFO: renamed from: yn.w */
/* JADX INFO: loaded from: classes5.dex */
public class C20808w extends C20807v {
    /* JADX INFO: renamed from: A */
    public static <T> boolean m97740A(Collection<? super T> collection, Iterable<? extends T> iterable) {
        collection.getClass();
        iterable.getClass();
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: B */
    public static <T> boolean m97741B(Collection<? super T> collection, T[] tArr) {
        collection.getClass();
        tArr.getClass();
        return collection.addAll(C20792l.m97616c(tArr));
    }

    /* JADX INFO: renamed from: C */
    public static final <T> Collection<T> m97742C(Iterable<? extends T> iterable) {
        iterable.getClass();
        return iterable instanceof Collection ? (Collection) iterable : C20771a0.m97515D0(iterable);
    }

    /* JADX INFO: renamed from: D */
    public static final <T> boolean m97743D(Iterable<? extends T> iterable, InterfaceC16567l<? super T, Boolean> interfaceC16567l, boolean z10) {
        Iterator<? extends T> it = iterable.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            if (interfaceC16567l.invoke(it.next()).booleanValue() == z10) {
                it.remove();
                z11 = true;
            }
        }
        return z11;
    }

    /* JADX INFO: renamed from: E */
    public static final <T> boolean m97744E(List<T> list, InterfaceC16567l<? super T, Boolean> interfaceC16567l, boolean z10) {
        int i10;
        if (!(list instanceof RandomAccess)) {
            list.getClass();
            return m97743D(C15520o0.m79913b(list), interfaceC16567l, z10);
        }
        int iM97727n = C20803r.m97727n(list);
        if (iM97727n >= 0) {
            int i11 = 0;
            i10 = 0;
            while (true) {
                T t10 = list.get(i11);
                if (interfaceC16567l.invoke(t10).booleanValue() != z10) {
                    if (i10 != i11) {
                        list.set(i10, t10);
                    }
                    i10++;
                }
                if (i11 == iM97727n) {
                    break;
                }
                i11++;
            }
        } else {
            i10 = 0;
        }
        if (i10 >= list.size()) {
            return false;
        }
        int iM97727n2 = C20803r.m97727n(list);
        if (i10 > iM97727n2) {
            return true;
        }
        while (true) {
            list.remove(iM97727n2);
            if (iM97727n2 == i10) {
                return true;
            }
            iM97727n2--;
        }
    }

    /* JADX INFO: renamed from: F */
    public static <T> boolean m97745F(Iterable<? extends T> iterable, InterfaceC16567l<? super T, Boolean> interfaceC16567l) {
        iterable.getClass();
        interfaceC16567l.getClass();
        return m97743D(iterable, interfaceC16567l, true);
    }

    /* JADX INFO: renamed from: G */
    public static <T> boolean m97746G(List<T> list, InterfaceC16567l<? super T, Boolean> interfaceC16567l) {
        list.getClass();
        interfaceC16567l.getClass();
        return m97744E(list, interfaceC16567l, true);
    }

    /* JADX INFO: renamed from: H */
    public static <T> T m97747H(List<T> list) {
        list.getClass();
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(0);
    }

    /* JADX INFO: renamed from: I */
    public static <T> T m97748I(List<T> list) {
        list.getClass();
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(C20803r.m97727n(list));
    }

    /* JADX INFO: renamed from: J */
    public static <T> T m97749J(List<T> list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(C20803r.m97727n(list));
    }

    /* JADX INFO: renamed from: K */
    public static <T> boolean m97750K(Iterable<? extends T> iterable, InterfaceC16567l<? super T, Boolean> interfaceC16567l) {
        iterable.getClass();
        interfaceC16567l.getClass();
        return m97743D(iterable, interfaceC16567l, false);
    }

    /* JADX INFO: renamed from: L */
    public static final <T> boolean m97751L(Collection<? super T> collection, Iterable<? extends T> iterable) {
        collection.getClass();
        iterable.getClass();
        return collection.retainAll(m97742C(iterable));
    }
}
