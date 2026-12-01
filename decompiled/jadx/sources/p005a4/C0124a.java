package p005a4;

import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import java.util.Arrays;
import java.util.Objects;
import p567q2.C17592y;

/* JADX INFO: renamed from: a4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0124a extends AbstractC0132i {

    /* JADX INFO: renamed from: b */
    public final String f509b;

    /* JADX INFO: renamed from: c */
    public final String f510c;

    /* JADX INFO: renamed from: d */
    public final int f511d;

    /* JADX INFO: renamed from: e */
    public final byte[] f512e;

    public C0124a(String str, String str2, int i10, byte[] bArr) {
        super(ApicFrame.f41876ID);
        this.f509b = str;
        this.f510c = str2;
        this.f511d = i10;
        this.f512e = bArr;
    }

    @Override // p567q2.C17593z.a
    /* JADX INFO: renamed from: a */
    public void mo660a(C17592y.b bVar) {
        bVar.m85947K(this.f512e, this.f511d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0124a.class == obj.getClass()) {
            C0124a c0124a = (C0124a) obj;
            if (this.f511d == c0124a.f511d && Objects.equals(this.f509b, c0124a.f509b) && Objects.equals(this.f510c, c0124a.f510c) && Arrays.equals(this.f512e, c0124a.f512e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (527 + this.f511d) * 31;
        String str = this.f509b;
        int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f510c;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f512e);
    }

    @Override // p005a4.AbstractC0132i
    public String toString() {
        return this.f537a + ": mimeType=" + this.f509b + ", description=" + this.f510c;
    }
}
