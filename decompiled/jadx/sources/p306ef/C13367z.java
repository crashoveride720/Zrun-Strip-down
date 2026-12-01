package p306ef;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: renamed from: ef.z */
/* JADX INFO: loaded from: classes4.dex */
public final class C13367z {

    /* JADX INFO: renamed from: a */
    public final Object f75190a = new Object();

    /* JADX INFO: renamed from: b */
    public Queue f75191b;

    /* JADX INFO: renamed from: c */
    public boolean f75192c;

    /* JADX INFO: renamed from: a */
    public final void m71797a(InterfaceC13366y interfaceC13366y) {
        synchronized (this.f75190a) {
            try {
                if (this.f75191b == null) {
                    this.f75191b = new ArrayDeque();
                }
                this.f75191b.add(interfaceC13366y);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m71798b(AbstractC13350i abstractC13350i) {
        InterfaceC13366y interfaceC13366y;
        synchronized (this.f75190a) {
            if (this.f75191b != null && !this.f75192c) {
                this.f75192c = true;
                while (true) {
                    synchronized (this.f75190a) {
                        try {
                            interfaceC13366y = (InterfaceC13366y) this.f75191b.poll();
                            if (interfaceC13366y == null) {
                                this.f75192c = false;
                                return;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    interfaceC13366y.mo71786c(abstractC13350i);
                }
            }
        }
    }
}
