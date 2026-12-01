package p789zl;

/* JADX INFO: renamed from: zl.h */
/* JADX INFO: loaded from: classes5.dex */
public class C21292h {

    /* JADX INFO: renamed from: a */
    public static String f103118a = "0123456789ABCDEF";

    /* JADX INFO: renamed from: b */
    public static String[] f103119b = {"0000", "0001", "0010", "0011", "0100", "0101", "0110", "0111", "1000", "1001", "1010", "1011", "1100", "1101", "1110", "1111"};

    /* JADX INFO: renamed from: a */
    public static String m99205a(byte[] bArr) {
        String strConcat = "";
        for (int i10 = 0; i10 < bArr.length; i10++) {
            strConcat = strConcat.concat(String.valueOf(f103118a.charAt((bArr[i10] & 240) >> 4)) + String.valueOf(f103118a.charAt(bArr[i10] & 15)));
        }
        return strConcat;
    }
}
