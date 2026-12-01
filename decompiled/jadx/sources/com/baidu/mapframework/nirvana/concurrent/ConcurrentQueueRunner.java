package com.baidu.mapframework.nirvana.concurrent;

import com.baidu.mapframework.nirvana.QueueRunner;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
class ConcurrentQueueRunner {

    /* JADX INFO: renamed from: a */
    private final QueueRunner f20126a;

    public ConcurrentQueueRunner(final ExecutorService executorService) {
        this.f20126a = new QueueRunner(new QueueRunner.Executor(this) { // from class: com.baidu.mapframework.nirvana.concurrent.ConcurrentQueueRunner.1
            @Override // com.baidu.mapframework.nirvana.QueueRunner.Executor
            public void execute(Runnable runnable) {
                executorService.execute(runnable);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m17397a(Runnable runnable) {
        this.f20126a.execute(runnable);
    }
}
