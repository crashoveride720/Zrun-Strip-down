package com.baidu.navisdk.cmdrequest;

/* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4535f {

    /* JADX INFO: renamed from: a */
    public int f21740a;

    /* JADX INFO: renamed from: b */
    public String f21741b;

    /* JADX INFO: renamed from: c */
    public String f21742c;

    /* JADX INFO: renamed from: d */
    public Object f21743d;

    public C4535f() {
        m20094b();
    }

    /* JADX INFO: renamed from: a */
    public void m20092a(int i10, String str, String str2) {
        this.f21740a = i10;
        if (str == null) {
            str = "";
        }
        this.f21741b = str;
        if (str2 == null) {
            str2 = "";
        }
        this.f21742c = str2;
    }

    /* JADX INFO: renamed from: b */
    public void m20094b() {
        this.f21740a = -10000;
        this.f21741b = "";
        this.f21742c = "";
        this.f21743d = null;
    }

    /* JADX INFO: renamed from: c */
    public void m20096c() {
        this.f21740a = 0;
    }

    public String toString() {
        return "CommandResult{mErrCode=" + this.f21740a + ", mErrDebug='" + this.f21741b + "', mErrForUser='" + this.f21742c + "', mUserObject=" + this.f21743d + '}';
    }

    public C4535f(int i10) {
        this();
        m20090a(i10);
    }

    /* JADX INFO: renamed from: b */
    public void m20095b(int i10) {
        m20092a(i10 + 5000, null, null);
    }

    /* JADX INFO: renamed from: a */
    public boolean m20093a() {
        return this.f21740a == 0;
    }

    /* JADX INFO: renamed from: a */
    public void m20091a(int i10, String str) {
        m20092a(i10, str, null);
    }

    /* JADX INFO: renamed from: a */
    public void m20090a(int i10) {
        m20092a(i10, null, null);
    }
}
