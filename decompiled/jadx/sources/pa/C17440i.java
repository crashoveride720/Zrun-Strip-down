package pa;

/* JADX INFO: renamed from: pa.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C17440i {

    /* JADX INFO: renamed from: a */
    public final boolean f88997a;

    public /* synthetic */ C17440i(boolean z10) {
        this.f88997a = z10;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C17440i m85288a(boolean z10) {
        return new C17440i(z10);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m85289b(boolean z10) {
        return z10;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m85290c(boolean z10, Object obj) {
        return (obj instanceof C17440i) && z10 == ((C17440i) obj).m85293f();
    }

    /* JADX INFO: renamed from: d */
    public static int m85291d(boolean z10) {
        if (z10) {
            return 1;
        }
        return z10 ? 1 : 0;
    }

    /* JADX INFO: renamed from: e */
    public static String m85292e(boolean z10) {
        return "DownloadTempFile(value=" + z10 + ')';
    }

    public boolean equals(Object obj) {
        return m85290c(this.f88997a, obj);
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean m85293f() {
        return this.f88997a;
    }

    public int hashCode() {
        return m85291d(this.f88997a);
    }

    public String toString() {
        return m85292e(this.f88997a);
    }
}
