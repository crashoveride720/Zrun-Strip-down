package p416jg;

/* JADX INFO: renamed from: jg.n */
/* JADX INFO: loaded from: classes4.dex */
public final class C14891n {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC14890m f81065a = m77280b();

    /* JADX INFO: renamed from: jg.n$b */
    public static final class b implements InterfaceC14890m {
        public b() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m77279a(String str) {
        if (m77282d(str)) {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC14890m m77280b() {
        return new b();
    }

    /* JADX INFO: renamed from: c */
    public static String m77281c(String str) {
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m77282d(String str) {
        return str == null || str.isEmpty();
    }
}
