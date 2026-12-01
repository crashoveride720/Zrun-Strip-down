package p687vo;

/* JADX INFO: renamed from: vo.b */
/* JADX INFO: loaded from: classes5.dex */
public class C19603b extends C19601a {
    /* JADX INFO: renamed from: d */
    public static final boolean m93800d(char c10, char c11, boolean z10) {
        if (c10 == c11) {
            return true;
        }
        if (!z10) {
            return false;
        }
        char upperCase = Character.toUpperCase(c10);
        char upperCase2 = Character.toUpperCase(c11);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }
}
