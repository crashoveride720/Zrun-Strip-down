package p445l;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: l.c */
/* JADX INFO: loaded from: classes.dex */
public class C15585c extends AbstractC15587e {

    /* JADX INFO: renamed from: c */
    public static volatile C15585c f83447c;

    /* JADX INFO: renamed from: d */
    public static final Executor f83448d = new Executor() { // from class: l.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C15585c.m80077g().mo80080c(runnable);
        }
    };

    /* JADX INFO: renamed from: e */
    public static final Executor f83449e = new Executor() { // from class: l.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C15585c.m80077g().mo80078a(runnable);
        }
    };

    /* JADX INFO: renamed from: a */
    public AbstractC15587e f83450a;

    /* JADX INFO: renamed from: b */
    public final AbstractC15587e f83451b;

    public C15585c() {
        C15586d c15586d = new C15586d();
        this.f83451b = c15586d;
        this.f83450a = c15586d;
    }

    /* JADX INFO: renamed from: f */
    public static Executor m80076f() {
        return f83449e;
    }

    /* JADX INFO: renamed from: g */
    public static C15585c m80077g() {
        if (f83447c != null) {
            return f83447c;
        }
        synchronized (C15585c.class) {
            try {
                if (f83447c == null) {
                    f83447c = new C15585c();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f83447c;
    }

    @Override // p445l.AbstractC15587e
    /* JADX INFO: renamed from: a */
    public void mo80078a(Runnable runnable) {
        this.f83450a.mo80078a(runnable);
    }

    @Override // p445l.AbstractC15587e
    /* JADX INFO: renamed from: b */
    public boolean mo80079b() {
        return this.f83450a.mo80079b();
    }

    @Override // p445l.AbstractC15587e
    /* JADX INFO: renamed from: c */
    public void mo80080c(Runnable runnable) {
        this.f83450a.mo80080c(runnable);
    }
}
