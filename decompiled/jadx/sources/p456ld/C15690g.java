package p456ld;

/* JADX INFO: renamed from: ld.g */
/* JADX INFO: loaded from: classes3.dex */
public class C15690g {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15684d f83793a;

    /* JADX INFO: renamed from: b */
    public boolean f83794b;

    public C15690g() {
        this(InterfaceC15684d.f83778a);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m80503a() throws InterruptedException {
        while (!this.f83794b) {
            wait();
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m80504b() {
        boolean z10 = false;
        while (!this.f83794b) {
            try {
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
    public synchronized boolean m80505c() {
        boolean z10;
        z10 = this.f83794b;
        this.f83794b = false;
        return z10;
    }

    /* JADX INFO: renamed from: d */
    public synchronized boolean m80506d() {
        return this.f83794b;
    }

    /* JADX INFO: renamed from: e */
    public synchronized boolean m80507e() {
        if (this.f83794b) {
            return false;
        }
        this.f83794b = true;
        notifyAll();
        return true;
    }

    public C15690g(InterfaceC15684d interfaceC15684d) {
        this.f83793a = interfaceC15684d;
    }
}
