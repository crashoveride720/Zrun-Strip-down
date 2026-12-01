package p782ze;

import java.util.List;

/* JADX INFO: renamed from: ze.g */
/* JADX INFO: loaded from: classes4.dex */
public final class C21230g extends AbstractC21232i {

    /* JADX INFO: renamed from: c */
    public final transient AbstractC21232i f102962c;

    public C21230g(AbstractC21232i abstractC21232i) {
        this.f102962c = abstractC21232i;
    }

    @Override // p782ze.AbstractC21232i, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f102962c.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i10) {
        AbstractC21232i abstractC21232i = this.f102962c;
        C21242s.m99057b(i10, abstractC21232i.size(), "index");
        return abstractC21232i.get(m99043v(i10));
    }

    @Override // p782ze.AbstractC21232i, java.util.List
    public final int indexOf(Object obj) {
        int iLastIndexOf = this.f102962c.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return m99043v(iLastIndexOf);
        }
        return -1;
    }

    @Override // p782ze.AbstractC21232i
    /* JADX INFO: renamed from: j */
    public final AbstractC21232i mo99041j() {
        return this.f102962c;
    }

    @Override // p782ze.AbstractC21232i, java.util.List
    public final int lastIndexOf(Object obj) {
        int iIndexOf = this.f102962c.indexOf(obj);
        if (iIndexOf >= 0) {
            return m99043v(iIndexOf);
        }
        return -1;
    }

    @Override // p782ze.AbstractC21232i
    /* JADX INFO: renamed from: m */
    public final AbstractC21232i subList(int i10, int i11) {
        AbstractC21232i abstractC21232i = this.f102962c;
        C21242s.m99059d(i10, i11, abstractC21232i.size());
        return abstractC21232i.subList(abstractC21232i.size() - i11, abstractC21232i.size() - i10).mo99041j();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f102962c.size();
    }

    @Override // p782ze.AbstractC21232i, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }

    /* JADX INFO: renamed from: v */
    public final int m99043v(int i10) {
        return (this.f102962c.size() - 1) - i10;
    }
}
