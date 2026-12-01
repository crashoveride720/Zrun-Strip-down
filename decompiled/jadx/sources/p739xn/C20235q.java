package p739xn;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p002a1.C0063b;

/* JADX INFO: renamed from: xn.q */
/* JADX INFO: loaded from: classes5.dex */
public final class C20235q<T> implements InterfaceC20227i<T>, Serializable {

    /* JADX INFO: renamed from: d */
    public static final a f100021d = new a(null);

    /* JADX INFO: renamed from: e */
    public static final AtomicReferenceFieldUpdater<C20235q<?>, Object> f100022e = AtomicReferenceFieldUpdater.newUpdater(C20235q.class, Object.class, "b");

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC16556a<? extends T> f100023a;

    /* JADX INFO: renamed from: b */
    public volatile Object f100024b;

    /* JADX INFO: renamed from: c */
    public final Object f100025c;

    public C20235q(InterfaceC16556a<? extends T> interfaceC16556a) {
        interfaceC16556a.getClass();
        this.f100023a = interfaceC16556a;
        C20213a0 c20213a0 = C20213a0.f99996a;
        this.f100024b = c20213a0;
        this.f100025c = c20213a0;
    }

    @Override // p739xn.InterfaceC20227i
    public T getValue() {
        T t10 = (T) this.f100024b;
        C20213a0 c20213a0 = C20213a0.f99996a;
        if (t10 != c20213a0) {
            return t10;
        }
        InterfaceC16556a<? extends T> interfaceC16556a = this.f100023a;
        if (interfaceC16556a != null) {
            T tInvoke = interfaceC16556a.invoke();
            if (C0063b.m260a(f100022e, this, c20213a0, tInvoke)) {
                this.f100023a = null;
                return tInvoke;
            }
        }
        return (T) this.f100024b;
    }

    @Override // p739xn.InterfaceC20227i
    public boolean isInitialized() {
        return this.f100024b != C20213a0.f99996a;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    /* JADX INFO: renamed from: xn.q$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
