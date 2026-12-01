package com.baidu.navisdk.comapi.digital;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.digital.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4552a {

    /* JADX INFO: renamed from: a */
    private String f21806a;

    /* JADX INFO: renamed from: b */
    private String f21807b;

    /* JADX INFO: renamed from: c */
    private int f21808c;

    /* JADX INFO: renamed from: d */
    private String f21809d;

    /* JADX INFO: renamed from: e */
    private String f21810e;

    /* JADX INFO: renamed from: f */
    private String f21811f;

    /* JADX INFO: renamed from: g */
    private String f21812g;

    public /* synthetic */ C4552a(String str, String str2, int i10, String str3, String str4, String str5, String str6, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? "" : str3, (i11 & 16) != 0 ? "" : str4, (i11 & 32) != 0 ? "" : str5, (i11 & 64) != 0 ? "" : str6);
    }

    /* JADX INFO: renamed from: a */
    public final String m20174a() {
        return this.f21806a;
    }

    /* JADX INFO: renamed from: b */
    public final String m20175b() {
        return this.f21811f;
    }

    /* JADX INFO: renamed from: c */
    public final String m20176c() {
        return this.f21812g;
    }

    /* JADX INFO: renamed from: d */
    public final String m20177d() {
        return this.f21807b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4552a)) {
            return false;
        }
        C4552a c4552a = (C4552a) obj;
        return C15526s.m79938b(this.f21806a, c4552a.f21806a) && C15526s.m79938b(this.f21807b, c4552a.f21807b) && this.f21808c == c4552a.f21808c && C15526s.m79938b(this.f21809d, c4552a.f21809d) && C15526s.m79938b(this.f21810e, c4552a.f21810e) && C15526s.m79938b(this.f21811f, c4552a.f21811f) && C15526s.m79938b(this.f21812g, c4552a.f21812g);
    }

    public int hashCode() {
        String str = this.f21806a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f21807b;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.f21808c)) * 31;
        String str3 = this.f21809d;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f21810e;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f21811f;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f21812g;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "BNDigitalAppearanceInfo(mAppearanceID=" + this.f21806a + ", mVoiceId=" + this.f21807b + ", mSize=" + this.f21808c + ", mGender=" + this.f21809d + ", mImageUrl=" + this.f21810e + ", mName=" + this.f21811f + ", mType=" + this.f21812g + ')';
    }

    public C4552a(String str, String str2, int i10, String str3, String str4, String str5, String str6) {
        this.f21806a = str;
        this.f21807b = str2;
        this.f21808c = i10;
        this.f21809d = str3;
        this.f21810e = str4;
        this.f21811f = str5;
        this.f21812g = str6;
    }

    public C4552a() {
        this(null, null, 0, null, null, null, null, 127, null);
    }
}
