package com.baidu.platform.comapi.bmsdk.style;

import android.graphics.Bitmap;
import android.graphics.NinePatch;

/* JADX INFO: loaded from: classes3.dex */
public class BmBitmapResource extends BmDrawableResource {
    public BmBitmapResource(Bitmap bitmap) {
        super(56, nativeCreate());
        m40546a(bitmap, false);
    }

    /* JADX INFO: renamed from: a */
    private void m40546a(Bitmap bitmap, boolean z10) {
        C7597b c7597bM40572a;
        if (bitmap != null) {
            nativeSetBitmap(this.nativeInstance, bitmap, hashCode(), bitmap.hashCode(), z10);
            if (bitmap.getNinePatchChunk() == null || !NinePatch.isNinePatchChunk(bitmap.getNinePatchChunk()) || (c7597bM40572a = C7597b.m40572a(bitmap.getNinePatchChunk())) == null) {
                return;
            }
            int i10 = c7597bM40572a.f36663a[0];
            int width = bitmap.getWidth();
            int[] iArr = c7597bM40572a.f36663a;
            m40547a(c7597bM40572a.f36664b, c7597bM40572a.f36665c, new int[]{i10, width - iArr[1], iArr[2], bitmap.getHeight() - c7597bM40572a.f36663a[3]});
        }
    }

    private static native long nativeCreate();

    private static native boolean nativeSetBitmap(long j10, Bitmap bitmap, int i10, int i11, boolean z10);

    private static native boolean nativeSetFillArea(long j10, int i10, int i11, int i12, int i13);

    private static native boolean nativeSetScaleX(long j10, int[] iArr, int i10);

    private static native boolean nativeSetScaleY(long j10, int[] iArr, int i10);

    private BmBitmapResource() {
        super(56, nativeCreate());
    }

    /* JADX INFO: renamed from: a */
    private void m40547a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (iArr != null && iArr.length > 0) {
            nativeSetScaleX(this.nativeInstance, iArr, iArr.length);
        }
        if (iArr2 != null && iArr2.length > 0) {
            nativeSetScaleY(this.nativeInstance, iArr2, iArr2.length);
        }
        if (iArr3 == null || iArr3.length != 4) {
            return;
        }
        nativeSetFillArea(this.nativeInstance, iArr3[0], iArr3[1], iArr3[2], iArr3[3]);
    }
}
