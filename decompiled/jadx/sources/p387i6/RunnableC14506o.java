package p387i6;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.work.ListenableWorker;
import p362h6.C14170p;
import p407j6.C14777d;
import p431k6.InterfaceC15243a;
import p518og.InterfaceFutureC16850n;
import p566q1.C17531a;
import p748y5.AbstractC20542j;
import p748y5.C20537e;
import p748y5.InterfaceC20538f;

/* JADX INFO: renamed from: i6.o */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC14506o implements Runnable {

    /* JADX INFO: renamed from: g */
    public static final String f79669g = AbstractC20542j.m96938f("WorkForegroundRunnable");

    /* JADX INFO: renamed from: a */
    public final C14777d<Void> f79670a = C14777d.m76606t();

    /* JADX INFO: renamed from: b */
    public final Context f79671b;

    /* JADX INFO: renamed from: c */
    public final C14170p f79672c;

    /* JADX INFO: renamed from: d */
    public final ListenableWorker f79673d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC20538f f79674e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC15243a f79675f;

    /* JADX INFO: renamed from: i6.o$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14777d f79676a;

        public a(C14777d c14777d) {
            this.f79676a = c14777d;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f79676a.mo76598r(RunnableC14506o.this.f79673d.getForegroundInfoAsync());
        }
    }

    /* JADX INFO: renamed from: i6.o$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14777d f79678a;

        public b(C14777d c14777d) {
            this.f79678a = c14777d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                C20537e c20537e = (C20537e) this.f79678a.get();
                if (c20537e == null) {
                    throw new IllegalStateException(String.format("Worker was marked important (%s) but did not provide ForegroundInfo", RunnableC14506o.this.f79672c.f78225c));
                }
                AbstractC20542j.m96936c().mo96939a(RunnableC14506o.f79669g, String.format("Updating notification for %s", RunnableC14506o.this.f79672c.f78225c), new Throwable[0]);
                RunnableC14506o.this.f79673d.setRunInForeground(true);
                RunnableC14506o runnableC14506o = RunnableC14506o.this;
                runnableC14506o.f79670a.mo76598r(runnableC14506o.f79674e.mo75851a(runnableC14506o.f79671b, runnableC14506o.f79673d.getId(), c20537e));
            } catch (Throwable th2) {
                RunnableC14506o.this.f79670a.mo76597q(th2);
            }
        }
    }

    @SuppressLint({"LambdaLast"})
    public RunnableC14506o(Context context, C14170p c14170p, ListenableWorker listenableWorker, InterfaceC20538f interfaceC20538f, InterfaceC15243a interfaceC15243a) {
        this.f79671b = context;
        this.f79672c = c14170p;
        this.f79673d = listenableWorker;
        this.f79674e = interfaceC20538f;
        this.f79675f = interfaceC15243a;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceFutureC16850n<Void> m75850a() {
        return this.f79670a;
    }

    @Override // java.lang.Runnable
    @SuppressLint({"UnsafeExperimentalUsageError"})
    public void run() {
        if (!this.f79672c.f78239q || C17531a.m85563b()) {
            this.f79670a.mo76596p(null);
            return;
        }
        C14777d c14777dM76606t = C14777d.m76606t();
        this.f79675f.mo78889a().execute(new a(c14777dM76606t));
        c14777dM76606t.mo245e(new b(c14777dM76606t), this.f79675f.mo78889a());
    }
}
