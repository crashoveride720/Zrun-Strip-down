package p630t1;

import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: renamed from: t1.f */
/* JADX INFO: loaded from: classes.dex */
public class C18592f<T> implements InterfaceC18591e<T> {

    /* JADX INFO: renamed from: a */
    public final Object[] f94415a;

    /* JADX INFO: renamed from: b */
    public int f94416b;

    public C18592f(int i10) {
        if (i10 > 0) {
            this.f94415a = new Object[i10];
        } else {
            C16412h0.m82600a("The max pool size must be > 0");
            throw null;
        }
    }

    @Override // p630t1.InterfaceC18591e
    /* JADX INFO: renamed from: a */
    public boolean mo75878a(T t10) {
        t10.getClass();
        if (m89999c(t10)) {
            C18248r0.m88772a("Already in the pool!");
            return false;
        }
        int i10 = this.f94416b;
        Object[] objArr = this.f94415a;
        if (i10 >= objArr.length) {
            return false;
        }
        objArr[i10] = t10;
        this.f94416b = i10 + 1;
        return true;
    }

    @Override // p630t1.InterfaceC18591e
    /* JADX INFO: renamed from: b */
    public T mo75879b() {
        int i10 = this.f94416b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        T t10 = (T) this.f94415a[i11];
        t10.getClass();
        this.f94415a[i11] = null;
        this.f94416b--;
        return t10;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m89999c(T t10) {
        int i10 = this.f94416b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f94415a[i11] == t10) {
                return true;
            }
        }
        return false;
    }
}
