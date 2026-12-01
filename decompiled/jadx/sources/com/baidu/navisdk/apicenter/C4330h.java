package com.baidu.navisdk.apicenter;

import p743y0.C20363a;

/* JADX INFO: renamed from: com.baidu.navisdk.apicenter.h */
/* JADX INFO: loaded from: classes2.dex */
public class C4330h {

    /* JADX INFO: renamed from: a */
    private String f21259a;

    /* JADX INFO: renamed from: b */
    private Object f21260b;

    /* JADX INFO: renamed from: c */
    private Object f21261c;

    /* JADX INFO: renamed from: d */
    private Object f21262d;

    /* JADX INFO: renamed from: e */
    private Object f21263e;

    /* JADX INFO: renamed from: f */
    private C20363a<String, Object> f21264f;

    private C4330h() {
    }

    /* JADX INFO: renamed from: a */
    public <T> T m19161a(String str, T t10) {
        T t11;
        str.getClass();
        switch (str) {
            case "resultA":
                t11 = (T) this.f21260b;
                break;
            case "resultB":
                t11 = (T) this.f21261c;
                break;
            case "resultC":
                t11 = (T) this.f21262d;
                break;
            case "resultD":
                t11 = (T) this.f21263e;
                break;
            default:
                C20363a<String, Object> c20363a = this.f21264f;
                if (c20363a != null) {
                    t11 = (T) c20363a.get(str);
                    break;
                } else {
                    t11 = null;
                    break;
                }
                break;
        }
        return t11 == null ? t10 : t11;
    }

    /* JADX INFO: renamed from: b */
    public C4330h m19164b(String str, Object obj) {
        str.getClass();
        switch (str) {
            case "resultA":
                this.f21260b = obj;
                break;
            case "resultB":
                this.f21261c = obj;
                break;
            case "resultC":
                this.f21262d = obj;
                break;
            case "resultD":
                this.f21263e = obj;
                break;
            default:
                if (this.f21264f == null) {
                    this.f21264f = new C20363a<>();
                }
                this.f21264f.put(str, obj);
                break;
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public int m19166c(String str) {
        return m19158a(str, 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Result{fromApiName='");
        sb2.append(this.f21259a);
        sb2.append("', resultA=");
        sb2.append(this.f21260b);
        sb2.append(", resultB=");
        sb2.append(this.f21261c);
        sb2.append(", resultC=");
        sb2.append(this.f21262d);
        sb2.append(", resultD=");
        sb2.append(this.f21263e);
        sb2.append(", moreResults=");
        C20363a<String, Object> c20363a = this.f21264f;
        sb2.append(c20363a == null ? "null" : c20363a.toString());
        sb2.append('}');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public C4330h m19159a(Object obj) {
        return m19164b("resultA", obj);
    }

    /* JADX INFO: renamed from: a */
    public <T> T m19160a(String str) {
        return (T) m19161a(str, (Object) null);
    }

    /* JADX INFO: renamed from: a */
    public static C4330h m19157a() {
        return new C4330h();
    }

    /* JADX INFO: renamed from: a */
    public int m19158a(String str, int i10) {
        return ((Integer) m19161a(str, Integer.valueOf(i10))).intValue();
    }

    /* JADX INFO: renamed from: a */
    public boolean m19162a(String str, boolean z10) {
        return ((Boolean) m19161a(str, Boolean.valueOf(z10))).booleanValue();
    }

    /* JADX INFO: renamed from: b */
    public C4330h m19163b(Object obj) {
        return m19164b("resultB", obj);
    }

    /* JADX INFO: renamed from: b */
    public boolean m19165b(String str) {
        return m19162a(str, false);
    }
}
