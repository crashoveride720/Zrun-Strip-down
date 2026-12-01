package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.q9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9370q9 extends C9594w9 {

    /* JADX INFO: renamed from: b */
    public final String f54870b;

    /* JADX INFO: renamed from: c */
    public final String f54871c;

    /* JADX INFO: renamed from: d */
    public final String f54872d;

    public C9370q9(String str, String str2, String str3) {
        super(CommentFrame.f41879ID);
        this.f54870b = str;
        this.f54871c = str2;
        this.f54872d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9370q9.class == obj.getClass()) {
            C9370q9 c9370q9 = (C9370q9) obj;
            if (Objects.equals(this.f54871c, c9370q9.f54871c) && Objects.equals(this.f54870b, c9370q9.f54870b) && Objects.equals(this.f54872d, c9370q9.f54872d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((this.f54870b.hashCode() + 527) * 31) + this.f54871c.hashCode();
        String str = this.f54872d;
        return (iHashCode * 31) + (str != null ? str.hashCode() : 0);
    }

    @Override // com.google.android.gms.internal.ads.C9594w9
    public final String toString() {
        String str = this.f58970a;
        int length = String.valueOf(str).length();
        String str2 = this.f54872d;
        int length2 = String.valueOf(str2).length();
        String str3 = this.f54870b;
        int length3 = length + 11 + str3.length();
        String str4 = this.f54871c;
        StringBuilder sb2 = new StringBuilder(length3 + 14 + str4.length() + 7 + length2);
        sb2.append(str);
        sb2.append(": language=");
        sb2.append(str3);
        sb2.append(", description=");
        sb2.append(str4);
        sb2.append(", text=");
        sb2.append(str2);
        return sb2.toString();
    }
}
