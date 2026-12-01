package p306ef;

import com.google.android.gms.common.internal.C8690k;

/* JADX INFO: renamed from: ef.u */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC13362u implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC13350i f75180a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C13363v f75181b;

    public RunnableC13362u(C13363v c13363v, AbstractC13350i abstractC13350i) {
        this.f75181b = c13363v;
        this.f75180a = abstractC13350i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f75181b.f75183b) {
            try {
                C13363v c13363v = this.f75181b;
                if (c13363v.f75184c != null) {
                    c13363v.f75184c.mo50750a((Exception) C8690k.m45797i(this.f75180a.mo71761i()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
