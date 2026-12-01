package p318f0;

import java.util.concurrent.Executor;
import p022b0.InterfaceC1378i2;
import p022b0.InterfaceC1420t0;

/* JADX INFO: renamed from: f0.n */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC13468n extends InterfaceC1378i2 {

    /* JADX INFO: renamed from: H */
    public static final InterfaceC1420t0.a<Executor> f75435H = InterfaceC1420t0.a.m7581a("camerax.core.thread.backgroundExecutor", Executor.class);

    /* JADX INFO: renamed from: W */
    default Executor m72096W(Executor executor) {
        return (Executor) mo7353h(f75435H, executor);
    }
}
