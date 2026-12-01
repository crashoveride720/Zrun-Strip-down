package p765yn;

import java.util.Set;

/* JADX INFO: renamed from: yn.o0 */
/* JADX INFO: loaded from: classes5.dex */
public class C20799o0 extends C20797n0 {
    /* JADX INFO: renamed from: d */
    public static <T> Set<T> m97709d() {
        return C20779e0.f102002a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static final <T> Set<T> m97710e(Set<? extends T> set) {
        set.getClass();
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : C20797n0.m97707c(set.iterator().next());
        }
        return m97709d();
    }

    /* JADX INFO: renamed from: f */
    public static <T> Set<T> m97711f(T... tArr) {
        tArr.getClass();
        return C20796n.m97698n0(tArr);
    }
}
