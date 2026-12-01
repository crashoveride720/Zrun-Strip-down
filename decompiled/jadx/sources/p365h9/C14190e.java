package p365h9;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: h9.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C14190e {

    /* JADX INFO: renamed from: a */
    public static final Executor f78305a = new a();

    /* JADX INFO: renamed from: b */
    public static final Executor f78306b = new b();

    /* JADX INFO: renamed from: h9.e$a */
    public class a implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            C14197l.m74680w(runnable);
        }
    }

    /* JADX INFO: renamed from: h9.e$b */
    public class b implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Executor m74636a() {
        return f78306b;
    }

    /* JADX INFO: renamed from: b */
    public static Executor m74637b() {
        return f78305a;
    }
}
