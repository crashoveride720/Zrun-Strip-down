package p765yn;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: yn.s */
/* JADX INFO: loaded from: classes5.dex */
public class C20804s extends C20803r {
    /* JADX INFO: renamed from: v */
    public static <T> int m97735v(Iterable<? extends T> iterable, int i10) {
        iterable.getClass();
        return iterable instanceof Collection ? ((Collection) iterable).size() : i10;
    }

    /* JADX INFO: renamed from: w */
    public static final <T> Integer m97736w(Iterable<? extends T> iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return Integer.valueOf(((Collection) iterable).size());
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    public static <T> List<T> m97737x(Iterable<? extends Iterable<? extends T>> iterable) {
        iterable.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<? extends Iterable<? extends T>> it = iterable.iterator();
        while (it.hasNext()) {
            C20808w.m97740A(arrayList, it.next());
        }
        return arrayList;
    }
}
