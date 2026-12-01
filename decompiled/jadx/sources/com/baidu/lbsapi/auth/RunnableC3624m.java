package com.baidu.lbsapi.auth;

import java.util.Hashtable;

/* JADX INFO: renamed from: com.baidu.lbsapi.auth.m */
/* JADX INFO: loaded from: classes2.dex */
class RunnableC3624m implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ int f16543a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ boolean f16544b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ String f16545c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ String f16546d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ Hashtable f16547e;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ LBSAuthManager f16548f;

    public RunnableC3624m(LBSAuthManager lBSAuthManager, int i10, boolean z10, String str, String str2, Hashtable hashtable) {
        this.f16548f = lBSAuthManager;
        this.f16543a = i10;
        this.f16544b = z10;
        this.f16545c = str;
        this.f16546d = str2;
        this.f16547e = hashtable;
    }

    @Override // java.lang.Runnable
    public void run() {
        C3613b.m15622a("status = " + this.f16543a + "; forced = " + this.f16544b + "checkAK = " + this.f16548f.m15608a(this.f16545c, this.f16546d));
        int i10 = this.f16543a;
        if (i10 != 601 && !this.f16544b && i10 != -1 && !this.f16548f.m15608a(this.f16545c, this.f16546d)) {
            if (602 != this.f16543a) {
                C3613b.m15622a("authenticate else");
                this.f16548f.m15601a(this.f16545c, (String) null, this.f16546d);
                return;
            } else {
                C3613b.m15622a("authenticate wait ");
                if (LBSAuthManager.f16499h != null) {
                    LBSAuthManager.f16499h.m15662b();
                }
                this.f16548f.m15601a(this.f16545c, (String) null, this.f16546d);
                return;
            }
        }
        C3613b.m15622a("authenticate sendAuthRequest");
        String[] strArrM15633b = C3615d.m15633b(LBSAuthManager.f16494a);
        if (strArrM15633b == null || strArrM15633b.length <= 1) {
            this.f16548f.m15605a(this.f16544b, this.f16545c, this.f16547e, this.f16546d, LBSAuthManager.f16495b, LBSAuthManager.f16496c, LBSAuthManager.f16497d, LBSAuthManager.f16498e);
            return;
        }
        C3613b.m15622a("authStrings.length:" + strArrM15633b.length);
        C3613b.m15622a("more sha1 auth");
        this.f16548f.m15606a(this.f16544b, this.f16545c, this.f16547e, strArrM15633b, this.f16546d, LBSAuthManager.f16495b, LBSAuthManager.f16496c, LBSAuthManager.f16497d, LBSAuthManager.f16498e);
    }
}
