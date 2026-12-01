package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.AbstractC8628f;
import com.google.android.gms.common.api.AbstractC8629g;
import com.google.android.gms.common.api.InterfaceC8630h;
import com.google.android.gms.common.api.InterfaceC8633j;
import com.google.android.gms.common.api.InterfaceC8634k;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.C8690k;
import com.google.android.gms.common.util.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import p516oe.C16785d1;
import p516oe.C16788e1;
import p516oe.C16791f1;
import p516oe.C16825u0;
import ye.HandlerC20663f;

/* JADX INFO: loaded from: classes3.dex */
@KeepName
public abstract class BasePendingResult<R extends InterfaceC8633j> extends AbstractC8629g<R> {

    /* JADX INFO: renamed from: n */
    public static final ThreadLocal<Boolean> f42226n = new C16785d1();

    /* JADX INFO: renamed from: f */
    public InterfaceC8634k<? super R> f42232f;

    /* JADX INFO: renamed from: h */
    public R f42234h;

    /* JADX INFO: renamed from: i */
    public Status f42235i;

    /* JADX INFO: renamed from: j */
    public volatile boolean f42236j;

    /* JADX INFO: renamed from: k */
    public boolean f42237k;

    /* JADX INFO: renamed from: l */
    public boolean f42238l;

    @KeepName
    private C16791f1 mResultGuardian;

    /* JADX INFO: renamed from: a */
    public final Object f42227a = new Object();

    /* JADX INFO: renamed from: d */
    public final CountDownLatch f42230d = new CountDownLatch(1);

    /* JADX INFO: renamed from: e */
    public final ArrayList<AbstractC8629g.a> f42231e = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    public final AtomicReference<C16825u0> f42233g = new AtomicReference<>();

    /* JADX INFO: renamed from: m */
    public boolean f42239m = false;

    /* JADX INFO: renamed from: b */
    public final HandlerC8632a<R> f42228b = new HandlerC8632a<>(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    public final WeakReference<AbstractC8628f> f42229c = new WeakReference<>(null);

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.BasePendingResult$a */
    @VisibleForTesting
    public static class HandlerC8632a<R extends InterfaceC8633j> extends HandlerC20663f {
        public HandlerC8632a(Looper looper) {
            super(looper);
        }

        /* JADX INFO: renamed from: a */
        public final void m45638a(InterfaceC8634k<? super R> interfaceC8634k, R r10) {
            ThreadLocal<Boolean> threadLocal = BasePendingResult.f42226n;
            sendMessage(obtainMessage(1, new Pair((InterfaceC8634k) C8690k.m45797i(interfaceC8634k), r10)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                Pair pair = (Pair) message.obj;
                InterfaceC8634k interfaceC8634k = (InterfaceC8634k) pair.first;
                InterfaceC8633j interfaceC8633j = (InterfaceC8633j) pair.second;
                try {
                    interfaceC8634k.m45639a(interfaceC8633j);
                    return;
                } catch (RuntimeException e10) {
                    BasePendingResult.m45631h(interfaceC8633j);
                    throw e10;
                }
            }
            if (i10 == 2) {
                ((BasePendingResult) message.obj).m45633b(Status.RESULT_TIMEOUT);
                return;
            }
            StringBuilder sb2 = new StringBuilder(45);
            sb2.append("Don't know how to handle message: ");
            sb2.append(i10);
            Log.wtf("BasePendingResult", sb2.toString(), new Exception());
        }
    }

    @Deprecated
    public BasePendingResult() {
    }

    /* JADX INFO: renamed from: h */
    public static void m45631h(InterfaceC8633j interfaceC8633j) {
        if (interfaceC8633j instanceof InterfaceC8630h) {
            try {
                ((InterfaceC8630h) interfaceC8633j).release();
            } catch (RuntimeException e10) {
                Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(interfaceC8633j)), e10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract R m45632a(Status status);

    @Deprecated
    /* JADX INFO: renamed from: b */
    public final void m45633b(Status status) {
        synchronized (this.f42227a) {
            try {
                if (!m45634c()) {
                    m45635d(m45632a(status));
                    this.f42238l = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m45634c() {
        return this.f42230d.getCount() == 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m45635d(R r10) {
        synchronized (this.f42227a) {
            try {
                if (this.f42238l || this.f42237k) {
                    m45631h(r10);
                    return;
                }
                m45634c();
                C8690k.m45800l(!m45634c(), "Results have already been set");
                C8690k.m45800l(!this.f42236j, "Result has already been consumed");
                m45637f(r10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final R m45636e() {
        R r10;
        synchronized (this.f42227a) {
            C8690k.m45800l(!this.f42236j, "Result has already been consumed.");
            C8690k.m45800l(m45634c(), "Result is not ready.");
            r10 = this.f42234h;
            this.f42234h = null;
            this.f42232f = null;
            this.f42236j = true;
        }
        if (this.f42233g.getAndSet(null) == null) {
            return (R) C8690k.m45797i(r10);
        }
        throw null;
    }

    /* JADX INFO: renamed from: f */
    public final void m45637f(R r10) {
        this.f42234h = r10;
        this.f42235i = r10.getStatus();
        this.f42230d.countDown();
        C16788e1 c16788e1 = null;
        if (this.f42237k) {
            this.f42232f = null;
        } else {
            InterfaceC8634k<? super R> interfaceC8634k = this.f42232f;
            if (interfaceC8634k != null) {
                this.f42228b.removeMessages(2);
                this.f42228b.m45638a(interfaceC8634k, m45636e());
            } else if (this.f42234h instanceof InterfaceC8630h) {
                this.mResultGuardian = new C16791f1(this, c16788e1);
            }
        }
        ArrayList<AbstractC8629g.a> arrayList = this.f42231e;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).m45629a(this.f42235i);
        }
        this.f42231e.clear();
    }
}
