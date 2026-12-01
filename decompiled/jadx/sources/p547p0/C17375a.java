package p547p0;

import com.baidu.p057b.C3582i;

/* JADX INFO: renamed from: p0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C17375a extends AbstractC17379e {

    /* JADX INFO: renamed from: g */
    public final int f88754g;

    /* JADX INFO: renamed from: h */
    public final int f88755h;

    /* JADX INFO: renamed from: i */
    public final int f88756i;

    /* JADX INFO: renamed from: j */
    public final String f88757j;

    public C17375a(int i10, int i11, int i12, String str) {
        this.f88754g = i10;
        this.f88755h = i11;
        this.f88756i = i12;
        if (str != null) {
            this.f88757j = str;
        } else {
            C3582i.m15514a("Null description");
            throw null;
        }
    }

    @Override // p547p0.AbstractC17379e
    /* JADX INFO: renamed from: e */
    public String mo84961e() {
        return this.f88757j;
    }

    @Override // p547p0.AbstractC17379e
    /* JADX INFO: renamed from: f */
    public int mo84962f() {
        return this.f88754g;
    }

    @Override // p547p0.AbstractC17379e
    /* JADX INFO: renamed from: g */
    public int mo84963g() {
        return this.f88755h;
    }

    @Override // p547p0.AbstractC17379e
    /* JADX INFO: renamed from: h */
    public int mo84964h() {
        return this.f88756i;
    }
}
