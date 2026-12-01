package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes4.dex */
public final class s72 {

    /* JADX INFO: renamed from: a */
    public final Thread f56268a;

    /* JADX INFO: renamed from: b */
    public final m12 f56269b;

    /* JADX INFO: renamed from: c */
    public final o32 f56270c;

    /* JADX INFO: renamed from: d */
    public final CopyOnWriteArraySet f56271d;

    /* JADX INFO: renamed from: e */
    public final ArrayDeque f56272e;

    /* JADX INFO: renamed from: f */
    public final ArrayDeque f56273f;

    /* JADX INFO: renamed from: g */
    public final Object f56274g;

    /* JADX INFO: renamed from: h */
    public boolean f56275h;

    /* JADX INFO: renamed from: i */
    public boolean f56276i;

    public s72(CopyOnWriteArraySet copyOnWriteArraySet, Looper looper, Thread thread, zp1 zp1Var, o32 o32Var, boolean z10) {
        this.f56268a = thread;
        this.f56271d = copyOnWriteArraySet;
        this.f56270c = o32Var;
        this.f56274g = new Object();
        this.f56272e = new ArrayDeque();
        this.f56273f = new ArrayDeque();
        this.f56269b = (looper == null || zp1Var == null || o32Var == null) ? null : zp1Var.mo49555a(looper, new Handler.Callback() { // from class: com.google.android.gms.internal.ads.r62
            @Override // android.os.Handler.Callback
            public final /* synthetic */ boolean handleMessage(Message message) {
                this.f55380a.m55561h(message);
                return true;
            }
        });
        this.f56276i = z10;
    }

    /* JADX INFO: renamed from: a */
    public final s72 m55554a(Looper looper, zp1 zp1Var, o32 o32Var) {
        return new s72(this.f56271d, looper, looper.getThread(), zp1Var, o32Var, this.f56276i);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m55555b() {
        return Thread.currentThread() == this.f56268a;
    }

    /* JADX INFO: renamed from: c */
    public final void m55556c(Object obj) {
        obj.getClass();
        synchronized (this.f56274g) {
            try {
                if (this.f56275h) {
                    return;
                }
                this.f56271d.add(new p42(obj));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m55557d(Object obj) {
        m55562i();
        CopyOnWriteArraySet<p42> copyOnWriteArraySet = this.f56271d;
        for (p42 p42Var : copyOnWriteArraySet) {
            if (p42Var.f54208a.equals(obj)) {
                p42Var.m54109c(this.f56270c);
                copyOnWriteArraySet.remove(p42Var);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m55558e(final int i10, final n22 n22Var) {
        m55562i();
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f56271d);
        this.f56273f.add(new Runnable() { // from class: com.google.android.gms.internal.ads.q52
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    n22 n22Var2 = n22Var;
                    ((p42) it.next()).m54107a(i10, n22Var2);
                }
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public final void m55559f() {
        m55562i();
        ArrayDeque arrayDeque = this.f56273f;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (this.f56270c != null) {
            m12 m12Var = this.f56269b;
            m12Var.getClass();
            if (!m12Var.mo50586b(1)) {
                m12Var.mo50590f(m12Var.mo50587c(1));
            }
        }
        ArrayDeque arrayDeque2 = this.f56272e;
        boolean zIsEmpty = arrayDeque2.isEmpty();
        arrayDeque2.addAll(arrayDeque);
        arrayDeque.clear();
        if (zIsEmpty) {
            while (!arrayDeque2.isEmpty()) {
                ((Runnable) arrayDeque2.peekFirst()).run();
                arrayDeque2.removeFirst();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m55560g() {
        m55562i();
        synchronized (this.f56274g) {
            this.f56275h = true;
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.f56271d;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((p42) it.next()).m54109c(this.f56270c);
        }
        copyOnWriteArraySet.clear();
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ boolean m55561h(Message message) {
        o32 o32Var = this.f56270c;
        o32Var.getClass();
        Iterator it = this.f56271d.iterator();
        while (it.hasNext()) {
            ((p42) it.next()).m54108b(o32Var);
            m12 m12Var = this.f56269b;
            m12Var.getClass();
            if (m12Var.mo50586b(1)) {
                break;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final void m55562i() {
        if (this.f56276i) {
            g64.m49637h(m55555b());
        }
    }

    public s72(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    public s72(Looper looper, zp1 zp1Var, o32 o32Var) {
        this(new CopyOnWriteArraySet(), looper, looper.getThread(), zp1Var, o32Var, true);
    }
}
