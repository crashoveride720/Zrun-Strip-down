package p748y5;

import android.annotation.SuppressLint;

/* JADX INFO: renamed from: y5.m */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC20545m {

    /* JADX INFO: renamed from: a */
    @SuppressLint({"SyntheticAccessor"})
    public static final b.c f101189a;

    /* JADX INFO: renamed from: b */
    @SuppressLint({"SyntheticAccessor"})
    public static final b.C21791b f101190b;

    static {
        f101189a = new b.c();
        f101190b = new b.C21791b();
    }

    /* JADX INFO: renamed from: y5.m$b */
    public static abstract class b {

        /* JADX INFO: renamed from: y5.m$b$a */
        public static final class a extends b {

            /* JADX INFO: renamed from: a */
            public final Throwable f101191a;

            public a(Throwable th2) {
                this.f101191a = th2;
            }

            /* JADX INFO: renamed from: a */
            public Throwable m96949a() {
                return this.f101191a;
            }

            public String toString() {
                return String.format("FAILURE (%s)", this.f101191a.getMessage());
            }
        }

        /* JADX INFO: renamed from: y5.m$b$b, reason: collision with other inner class name */
        public static final class C21791b extends b {
            public String toString() {
                return "IN_PROGRESS";
            }

            public C21791b() {
            }
        }

        /* JADX INFO: renamed from: y5.m$b$c */
        public static final class c extends b {
            public String toString() {
                return "SUCCESS";
            }

            public c() {
            }
        }
    }
}
