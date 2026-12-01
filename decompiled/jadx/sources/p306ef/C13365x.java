package p306ef;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: ef.x */
/* JADX INFO: loaded from: classes4.dex */
public final class C13365x implements InterfaceC13366y {

    /* JADX INFO: renamed from: a */
    public final Executor f75187a;

    /* JADX INFO: renamed from: b */
    public final Object f75188b = new Object();

    /* JADX INFO: renamed from: c */
    public InterfaceC13348g f75189c;

    public C13365x(Executor executor, InterfaceC13348g interfaceC13348g) {
        this.f75187a = executor;
        this.f75189c = interfaceC13348g;
    }

    @Override // p306ef.InterfaceC13366y
    /* JADX INFO: renamed from: c */
    public final void mo71786c(AbstractC13350i abstractC13350i) {
        if (abstractC13350i.mo71765m()) {
            synchronized (this.f75188b) {
                try {
                    if (this.f75189c == null) {
                        return;
                    }
                    this.f75187a.execute(new RunnableC13364w(this, abstractC13350i));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
