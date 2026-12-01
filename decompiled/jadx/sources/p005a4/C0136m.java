package p005a4;

import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: a4.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0136m extends AbstractC0132i {

    /* JADX INFO: renamed from: b */
    public final String f547b;

    /* JADX INFO: renamed from: c */
    public final byte[] f548c;

    public C0136m(String str, byte[] bArr) {
        super(PrivFrame.f41884ID);
        this.f547b = str;
        this.f548c = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0136m.class == obj.getClass()) {
            C0136m c0136m = (C0136m) obj;
            if (Objects.equals(this.f547b, c0136m.f547b) && Arrays.equals(this.f548c, c0136m.f548c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f547b;
        return ((527 + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f548c);
    }

    @Override // p005a4.AbstractC0132i
    public String toString() {
        return this.f537a + ": owner=" + this.f547b;
    }
}
