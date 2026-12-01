package p370he;

import java.util.concurrent.atomic.AtomicBoolean;
import ke.C15330a;
import p657ud.C19070s;

/* JADX INFO: renamed from: he.w0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14308w0 {

    /* JADX INFO: renamed from: a */
    public final C15330a f78948a;

    /* JADX INFO: renamed from: b */
    public final String f78949b;

    /* JADX INFO: renamed from: c */
    public final long f78950c;

    /* JADX INFO: renamed from: d */
    public final int f78951d;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f78952e = new AtomicBoolean(false);

    public C14308w0(C15330a c15330a, String str, long j10, int i10) {
        this.f78948a = c15330a;
        this.f78949b = str;
        this.f78950c = j10;
        this.f78951d = i10;
    }

    /* JADX INFO: renamed from: a */
    public final C15330a m75070a() {
        return this.f78948a;
    }

    /* JADX INFO: renamed from: b */
    public final String m75071b() {
        return this.f78949b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m75072c() {
        return this.f78950c <= C19070s.m92449o().mo89628b();
    }

    /* JADX INFO: renamed from: d */
    public final int m75073d() {
        return this.f78951d;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m75074e() {
        return this.f78952e.get();
    }

    /* JADX INFO: renamed from: f */
    public final void m75075f() {
        this.f78952e.set(true);
    }
}
