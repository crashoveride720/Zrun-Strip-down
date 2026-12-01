package p776z7;

/* JADX INFO: renamed from: z7.f */
/* JADX INFO: loaded from: classes.dex */
public class C21090f {
    /* JADX INFO: renamed from: a */
    public static byte m98510a(byte[] bArr, int i10) {
        try {
            return bArr[i10];
        } catch (Exception e10) {
            e10.printStackTrace();
            return (byte) -1;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m98511b(byte[] bArr, int i10, byte b10) {
        try {
            bArr[i10] = b10;
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m98512c(byte[] bArr, int i10, int i11) {
        try {
            bArr[i10] = (byte) (i11 >> 24);
            bArr[i10 + 1] = (byte) (i11 >> 16);
            bArr[i10 + 2] = (byte) (i11 >> 8);
            bArr[i10 + 3] = (byte) i11;
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }
}
