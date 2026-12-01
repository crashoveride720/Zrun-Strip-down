package com.baidu.lbsapi.auth;

/* JADX INFO: renamed from: com.baidu.lbsapi.auth.n */
/* JADX INFO: loaded from: classes2.dex */
class C3625n implements C3616e.a {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ String f16549a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ String f16550b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ LBSAuthManager f16551c;

    public C3625n(LBSAuthManager lBSAuthManager, String str, String str2) {
        this.f16551c = lBSAuthManager;
        this.f16549a = str;
        this.f16550b = str2;
    }

    @Override // com.baidu.lbsapi.auth.C3616e.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo15642a(String str) {
        this.f16551c.m15601a(this.f16549a, str, this.f16550b);
    }
}
