package p739xn;

import bo.C2019j;
import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2523b;
import co.C2524c;
import kotlin.jvm.internal.C15520o0;
import no.InterfaceC16572q;
import p314eo.AbstractC13430a;
import p314eo.C13437h;

/* JADX INFO: renamed from: xn.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C20218d<T, R> extends AbstractC20216c<T, R> implements InterfaceC2014e<R> {

    /* JADX INFO: renamed from: a */
    public InterfaceC16572q<? super AbstractC20216c<?, ?>, Object, ? super InterfaceC2014e<Object>, ? extends Object> f100003a;

    /* JADX INFO: renamed from: b */
    public Object f100004b;

    /* JADX INFO: renamed from: c */
    public InterfaceC2014e<Object> f100005c;

    /* JADX INFO: renamed from: d */
    public Object f100006d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C20218d(InterfaceC16572q<? super AbstractC20216c<T, R>, ? super T, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16572q, T t10) {
        super(null);
        interfaceC16572q.getClass();
        this.f100003a = interfaceC16572q;
        this.f100004b = t10;
        this.f100005c = this;
        this.f100006d = C20214b.f99997a;
    }

    @Override // p739xn.AbstractC20216c
    /* JADX INFO: renamed from: a */
    public Object mo95579a(T t10, InterfaceC2014e<? super R> interfaceC2014e) {
        interfaceC2014e.getClass();
        this.f100005c = interfaceC2014e;
        this.f100004b = t10;
        Object objM10689f = C2524c.m10689f();
        if (objM10689f == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM10689f;
    }

    /* JADX INFO: renamed from: b */
    public final R m95597b() throws Throwable {
        while (true) {
            R r10 = (R) this.f100006d;
            InterfaceC2014e<Object> interfaceC2014e = this.f100005c;
            if (interfaceC2014e == null) {
                C20234p.m95621b(r10);
                return r10;
            }
            if (C20233o.m95613d(C20214b.f99997a, r10)) {
                try {
                    InterfaceC16572q<? super AbstractC20216c<?, ?>, Object, ? super InterfaceC2014e<Object>, ? extends Object> interfaceC16572q = this.f100003a;
                    Object obj = this.f100004b;
                    Object objM10688e = !(interfaceC16572q instanceof AbstractC13430a) ? C2523b.m10688e(interfaceC16572q, this, obj, interfaceC2014e) : ((InterfaceC16572q) C15520o0.m79916e(interfaceC16572q, 3)).invoke(this, obj, interfaceC2014e);
                    if (objM10688e != C2524c.m10689f()) {
                        interfaceC2014e.resumeWith(C20233o.m95611b(objM10688e));
                    }
                } catch (Throwable th2) {
                    C20233o.a aVar = C20233o.f100018b;
                    interfaceC2014e.resumeWith(C20233o.m95611b(C20234p.m95620a(th2)));
                }
            } else {
                this.f100006d = C20214b.f99997a;
                interfaceC2014e.resumeWith(r10);
            }
        }
    }

    @Override // bo.InterfaceC2014e
    public InterfaceC2018i getContext() {
        return C2019j.f9277a;
    }

    @Override // bo.InterfaceC2014e
    public void resumeWith(Object obj) {
        this.f100005c = null;
        this.f100006d = obj;
    }
}
