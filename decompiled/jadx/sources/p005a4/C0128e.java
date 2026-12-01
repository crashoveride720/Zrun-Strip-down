package p005a4;

import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import java.util.Objects;

/* JADX INFO: renamed from: a4.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0128e extends AbstractC0132i {

    /* JADX INFO: renamed from: b */
    public final String f525b;

    /* JADX INFO: renamed from: c */
    public final String f526c;

    /* JADX INFO: renamed from: d */
    public final String f527d;

    public C0128e(String str, String str2, String str3) {
        super(CommentFrame.f41879ID);
        this.f525b = str;
        this.f526c = str2;
        this.f527d = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0128e.class == obj.getClass()) {
            C0128e c0128e = (C0128e) obj;
            if (Objects.equals(this.f526c, c0128e.f526c) && Objects.equals(this.f525b, c0128e.f525b) && Objects.equals(this.f527d, c0128e.f527d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f525b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f526c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f527d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p005a4.AbstractC0132i
    public String toString() {
        return this.f537a + ": language=" + this.f525b + ", description=" + this.f526c + ", text=" + this.f527d;
    }
}
