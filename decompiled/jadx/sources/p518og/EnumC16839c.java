package p518og;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: og.c */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC16839c implements Executor {
    INSTANCE;

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
