package kg;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: kg.w0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C15402w0 {
    /* JADX INFO: renamed from: a */
    public static <T> T[] m79708a(Object[] objArr, int i10, int i11, T[] tArr) {
        return (T[]) Arrays.copyOfRange(objArr, i10, i11, tArr.getClass());
    }

    /* JADX INFO: renamed from: b */
    public static <T> T[] m79709b(T[] tArr, int i10) {
        if (tArr.length != 0) {
            tArr = (T[]) Arrays.copyOf(tArr, 0);
        }
        return (T[]) Arrays.copyOf(tArr, i10);
    }

    /* JADX INFO: renamed from: c */
    public static <K, V> Map<K, V> m79710c(int i10) {
        return C15380m.m79580z(i10);
    }

    /* JADX INFO: renamed from: d */
    public static <K, V> Map<K, V> m79711d() {
        return C15380m.m79579u();
    }
}
