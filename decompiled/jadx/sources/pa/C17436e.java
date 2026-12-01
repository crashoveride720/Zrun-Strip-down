package pa;

/* JADX INFO: renamed from: pa.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C17436e {

    /* JADX INFO: renamed from: a */
    public final boolean f88994a;

    /* JADX INFO: renamed from: a */
    public static boolean m85271a(boolean z10, Object obj) {
        return (obj instanceof C17436e) && z10 == ((C17436e) obj).m85274d();
    }

    /* JADX INFO: renamed from: b */
    public static int m85272b(boolean z10) {
        if (z10) {
            return 1;
        }
        return z10 ? 1 : 0;
    }

    /* JADX INFO: renamed from: c */
    public static String m85273c(boolean z10) {
        return "DownloadFileMD5Verify(value=" + z10 + ')';
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean m85274d() {
        return this.f88994a;
    }

    public boolean equals(Object obj) {
        return m85271a(this.f88994a, obj);
    }

    public int hashCode() {
        return m85272b(this.f88994a);
    }

    public String toString() {
        return m85273c(this.f88994a);
    }
}
