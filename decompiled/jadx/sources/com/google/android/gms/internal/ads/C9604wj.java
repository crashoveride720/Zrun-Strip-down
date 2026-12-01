package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.wj */
/* JADX INFO: loaded from: classes4.dex */
public final class C9604wj {

    /* JADX INFO: renamed from: a */
    public final String f59114a;

    /* JADX INFO: renamed from: b */
    public final String f59115b;

    public C9604wj(String str, String str2) {
        this.f59114a = str;
        this.f59115b = str2;
    }

    /* JADX INFO: renamed from: a */
    public final String m57436a() {
        return this.f59114a;
    }

    /* JADX INFO: renamed from: b */
    public final String m57437b() {
        return this.f59115b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9604wj.class == obj.getClass()) {
            C9604wj c9604wj = (C9604wj) obj;
            if (TextUtils.equals(this.f59114a, c9604wj.f59114a) && TextUtils.equals(this.f59115b, c9604wj.f59115b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f59114a.hashCode() * 31) + this.f59115b.hashCode();
    }

    public final String toString() {
        String str = this.f59114a;
        int length = String.valueOf(str).length();
        String str2 = this.f59115b;
        StringBuilder sb2 = new StringBuilder(length + 19 + String.valueOf(str2).length() + 1);
        sb2.append("Header[name=");
        sb2.append(str);
        sb2.append(",value=");
        sb2.append(str2);
        sb2.append("]");
        return sb2.toString();
    }
}
