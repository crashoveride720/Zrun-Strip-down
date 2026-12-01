package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class ly1 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f52332a;

    /* JADX INFO: renamed from: b */
    public final bi5 f52333b;

    /* JADX INFO: renamed from: c */
    public final bi5 f52334c;

    public ly1(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        this.f52332a = bi5Var;
        this.f52333b = bi5Var2;
        this.f52334c = bi5Var3;
    }

    /* JADX INFO: renamed from: a */
    public static ly1 m52542a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3) {
        return new ly1(bi5Var, bi5Var2, bi5Var3);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object mo45900p() {
        int i10 = ((he1) this.f52334c).m50317a().f56839p.f48157a;
        if (i10 != 0) {
            return i10 + (-1) != 0 ? ((mk2) this.f52333b).mo45900p() : ((mk2) this.f52332a).mo45900p();
        }
        throw null;
    }
}
