package p765yn;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: yn.p0 */
/* JADX INFO: loaded from: classes5.dex */
public class C20801p0 extends C20799o0 {
    /* JADX INFO: renamed from: g */
    public static <T> Set<T> m97712g(Set<? extends T> set, Iterable<? extends T> iterable) {
        set.getClass();
        iterable.getClass();
        Collection<?> collectionM97742C = C20808w.m97742C(iterable);
        if (collectionM97742C.isEmpty()) {
            return C20771a0.m97519H0(set);
        }
        if (!(collectionM97742C instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collectionM97742C);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (T t10 : set) {
            if (!((Set) collectionM97742C).contains(t10)) {
                linkedHashSet2.add(t10);
            }
        }
        return linkedHashSet2;
    }

    /* JADX INFO: renamed from: h */
    public static <T> Set<T> m97713h(Set<? extends T> set, Iterable<? extends T> iterable) {
        int size;
        set.getClass();
        iterable.getClass();
        Integer numM97736w = C20804s.m97736w(iterable);
        if (numM97736w != null) {
            size = set.size() + numM97736w.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(C20793l0.m97638d(size));
        linkedHashSet.addAll(set);
        C20808w.m97740A(linkedHashSet, iterable);
        return linkedHashSet;
    }
}
