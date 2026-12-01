package androidx.lifecycle;

import com.baidu.p057b.C3582i;
import java.util.Iterator;
import java.util.Map;
import p468m.C15838b;
import p490n6.C16412h0;

/* JADX INFO: renamed from: androidx.lifecycle.y */
/* JADX INFO: loaded from: classes.dex */
public class C1065y<T> extends C1014a0<T> {
    private C15838b<AbstractC1063x<?>, a<?>> mSources;

    /* JADX INFO: renamed from: androidx.lifecycle.y$a */
    public static class a<V> implements InterfaceC1017b0<V> {

        /* JADX INFO: renamed from: a */
        public final AbstractC1063x<V> f4607a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC1017b0<? super V> f4608b;

        /* JADX INFO: renamed from: c */
        public int f4609c = -1;

        public a(AbstractC1063x<V> abstractC1063x, InterfaceC1017b0<? super V> interfaceC1017b0) {
            this.f4607a = abstractC1063x;
            this.f4608b = interfaceC1017b0;
        }

        /* JADX INFO: renamed from: a */
        public void m5376a() {
            this.f4607a.observeForever(this);
        }

        /* JADX INFO: renamed from: b */
        public void m5377b() {
            this.f4607a.removeObserver(this);
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        public void onChanged(V v10) {
            if (this.f4609c != this.f4607a.getVersion()) {
                this.f4609c = this.f4607a.getVersion();
                this.f4608b.onChanged(v10);
            }
        }
    }

    public C1065y() {
        this.mSources = new C15838b<>();
    }

    public <S> void addSource(AbstractC1063x<S> abstractC1063x, InterfaceC1017b0<? super S> interfaceC1017b0) {
        if (abstractC1063x == null) {
            C3582i.m15514a("source cannot be null");
            return;
        }
        a<?> aVar = new a<>(abstractC1063x, interfaceC1017b0);
        a<?> aVarMo80971m = this.mSources.mo80971m(abstractC1063x, aVar);
        if (aVarMo80971m != null && aVarMo80971m.f4608b != interfaceC1017b0) {
            C16412h0.m82600a("This source was already added with the different observer");
        } else if (aVarMo80971m == null && hasActiveObservers()) {
            aVar.m5376a();
        }
    }

    @Override // androidx.lifecycle.AbstractC1063x
    public void onActive() {
        Iterator<Map.Entry<AbstractC1063x<?>, a<?>>> it = this.mSources.iterator();
        while (it.hasNext()) {
            it.next().getValue().m5376a();
        }
    }

    @Override // androidx.lifecycle.AbstractC1063x
    public void onInactive() {
        Iterator<Map.Entry<AbstractC1063x<?>, a<?>>> it = this.mSources.iterator();
        while (it.hasNext()) {
            it.next().getValue().m5377b();
        }
    }

    public <S> void removeSource(AbstractC1063x<S> abstractC1063x) {
        a<?> aVarMo80972o = this.mSources.mo80972o(abstractC1063x);
        if (aVarMo80972o != null) {
            aVarMo80972o.m5377b();
        }
    }

    public C1065y(T t10) {
        super(t10);
        this.mSources = new C15838b<>();
    }
}
