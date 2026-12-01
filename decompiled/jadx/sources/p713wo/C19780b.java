package p713wo;

import java.text.DecimalFormat;

/* JADX INFO: renamed from: wo.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C19780b {

    /* JADX INFO: renamed from: a */
    public static final boolean f98548a = false;

    /* JADX INFO: renamed from: b */
    public static final ThreadLocal<DecimalFormat>[] f98549b;

    static {
        ThreadLocal<DecimalFormat>[] threadLocalArr = new ThreadLocal[4];
        for (int i10 = 0; i10 < 4; i10++) {
            threadLocalArr[i10] = new ThreadLocal<>();
        }
        f98549b = threadLocalArr;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m94364a() {
        return f98548a;
    }
}
