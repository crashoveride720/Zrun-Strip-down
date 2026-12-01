package p022b0;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: b0.o0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1400o0 {
    /* JADX INFO: renamed from: a */
    public static AbstractC1400o0 m7489a(Executor executor, Handler handler) {
        return new C1348c(executor, handler);
    }

    /* JADX INFO: renamed from: b */
    public abstract Executor mo7198b();

    /* JADX INFO: renamed from: c */
    public abstract Handler mo7199c();
}
