package p765yn;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: yn.v */
/* JADX INFO: loaded from: classes5.dex */
public class C20807v extends C20806u {
    /* JADX INFO: renamed from: y */
    public static <T extends Comparable<? super T>> void m97738y(List<T> list) {
        list.getClass();
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }

    /* JADX INFO: renamed from: z */
    public static <T> void m97739z(List<T> list, Comparator<? super T> comparator) {
        list.getClass();
        comparator.getClass();
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }
}
