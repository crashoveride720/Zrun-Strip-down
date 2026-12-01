package p456ld;

import android.util.Pair;
import java.util.Collections;
import java.util.List;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: renamed from: ld.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C15686e {

    /* JADX INFO: renamed from: a */
    public static final byte[] f83782a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b */
    public static final String[] f83783b = {"", "A", "B", "C"};

    /* JADX INFO: renamed from: a */
    public static String m80486a(int i10, int i11, int i12) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12));
    }

    /* JADX INFO: renamed from: b */
    public static List<byte[]> m80487b(boolean z10) {
        return Collections.singletonList(z10 ? new byte[]{1} : new byte[]{0});
    }

    /* JADX INFO: renamed from: c */
    public static String m80488c(int i10, boolean z10, int i11, int i12, int[] iArr, int i13) {
        StringBuilder sb2 = new StringBuilder(C15703m0.m80666z("hvc1.%s%d.%X.%c%d", f83783b[i10], Integer.valueOf(i11), Integer.valueOf(i12), Character.valueOf(z10 ? 'H' : Matrix.MATRIX_TYPE_RANDOM_LT), Integer.valueOf(i13)));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i14 = 0; i14 < length; i14++) {
            sb2.append(String.format(".%02X", Integer.valueOf(iArr[i14])));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m80489d(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = f83782a;
        byte[] bArr3 = new byte[bArr2.length + i11];
        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
        System.arraycopy(bArr, i10, bArr3, bArr2.length, i11);
        return bArr3;
    }

    /* JADX INFO: renamed from: e */
    public static Pair<Integer, Integer> m80490e(byte[] bArr) {
        C15681b0 c15681b0 = new C15681b0(bArr);
        c15681b0.m80434P(9);
        int iM80422D = c15681b0.m80422D();
        c15681b0.m80434P(20);
        return Pair.create(Integer.valueOf(c15681b0.m80426H()), Integer.valueOf(iM80422D));
    }

    /* JADX INFO: renamed from: f */
    public static boolean m80491f(List<byte[]> list) {
        return list.size() == 1 && list.get(0).length == 1 && list.get(0)[0] == 1;
    }
}
