package dj;

/* JADX INFO: renamed from: dj.f */
/* JADX INFO: loaded from: classes2.dex */
public class C13120f {

    /* JADX INFO: renamed from: a */
    public static long f73813a;

    /* JADX INFO: renamed from: a */
    public static boolean m70503a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f73813a < 800) {
            return true;
        }
        f73813a = jCurrentTimeMillis;
        return false;
    }
}
