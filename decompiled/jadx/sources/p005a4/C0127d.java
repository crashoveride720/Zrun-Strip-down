package p005a4;

import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: a4.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0127d extends AbstractC0132i {

    /* JADX INFO: renamed from: b */
    public final String f520b;

    /* JADX INFO: renamed from: c */
    public final boolean f521c;

    /* JADX INFO: renamed from: d */
    public final boolean f522d;

    /* JADX INFO: renamed from: e */
    public final String[] f523e;

    /* JADX INFO: renamed from: f */
    public final AbstractC0132i[] f524f;

    public C0127d(String str, boolean z10, boolean z11, String[] strArr, AbstractC0132i[] abstractC0132iArr) {
        super(ChapterTocFrame.f41878ID);
        this.f520b = str;
        this.f521c = z10;
        this.f522d = z11;
        this.f523e = strArr;
        this.f524f = abstractC0132iArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0127d.class == obj.getClass()) {
            C0127d c0127d = (C0127d) obj;
            if (this.f521c == c0127d.f521c && this.f522d == c0127d.f522d && Objects.equals(this.f520b, c0127d.f520b) && Arrays.equals(this.f523e, c0127d.f523e) && Arrays.equals(this.f524f, c0127d.f524f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = (((527 + (this.f521c ? 1 : 0)) * 31) + (this.f522d ? 1 : 0)) * 31;
        String str = this.f520b;
        return i10 + (str != null ? str.hashCode() : 0);
    }
}
