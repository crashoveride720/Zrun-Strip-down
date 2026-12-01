package p005a4;

import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import java.util.Objects;

/* JADX INFO: renamed from: a4.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0134k extends AbstractC0132i {

    /* JADX INFO: renamed from: b */
    public final String f539b;

    /* JADX INFO: renamed from: c */
    public final String f540c;

    /* JADX INFO: renamed from: d */
    public final String f541d;

    public C0134k(String str, String str2, String str3) {
        super(InternalFrame.f41882ID);
        this.f539b = str;
        this.f540c = str2;
        this.f541d = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0134k.class == obj.getClass()) {
            C0134k c0134k = (C0134k) obj;
            if (Objects.equals(this.f540c, c0134k.f540c) && Objects.equals(this.f539b, c0134k.f539b) && Objects.equals(this.f541d, c0134k.f541d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f539b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f540c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f541d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p005a4.AbstractC0132i
    public String toString() {
        return this.f537a + ": domain=" + this.f539b + ", description=" + this.f540c;
    }
}
