package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import com.baidu.p057b.C3582i;

/* JADX INFO: loaded from: classes4.dex */
public final class fd2 extends id2 {

    /* JADX INFO: renamed from: a */
    public final String f47492a;

    /* JADX INFO: renamed from: b */
    public final String f47493b;

    /* JADX INFO: renamed from: c */
    public final Drawable f47494c;

    public fd2(String str, String str2, Drawable drawable) {
        this.f47492a = str;
        if (str2 == null) {
            C3582i.m15514a("Null imageUrl");
            throw null;
        }
        this.f47493b = str2;
        this.f47494c = drawable;
    }

    @Override // com.google.android.gms.internal.ads.id2
    /* JADX INFO: renamed from: a */
    public final String mo49191a() {
        return this.f47492a;
    }

    @Override // com.google.android.gms.internal.ads.id2
    /* JADX INFO: renamed from: b */
    public final String mo49192b() {
        return this.f47493b;
    }

    @Override // com.google.android.gms.internal.ads.id2
    /* JADX INFO: renamed from: c */
    public final Drawable mo49193c() {
        return this.f47494c;
    }

    public final boolean equals(Object obj) {
        Drawable drawable;
        if (obj == this) {
            return true;
        }
        if (obj instanceof id2) {
            id2 id2Var = (id2) obj;
            String str = this.f47492a;
            if (str != null ? str.equals(id2Var.mo49191a()) : id2Var.mo49191a() == null) {
                if (this.f47493b.equals(id2Var.mo49192b()) && ((drawable = this.f47494c) != null ? drawable.equals(id2Var.mo49193c()) : id2Var.mo49193c() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f47492a;
        int iHashCode = (((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f47493b.hashCode();
        Drawable drawable = this.f47494c;
        return (iHashCode * 1000003) ^ (drawable != null ? drawable.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f47494c);
        String str = this.f47492a;
        int length = String.valueOf(str).length();
        int length2 = strValueOf.length();
        String str2 = this.f47493b;
        StringBuilder sb2 = new StringBuilder(length + 42 + str2.length() + 7 + length2 + 1);
        sb2.append("OfflineAdAssets{advertiserName=");
        sb2.append(str);
        sb2.append(", imageUrl=");
        sb2.append(str2);
        sb2.append(", icon=");
        sb2.append(strValueOf);
        sb2.append("}");
        return sb2.toString();
    }
}
