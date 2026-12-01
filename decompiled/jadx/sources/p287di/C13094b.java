package p287di;

import android.graphics.Bitmap;
import p732xg.C20165b;

/* JADX INFO: renamed from: di.b */
/* JADX INFO: loaded from: classes4.dex */
public class C13094b {
    /* JADX INFO: renamed from: a */
    public Bitmap m70433a(C20165b c20165b) {
        int iM95423l = c20165b.m95423l();
        int iM95420i = c20165b.m95420i();
        int[] iArr = new int[iM95423l * iM95420i];
        for (int i10 = 0; i10 < iM95420i; i10++) {
            int i11 = i10 * iM95423l;
            for (int i12 = 0; i12 < iM95423l; i12++) {
                iArr[i11 + i12] = c20165b.m95417f(i12, i10) ? -16777216 : -1;
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM95423l, iM95420i, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArr, 0, iM95423l, 0, 0, iM95423l, iM95420i);
        return bitmapCreateBitmap;
    }
}
