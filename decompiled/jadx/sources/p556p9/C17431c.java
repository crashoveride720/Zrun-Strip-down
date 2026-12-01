package p556p9;

/* JADX INFO: renamed from: p9.c */
/* JADX INFO: loaded from: classes3.dex */
public class C17431c {

    /* JADX INFO: renamed from: a */
    public static final char[] f88988a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: b */
    public static final char[] f88989b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a */
    public static char[] m85244a(byte[] bArr, char[] cArr) {
        if (bArr == null) {
            return null;
        }
        char[] cArr2 = new char[bArr.length << 1];
        int i10 = 0;
        for (byte b10 : bArr) {
            int i11 = i10 + 1;
            cArr2[i10] = cArr[(b10 & 240) >>> 4];
            i10 += 2;
            cArr2[i11] = cArr[b10 & 15];
        }
        return cArr2;
    }

    /* JADX INFO: renamed from: b */
    public static String m85245b(byte[] bArr) {
        return m85246c(bArr, true);
    }

    /* JADX INFO: renamed from: c */
    public static String m85246c(byte[] bArr, boolean z10) {
        return m85247d(bArr, z10 ? f88988a : f88989b);
    }

    /* JADX INFO: renamed from: d */
    public static String m85247d(byte[] bArr, char[] cArr) {
        return new String(m85244a(bArr, cArr));
    }

    /* JADX INFO: renamed from: e */
    public static String m85248e(byte[] bArr) {
        return m85249f(bArr, false);
    }

    /* JADX INFO: renamed from: f */
    public static String m85249f(byte[] bArr, boolean z10) {
        if (bArr == null || bArr.length < 1) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            if (hexString.length() == 1) {
                hexString = "0".concat(hexString);
            }
            sb2.append(hexString);
            if (z10) {
                sb2.append(" ");
            }
        }
        return sb2.toString().trim();
    }
}
