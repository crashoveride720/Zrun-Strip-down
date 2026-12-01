package p743y0;

import java.lang.reflect.Array;

/* JADX INFO: renamed from: y0.d */
/* JADX INFO: loaded from: classes.dex */
public class C20366d {
    /* JADX INFO: renamed from: a */
    public static <T> T[] m96011a(T[] tArr, int i10) {
        if (tArr.length < i10) {
            return (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i10));
        }
        if (tArr.length > i10) {
            tArr[i10] = null;
        }
        return tArr;
    }
}
