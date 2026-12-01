package com.baidu.navisdk.module.cpu;

/* JADX INFO: renamed from: com.baidu.navisdk.module.cpu.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5050a {

    /* JADX INFO: renamed from: a */
    public int f24446a;

    /* JADX INFO: renamed from: b */
    public String f24447b;

    /* JADX INFO: renamed from: c */
    public long f24448c;

    public C5050a(int i10, String str, long j10) {
        this.f24446a = i10;
        this.f24447b = str;
        this.f24448c = j10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5050a.class == obj.getClass()) {
            C5050a c5050a = (C5050a) obj;
            if (this.f24446a != c5050a.f24446a) {
                return false;
            }
            String str = this.f24447b;
            String str2 = c5050a.f24447b;
            if (str != null) {
                return str.equals(str2);
            }
            if (str2 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.f24446a * 31;
        String str = this.f24447b;
        return i10 + (str != null ? str.hashCode() : 0);
    }

    public C5050a(int i10, String str, long j10, int i11) {
        this.f24446a = i10;
        this.f24447b = str;
        this.f24448c = j10;
    }
}
