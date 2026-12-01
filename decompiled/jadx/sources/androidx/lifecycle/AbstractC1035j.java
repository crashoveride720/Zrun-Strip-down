package androidx.lifecycle;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: androidx.lifecycle.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1035j {

    /* JADX INFO: renamed from: a */
    public AtomicReference<Object> f4528a = new AtomicReference<>(null);

    /* JADX INFO: renamed from: androidx.lifecycle.j$b */
    public enum b {
        DESTROYED,
        INITIALIZED,
        CREATED,
        STARTED,
        RESUMED;

        /* JADX INFO: renamed from: b */
        public final boolean m5305b(b bVar) {
            bVar.getClass();
            return compareTo(bVar) >= 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo5293a(InterfaceC1047p interfaceC1047p);

    /* JADX INFO: renamed from: b */
    public abstract b mo5294b();

    /* JADX INFO: renamed from: c */
    public final AtomicReference<Object> m5295c() {
        return this.f4528a;
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo5296d(InterfaceC1047p interfaceC1047p);

    /* JADX INFO: renamed from: androidx.lifecycle.j$a */
    public enum a {
        ON_CREATE,
        ON_START,
        ON_RESUME,
        ON_PAUSE,
        ON_STOP,
        ON_DESTROY,
        ON_ANY;

        public static final C21421a Companion = new C21421a(null);

        /* JADX INFO: renamed from: androidx.lifecycle.j$a$b */
        public /* synthetic */ class b {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f4530a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.ON_STOP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.ON_START.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[a.ON_PAUSE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[a.ON_RESUME.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[a.ON_DESTROY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[a.ON_ANY.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f4530a = iArr;
            }
        }

        /* JADX INFO: renamed from: b */
        public static final a m5298b(b bVar) {
            return Companion.m5301a(bVar);
        }

        /* JADX INFO: renamed from: d */
        public static final a m5299d(b bVar) {
            return Companion.m5303c(bVar);
        }

        /* JADX INFO: renamed from: c */
        public final b m5300c() {
            switch (b.f4530a[ordinal()]) {
                case 1:
                case 2:
                    return b.CREATED;
                case 3:
                case 4:
                    return b.STARTED;
                case 5:
                    return b.RESUMED;
                case 6:
                    return b.DESTROYED;
                default:
                    throw new IllegalArgumentException(this + " has no target state");
            }
        }

        /* JADX INFO: renamed from: androidx.lifecycle.j$a$a, reason: collision with other inner class name */
        public static final class C21421a {

            /* JADX INFO: renamed from: androidx.lifecycle.j$a$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C21422a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f4529a;

                static {
                    int[] iArr = new int[b.values().length];
                    try {
                        iArr[b.CREATED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[b.STARTED.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[b.RESUMED.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[b.DESTROYED.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[b.INITIALIZED.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    f4529a = iArr;
                }
            }

            public /* synthetic */ C21421a(C15509j c15509j) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final a m5301a(b bVar) {
                bVar.getClass();
                int i10 = C21422a.f4529a[bVar.ordinal()];
                if (i10 == 1) {
                    return a.ON_DESTROY;
                }
                if (i10 == 2) {
                    return a.ON_STOP;
                }
                if (i10 != 3) {
                    return null;
                }
                return a.ON_PAUSE;
            }

            /* JADX INFO: renamed from: b */
            public final a m5302b(b bVar) {
                bVar.getClass();
                int i10 = C21422a.f4529a[bVar.ordinal()];
                if (i10 == 1) {
                    return a.ON_START;
                }
                if (i10 == 2) {
                    return a.ON_RESUME;
                }
                if (i10 != 5) {
                    return null;
                }
                return a.ON_CREATE;
            }

            /* JADX INFO: renamed from: c */
            public final a m5303c(b bVar) {
                bVar.getClass();
                int i10 = C21422a.f4529a[bVar.ordinal()];
                if (i10 == 1) {
                    return a.ON_CREATE;
                }
                if (i10 == 2) {
                    return a.ON_START;
                }
                if (i10 != 3) {
                    return null;
                }
                return a.ON_RESUME;
            }

            public C21421a() {
            }
        }
    }
}
