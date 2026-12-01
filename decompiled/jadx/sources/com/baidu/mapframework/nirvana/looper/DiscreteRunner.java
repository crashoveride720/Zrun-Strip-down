package com.baidu.mapframework.nirvana.looper;

import android.os.Handler;
import com.baidu.mapframework.nirvana.QueueRunner;

/* JADX INFO: loaded from: classes2.dex */
public class DiscreteRunner {

    /* JADX INFO: renamed from: a */
    private final QueueRunner f20134a;

    public DiscreteRunner(final Handler handler) {
        this.f20134a = new QueueRunner(new QueueRunner.Executor(this) { // from class: com.baidu.mapframework.nirvana.looper.DiscreteRunner.1
            @Override // com.baidu.mapframework.nirvana.QueueRunner.Executor
            public void execute(Runnable runnable) {
                handler.postDelayed(runnable, 16L);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m17403a(Runnable runnable) {
        this.f20134a.execute(runnable);
    }

    /* JADX INFO: renamed from: a */
    public void m17402a() {
        this.f20134a.shutdown();
    }
}
