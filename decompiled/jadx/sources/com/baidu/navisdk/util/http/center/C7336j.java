package com.baidu.navisdk.util.http.center;

/* JADX INFO: renamed from: com.baidu.navisdk.util.http.center.j */
/* JADX INFO: loaded from: classes3.dex */
public class C7336j implements InterfaceC7339m {

    /* JADX INFO: renamed from: a */
    private String f35049a;

    /* JADX INFO: renamed from: b */
    private String f35050b;

    public C7336j(String str, String str2) {
        this.f35049a = str;
        this.f35050b = str2;
    }

    @Override // com.baidu.navisdk.util.http.center.InterfaceC7339m
    /* JADX INFO: renamed from: a */
    public String mo38582a() {
        return this.f35049a;
    }

    @Override // com.baidu.navisdk.util.http.center.InterfaceC7339m
    /* JADX INFO: renamed from: b */
    public String mo38583b() {
        return this.f35050b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7336j.class == obj.getClass()) {
            C7336j c7336j = (C7336j) obj;
            String str = this.f35049a;
            String str2 = c7336j.f35049a;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            String str3 = this.f35050b;
            String str4 = c7336j.f35050b;
            if (str3 != null) {
                return str3.equals(str4);
            }
            if (str4 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f35049a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f35050b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "BasicNameValuePair{name='" + this.f35049a + "', value='" + this.f35050b + "'}";
    }
}
