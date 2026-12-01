package p742y;

/* JADX INFO: renamed from: y.v */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC20348v {

    /* JADX INFO: renamed from: y.v$a */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public static a m95987a(int i10) {
            return m95988b(i10, null);
        }

        /* JADX INFO: renamed from: b */
        public static a m95988b(int i10, Throwable th2) {
            return new C20293f(i10, th2);
        }

        /* JADX INFO: renamed from: c */
        public abstract Throwable mo95764c();

        /* JADX INFO: renamed from: d */
        public abstract int mo95765d();
    }

    /* JADX INFO: renamed from: y.v$b */
    public enum b {
        PENDING_OPEN,
        OPENING,
        OPEN,
        CLOSING,
        CLOSED
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC20348v m95985a(b bVar) {
        return m95986b(bVar, null);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC20348v m95986b(b bVar, a aVar) {
        return new C20289e(bVar, aVar);
    }

    /* JADX INFO: renamed from: c */
    public abstract a mo95760c();

    /* JADX INFO: renamed from: d */
    public abstract b mo95761d();
}
