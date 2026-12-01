package p005a4;

import com.google.android.exoplayer2.metadata.id3.ChapterFrame;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: a4.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0126c extends AbstractC0132i {

    /* JADX INFO: renamed from: b */
    public final String f514b;

    /* JADX INFO: renamed from: c */
    public final int f515c;

    /* JADX INFO: renamed from: d */
    public final int f516d;

    /* JADX INFO: renamed from: e */
    public final long f517e;

    /* JADX INFO: renamed from: f */
    public final long f518f;

    /* JADX INFO: renamed from: g */
    public final AbstractC0132i[] f519g;

    public C0126c(String str, int i10, int i11, long j10, long j11, AbstractC0132i[] abstractC0132iArr) {
        super(ChapterFrame.f41877ID);
        this.f514b = str;
        this.f515c = i10;
        this.f516d = i11;
        this.f517e = j10;
        this.f518f = j11;
        this.f519g = abstractC0132iArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0126c.class == obj.getClass()) {
            C0126c c0126c = (C0126c) obj;
            if (this.f515c == c0126c.f515c && this.f516d == c0126c.f516d && this.f517e == c0126c.f517e && this.f518f == c0126c.f518f && Objects.equals(this.f514b, c0126c.f514b) && Arrays.equals(this.f519g, c0126c.f519g)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (((((((527 + this.f515c) * 31) + this.f516d) * 31) + ((int) this.f517e)) * 31) + ((int) this.f518f)) * 31;
        String str = this.f514b;
        return i10 + (str != null ? str.hashCode() : 0);
    }
}
