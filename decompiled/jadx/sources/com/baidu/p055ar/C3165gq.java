package com.baidu.p055ar;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.baidu.p055ar.arplay.core.renderer.TakePictureCallback;
import com.baidu.p055ar.arrender.IARRenderer;
import com.baidu.p055ar.photo.PhotoCallback;
import java.io.File;

/* JADX INFO: renamed from: com.baidu.ar.gq */
/* JADX INFO: loaded from: classes.dex */
public class C3165gq implements TakePictureCallback {

    /* JADX INFO: renamed from: vh */
    private String f15037vh;

    /* JADX INFO: renamed from: vi */
    private PhotoCallback f15038vi;

    /* JADX INFO: renamed from: a */
    public void m13889a(IARRenderer iARRenderer, String str, PhotoCallback photoCallback) {
        if (iARRenderer == null || TextUtils.isEmpty(str) || photoCallback == null) {
            return;
        }
        this.f15037vh = str;
        this.f15038vi = photoCallback;
        iARRenderer.getSnapShot(this);
    }

    @Override // com.baidu.p055ar.arplay.core.renderer.TakePictureCallback
    public void onPictureTake(boolean z10, Bitmap bitmap, long j10) throws Throwable {
        if (this.f15038vi == null || TextUtils.isEmpty(this.f15037vh)) {
            return;
        }
        C3271km.m14485f(new File(this.f15037vh));
        C3271km.m14475a(this.f15037vh, bitmap, 100);
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.f15038vi.onPictureTake(z10, this.f15037vh);
    }
}
