package kg;

/* JADX INFO: renamed from: kg.u0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C15398u0 {
    /* JADX INFO: renamed from: a */
    public static Object m79686a(Object obj, int i10) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("at index " + i10);
    }

    /* JADX INFO: renamed from: b */
    public static Object[] m79687b(Object... objArr) {
        m79688c(objArr, objArr.length);
        return objArr;
    }

    /* JADX INFO: renamed from: c */
    public static Object[] m79688c(Object[] objArr, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            m79686a(objArr[i11], i11);
        }
        return objArr;
    }

    /* JADX INFO: renamed from: d */
    public static <T> T[] m79689d(T[] tArr, int i10) {
        return (T[]) C15402w0.m79709b(tArr, i10);
    }
}
