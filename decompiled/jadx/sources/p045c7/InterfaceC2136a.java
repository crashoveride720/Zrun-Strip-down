package p045c7;

import p490n6.C16412h0;

/* JADX INFO: renamed from: c7.a */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2136a {

    /* JADX INFO: renamed from: c7.a$a */
    public static final class a implements InterfaceC2136a {

        /* JADX INFO: renamed from: a */
        public final int f9765a;

        public /* synthetic */ a(int i10) {
            this.f9765a = i10;
        }

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a m9118a(int i10) {
            return new a(i10);
        }

        /* JADX INFO: renamed from: b */
        public static int m9119b(int i10) {
            if (i10 > 0) {
                return i10;
            }
            C16412h0.m82600a("px must be > 0.");
            return 0;
        }

        /* JADX INFO: renamed from: c */
        public static boolean m9120c(int i10, Object obj) {
            return (obj instanceof a) && i10 == ((a) obj).m9123f();
        }

        /* JADX INFO: renamed from: d */
        public static int m9121d(int i10) {
            return Integer.hashCode(i10);
        }

        /* JADX INFO: renamed from: e */
        public static String m9122e(int i10) {
            return "Pixels(px=" + i10 + ')';
        }

        public boolean equals(Object obj) {
            return m9120c(this.f9765a, obj);
        }

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int m9123f() {
            return this.f9765a;
        }

        public int hashCode() {
            return m9121d(this.f9765a);
        }

        public String toString() {
            return m9122e(this.f9765a);
        }
    }

    /* JADX INFO: renamed from: c7.a$b */
    public static final class b implements InterfaceC2136a {

        /* JADX INFO: renamed from: a */
        public static final b f9766a = new b();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return -2093724603;
        }

        public String toString() {
            return "Undefined";
        }
    }
}
