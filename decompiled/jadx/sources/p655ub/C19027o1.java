package p655ub;

import android.media.metrics.LogSessionId;
import p456ld.C15678a;
import p456ld.C15703m0;

/* JADX INFO: renamed from: ub.o1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19027o1 {

    /* JADX INFO: renamed from: b */
    public static final C19027o1 f96591b;

    /* JADX INFO: renamed from: a */
    public final a f96592a;

    /* JADX INFO: renamed from: ub.o1$a */
    public static final class a {

        /* JADX INFO: renamed from: b */
        public static final a f96593b = new a(LogSessionId.LOG_SESSION_ID_NONE);

        /* JADX INFO: renamed from: a */
        public final LogSessionId f96594a;

        public a(LogSessionId logSessionId) {
            this.f96594a = logSessionId;
        }
    }

    static {
        f96591b = C15703m0.f83822a < 31 ? new C19027o1() : new C19027o1(a.f96593b);
    }

    public C19027o1() {
        this((a) null);
        C15678a.m80394f(C15703m0.f83822a < 31);
    }

    /* JADX INFO: renamed from: a */
    public LogSessionId m92395a() {
        return ((a) C15678a.m80393e(this.f96592a)).f96594a;
    }

    public C19027o1(LogSessionId logSessionId) {
        this(new a(logSessionId));
    }

    public C19027o1(a aVar) {
        this.f96592a = aVar;
    }
}
