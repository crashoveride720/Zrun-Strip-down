package com.baidu.lbsapi.auth;

/* JADX INFO: renamed from: com.baidu.lbsapi.auth.h */
/* JADX INFO: loaded from: classes2.dex */
class RunnableC3619h implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ String f16527a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ int f16528b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ String f16529c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ String f16530d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ C3618g f16531e;

    public RunnableC3619h(C3618g c3618g, String str, int i10, String str2, String str3) {
        this.f16531e = c3618g;
        this.f16527a = str;
        this.f16528b = i10;
        this.f16529c = str2;
        this.f16530d = str3;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        C3618g c3618g = this.f16531e;
        c3618g.m15647a(c3618g.f16525b, this.f16527a, this.f16528b, this.f16529c, this.f16530d);
    }
}
