package com.baidu.navisdk.ugc.routereport.models;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.routereport.models.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6607b {

    /* JADX INFO: renamed from: a */
    public boolean f31272a;

    /* JADX INFO: renamed from: b */
    public String f31273b;

    /* JADX INFO: renamed from: c */
    public int f31274c;

    /* JADX INFO: renamed from: d */
    public String f31275d;

    /* JADX INFO: renamed from: e */
    public ArrayList<C6607b> f31276e;

    public C6607b() {
        this.f31272a = false;
        this.f31273b = null;
        this.f31274c = -1;
        this.f31275d = null;
        this.f31276e = null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6607b.class == obj.getClass()) {
            C6607b c6607b = (C6607b) obj;
            if (this.f31272a != c6607b.f31272a || this.f31274c != c6607b.f31274c) {
                return false;
            }
            String str = this.f31273b;
            String str2 = c6607b.f31273b;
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
        int i10 = (this.f31272a ? 1 : 0) * 31;
        String str = this.f31273b;
        return ((i10 + (str != null ? str.hashCode() : 0)) * 31) + this.f31274c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("title: ");
        sb2.append(this.f31273b);
        sb2.append(", type: ");
        sb2.append(this.f31274c);
        sb2.append(", isSubType: ");
        sb2.append(this.f31272a);
        sb2.append(", subItemsSize: ");
        ArrayList<C6607b> arrayList = this.f31276e;
        sb2.append(arrayList == null ? 0 : arrayList.size());
        sb2.append(", iconUrl: ");
        sb2.append(this.f31275d);
        return sb2.toString();
    }

    public C6607b(boolean z10, String str, int i10) {
        this.f31275d = null;
        this.f31276e = null;
        this.f31272a = z10;
        this.f31273b = str;
        this.f31274c = i10;
    }
}
