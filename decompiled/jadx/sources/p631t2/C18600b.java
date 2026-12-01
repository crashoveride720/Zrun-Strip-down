package p631t2;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: t2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C18600b {

    /* JADX INFO: renamed from: a */
    public static Executor f94420a;

    /* JADX INFO: renamed from: a */
    public static synchronized Executor m90022a() {
        try {
            if (f94420a == null) {
                f94420a = C18643w0.m90373L0("ExoPlayer:BackgroundExecutor");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f94420a;
    }
}
