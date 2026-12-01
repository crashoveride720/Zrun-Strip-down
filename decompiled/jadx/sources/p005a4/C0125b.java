package p005a4;

import java.util.Arrays;

/* JADX INFO: renamed from: a4.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0125b extends AbstractC0132i {

    /* JADX INFO: renamed from: b */
    public final byte[] f513b;

    public C0125b(String str, byte[] bArr) {
        super(str);
        this.f513b = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0125b.class == obj.getClass()) {
            C0125b c0125b = (C0125b) obj;
            if (this.f537a.equals(c0125b.f537a) && Arrays.equals(this.f513b, c0125b.f513b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f537a.hashCode()) * 31) + Arrays.hashCode(this.f513b);
    }
}
