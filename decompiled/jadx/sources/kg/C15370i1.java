package kg;

import java.util.Comparator;
import java.util.SortedSet;
import p416jg.C14892o;

/* JADX INFO: renamed from: kg.i1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C15370i1 {
    /* JADX INFO: renamed from: a */
    public static <E> Comparator<? super E> m79524a(SortedSet<E> sortedSet) {
        Comparator<? super E> comparator = sortedSet.comparator();
        return comparator == null ? AbstractC15400v0.m79694d() : comparator;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m79525b(Comparator<?> comparator, Iterable<?> iterable) {
        Comparator comparator2;
        C14892o.m77294l(comparator);
        C14892o.m77294l(iterable);
        if (iterable instanceof SortedSet) {
            comparator2 = m79524a((SortedSet) iterable);
        } else {
            if (!(iterable instanceof InterfaceC15367h1)) {
                return false;
            }
            comparator2 = ((InterfaceC15367h1) iterable).comparator();
        }
        return comparator.equals(comparator2);
    }
}
