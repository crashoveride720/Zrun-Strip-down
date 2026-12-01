package p290dp;

/* JADX INFO: renamed from: dp.g0 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C13189g0 {

    /* JADX INFO: renamed from: a */
    public static final int f74288a = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: a */
    public static final int m70856a() {
        return f74288a;
    }

    /* JADX INFO: renamed from: b */
    public static final String m70857b(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
