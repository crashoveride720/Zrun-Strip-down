package androidx.work;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import p407j6.C14777d;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes.dex */
public abstract class Worker extends ListenableWorker {

    /* JADX INFO: renamed from: f */
    public C14777d<ListenableWorker.AbstractC1281a> f5983f;

    /* JADX INFO: renamed from: androidx.work.Worker$a */
    public class RunnableC1282a implements Runnable {
        public RunnableC1282a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Worker.this.f5983f.mo76596p(Worker.this.doWork());
            } catch (Throwable th2) {
                Worker.this.f5983f.mo76597q(th2);
            }
        }
    }

    @Keep
    @SuppressLint({"BanKeepAnnotation"})
    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public abstract ListenableWorker.AbstractC1281a doWork();

    @Override // androidx.work.ListenableWorker
    public final InterfaceFutureC16850n<ListenableWorker.AbstractC1281a> startWork() {
        this.f5983f = C14777d.m76606t();
        getBackgroundExecutor().execute(new RunnableC1282a());
        return this.f5983f;
    }
}
