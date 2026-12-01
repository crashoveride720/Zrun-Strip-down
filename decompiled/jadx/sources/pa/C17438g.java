package pa;

/* JADX INFO: renamed from: pa.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C17438g {

    /* JADX INFO: renamed from: a */
    public final boolean f88996a;

    /* JADX INFO: renamed from: a */
    public static boolean m85281a(boolean z10, Object obj) {
        return (obj instanceof C17438g) && z10 == ((C17438g) obj).m85284d();
    }

    /* JADX INFO: renamed from: b */
    public static int m85282b(boolean z10) {
        if (z10) {
            return 1;
        }
        return z10 ? 1 : 0;
    }

    /* JADX INFO: renamed from: c */
    public static String m85283c(boolean z10) {
        return "DownloadFileNameDecode(value=" + z10 + ')';
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean m85284d() {
        return this.f88996a;
    }

    public boolean equals(Object obj) {
        return m85281a(this.f88996a, obj);
    }

    public int hashCode() {
        return m85282b(this.f88996a);
    }

    public String toString() {
        return m85283c(this.f88996a);
    }
}
