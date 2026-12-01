package com.baidu.lbsapi.auth;

/* JADX INFO: renamed from: com.baidu.lbsapi.auth.f */
/* JADX INFO: loaded from: classes2.dex */
class RunnableC3617f implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ String f16519a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ int f16520b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ String f16521c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ String f16522d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ C3616e f16523e;

    public RunnableC3617f(C3616e c3616e, String str, int i10, String str2, String str3) {
        this.f16523e = c3616e;
        this.f16519a = str;
        this.f16520b = i10;
        this.f16521c = str2;
        this.f16522d = str3;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        C3613b.m15622a("postWithHttps start Thread id = " + String.valueOf(Thread.currentThread().getId()));
        this.f16523e.m15639a(new C3620i(this.f16523e.f16516a).m15657a(this.f16523e.f16517b, this.f16519a, this.f16520b, this.f16521c, this.f16522d));
    }
}
