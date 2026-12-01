package gp;

import bo.InterfaceC2018i;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16572q;
import p002a1.C0063b;
import p290dp.AbstractC13179b0;
import p739xn.C20221e0;
import p765yn.C20771a0;
import p765yn.C20802q;
import p766yo.C20850h2;
import p766yo.InterfaceC20844g1;
import p766yo.InterfaceC20861j3;
import p766yo.InterfaceC20862k;
import p766yo.InterfaceC20867l;

/* JADX INFO: renamed from: gp.a */
/* JADX INFO: loaded from: classes5.dex */
public class C14075a<R> implements InterfaceC20862k, InterfaceC14076b, InterfaceC20861j3 {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f77662f = AtomicReferenceFieldUpdater.newUpdater(C14075a.class, Object.class, "state$volatile");

    /* JADX INFO: renamed from: a */
    public final InterfaceC2018i f77663a;

    /* JADX INFO: renamed from: b */
    public List<C14075a<R>.a> f77664b;

    /* JADX INFO: renamed from: c */
    public Object f77665c;

    /* JADX INFO: renamed from: d */
    public int f77666d;

    /* JADX INFO: renamed from: e */
    public Object f77667e;
    private volatile /* synthetic */ Object state$volatile;

    /* JADX INFO: renamed from: gp.a$a */
    public final class a {

        /* JADX INFO: renamed from: a */
        public final Object f77668a;

        /* JADX INFO: renamed from: b */
        public final Object f77669b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC16572q<InterfaceC14076b<?>, Object, Object, InterfaceC16572q<Throwable, Object, InterfaceC2018i, C20221e0>> f77670c;

        /* JADX INFO: renamed from: d */
        public Object f77671d;

        /* JADX INFO: renamed from: e */
        public int f77672e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C14075a<R> f77673f;

        /* JADX INFO: renamed from: a */
        public final InterfaceC16572q<Throwable, Object, InterfaceC2018i, C20221e0> m74051a(InterfaceC14076b<?> interfaceC14076b, Object obj) {
            InterfaceC16572q<InterfaceC14076b<?>, Object, Object, InterfaceC16572q<Throwable, Object, InterfaceC2018i, C20221e0>> interfaceC16572q = this.f77670c;
            if (interfaceC16572q != null) {
                return interfaceC16572q.invoke(interfaceC14076b, this.f77669b, obj);
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final void m74052b() {
            Object obj = this.f77671d;
            C14075a<R> c14075a = this.f77673f;
            if (obj instanceof AbstractC13179b0) {
                ((AbstractC13179b0) obj).mo7129s(this.f77672e, null, c14075a.getContext());
                return;
            }
            InterfaceC20844g1 interfaceC20844g1 = obj instanceof InterfaceC20844g1 ? (InterfaceC20844g1) obj : null;
            if (interfaceC20844g1 != null) {
                interfaceC20844g1.mo8674c();
            }
        }
    }

    @Override // p766yo.InterfaceC20861j3
    /* JADX INFO: renamed from: a */
    public void mo7059a(AbstractC13179b0<?> abstractC13179b0, int i10) {
        this.f77665c = abstractC13179b0;
        this.f77666d = i10;
    }

    @Override // p766yo.InterfaceC20862k
    /* JADX INFO: renamed from: b */
    public void mo74045b(Throwable th2) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f77662f;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj == C14077c.f77676c) {
                return;
            }
        } while (!C0063b.m260a(atomicReferenceFieldUpdater, this, obj, C14077c.f77677d));
        List<C14075a<R>.a> list = this.f77664b;
        if (list == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((a) it.next()).m74052b();
        }
        this.f77667e = C14077c.f77678e;
        this.f77664b = null;
    }

    @Override // gp.InterfaceC14076b
    /* JADX INFO: renamed from: c */
    public void mo74046c(Object obj) {
        this.f77667e = obj;
    }

    @Override // gp.InterfaceC14076b
    /* JADX INFO: renamed from: d */
    public boolean mo74047d(Object obj, Object obj2) {
        return m74050h(obj, obj2) == 0;
    }

    /* JADX INFO: renamed from: e */
    public final C14075a<R>.a m74048e(Object obj) {
        List<C14075a<R>.a> list = this.f77664b;
        Object obj2 = null;
        if (list == null) {
            return null;
        }
        for (Object obj3 : list) {
            if (((a) obj3).f77668a == obj) {
                obj2 = obj3;
                break;
            }
        }
        C14075a<R>.a aVar = (a) obj2;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    /* JADX INFO: renamed from: g */
    public final EnumC14078d m74049g(Object obj, Object obj2) {
        return C14077c.m74053a(m74050h(obj, obj2));
    }

    @Override // gp.InterfaceC14076b
    public InterfaceC2018i getContext() {
        return this.f77663a;
    }

    /* JADX INFO: renamed from: h */
    public final int m74050h(Object obj, Object obj2) {
        while (true) {
            Object obj3 = f77662f.get(this);
            if (obj3 instanceof InterfaceC20867l) {
                C14075a<R>.a aVarM74048e = m74048e(obj);
                if (aVarM74048e == null) {
                    continue;
                } else {
                    InterfaceC16572q<Throwable, Object, InterfaceC2018i, C20221e0> interfaceC16572qM74051a = aVarM74048e.m74051a(this, obj2);
                    if (C0063b.m260a(f77662f, this, obj3, aVarM74048e)) {
                        this.f77667e = obj2;
                        if (C14077c.m74060h((InterfaceC20867l) obj3, interfaceC16572qM74051a)) {
                            return 0;
                        }
                        this.f77667e = C14077c.f77678e;
                        return 2;
                    }
                }
            } else {
                if (C15526s.m79938b(obj3, C14077c.f77676c) || (obj3 instanceof a)) {
                    return 3;
                }
                if (C15526s.m79938b(obj3, C14077c.f77677d)) {
                    return 2;
                }
                if (C15526s.m79938b(obj3, C14077c.f77675b)) {
                    if (C0063b.m260a(f77662f, this, obj3, C20802q.m97718e(obj))) {
                        return 1;
                    }
                } else {
                    if (!(obj3 instanceof List)) {
                        C20850h2.m97858a("Unexpected state: ", obj3);
                        return 0;
                    }
                    if (C0063b.m260a(f77662f, this, obj3, C20771a0.m97549o0((Collection) obj3, obj))) {
                        return 1;
                    }
                }
            }
        }
    }
}
