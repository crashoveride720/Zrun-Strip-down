package com.baidu.lbsapi.auth;

/* JADX INFO: renamed from: com.baidu.lbsapi.auth.o */
/* JADX INFO: loaded from: classes2.dex */
class C3626o implements C3618g.a {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ String f16552a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ String f16553b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ LBSAuthManager f16554c;

    public C3626o(LBSAuthManager lBSAuthManager, String str, String str2) {
        this.f16554c = lBSAuthManager;
        this.f16552a = str;
        this.f16553b = str2;
    }

    @Override // com.baidu.lbsapi.auth.C3618g.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo15649a(String str) {
        this.f16554c.m15601a(this.f16552a, str, this.f16553b);
    }
}
