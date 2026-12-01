package p766yo;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: yo.a0 */
/* JADX INFO: loaded from: classes5.dex */
public class C20813a0 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f102019b = AtomicIntegerFieldUpdater.newUpdater(C20813a0.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* JADX INFO: renamed from: a */
    public final Throwable f102020a;

    public /* synthetic */ C20813a0(Throwable th2, boolean z10, int i10, C15509j c15509j) {
        this(th2, (i10 & 2) != 0 ? false : z10);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m97760a() {
        return f102019b.get(this) == 1;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m97761c() {
        return f102019b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return C20893r0.m98038a(this) + '[' + this.f102020a + ']';
    }

    public C20813a0(Throwable th2, boolean z10) {
        this.f102020a = th2;
        this._handled$volatile = z10 ? 1 : 0;
    }
}
