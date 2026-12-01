package p023b1;

import p490n6.C16412h0;

/* JADX INFO: renamed from: b1.g */
/* JADX INFO: loaded from: classes.dex */
public class C1453g<T> implements InterfaceC1452f<T> {

    /* JADX INFO: renamed from: a */
    public final Object[] f6668a;

    /* JADX INFO: renamed from: b */
    public int f6669b;

    public C1453g(int i10) {
        if (i10 > 0) {
            this.f6668a = new Object[i10];
        } else {
            C16412h0.m82600a("The max pool size must be > 0");
            throw null;
        }
    }

    @Override // p023b1.InterfaceC1452f
    /* JADX INFO: renamed from: a */
    public boolean mo7718a(T t10) {
        int i10 = this.f6669b;
        Object[] objArr = this.f6668a;
        if (i10 >= objArr.length) {
            return false;
        }
        objArr[i10] = t10;
        this.f6669b = i10 + 1;
        return true;
    }

    @Override // p023b1.InterfaceC1452f
    /* JADX INFO: renamed from: b */
    public T mo7719b() {
        int i10 = this.f6669b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object[] objArr = this.f6668a;
        T t10 = (T) objArr[i11];
        objArr[i11] = null;
        this.f6669b = i10 - 1;
        return t10;
    }

    @Override // p023b1.InterfaceC1452f
    /* JADX INFO: renamed from: c */
    public void mo7720c(T[] tArr, int i10) {
        if (i10 > tArr.length) {
            i10 = tArr.length;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            T t10 = tArr[i11];
            int i12 = this.f6669b;
            Object[] objArr = this.f6668a;
            if (i12 < objArr.length) {
                objArr[i12] = t10;
                this.f6669b = i12 + 1;
            }
        }
    }
}
