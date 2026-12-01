package pa;

/* JADX INFO: renamed from: pa.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C17434c {

    /* JADX INFO: renamed from: a */
    public final boolean f88992a;

    /* JADX INFO: renamed from: a */
    public static boolean m85260a(boolean z10, Object obj) {
        return (obj instanceof C17434c) && z10 == ((C17434c) obj).m85263d();
    }

    /* JADX INFO: renamed from: b */
    public static int m85261b(boolean z10) {
        if (z10) {
            return 1;
        }
        return z10 ? 1 : 0;
    }

    /* JADX INFO: renamed from: c */
    public static String m85262c(boolean z10) {
        return "DownloadFileConflictRename(value=" + z10 + ')';
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean m85263d() {
        return this.f88992a;
    }

    public boolean equals(Object obj) {
        return m85260a(this.f88992a, obj);
    }

    public int hashCode() {
        return m85261b(this.f88992a);
    }

    public String toString() {
        return m85262c(this.f88992a);
    }
}
