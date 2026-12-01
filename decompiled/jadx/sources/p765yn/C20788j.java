package p765yn;

import java.lang.reflect.Array;
import p687vo.C19608d0;

/* JADX INFO: renamed from: yn.j */
/* JADX INFO: loaded from: classes5.dex */
public class C20788j {
    /* JADX INFO: renamed from: a */
    public static final <T> T[] m97612a(T[] tArr, int i10) {
        tArr.getClass();
        Object objNewInstance = Array.newInstance(tArr.getClass().getComponentType(), i10);
        objNewInstance.getClass();
        return (T[]) ((Object[]) objNewInstance);
    }

    /* JADX INFO: renamed from: b */
    public static final void m97613b(int i10, int i11) {
        if (i10 <= i11) {
            return;
        }
        C19608d0.m93836a("toIndex (", i10, ") is greater than size (", i11);
    }
}
