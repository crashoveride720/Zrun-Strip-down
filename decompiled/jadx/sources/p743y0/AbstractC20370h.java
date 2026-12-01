package p743y0;

import java.util.Iterator;
import p527oo.InterfaceC16999a;
import p769z0.C20935d;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: y0.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC20370h<T> implements Iterator<T>, InterfaceC16999a {

    /* JADX INFO: renamed from: a */
    public int f100383a;

    /* JADX INFO: renamed from: b */
    public int f100384b;

    /* JADX INFO: renamed from: c */
    public boolean f100385c;

    public AbstractC20370h(int i10) {
        this.f100383a = i10;
    }

    /* JADX INFO: renamed from: a */
    public abstract T mo95997a(int i10);

    /* JADX INFO: renamed from: b */
    public abstract void mo95998b(int i10);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f100384b < this.f100383a;
    }

    @Override // java.util.Iterator
    public T next() {
        if (!hasNext()) {
            C18109a0.m88300a();
            return null;
        }
        T tMo95997a = mo95997a(this.f100384b);
        this.f100384b++;
        this.f100385c = true;
        return tMo95997a;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.f100385c) {
            C20935d.m98115b("Call next() before removing an element.");
        }
        int i10 = this.f100384b - 1;
        this.f100384b = i10;
        mo95998b(i10);
        this.f100383a--;
        this.f100385c = false;
    }
}
