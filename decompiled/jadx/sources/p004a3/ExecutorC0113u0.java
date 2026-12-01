package p004a3;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: a3.u0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExecutorC0113u0 implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Handler f452a;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f452a.post(runnable);
    }
}
