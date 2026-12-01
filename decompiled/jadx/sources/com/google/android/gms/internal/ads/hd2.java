package com.google.android.gms.internal.ads;

import android.app.Activity;
import p756yd.BinderC20655x;

/* JADX INFO: loaded from: classes4.dex */
public final class hd2 extends ee2 {

    /* JADX INFO: renamed from: a */
    public final Activity f49213a;

    /* JADX INFO: renamed from: b */
    public final BinderC20655x f49214b;

    /* JADX INFO: renamed from: c */
    public final String f49215c;

    /* JADX INFO: renamed from: d */
    public final String f49216d;

    public /* synthetic */ hd2(Activity activity, BinderC20655x binderC20655x, String str, String str2, byte[] bArr) {
        this.f49213a = activity;
        this.f49214b = binderC20655x;
        this.f49215c = str;
        this.f49216d = str2;
    }

    @Override // com.google.android.gms.internal.ads.ee2
    /* JADX INFO: renamed from: a */
    public final Activity mo48697a() {
        return this.f49213a;
    }

    @Override // com.google.android.gms.internal.ads.ee2
    /* JADX INFO: renamed from: b */
    public final BinderC20655x mo48698b() {
        return this.f49214b;
    }

    @Override // com.google.android.gms.internal.ads.ee2
    /* JADX INFO: renamed from: c */
    public final String mo48699c() {
        return this.f49215c;
    }

    @Override // com.google.android.gms.internal.ads.ee2
    /* JADX INFO: renamed from: d */
    public final String mo48700d() {
        return this.f49216d;
    }

    public final boolean equals(Object obj) {
        BinderC20655x binderC20655x;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ee2) {
            ee2 ee2Var = (ee2) obj;
            if (this.f49213a.equals(ee2Var.mo48697a()) && ((binderC20655x = this.f49214b) != null ? binderC20655x.equals(ee2Var.mo48698b()) : ee2Var.mo48698b() == null) && ((str = this.f49215c) != null ? str.equals(ee2Var.mo48699c()) : ee2Var.mo48699c() == null) && ((str2 = this.f49216d) != null ? str2.equals(ee2Var.mo48700d()) : ee2Var.mo48700d() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f49213a.hashCode() ^ 1000003;
        BinderC20655x binderC20655x = this.f49214b;
        int iHashCode2 = ((iHashCode * 1000003) ^ (binderC20655x == null ? 0 : binderC20655x.hashCode())) * 1000003;
        String str = this.f49215c;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f49216d;
        return iHashCode3 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String string = this.f49213a.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.f49214b);
        int length2 = strValueOf.length();
        String str = this.f49215c;
        int length3 = String.valueOf(str).length();
        String str2 = this.f49216d;
        StringBuilder sb2 = new StringBuilder(length + 40 + length2 + 13 + length3 + 6 + String.valueOf(str2).length() + 1);
        sb2.append("OfflineUtilsParams{activity=");
        sb2.append(string);
        sb2.append(", adOverlay=");
        sb2.append(strValueOf);
        sb2.append(", gwsQueryId=");
        sb2.append(str);
        sb2.append(", uri=");
        sb2.append(str2);
        sb2.append("}");
        return sb2.toString();
    }
}
