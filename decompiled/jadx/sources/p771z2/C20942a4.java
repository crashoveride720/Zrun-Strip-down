package p771z2;

import android.media.metrics.LogSessionId;
import android.os.Build;
import java.util.Objects;
import p631t2.C18598a;

/* JADX INFO: renamed from: z2.a4 */
/* JADX INFO: loaded from: classes.dex */
public final class C20942a4 {

    /* JADX INFO: renamed from: d */
    public static final C20942a4 f102158d = new C20942a4("");

    /* JADX INFO: renamed from: a */
    public final String f102159a;

    /* JADX INFO: renamed from: b */
    public final a f102160b;

    /* JADX INFO: renamed from: c */
    public final Object f102161c;

    /* JADX INFO: renamed from: z2.a4$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public LogSessionId f102162a = LogSessionId.LOG_SESSION_ID_NONE;

        /* JADX INFO: renamed from: a */
        public void m98147a(LogSessionId logSessionId) {
            C18598a.m90018g(this.f102162a.equals(LogSessionId.LOG_SESSION_ID_NONE));
            this.f102162a = logSessionId;
        }
    }

    public C20942a4(String str) {
        this.f102159a = str;
        this.f102160b = Build.VERSION.SDK_INT >= 31 ? new a() : null;
        this.f102161c = new Object();
    }

    /* JADX INFO: renamed from: a */
    public synchronized LogSessionId m98145a() {
        return ((a) C18598a.m90016e(this.f102160b)).f102162a;
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m98146b(LogSessionId logSessionId) {
        ((a) C18598a.m90016e(this.f102160b)).m98147a(logSessionId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20942a4)) {
            return false;
        }
        C20942a4 c20942a4 = (C20942a4) obj;
        return Objects.equals(this.f102159a, c20942a4.f102159a) && Objects.equals(this.f102160b, c20942a4.f102160b) && Objects.equals(this.f102161c, c20942a4.f102161c);
    }

    public int hashCode() {
        return Objects.hash(this.f102159a, this.f102160b, this.f102161c);
    }
}
