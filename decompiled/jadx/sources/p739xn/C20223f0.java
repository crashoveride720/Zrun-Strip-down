package p739xn;

import java.io.Serializable;
import no.InterfaceC16556a;

/* JADX INFO: renamed from: xn.f0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20223f0<T> implements InterfaceC20227i<T>, Serializable {

    /* JADX INFO: renamed from: a */
    public InterfaceC16556a<? extends T> f100008a;

    /* JADX INFO: renamed from: b */
    public Object f100009b;

    public C20223f0(InterfaceC16556a<? extends T> interfaceC16556a) {
        interfaceC16556a.getClass();
        this.f100008a = interfaceC16556a;
        this.f100009b = C20213a0.f99996a;
    }

    @Override // p739xn.InterfaceC20227i
    public T getValue() {
        if (this.f100009b == C20213a0.f99996a) {
            InterfaceC16556a<? extends T> interfaceC16556a = this.f100008a;
            interfaceC16556a.getClass();
            this.f100009b = interfaceC16556a.invoke();
            this.f100008a = null;
        }
        return (T) this.f100009b;
    }

    @Override // p739xn.InterfaceC20227i
    public boolean isInitialized() {
        return this.f100009b != C20213a0.f99996a;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
