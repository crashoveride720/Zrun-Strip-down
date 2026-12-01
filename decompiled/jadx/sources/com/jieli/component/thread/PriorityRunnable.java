package com.jieli.component.thread;

/* JADX INFO: loaded from: classes4.dex */
public class PriorityRunnable implements Runnable {
    public final Priority priority;
    private final Runnable runnable;
    long seq;

    public PriorityRunnable(Priority priority, Runnable runnable) {
        this.priority = priority == null ? Priority.Normal : priority;
        this.runnable = runnable;
    }

    public long getSeq() {
        return this.seq;
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable = this.runnable;
        if (runnable != null) {
            runnable.run();
        }
    }

    public PriorityRunnable(Runnable runnable) {
        this(null, runnable);
    }
}
