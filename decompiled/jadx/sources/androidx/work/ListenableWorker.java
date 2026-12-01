package androidx.work;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.annotation.Keep;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import p407j6.C14777d;
import p431k6.InterfaceC15243a;
import p490n6.C16412h0;
import p518og.InterfaceFutureC16850n;
import p748y5.AbstractC20553u;
import p748y5.C20537e;

/* JADX INFO: loaded from: classes.dex */
public abstract class ListenableWorker {

    /* JADX INFO: renamed from: a */
    public Context f5975a;

    /* JADX INFO: renamed from: b */
    public WorkerParameters f5976b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f5977c;

    /* JADX INFO: renamed from: d */
    public boolean f5978d;

    /* JADX INFO: renamed from: e */
    public boolean f5979e;

    @Keep
    @SuppressLint({"BanKeepAnnotation"})
    public ListenableWorker(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            C16412h0.m82600a("Application Context is null");
            throw null;
        }
        if (workerParameters == null) {
            C16412h0.m82600a("WorkerParameters is null");
            throw null;
        }
        this.f5975a = context;
        this.f5976b = workerParameters;
    }

    public final Context getApplicationContext() {
        return this.f5975a;
    }

    public Executor getBackgroundExecutor() {
        return this.f5976b.m6806a();
    }

    public InterfaceFutureC16850n<C20537e> getForegroundInfoAsync() {
        C14777d c14777dM76606t = C14777d.m76606t();
        c14777dM76606t.mo76597q(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return c14777dM76606t;
    }

    public final UUID getId() {
        return this.f5976b.m6808c();
    }

    public final C1285b getInputData() {
        return this.f5976b.m6809d();
    }

    public final Network getNetwork() {
        return this.f5976b.m6810e();
    }

    public final int getRunAttemptCount() {
        return this.f5976b.m6812g();
    }

    public final Set<String> getTags() {
        return this.f5976b.m6813h();
    }

    public InterfaceC15243a getTaskExecutor() {
        return this.f5976b.m6814i();
    }

    public final List<String> getTriggeredContentAuthorities() {
        return this.f5976b.m6815j();
    }

    public final List<Uri> getTriggeredContentUris() {
        return this.f5976b.m6816k();
    }

    public AbstractC20553u getWorkerFactory() {
        return this.f5976b.m6817l();
    }

    public boolean isRunInForeground() {
        return this.f5979e;
    }

    public final boolean isStopped() {
        return this.f5977c;
    }

    public final boolean isUsed() {
        return this.f5978d;
    }

    public void onStopped() {
    }

    public final InterfaceFutureC16850n<Void> setForegroundAsync(C20537e c20537e) {
        this.f5979e = true;
        return this.f5976b.m6807b().mo75851a(getApplicationContext(), getId(), c20537e);
    }

    public InterfaceFutureC16850n<Void> setProgressAsync(C1285b c1285b) {
        return this.f5976b.m6811f().mo75852a(getApplicationContext(), getId(), c1285b);
    }

    public void setRunInForeground(boolean z10) {
        this.f5979e = z10;
    }

    public final void setUsed() {
        this.f5978d = true;
    }

    public abstract InterfaceFutureC16850n<AbstractC1281a> startWork();

    public final void stop() {
        this.f5977c = true;
        onStopped();
    }

    /* JADX INFO: renamed from: androidx.work.ListenableWorker$a */
    public static abstract class AbstractC1281a {

        /* JADX INFO: renamed from: androidx.work.ListenableWorker$a$b */
        public static final class b extends AbstractC1281a {
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && b.class == obj.getClass();
            }

            public int hashCode() {
                return b.class.getName().hashCode();
            }

            public String toString() {
                return "Retry";
            }
        }

        /* JADX INFO: renamed from: a */
        public static AbstractC1281a m6799a() {
            return new a();
        }

        /* JADX INFO: renamed from: b */
        public static AbstractC1281a m6800b() {
            return new b();
        }

        /* JADX INFO: renamed from: c */
        public static AbstractC1281a m6801c() {
            return new c();
        }

        /* JADX INFO: renamed from: d */
        public static AbstractC1281a m6802d(C1285b c1285b) {
            return new c(c1285b);
        }

        /* JADX INFO: renamed from: androidx.work.ListenableWorker$a$a */
        public static final class a extends AbstractC1281a {

            /* JADX INFO: renamed from: a */
            public final C1285b f5980a;

            public a() {
                this(C1285b.f6023c);
            }

            /* JADX INFO: renamed from: e */
            public C1285b m6803e() {
                return this.f5980a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || a.class != obj.getClass()) {
                    return false;
                }
                return this.f5980a.equals(((a) obj).f5980a);
            }

            public int hashCode() {
                return (a.class.getName().hashCode() * 31) + this.f5980a.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.f5980a + '}';
            }

            public a(C1285b c1285b) {
                this.f5980a = c1285b;
            }
        }

        /* JADX INFO: renamed from: androidx.work.ListenableWorker$a$c */
        public static final class c extends AbstractC1281a {

            /* JADX INFO: renamed from: a */
            public final C1285b f5981a;

            public c() {
                this(C1285b.f6023c);
            }

            /* JADX INFO: renamed from: e */
            public C1285b m6804e() {
                return this.f5981a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || c.class != obj.getClass()) {
                    return false;
                }
                return this.f5981a.equals(((c) obj).f5981a);
            }

            public int hashCode() {
                return (c.class.getName().hashCode() * 31) + this.f5981a.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.f5981a + '}';
            }

            public c(C1285b c1285b) {
                this.f5981a = c1285b;
            }
        }
    }
}
