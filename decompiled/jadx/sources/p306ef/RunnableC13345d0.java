package p306ef;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: ef.d0 */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC13345d0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C13343c0 f75156a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Callable f75157b;

    public RunnableC13345d0(C13343c0 c13343c0, Callable callable) {
        this.f75156a = c13343c0;
        this.f75157b = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f75156a.m71767o(this.f75157b.call());
        } catch (Exception e10) {
            this.f75156a.m71766n(e10);
        } catch (Throwable th2) {
            this.f75156a.m71766n(new RuntimeException(th2));
        }
    }
}
