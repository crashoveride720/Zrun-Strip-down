package com.google.android.gms.internal.ads;

import android.os.IBinder;

/* JADX INFO: loaded from: classes4.dex */
public final class m34 extends o44 {

    /* JADX INFO: renamed from: a */
    public final IBinder f52404a;

    /* JADX INFO: renamed from: b */
    public final String f52405b;

    /* JADX INFO: renamed from: c */
    public final int f52406c;

    /* JADX INFO: renamed from: d */
    public final float f52407d;

    /* JADX INFO: renamed from: e */
    public final int f52408e;

    /* JADX INFO: renamed from: f */
    public final String f52409f;

    public /* synthetic */ m34(IBinder iBinder, String str, int i10, float f10, int i11, int i12, int i13, String str2, int i14, String str3, String str4, String str5, byte[] bArr) {
        this.f52404a = iBinder;
        this.f52405b = str;
        this.f52406c = i10;
        this.f52407d = f10;
        this.f52408e = i14;
        this.f52409f = str4;
    }

    @Override // com.google.android.gms.internal.ads.o44
    /* JADX INFO: renamed from: a */
    public final IBinder mo52614a() {
        return this.f52404a;
    }

    @Override // com.google.android.gms.internal.ads.o44
    /* JADX INFO: renamed from: b */
    public final String mo52615b() {
        return this.f52405b;
    }

    @Override // com.google.android.gms.internal.ads.o44
    /* JADX INFO: renamed from: c */
    public final int mo52616c() {
        return this.f52406c;
    }

    @Override // com.google.android.gms.internal.ads.o44
    /* JADX INFO: renamed from: d */
    public final float mo52617d() {
        return this.f52407d;
    }

    @Override // com.google.android.gms.internal.ads.o44
    /* JADX INFO: renamed from: e */
    public final int mo52618e() {
        return 0;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof o44) {
            o44 o44Var = (o44) obj;
            if (this.f52404a.equals(o44Var.mo52614a()) && ((str = this.f52405b) != null ? str.equals(o44Var.mo52615b()) : o44Var.mo52615b() == null) && this.f52406c == o44Var.mo52616c() && Float.floatToIntBits(this.f52407d) == Float.floatToIntBits(o44Var.mo52617d())) {
                o44Var.mo52618e();
                o44Var.mo52619f();
                o44Var.mo52620g();
                o44Var.mo52621h();
                if (this.f52408e == o44Var.mo52622i()) {
                    o44Var.mo52623j();
                    String str2 = this.f52409f;
                    if (str2 != null ? str2.equals(o44Var.mo52624k()) : o44Var.mo52624k() == null) {
                        o44Var.mo52625l();
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.o44
    /* JADX INFO: renamed from: f */
    public final int mo52619f() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.o44
    /* JADX INFO: renamed from: g */
    public final int mo52620g() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.o44
    /* JADX INFO: renamed from: h */
    public final String mo52621h() {
        return null;
    }

    public final int hashCode() {
        int iHashCode = this.f52404a.hashCode() ^ 1000003;
        String str = this.f52405b;
        int iHashCode2 = (((((iHashCode * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f52406c) * 1000003) ^ Float.floatToIntBits(this.f52407d);
        int i10 = this.f52408e;
        String str2 = this.f52409f;
        return ((((iHashCode2 * (-429739981)) ^ i10) * (-721379959)) ^ (str2 != null ? str2.hashCode() : 0)) * 1000003;
    }

    @Override // com.google.android.gms.internal.ads.o44
    /* JADX INFO: renamed from: i */
    public final int mo52622i() {
        return this.f52408e;
    }

    @Override // com.google.android.gms.internal.ads.o44
    /* JADX INFO: renamed from: j */
    public final String mo52623j() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.o44
    /* JADX INFO: renamed from: k */
    public final String mo52624k() {
        return this.f52409f;
    }

    @Override // com.google.android.gms.internal.ads.o44
    /* JADX INFO: renamed from: l */
    public final String mo52625l() {
        return null;
    }

    public final String toString() {
        String string = this.f52404a.toString();
        int length = string.length();
        String str = this.f52405b;
        int length2 = String.valueOf(str).length();
        int i10 = this.f52406c;
        int length3 = String.valueOf(i10).length();
        float f10 = this.f52407d;
        int length4 = String.valueOf(f10).length();
        int i11 = this.f52408e;
        int length5 = String.valueOf(i11).length();
        String str2 = this.f52409f;
        StringBuilder sb2 = new StringBuilder(length + 46 + length2 + 16 + length3 + 23 + length4 + 74 + length5 + 33 + String.valueOf(str2).length() + 30);
        sb2.append("OverlayDisplayShowRequest{windowToken=");
        sb2.append(string);
        sb2.append(", appId=");
        sb2.append(str);
        sb2.append(", layoutGravity=");
        sb2.append(i10);
        sb2.append(", layoutVerticalMargin=");
        sb2.append(f10);
        sb2.append(", displayMode=0, triggerMode=0, theme=0, sessionToken=null, windowWidthPx=");
        sb2.append(i11);
        sb2.append(", deeplinkUrl=null, adFieldEnifd=");
        sb2.append(str2);
        sb2.append(", thirdPartyAuthCallerId=null}");
        return sb2.toString();
    }
}
