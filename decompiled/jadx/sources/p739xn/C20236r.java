package p739xn;

import java.io.Serializable;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;

/* JADX INFO: renamed from: xn.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C20236r<T> implements InterfaceC20227i<T>, Serializable {

    /* JADX INFO: renamed from: a */
    public InterfaceC16556a<? extends T> f100026a;

    /* JADX INFO: renamed from: b */
    public volatile Object f100027b;

    /* JADX INFO: renamed from: c */
    public final Object f100028c;

    public C20236r(InterfaceC16556a<? extends T> interfaceC16556a, Object obj) {
        interfaceC16556a.getClass();
        this.f100026a = interfaceC16556a;
        this.f100027b = C20213a0.f99996a;
        this.f100028c = obj == null ? this : obj;
    }

    @Override // p739xn.InterfaceC20227i
    public T getValue() {
        T tInvoke;
        T t10 = (T) this.f100027b;
        C20213a0 c20213a0 = C20213a0.f99996a;
        if (t10 != c20213a0) {
            return t10;
        }
        synchronized (this.f100028c) {
            tInvoke = (T) this.f100027b;
            if (tInvoke == c20213a0) {
                InterfaceC16556a<? extends T> interfaceC16556a = this.f100026a;
                interfaceC16556a.getClass();
                tInvoke = interfaceC16556a.invoke();
                this.f100027b = tInvoke;
                this.f100026a = null;
            }
        }
        return tInvoke;
    }

    @Override // p739xn.InterfaceC20227i
    public boolean isInitialized() {
        return this.f100027b != C20213a0.f99996a;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ C20236r(InterfaceC16556a interfaceC16556a, Object obj, int i10, C15509j c15509j) {
        this(interfaceC16556a, (i10 & 2) != 0 ? null : obj);
    }
}
