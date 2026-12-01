package p640tb;

import android.os.Looper;
import java.util.concurrent.TimeoutException;
import p456ld.C15678a;
import p456ld.InterfaceC15684d;

/* JADX INFO: renamed from: tb.u2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18852u2 {

    /* JADX INFO: renamed from: a */
    public final b f95775a;

    /* JADX INFO: renamed from: b */
    public final a f95776b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC15684d f95777c;

    /* JADX INFO: renamed from: d */
    public final AbstractC18809l3 f95778d;

    /* JADX INFO: renamed from: e */
    public int f95779e;

    /* JADX INFO: renamed from: f */
    public Object f95780f;

    /* JADX INFO: renamed from: g */
    public Looper f95781g;

    /* JADX INFO: renamed from: h */
    public int f95782h;

    /* JADX INFO: renamed from: i */
    public long f95783i = -9223372036854775807L;

    /* JADX INFO: renamed from: j */
    public boolean f95784j = true;

    /* JADX INFO: renamed from: k */
    public boolean f95785k;

    /* JADX INFO: renamed from: l */
    public boolean f95786l;

    /* JADX INFO: renamed from: m */
    public boolean f95787m;

    /* JADX INFO: renamed from: n */
    public boolean f95788n;

    /* JADX INFO: renamed from: tb.u2$a */
    public interface a {
        /* JADX INFO: renamed from: c */
        void mo91266c(C18852u2 c18852u2);
    }

    /* JADX INFO: renamed from: tb.u2$b */
    public interface b {
        /* JADX INFO: renamed from: p */
        void mo81523p(int i10, Object obj) throws C18835r;
    }

    public C18852u2(a aVar, b bVar, AbstractC18809l3 abstractC18809l3, int i10, InterfaceC15684d interfaceC15684d, Looper looper) {
        this.f95776b = aVar;
        this.f95775a = bVar;
        this.f95778d = abstractC18809l3;
        this.f95781g = looper;
        this.f95777c = interfaceC15684d;
        this.f95782h = i10;
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m91590a(long j10) throws InterruptedException, TimeoutException {
        boolean z10;
        try {
            C15678a.m80394f(this.f95785k);
            C15678a.m80394f(this.f95781g.getThread() != Thread.currentThread());
            long jMo80480a = this.f95777c.mo80480a() + j10;
            while (true) {
                z10 = this.f95787m;
                if (z10 || j10 <= 0) {
                    break;
                }
                this.f95777c.mo80483e();
                wait(j10);
                j10 = jMo80480a - this.f95777c.mo80480a();
            }
            if (!z10) {
                throw new TimeoutException("Message delivery timed out.");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f95786l;
    }

    /* JADX INFO: renamed from: b */
    public boolean m91591b() {
        return this.f95784j;
    }

    /* JADX INFO: renamed from: c */
    public Looper m91592c() {
        return this.f95781g;
    }

    /* JADX INFO: renamed from: d */
    public int m91593d() {
        return this.f95782h;
    }

    /* JADX INFO: renamed from: e */
    public Object m91594e() {
        return this.f95780f;
    }

    /* JADX INFO: renamed from: f */
    public long m91595f() {
        return this.f95783i;
    }

    /* JADX INFO: renamed from: g */
    public b m91596g() {
        return this.f95775a;
    }

    /* JADX INFO: renamed from: h */
    public AbstractC18809l3 m91597h() {
        return this.f95778d;
    }

    /* JADX INFO: renamed from: i */
    public int m91598i() {
        return this.f95779e;
    }

    /* JADX INFO: renamed from: j */
    public synchronized boolean m91599j() {
        return this.f95788n;
    }

    /* JADX INFO: renamed from: k */
    public synchronized void m91600k(boolean z10) {
        this.f95786l = z10 | this.f95786l;
        this.f95787m = true;
        notifyAll();
    }

    /* JADX INFO: renamed from: l */
    public C18852u2 m91601l() {
        C15678a.m80394f(!this.f95785k);
        if (this.f95783i == -9223372036854775807L) {
            C15678a.m80389a(this.f95784j);
        }
        this.f95785k = true;
        this.f95776b.mo91266c(this);
        return this;
    }

    /* JADX INFO: renamed from: m */
    public C18852u2 m91602m(Object obj) {
        C15678a.m80394f(!this.f95785k);
        this.f95780f = obj;
        return this;
    }

    /* JADX INFO: renamed from: n */
    public C18852u2 m91603n(int i10) {
        C15678a.m80394f(!this.f95785k);
        this.f95779e = i10;
        return this;
    }
}
