package com.baidu.navisdk.module.asr.busi;

/* JADX INFO: renamed from: com.baidu.navisdk.module.asr.busi.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4971e {

    /* JADX INFO: renamed from: c */
    private static C4971e f23828c;

    /* JADX INFO: renamed from: a */
    private String f23829a = null;

    /* JADX INFO: renamed from: b */
    private boolean f23830b = false;

    private C4971e() {
    }

    /* JADX INFO: renamed from: c */
    public static C4971e m22769c() {
        if (f23828c == null) {
            f23828c = new C4971e();
        }
        return f23828c;
    }

    /* JADX INFO: renamed from: a */
    public String m22770a() {
        return this.f23829a;
    }

    /* JADX INFO: renamed from: b */
    public boolean m22773b() {
        return this.f23830b;
    }

    /* JADX INFO: renamed from: a */
    public void m22771a(String str) {
        this.f23829a = str;
    }

    /* JADX INFO: renamed from: a */
    public void m22772a(boolean z10) {
        this.f23830b = z10;
    }
}
