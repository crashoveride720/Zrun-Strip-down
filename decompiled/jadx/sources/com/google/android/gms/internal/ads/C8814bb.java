package com.google.android.gms.internal.ads;

import com.zijun.voicelib.llm.LlmConfig;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.bb */
/* JADX INFO: loaded from: classes4.dex */
public final class C8814bb implements InterfaceC9486td {

    /* JADX INFO: renamed from: a */
    public final float f44377a;

    /* JADX INFO: renamed from: b */
    public final C8776ab f44378b;

    /* JADX INFO: renamed from: c */
    public final C8776ab f44379c;

    public C8814bb(float f10, C8776ab c8776ab, C8776ab c8776ab2) {
        this.f44377a = f10;
        this.f44378b = c8776ab;
        this.f44379c = c8776ab2;
    }

    /* JADX INFO: renamed from: b */
    public static C8814bb m46899b(float f10, int i10, int i11) {
        C8776ab c8776abM46141a = C8776ab.m46141a(i10);
        C8776ab c8776abM46141a2 = C8776ab.m46141a(i11);
        if (f10 <= LlmConfig.TEMPERATURE_MIN && c8776abM46141a == null && c8776abM46141a2 == null) {
            return null;
        }
        return new C8814bb(f10, c8776abM46141a, c8776abM46141a2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8814bb)) {
            return false;
        }
        C8814bb c8814bb = (C8814bb) obj;
        return Float.compare(this.f44377a, c8814bb.f44377a) == 0 && Objects.equals(this.f44378b, c8814bb.f44378b) && Objects.equals(this.f44379c, c8814bb.f44379c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.f44377a) * 31;
        C8776ab c8776ab = this.f44378b;
        int iHashCode2 = (iHashCode + (c8776ab != null ? c8776ab.hashCode() : 0)) * 31;
        C8776ab c8776ab2 = this.f44379c;
        return iHashCode2 + (c8776ab2 != null ? c8776ab2.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f44378b);
        String strValueOf2 = String.valueOf(this.f44379c);
        float f10 = this.f44377a;
        int length = String.valueOf(f10).length();
        StringBuilder sb2 = new StringBuilder(length + 37 + strValueOf.length() + 10 + strValueOf2.length());
        sb2.append("ReplayGain Xing/Info: peak=");
        sb2.append(f10);
        sb2.append(", field 1=");
        sb2.append(strValueOf);
        sb2.append(", field 2=");
        sb2.append(strValueOf2);
        return sb2.toString();
    }
}
