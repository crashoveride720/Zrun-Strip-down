package p631t2;

/* JADX INFO: renamed from: t2.l */
/* JADX INFO: loaded from: classes.dex */
public class C18620l {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18614i f94469a;

    /* JADX INFO: renamed from: b */
    public boolean f94470b;

    public C18620l() {
        this(InterfaceC18614i.f94451a);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m90179a() throws InterruptedException {
        while (!this.f94470b) {
            this.f94469a.mo90081e();
            wait();
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m90180b() {
        boolean z10 = false;
        while (!this.f94470b) {
            try {
                this.f94469a.mo90081e();
                wait();
            } catch (InterruptedException unused) {
                z10 = true;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized boolean m90181c(long j10) {
        try {
            if (j10 <= 0) {
                return this.f94470b;
            }
            long jMo90077a = this.f94469a.mo90077a();
            long j11 = j10 + jMo90077a;
            if (j11 < jMo90077a) {
                m90180b();
            } else {
                boolean z10 = false;
                while (!this.f94470b && jMo90077a < j11) {
                    try {
                        this.f94469a.mo90081e();
                        wait(j11 - jMo90077a);
                    } catch (InterruptedException unused) {
                        z10 = true;
                    }
                    jMo90077a = this.f94469a.mo90077a();
                }
                if (z10) {
                    Thread.currentThread().interrupt();
                }
            }
            return this.f94470b;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized boolean m90182d() {
        boolean z10;
        z10 = this.f94470b;
        this.f94470b = false;
        return z10;
    }

    /* JADX INFO: renamed from: e */
    public synchronized boolean m90183e() {
        return this.f94470b;
    }

    /* JADX INFO: renamed from: f */
    public synchronized boolean m90184f() {
        if (this.f94470b) {
            return false;
        }
        this.f94470b = true;
        notifyAll();
        return true;
    }

    public C18620l(InterfaceC18614i interfaceC18614i) {
        this.f94469a = interfaceC18614i;
    }
}
