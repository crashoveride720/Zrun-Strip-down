package p425k0;

import java.util.ArrayList;

/* JADX INFO: renamed from: k0.z0 */
/* JADX INFO: loaded from: classes.dex */
public class C15174z0 {
    /* JADX INFO: renamed from: a */
    public static String m78321a(int i10) {
        ArrayList arrayList = new ArrayList();
        if ((i10 & 4) != 0) {
            arrayList.add("IMAGE_CAPTURE");
        }
        if ((i10 & 1) != 0) {
            arrayList.add("PREVIEW");
        }
        if ((i10 & 2) != 0) {
            arrayList.add("VIDEO_CAPTURE");
        }
        return String.join("|", arrayList);
    }

    /* JADX INFO: renamed from: b */
    public static int m78322b(int i10) {
        int i11 = 0;
        while (i10 != 0) {
            i11 += i10 & 1;
            i10 >>= 1;
        }
        return i11;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m78323c(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}
