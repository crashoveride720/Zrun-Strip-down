package p005a4;

import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: a4.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0129f extends AbstractC0132i {

    /* JADX INFO: renamed from: b */
    public final String f528b;

    /* JADX INFO: renamed from: c */
    public final String f529c;

    /* JADX INFO: renamed from: d */
    public final String f530d;

    /* JADX INFO: renamed from: e */
    public final byte[] f531e;

    public C0129f(String str, String str2, String str3, byte[] bArr) {
        super(GeobFrame.f41880ID);
        this.f528b = str;
        this.f529c = str2;
        this.f530d = str3;
        this.f531e = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0129f.class == obj.getClass()) {
            C0129f c0129f = (C0129f) obj;
            if (Objects.equals(this.f528b, c0129f.f528b) && Objects.equals(this.f529c, c0129f.f529c) && Objects.equals(this.f530d, c0129f.f530d) && Arrays.equals(this.f531e, c0129f.f531e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f528b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f529c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f530d;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.f531e);
    }

    @Override // p005a4.AbstractC0132i
    public String toString() {
        return this.f537a + ": mimeType=" + this.f528b + ", filename=" + this.f529c + ", description=" + this.f530d;
    }
}
