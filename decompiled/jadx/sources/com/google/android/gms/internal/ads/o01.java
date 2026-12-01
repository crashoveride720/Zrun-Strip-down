package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class o01 implements v32 {

    /* JADX INFO: renamed from: a */
    public final b01 f53598a;

    /* JADX INFO: renamed from: b */
    public final r01 f53599b;

    /* JADX INFO: renamed from: c */
    public Long f53600c;

    /* JADX INFO: renamed from: d */
    public String f53601d;

    public /* synthetic */ o01(b01 b01Var, r01 r01Var, byte[] bArr) {
        this.f53598a = b01Var;
        this.f53599b = r01Var;
    }

    @Override // com.google.android.gms.internal.ads.v32
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ v32 mo53692a(long j10) {
        this.f53600c = Long.valueOf(j10);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.v32
    /* JADX INFO: renamed from: k */
    public final w32 mo53693k() {
        ai5.m46274c(this.f53600c, Long.class);
        ai5.m46274c(this.f53601d, String.class);
        return new p01(this.f53598a, this.f53599b, this.f53600c, this.f53601d);
    }

    @Override // com.google.android.gms.internal.ads.v32
    /* JADX INFO: renamed from: o */
    public final /* bridge */ /* synthetic */ v32 mo53694o(String str) {
        str.getClass();
        this.f53601d = str;
        return this;
    }
}
