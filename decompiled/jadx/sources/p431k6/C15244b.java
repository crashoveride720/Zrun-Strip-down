package p431k6;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import p387i6.ExecutorC14502k;

/* JADX INFO: renamed from: k6.b */
/* JADX INFO: loaded from: classes.dex */
public class C15244b implements InterfaceC15243a {

    /* JADX INFO: renamed from: a */
    public final ExecutorC14502k f82382a;

    /* JADX INFO: renamed from: b */
    public final Handler f82383b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    public final Executor f82384c = new a();

    /* JADX INFO: renamed from: k6.b$a */
    public class a implements Executor {
        public a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C15244b.this.m78892d(runnable);
        }
    }

    public C15244b(Executor executor) {
        this.f82382a = new ExecutorC14502k(executor);
    }

    @Override // p431k6.InterfaceC15243a
    /* JADX INFO: renamed from: a */
    public Executor mo78889a() {
        return this.f82384c;
    }

    @Override // p431k6.InterfaceC15243a
    /* JADX INFO: renamed from: b */
    public void mo78890b(Runnable runnable) {
        this.f82382a.execute(runnable);
    }

    @Override // p431k6.InterfaceC15243a
    /* JADX INFO: renamed from: c */
    public ExecutorC14502k mo78891c() {
        return this.f82382a;
    }

    /* JADX INFO: renamed from: d */
    public void m78892d(Runnable runnable) {
        this.f82383b.post(runnable);
    }
}
