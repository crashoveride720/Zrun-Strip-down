package androidx.lifecycle;

import java.util.Map;
import p445l.C15585c;
import p468m.C15838b;
import p490n6.C16412h0;

/* JADX INFO: renamed from: androidx.lifecycle.x */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1063x<T> {
    static final Object NOT_SET = new Object();
    static final int START_VERSION = -1;
    int mActiveCount;
    private boolean mChangingActiveState;
    private volatile Object mData;
    final Object mDataLock;
    private boolean mDispatchInvalidated;
    private boolean mDispatchingValue;
    private C15838b<InterfaceC1017b0<? super T>, AbstractC1063x<T>.d> mObservers;
    volatile Object mPendingData;
    private final Runnable mPostValueRunnable;
    private int mVersion;

    /* JADX INFO: renamed from: androidx.lifecycle.x$a */
    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (AbstractC1063x.this.mDataLock) {
                obj = AbstractC1063x.this.mPendingData;
                AbstractC1063x.this.mPendingData = AbstractC1063x.NOT_SET;
            }
            AbstractC1063x.this.setValue(obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.x$b */
    public class b extends AbstractC1063x<T>.d {
        public b(InterfaceC1017b0<? super T> interfaceC1017b0) {
            super(interfaceC1017b0);
        }

        @Override // androidx.lifecycle.AbstractC1063x.d
        /* JADX INFO: renamed from: e */
        public boolean mo5371e() {
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.x$c */
    public class c extends AbstractC1063x<T>.d implements InterfaceC1043n {

        /* JADX INFO: renamed from: e */
        public final LifecycleOwner f4600e;

        public c(LifecycleOwner lifecycleOwner, InterfaceC1017b0<? super T> interfaceC1017b0) {
            super(interfaceC1017b0);
            this.f4600e = lifecycleOwner;
        }

        @Override // androidx.lifecycle.AbstractC1063x.d
        /* JADX INFO: renamed from: b */
        public void mo5372b() {
            this.f4600e.getLifecycle().mo5296d(this);
        }

        @Override // androidx.lifecycle.AbstractC1063x.d
        /* JADX INFO: renamed from: d */
        public boolean mo5373d(LifecycleOwner lifecycleOwner) {
            return this.f4600e == lifecycleOwner;
        }

        @Override // androidx.lifecycle.AbstractC1063x.d
        /* JADX INFO: renamed from: e */
        public boolean mo5371e() {
            return this.f4600e.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.STARTED);
        }

        @Override // androidx.lifecycle.InterfaceC1043n
        public void onStateChanged(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
            AbstractC1035j.b bVarMo5294b = this.f4600e.getLifecycle().mo5294b();
            if (bVarMo5294b == AbstractC1035j.b.DESTROYED) {
                AbstractC1063x.this.removeObserver(this.f4602a);
                return;
            }
            AbstractC1035j.b bVar = null;
            while (bVar != bVarMo5294b) {
                m5374a(mo5371e());
                bVar = bVarMo5294b;
                bVarMo5294b = this.f4600e.getLifecycle().mo5294b();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.x$d */
    public abstract class d {

        /* JADX INFO: renamed from: a */
        public final InterfaceC1017b0<? super T> f4602a;

        /* JADX INFO: renamed from: b */
        public boolean f4603b;

        /* JADX INFO: renamed from: c */
        public int f4604c = -1;

        public d(InterfaceC1017b0<? super T> interfaceC1017b0) {
            this.f4602a = interfaceC1017b0;
        }

        /* JADX INFO: renamed from: a */
        public void m5374a(boolean z10) {
            if (z10 == this.f4603b) {
                return;
            }
            this.f4603b = z10;
            AbstractC1063x.this.changeActiveCounter(z10 ? 1 : -1);
            if (this.f4603b) {
                AbstractC1063x.this.dispatchingValue(this);
            }
        }

        /* JADX INFO: renamed from: b */
        public void mo5372b() {
        }

        /* JADX INFO: renamed from: d */
        public boolean mo5373d(LifecycleOwner lifecycleOwner) {
            return false;
        }

        /* JADX INFO: renamed from: e */
        public abstract boolean mo5371e();
    }

    public AbstractC1063x() {
        this.mDataLock = new Object();
        this.mObservers = new C15838b<>();
        this.mActiveCount = 0;
        Object obj = NOT_SET;
        this.mPendingData = obj;
        this.mPostValueRunnable = new a();
        this.mData = obj;
        this.mVersion = -1;
    }

    public static void assertMainThread(String str) {
        if (C15585c.m80077g().mo80079b()) {
            return;
        }
        C1061w.m5370a("Cannot invoke ", str, " on a background thread");
    }

    private void considerNotify(AbstractC1063x<T>.d dVar) {
        if (dVar.f4603b) {
            if (!dVar.mo5371e()) {
                dVar.m5374a(false);
                return;
            }
            int i10 = dVar.f4604c;
            int i11 = this.mVersion;
            if (i10 >= i11) {
                return;
            }
            dVar.f4604c = i11;
            dVar.f4602a.onChanged((Object) this.mData);
        }
    }

    public void changeActiveCounter(int i10) {
        int i11 = this.mActiveCount;
        this.mActiveCount = i10 + i11;
        if (this.mChangingActiveState) {
            return;
        }
        this.mChangingActiveState = true;
        while (true) {
            try {
                int i12 = this.mActiveCount;
                if (i11 == i12) {
                    this.mChangingActiveState = false;
                    return;
                }
                boolean z10 = i11 == 0 && i12 > 0;
                boolean z11 = i11 > 0 && i12 == 0;
                if (z10) {
                    onActive();
                } else if (z11) {
                    onInactive();
                }
                i11 = i12;
            } catch (Throwable th2) {
                this.mChangingActiveState = false;
                throw th2;
            }
        }
    }

    public void dispatchingValue(AbstractC1063x<T>.d dVar) {
        if (this.mDispatchingValue) {
            this.mDispatchInvalidated = true;
            return;
        }
        this.mDispatchingValue = true;
        do {
            this.mDispatchInvalidated = false;
            if (dVar != null) {
                considerNotify(dVar);
                dVar = null;
            } else {
                C15838b<InterfaceC1017b0<? super T>, AbstractC1063x<T>.d>.d dVarM80975h = this.mObservers.m80975h();
                while (dVarM80975h.hasNext()) {
                    considerNotify((d) dVarM80975h.next().getValue());
                    if (this.mDispatchInvalidated) {
                        break;
                    }
                }
            }
        } while (this.mDispatchInvalidated);
        this.mDispatchingValue = false;
    }

    public T getValue() {
        T t10 = (T) this.mData;
        if (t10 != NOT_SET) {
            return t10;
        }
        return null;
    }

    public int getVersion() {
        return this.mVersion;
    }

    public boolean hasActiveObservers() {
        return this.mActiveCount > 0;
    }

    public boolean hasObservers() {
        return this.mObservers.size() > 0;
    }

    public boolean isInitialized() {
        return this.mData != NOT_SET;
    }

    public void observe(LifecycleOwner lifecycleOwner, InterfaceC1017b0<? super T> interfaceC1017b0) {
        assertMainThread("observe");
        if (lifecycleOwner.getLifecycle().mo5294b() == AbstractC1035j.b.DESTROYED) {
            return;
        }
        c cVar = new c(lifecycleOwner, interfaceC1017b0);
        AbstractC1063x<T>.d dVarMo80971m = this.mObservers.mo80971m(interfaceC1017b0, cVar);
        if (dVarMo80971m != null && !dVarMo80971m.mo5373d(lifecycleOwner)) {
            C16412h0.m82600a("Cannot add the same observer with different lifecycles");
        } else {
            if (dVarMo80971m != null) {
                return;
            }
            lifecycleOwner.getLifecycle().mo5293a(cVar);
        }
    }

    public void observeForever(InterfaceC1017b0<? super T> interfaceC1017b0) {
        assertMainThread("observeForever");
        b bVar = new b(interfaceC1017b0);
        AbstractC1063x<T>.d dVarMo80971m = this.mObservers.mo80971m(interfaceC1017b0, bVar);
        if (dVarMo80971m instanceof c) {
            C16412h0.m82600a("Cannot add the same observer with different lifecycles");
        } else {
            if (dVarMo80971m != null) {
                return;
            }
            bVar.m5374a(true);
        }
    }

    public void onActive() {
    }

    public void onInactive() {
    }

    public void postValue(T t10) {
        boolean z10;
        synchronized (this.mDataLock) {
            z10 = this.mPendingData == NOT_SET;
            this.mPendingData = t10;
        }
        if (z10) {
            C15585c.m80077g().mo80080c(this.mPostValueRunnable);
        }
    }

    public void removeObserver(InterfaceC1017b0<? super T> interfaceC1017b0) {
        assertMainThread("removeObserver");
        AbstractC1063x<T>.d dVarMo80972o = this.mObservers.mo80972o(interfaceC1017b0);
        if (dVarMo80972o == null) {
            return;
        }
        dVarMo80972o.mo5372b();
        dVarMo80972o.m5374a(false);
    }

    public void removeObservers(LifecycleOwner lifecycleOwner) {
        assertMainThread("removeObservers");
        for (Map.Entry<InterfaceC1017b0<? super T>, AbstractC1063x<T>.d> entry : this.mObservers) {
            if (entry.getValue().mo5373d(lifecycleOwner)) {
                removeObserver(entry.getKey());
            }
        }
    }

    public void setValue(T t10) {
        assertMainThread("setValue");
        this.mVersion++;
        this.mData = t10;
        dispatchingValue(null);
    }

    public AbstractC1063x(T t10) {
        this.mDataLock = new Object();
        this.mObservers = new C15838b<>();
        this.mActiveCount = 0;
        this.mPendingData = NOT_SET;
        this.mPostValueRunnable = new a();
        this.mData = t10;
        this.mVersion = 0;
    }
}
