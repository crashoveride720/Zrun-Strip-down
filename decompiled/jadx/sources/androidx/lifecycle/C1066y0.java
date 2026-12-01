package androidx.lifecycle;

import androidx.lifecycle.AbstractC1062w0;
import kotlin.reflect.InterfaceC15538d;
import no.InterfaceC16556a;
import p448l2.AbstractC15623a;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: androidx.lifecycle.y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1066y0<VM extends AbstractC1062w0> implements InterfaceC20227i<VM> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15538d<VM> f4610a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16556a<C1015a1> f4611b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC16556a<C1068z0.c> f4612c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC16556a<AbstractC15623a> f4613d;

    /* JADX INFO: renamed from: e */
    public VM f4614e;

    /* JADX WARN: Multi-variable type inference failed */
    public C1066y0(InterfaceC15538d<VM> interfaceC15538d, InterfaceC16556a<? extends C1015a1> interfaceC16556a, InterfaceC16556a<? extends C1068z0.c> interfaceC16556a2, InterfaceC16556a<? extends AbstractC15623a> interfaceC16556a3) {
        interfaceC15538d.getClass();
        interfaceC16556a.getClass();
        interfaceC16556a2.getClass();
        interfaceC16556a3.getClass();
        this.f4610a = interfaceC15538d;
        this.f4611b = interfaceC16556a;
        this.f4612c = interfaceC16556a2;
        this.f4613d = interfaceC16556a3;
    }

    @Override // p739xn.InterfaceC20227i
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public VM getValue() {
        VM vm2 = this.f4614e;
        if (vm2 != null) {
            return vm2;
        }
        VM vm3 = (VM) C1068z0.f4616b.m5386a(this.f4611b.invoke(), this.f4612c.invoke(), this.f4613d.invoke()).m5381c(this.f4610a);
        this.f4614e = vm3;
        return vm3;
    }

    @Override // p739xn.InterfaceC20227i
    public boolean isInitialized() {
        return this.f4614e != null;
    }
}
