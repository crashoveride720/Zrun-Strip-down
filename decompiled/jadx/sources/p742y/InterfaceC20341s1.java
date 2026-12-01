package p742y;

import p022b0.C1380j0;
import p022b0.C1438x2;
import p022b0.InterfaceC1394m2;
import p630t1.C18595i;

/* JADX INFO: renamed from: y.s1 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC20341s1 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC20341s1 f100304a = new InterfaceC20341s1() { // from class: y.r1
        @Override // p742y.InterfaceC20341s1
        /* JADX INFO: renamed from: c */
        public final InterfaceC20341s1.c mo7369c(InterfaceC20341s1.b bVar) {
            return InterfaceC20341s1.c.f100309d;
        }
    };

    /* JADX INFO: renamed from: b */
    public static final InterfaceC20341s1 f100305b = new C1380j0.b(m95971d());

    /* JADX INFO: renamed from: c */
    public static final InterfaceC20341s1 f100306c = new C1380j0(m95971d());

    /* JADX INFO: renamed from: y.s1$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC20341s1 f100307a;

        /* JADX INFO: renamed from: b */
        public long f100308b;

        public a(InterfaceC20341s1 interfaceC20341s1) {
            this.f100307a = interfaceC20341s1;
            this.f100308b = interfaceC20341s1.mo7367a();
        }

        /* JADX INFO: renamed from: a */
        public InterfaceC20341s1 m95973a() {
            InterfaceC20341s1 interfaceC20341s1 = this.f100307a;
            return interfaceC20341s1 instanceof InterfaceC1394m2 ? ((InterfaceC1394m2) interfaceC20341s1).mo7368b(this.f100308b) : new C1438x2(this.f100308b, this.f100307a);
        }
    }

    /* JADX INFO: renamed from: y.s1$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        long mo7337a();

        Throwable getCause();

        int getStatus();
    }

    /* JADX INFO: renamed from: d */
    static long m95971d() {
        return 6000L;
    }

    /* JADX INFO: renamed from: a */
    default long mo7367a() {
        return 0L;
    }

    /* JADX INFO: renamed from: c */
    c mo7369c(b bVar);

    /* JADX INFO: renamed from: y.s1$c */
    public static final class c {

        /* JADX INFO: renamed from: d */
        public static final c f100309d = new c(false, 0);

        /* JADX INFO: renamed from: e */
        public static final c f100310e = new c(true);

        /* JADX INFO: renamed from: f */
        public static final c f100311f = new c(true, 100);

        /* JADX INFO: renamed from: g */
        public static c f100312g = new c(false, 0, true);

        /* JADX INFO: renamed from: a */
        public final long f100313a;

        /* JADX INFO: renamed from: b */
        public final boolean f100314b;

        /* JADX INFO: renamed from: c */
        public final boolean f100315c;

        public c(boolean z10, long j10, boolean z11) {
            this.f100314b = z10;
            this.f100313a = j10;
            if (z11) {
                C18595i.m90002b(!z10, "shouldRetry must be false when completeWithoutFailure is set to true");
            }
            this.f100315c = z11;
        }

        /* JADX INFO: renamed from: a */
        public static long m95974a() {
            return 500L;
        }

        /* JADX INFO: renamed from: b */
        public long m95975b() {
            return this.f100313a;
        }

        /* JADX INFO: renamed from: c */
        public boolean m95976c() {
            return this.f100315c;
        }

        /* JADX INFO: renamed from: d */
        public boolean m95977d() {
            return this.f100314b;
        }

        public c(boolean z10, long j10) {
            this(z10, j10, false);
        }

        public c(boolean z10) {
            this(z10, m95974a());
        }
    }
}
