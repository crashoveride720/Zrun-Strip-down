package p765yn;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import p790zn.C21365b;

/* JADX INFO: renamed from: yn.q */
/* JADX INFO: loaded from: classes5.dex */
public class C20802q {
    /* JADX INFO: renamed from: a */
    public static <E> List<E> m97714a(List<E> list) {
        list.getClass();
        return ((C21365b) list).m99498x();
    }

    /* JADX INFO: renamed from: b */
    public static final <T> Object[] m97715b(T[] tArr, boolean z10) {
        tArr.getClass();
        if (z10 && C15526s.m79938b(tArr.getClass(), Object[].class)) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length, Object[].class);
        objArrCopyOf.getClass();
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: c */
    public static <E> List<E> m97716c() {
        return new C21365b(0, 1, null);
    }

    /* JADX INFO: renamed from: d */
    public static <E> List<E> m97717d(int i10) {
        return new C21365b(i10);
    }

    /* JADX INFO: renamed from: e */
    public static <T> List<T> m97718e(T t10) {
        List<T> listSingletonList = Collections.singletonList(t10);
        listSingletonList.getClass();
        return listSingletonList;
    }

    /* JADX INFO: renamed from: f */
    public static <T> T[] m97719f(int i10, T[] tArr) {
        tArr.getClass();
        if (i10 < tArr.length) {
            tArr[i10] = null;
        }
        return tArr;
    }
}
