package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.google.android.material.snackbar.a */
/* JADX INFO: loaded from: classes4.dex */
public class C10470a {

    /* JADX INFO: renamed from: e */
    public static C10470a f63511e;

    /* JADX INFO: renamed from: a */
    public final Object f63512a = new Object();

    /* JADX INFO: renamed from: b */
    public final Handler f63513b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: c */
    public c f63514c;

    /* JADX INFO: renamed from: d */
    public c f63515d;

    /* JADX INFO: renamed from: com.google.android.material.snackbar.a$a */
    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            C10470a.this.m61046d((c) message.obj);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.a$b */
    public interface b {
        /* JADX INFO: renamed from: c */
        void m61056c();

        /* JADX INFO: renamed from: d */
        void m61057d(int i10);
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.a$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final WeakReference<b> f63517a;

        /* JADX INFO: renamed from: b */
        public int f63518b;

        /* JADX INFO: renamed from: c */
        public boolean f63519c;

        /* JADX INFO: renamed from: a */
        public boolean m61058a(b bVar) {
            return bVar != null && this.f63517a.get() == bVar;
        }
    }

    /* JADX INFO: renamed from: c */
    public static C10470a m61043c() {
        if (f63511e == null) {
            f63511e = new C10470a();
        }
        return f63511e;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m61044a(c cVar, int i10) {
        b bVar = cVar.f63517a.get();
        if (bVar == null) {
            return false;
        }
        this.f63513b.removeCallbacksAndMessages(cVar);
        bVar.m61057d(i10);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m61045b(b bVar, int i10) {
        synchronized (this.f63512a) {
            try {
                if (m61048f(bVar)) {
                    m61044a(this.f63514c, i10);
                } else if (m61049g(bVar)) {
                    m61044a(this.f63515d, i10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m61046d(c cVar) {
        synchronized (this.f63512a) {
            try {
                if (this.f63514c == cVar || this.f63515d == cVar) {
                    m61044a(cVar, 2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m61047e(b bVar) {
        boolean z10;
        synchronized (this.f63512a) {
            try {
                z10 = m61048f(bVar) || m61049g(bVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m61048f(b bVar) {
        c cVar = this.f63514c;
        return cVar != null && cVar.m61058a(bVar);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m61049g(b bVar) {
        c cVar = this.f63515d;
        return cVar != null && cVar.m61058a(bVar);
    }

    /* JADX INFO: renamed from: h */
    public void m61050h(b bVar) {
        synchronized (this.f63512a) {
            try {
                if (m61048f(bVar)) {
                    this.f63514c = null;
                    if (this.f63515d != null) {
                        m61055m();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m61051i(b bVar) {
        synchronized (this.f63512a) {
            try {
                if (m61048f(bVar)) {
                    m61054l(this.f63514c);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m61052j(b bVar) {
        synchronized (this.f63512a) {
            try {
                if (m61048f(bVar)) {
                    c cVar = this.f63514c;
                    if (!cVar.f63519c) {
                        cVar.f63519c = true;
                        this.f63513b.removeCallbacksAndMessages(cVar);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m61053k(b bVar) {
        synchronized (this.f63512a) {
            try {
                if (m61048f(bVar)) {
                    c cVar = this.f63514c;
                    if (cVar.f63519c) {
                        cVar.f63519c = false;
                        m61054l(cVar);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m61054l(c cVar) {
        int i10 = cVar.f63518b;
        if (i10 == -2) {
            return;
        }
        if (i10 <= 0) {
            i10 = i10 == -1 ? 1500 : 2750;
        }
        this.f63513b.removeCallbacksAndMessages(cVar);
        Handler handler = this.f63513b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, cVar), i10);
    }

    /* JADX INFO: renamed from: m */
    public final void m61055m() {
        c cVar = this.f63515d;
        if (cVar != null) {
            this.f63514c = cVar;
            this.f63515d = null;
            b bVar = cVar.f63517a.get();
            if (bVar != null) {
                bVar.m61056c();
            } else {
                this.f63514c = null;
            }
        }
    }
}
