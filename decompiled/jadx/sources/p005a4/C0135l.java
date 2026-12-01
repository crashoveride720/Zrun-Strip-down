package p005a4;

import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import java.util.Arrays;

/* JADX INFO: renamed from: a4.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0135l extends AbstractC0132i {

    /* JADX INFO: renamed from: b */
    public final int f542b;

    /* JADX INFO: renamed from: c */
    public final int f543c;

    /* JADX INFO: renamed from: d */
    public final int f544d;

    /* JADX INFO: renamed from: e */
    public final int[] f545e;

    /* JADX INFO: renamed from: f */
    public final int[] f546f;

    public C0135l(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        super(MlltFrame.f41883ID);
        this.f542b = i10;
        this.f543c = i11;
        this.f544d = i12;
        this.f545e = iArr;
        this.f546f = iArr2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0135l.class == obj.getClass()) {
            C0135l c0135l = (C0135l) obj;
            if (this.f542b == c0135l.f542b && this.f543c == c0135l.f543c && this.f544d == c0135l.f544d && Arrays.equals(this.f545e, c0135l.f545e) && Arrays.equals(this.f546f, c0135l.f546f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.f542b) * 31) + this.f543c) * 31) + this.f544d) * 31) + Arrays.hashCode(this.f545e)) * 31) + Arrays.hashCode(this.f546f);
    }
}
