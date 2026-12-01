package com.baidu.mapframework.nirvana;

import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public class QueueRunner {

    /* JADX INFO: renamed from: a */
    private final Executor f20107a;

    /* JADX INFO: renamed from: b */
    private final LinkedList<Runnable> f20108b = new LinkedList<>();

    /* JADX INFO: renamed from: c */
    private Runnable f20109c;

    public interface Executor {
        void execute(Runnable runnable);
    }

    public QueueRunner(Executor executor) {
        this.f20107a = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public Runnable m17382a(final Runnable runnable) {
        return new Runnable() { // from class: com.baidu.mapframework.nirvana.QueueRunner.1
            @Override // java.lang.Runnable
            public void run() {
                runnable.run();
                synchronized (QueueRunner.this) {
                    try {
                        boolean zIsEmpty = QueueRunner.this.f20108b.isEmpty();
                        QueueRunner queueRunner = QueueRunner.this;
                        if (zIsEmpty) {
                            queueRunner.f20109c = null;
                        } else {
                            queueRunner.f20109c = (Runnable) queueRunner.f20108b.removeFirst();
                            Executor executor = QueueRunner.this.f20107a;
                            QueueRunner queueRunner2 = QueueRunner.this;
                            executor.execute(queueRunner2.m17382a(queueRunner2.f20109c));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        };
    }

    public void execute(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.f20109c == null) {
                    this.f20109c = runnable;
                    this.f20107a.execute(m17382a(runnable));
                } else {
                    this.f20108b.addLast(runnable);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void shutdown() {
        synchronized (this) {
            this.f20109c = null;
            this.f20108b.clear();
        }
    }
}
