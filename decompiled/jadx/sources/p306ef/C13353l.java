package p306ef;

import com.google.android.gms.common.internal.C8690k;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: ef.l */
/* JADX INFO: loaded from: classes4.dex */
public final class C13353l {
    @Deprecated
    /* JADX INFO: renamed from: a */
    public static <TResult> AbstractC13350i<TResult> m71781a(Executor executor, Callable<TResult> callable) {
        C8690k.m45798j(executor, "Executor must not be null");
        C8690k.m45798j(callable, "Callback must not be null");
        C13343c0 c13343c0 = new C13343c0();
        executor.execute(new RunnableC13345d0(c13343c0, callable));
        return c13343c0;
    }

    /* JADX INFO: renamed from: b */
    public static <TResult> AbstractC13350i<TResult> m71782b(Exception exc) {
        C13343c0 c13343c0 = new C13343c0();
        c13343c0.m71766n(exc);
        return c13343c0;
    }

    /* JADX INFO: renamed from: c */
    public static <TResult> AbstractC13350i<TResult> m71783c(TResult tresult) {
        C13343c0 c13343c0 = new C13343c0();
        c13343c0.m71767o(tresult);
        return c13343c0;
    }
}
