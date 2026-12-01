package p782ze;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: ze.h */
/* JADX INFO: loaded from: classes4.dex */
public final class C21231h extends AbstractC21232i {

    /* JADX INFO: renamed from: c */
    public final transient int f102963c;

    /* JADX INFO: renamed from: d */
    public final transient int f102964d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC21232i f102965e;

    public C21231h(AbstractC21232i abstractC21232i, int i10, int i11) {
        Objects.requireNonNull(abstractC21232i);
        this.f102965e = abstractC21232i;
        this.f102963c = i10;
        this.f102964d = i11;
    }

    @Override // p782ze.AbstractC21227d
    /* JADX INFO: renamed from: e */
    public final Object[] mo99034e() {
        return this.f102965e.mo99034e();
    }

    @Override // p782ze.AbstractC21227d
    /* JADX INFO: renamed from: g */
    public final int mo99035g() {
        return this.f102965e.mo99035g() + this.f102963c;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        C21242s.m99057b(i10, this.f102964d, "index");
        return this.f102965e.get(i10 + this.f102963c);
    }

    @Override // p782ze.AbstractC21227d
    /* JADX INFO: renamed from: h */
    public final int mo99036h() {
        return this.f102965e.mo99035g() + this.f102963c + this.f102964d;
    }

    @Override // p782ze.AbstractC21232i
    /* JADX INFO: renamed from: m */
    public final AbstractC21232i subList(int i10, int i11) {
        C21242s.m99059d(i10, i11, this.f102964d);
        int i12 = this.f102963c;
        return this.f102965e.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f102964d;
    }

    @Override // p782ze.AbstractC21232i, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
