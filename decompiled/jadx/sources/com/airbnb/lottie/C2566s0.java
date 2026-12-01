package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import p043c5.ExecutorC2126m;
import p614rp.C18248r0;
import p676v7.C19220e;
import p676v7.ThreadFactoryC19221f;

/* JADX INFO: renamed from: com.airbnb.lottie.s0 */
/* JADX INFO: loaded from: classes.dex */
public class C2566s0<T> {

    /* JADX INFO: renamed from: e */
    public static Executor f12102e;

    /* JADX INFO: renamed from: a */
    public final Set<InterfaceC2554m0<T>> f12103a;

    /* JADX INFO: renamed from: b */
    public final Set<InterfaceC2554m0<Throwable>> f12104b;

    /* JADX INFO: renamed from: c */
    public final Handler f12105c;

    /* JADX INFO: renamed from: d */
    public volatile C2562q0<T> f12106d;

    /* JADX INFO: renamed from: com.airbnb.lottie.s0$a */
    public static class a<T> extends FutureTask<C2562q0<T>> {

        /* JADX INFO: renamed from: a */
        public C2566s0<T> f12107a;

        public a(C2566s0<T> c2566s0, Callable<C2562q0<T>> callable) {
            super(callable);
            this.f12107a = c2566s0;
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            try {
                if (isCancelled()) {
                    return;
                }
                try {
                    this.f12107a.m10921l(get());
                } catch (InterruptedException | ExecutionException e10) {
                    this.f12107a.m10921l(new C2562q0(e10));
                }
            } finally {
                this.f12107a = null;
            }
        }
    }

    static {
        if (SpeechSynthesizer.PARAM_OPEN_UPLOG.equals(System.getProperty("lottie.testing.directExecutor"))) {
            f12102e = new ExecutorC2126m();
        } else {
            f12102e = Executors.newCachedThreadPool(new ThreadFactoryC19221f());
        }
    }

    public C2566s0(Callable<C2562q0<T>> callable, boolean z10) {
        this.f12103a = new LinkedHashSet(1);
        this.f12104b = new LinkedHashSet(1);
        this.f12105c = new Handler(Looper.getMainLooper());
        this.f12106d = null;
        if (!z10) {
            f12102e.execute(new a(this, callable));
            return;
        }
        try {
            m10921l(callable.call());
        } catch (Throwable th2) {
            m10921l(new C2562q0<>(th2));
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized C2566s0<T> m10912c(InterfaceC2554m0<Throwable> interfaceC2554m0) {
        try {
            C2562q0<T> c2562q0 = this.f12106d;
            if (c2562q0 != null && c2562q0.m10870a() != null) {
                interfaceC2554m0.onResult(c2562q0.m10870a());
            }
            this.f12104b.add(interfaceC2554m0);
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }

    /* JADX INFO: renamed from: d */
    public synchronized C2566s0<T> m10913d(InterfaceC2554m0<T> interfaceC2554m0) {
        try {
            C2562q0<T> c2562q0 = this.f12106d;
            if (c2562q0 != null && c2562q0.m10871b() != null) {
                interfaceC2554m0.onResult(c2562q0.m10871b());
            }
            this.f12103a.add(interfaceC2554m0);
        } catch (Throwable th2) {
            throw th2;
        }
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C2562q0<T> m10914e() {
        return this.f12106d;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m10915f(Throwable th2) {
        ArrayList arrayList = new ArrayList(this.f12104b);
        if (arrayList.isEmpty()) {
            C19220e.m92799d("Lottie encountered an error but no failure listener was added:", th2);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC2554m0) it.next()).onResult(th2);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m10916g() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            m10917h();
        } else {
            this.f12105c.post(new Runnable() { // from class: com.airbnb.lottie.r0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f12099a.m10917h();
                }
            });
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m10917h() {
        C2562q0<T> c2562q0 = this.f12106d;
        if (c2562q0 == null) {
            return;
        }
        if (c2562q0.m10871b() != null) {
            m10918i(c2562q0.m10871b());
        } else {
            m10915f(c2562q0.m10870a());
        }
    }

    /* JADX INFO: renamed from: i */
    public final synchronized void m10918i(T t10) {
        Iterator it = new ArrayList(this.f12103a).iterator();
        while (it.hasNext()) {
            ((InterfaceC2554m0) it.next()).onResult(t10);
        }
    }

    /* JADX INFO: renamed from: j */
    public synchronized C2566s0<T> m10919j(InterfaceC2554m0<Throwable> interfaceC2554m0) {
        this.f12104b.remove(interfaceC2554m0);
        return this;
    }

    /* JADX INFO: renamed from: k */
    public synchronized C2566s0<T> m10920k(InterfaceC2554m0<T> interfaceC2554m0) {
        this.f12103a.remove(interfaceC2554m0);
        return this;
    }

    /* JADX INFO: renamed from: l */
    public final void m10921l(C2562q0<T> c2562q0) {
        if (this.f12106d != null) {
            C18248r0.m88772a("A task may only be set once.");
        } else {
            this.f12106d = c2562q0;
            m10916g();
        }
    }

    public C2566s0(T t10) {
        this.f12103a = new LinkedHashSet(1);
        this.f12104b = new LinkedHashSet(1);
        this.f12105c = new Handler(Looper.getMainLooper());
        this.f12106d = null;
        m10921l(new C2562q0<>(t10));
    }

    public C2566s0(Callable<C2562q0<T>> callable) {
        this(callable, false);
    }
}
