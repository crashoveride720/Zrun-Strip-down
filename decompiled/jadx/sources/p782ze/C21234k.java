package p782ze;

import java.util.Objects;

/* JADX INFO: renamed from: ze.k */
/* JADX INFO: loaded from: classes4.dex */
public final class C21234k extends AbstractC21232i {

    /* JADX INFO: renamed from: e */
    public static final AbstractC21232i f102967e = new C21234k(new Object[0], 0);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f102968c;

    /* JADX INFO: renamed from: d */
    public final transient int f102969d;

    public C21234k(Object[] objArr, int i10) {
        this.f102968c = objArr;
        this.f102969d = i10;
    }

    @Override // p782ze.AbstractC21227d
    /* JADX INFO: renamed from: e */
    public final Object[] mo99034e() {
        return this.f102968c;
    }

    @Override // p782ze.AbstractC21227d
    /* JADX INFO: renamed from: g */
    public final int mo99035g() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C21242s.m99057b(i10, this.f102969d, "index");
        Object obj = this.f102968c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p782ze.AbstractC21227d
    /* JADX INFO: renamed from: h */
    public final int mo99036h() {
        return this.f102969d;
    }

    @Override // p782ze.AbstractC21232i, p782ze.AbstractC21227d
    /* JADX INFO: renamed from: i */
    public final int mo99037i(Object[] objArr, int i10) {
        Object[] objArr2 = this.f102968c;
        int i11 = this.f102969d;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f102969d;
    }
}
