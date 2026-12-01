package p666uo;

import bo.C2019j;
import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2524c;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p314eo.C13437h;
import p527oo.InterfaceC16999a;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: uo.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C19126j<T> extends AbstractC19127k<T> implements Iterator<T>, InterfaceC2014e<C20221e0>, InterfaceC16999a {

    /* JADX INFO: renamed from: a */
    public int f96917a;

    /* JADX INFO: renamed from: b */
    public T f96918b;

    /* JADX INFO: renamed from: c */
    public Iterator<? extends T> f96919c;

    /* JADX INFO: renamed from: d */
    public InterfaceC2014e<? super C20221e0> f96920d;

    @Override // p666uo.AbstractC19127k
    /* JADX INFO: renamed from: a */
    public Object mo92569a(T t10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        this.f96918b = t10;
        this.f96917a = 3;
        this.f96920d = interfaceC2014e;
        Object objM10689f = C2524c.m10689f();
        if (objM10689f == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM10689f == C2524c.m10689f() ? objM10689f : C20221e0.f100007a;
    }

    @Override // p666uo.AbstractC19127k
    /* JADX INFO: renamed from: b */
    public Object mo92570b(Iterator<? extends T> it, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        if (!it.hasNext()) {
            return C20221e0.f100007a;
        }
        this.f96919c = it;
        this.f96917a = 2;
        this.f96920d = interfaceC2014e;
        Object objM10689f = C2524c.m10689f();
        if (objM10689f == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM10689f == C2524c.m10689f() ? objM10689f : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: d */
    public final Throwable m92571d() {
        int i10 = this.f96917a;
        if (i10 == 4) {
            return new NoSuchElementException();
        }
        if (i10 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f96917a);
    }

    /* JADX INFO: renamed from: e */
    public final T m92572e() {
        if (hasNext()) {
            return next();
        }
        C18109a0.m88300a();
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final void m92573f(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        this.f96920d = interfaceC2014e;
    }

    @Override // bo.InterfaceC2014e
    public InterfaceC2018i getContext() {
        return C2019j.f9277a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i10 = this.f96917a;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2 || i10 == 3) {
                        return true;
                    }
                    if (i10 == 4) {
                        return false;
                    }
                    throw m92571d();
                }
                Iterator<? extends T> it = this.f96919c;
                it.getClass();
                if (it.hasNext()) {
                    this.f96917a = 2;
                    return true;
                }
                this.f96919c = null;
            }
            this.f96917a = 5;
            InterfaceC2014e<? super C20221e0> interfaceC2014e = this.f96920d;
            interfaceC2014e.getClass();
            this.f96920d = null;
            interfaceC2014e.resumeWith(C20233o.m95611b(C20221e0.f100007a));
        }
    }

    @Override // java.util.Iterator
    public T next() throws Throwable {
        int i10 = this.f96917a;
        if (i10 == 0 || i10 == 1) {
            return m92572e();
        }
        if (i10 == 2) {
            this.f96917a = 1;
            Iterator<? extends T> it = this.f96919c;
            it.getClass();
            return it.next();
        }
        if (i10 != 3) {
            throw m92571d();
        }
        this.f96917a = 0;
        T t10 = this.f96918b;
        this.f96918b = null;
        return t10;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // bo.InterfaceC2014e
    public void resumeWith(Object obj) throws Throwable {
        C20234p.m95621b(obj);
        this.f96917a = 4;
    }
}
