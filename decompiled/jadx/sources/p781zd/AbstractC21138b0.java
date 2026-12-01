package p781zd;

import com.google.android.gms.internal.ads.kq0;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: renamed from: zd.b0 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC21138b0 {

    /* JADX INFO: renamed from: a */
    public final Runnable f102772a = new RunnableC21133a(this);

    /* JADX INFO: renamed from: b */
    public volatile Thread f102773b;

    /* JADX INFO: renamed from: a */
    public abstract void mo54001a();

    /* JADX INFO: renamed from: b */
    public InterfaceFutureC16850n mo54002b() {
        return kq0.f51517a.submit(this.f102772a);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m98788c(Thread thread) {
        this.f102773b = thread;
    }
}
