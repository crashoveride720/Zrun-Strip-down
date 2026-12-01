package kg;

import com.artillery.ctc.uitls.MemoryConstants;

/* JADX INFO: renamed from: kg.v */
/* JADX INFO: loaded from: classes4.dex */
public final class C15399v {
    /* JADX INFO: renamed from: a */
    public static int m79690a(int i10, double d10) {
        int iMax = Math.max(i10, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax <= ((int) (d10 * ((double) iHighestOneBit)))) {
            return iHighestOneBit;
        }
        int i11 = iHighestOneBit << 1;
        return i11 > 0 ? i11 : MemoryConstants.f12967GB;
    }

    /* JADX INFO: renamed from: b */
    public static int m79691b(int i10) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i10) * (-862048943)), 15)) * 461845907);
    }

    /* JADX INFO: renamed from: c */
    public static int m79692c(Object obj) {
        return m79691b(obj == null ? 0 : obj.hashCode());
    }
}
