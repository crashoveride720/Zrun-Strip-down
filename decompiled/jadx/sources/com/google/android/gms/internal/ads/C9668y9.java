package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.y9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9668y9 extends C9594w9 {

    /* JADX INFO: renamed from: b */
    public final String f60159b;

    /* JADX INFO: renamed from: c */
    public final String f60160c;

    /* JADX INFO: renamed from: d */
    public final String f60161d;

    public C9668y9(String str, String str2, String str3) {
        super(InternalFrame.f41882ID);
        this.f60159b = str;
        this.f60160c = str2;
        this.f60161d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9668y9.class == obj.getClass()) {
            C9668y9 c9668y9 = (C9668y9) obj;
            if (Objects.equals(this.f60160c, c9668y9.f60160c) && Objects.equals(this.f60159b, c9668y9.f60159b) && Objects.equals(this.f60161d, c9668y9.f60161d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f60159b.hashCode() + 527) * 31) + this.f60160c.hashCode()) * 31) + this.f60161d.hashCode();
    }

    @Override // com.google.android.gms.internal.ads.C9594w9
    public final String toString() {
        String str = this.f58970a;
        int length = String.valueOf(str).length();
        String str2 = this.f60159b;
        int length2 = length + 9 + str2.length();
        String str3 = this.f60160c;
        StringBuilder sb2 = new StringBuilder(length2 + 14 + str3.length());
        sb2.append(str);
        sb2.append(": domain=");
        sb2.append(str2);
        sb2.append(", description=");
        sb2.append(str3);
        return sb2.toString();
    }
}
