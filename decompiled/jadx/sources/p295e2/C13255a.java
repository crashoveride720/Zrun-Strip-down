package p295e2;

import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
import p743y0.C20374l;

/* JADX INFO: renamed from: e2.a */
/* JADX INFO: loaded from: classes.dex */
public class C13255a {

    /* JADX INFO: renamed from: g */
    public static final ThreadLocal<C13255a> f74654g = new ThreadLocal<>();

    /* JADX INFO: renamed from: d */
    public c f74658d;

    /* JADX INFO: renamed from: a */
    public final C20374l<b, Long> f74655a = new C20374l<>();

    /* JADX INFO: renamed from: b */
    public final ArrayList<b> f74656b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    public final a f74657c = new a();

    /* JADX INFO: renamed from: e */
    public long f74659e = 0;

    /* JADX INFO: renamed from: f */
    public boolean f74660f = false;

    /* JADX INFO: renamed from: e2.a$a */
    public class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public void m71327a() {
            C13255a.this.f74659e = SystemClock.uptimeMillis();
            C13255a c13255a = C13255a.this;
            c13255a.m71323c(c13255a.f74659e);
            if (C13255a.this.f74656b.size() > 0) {
                C13255a.this.m71324e().mo71329a();
            }
        }
    }

    /* JADX INFO: renamed from: e2.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        boolean mo71328a(long j10);
    }

    /* JADX INFO: renamed from: e2.a$c */
    public static abstract class c {

        /* JADX INFO: renamed from: a */
        public final a f74662a;

        public c(a aVar) {
            this.f74662a = aVar;
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo71329a();
    }

    /* JADX INFO: renamed from: e2.a$d */
    public static class d extends c {

        /* JADX INFO: renamed from: b */
        public final Choreographer f74663b;

        /* JADX INFO: renamed from: c */
        public final Choreographer.FrameCallback f74664c;

        /* JADX INFO: renamed from: e2.a$d$a */
        public class a implements Choreographer.FrameCallback {
            public a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j10) {
                d.this.f74662a.m71327a();
            }
        }

        public d(a aVar) {
            super(aVar);
            this.f74663b = Choreographer.getInstance();
            this.f74664c = new a();
        }

        @Override // p295e2.C13255a.c
        /* JADX INFO: renamed from: a */
        public void mo71329a() {
            this.f74663b.postFrameCallback(this.f74664c);
        }
    }

    /* JADX INFO: renamed from: d */
    public static C13255a m71320d() {
        ThreadLocal<C13255a> threadLocal = f74654g;
        if (threadLocal.get() == null) {
            threadLocal.set(new C13255a());
        }
        return threadLocal.get();
    }

    /* JADX INFO: renamed from: a */
    public void m71321a(b bVar, long j10) {
        if (this.f74656b.size() == 0) {
            m71324e().mo71329a();
        }
        if (!this.f74656b.contains(bVar)) {
            this.f74656b.add(bVar);
        }
        if (j10 > 0) {
            this.f74655a.put(bVar, Long.valueOf(SystemClock.uptimeMillis() + j10));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m71322b() {
        if (this.f74660f) {
            for (int size = this.f74656b.size() - 1; size >= 0; size--) {
                if (this.f74656b.get(size) == null) {
                    this.f74656b.remove(size);
                }
            }
            this.f74660f = false;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m71323c(long j10) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i10 = 0; i10 < this.f74656b.size(); i10++) {
            b bVar = this.f74656b.get(i10);
            if (bVar != null && m71325f(bVar, jUptimeMillis)) {
                bVar.mo71328a(j10);
            }
        }
        m71322b();
    }

    /* JADX INFO: renamed from: e */
    public c m71324e() {
        if (this.f74658d == null) {
            this.f74658d = new d(this.f74657c);
        }
        return this.f74658d;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m71325f(b bVar, long j10) {
        Long l10 = this.f74655a.get(bVar);
        if (l10 == null) {
            return true;
        }
        if (l10.longValue() >= j10) {
            return false;
        }
        this.f74655a.remove(bVar);
        return true;
    }

    /* JADX INFO: renamed from: g */
    public void m71326g(b bVar) {
        this.f74655a.remove(bVar);
        int iIndexOf = this.f74656b.indexOf(bVar);
        if (iIndexOf >= 0) {
            this.f74656b.set(iIndexOf, null);
            this.f74660f = true;
        }
    }
}
