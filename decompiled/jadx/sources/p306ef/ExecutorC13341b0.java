package p306ef;

import android.os.Handler;
import android.os.Looper;
import cf.HandlerC2193a;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: ef.b0 */
/* JADX INFO: loaded from: classes4.dex */
public final class ExecutorC13341b0 implements Executor {

    /* JADX INFO: renamed from: a */
    public final Handler f75149a = new HandlerC2193a(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f75149a.post(runnable);
    }
}
