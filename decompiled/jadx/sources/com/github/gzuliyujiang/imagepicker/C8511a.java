package com.github.gzuliyujiang.imagepicker;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.fragment.app.Fragment;

/* JADX INFO: renamed from: com.github.gzuliyujiang.imagepicker.a */
/* JADX INFO: loaded from: classes3.dex */
public class C8511a {

    /* JADX INFO: renamed from: a */
    public final Uri f41476a;

    /* JADX INFO: renamed from: b */
    public final CropImageOptions f41477b = new CropImageOptions();

    public C8511a(Uri uri) {
        this.f41476a = uri;
    }

    /* JADX INFO: renamed from: a */
    public Intent m44849a(Context context) {
        this.f41477b.validate();
        Intent intent = new Intent(context, (Class<?>) CropImageActivity.class);
        intent.putExtra("CROP_IMAGE_EXTRA_SOURCE", this.f41476a);
        intent.putExtra("CROP_IMAGE_EXTRA_OPTIONS", this.f41477b);
        return intent;
    }

    /* JADX INFO: renamed from: b */
    public C8511a m44850b(int i10, int i11) {
        CropImageOptions cropImageOptions = this.f41477b;
        cropImageOptions.aspectRatioX = i10;
        cropImageOptions.aspectRatioY = i11;
        cropImageOptions.fixAspectRatio = true;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C8511a m44851c(boolean z10) {
        this.f41477b.autoZoomEnabled = z10;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C8511a m44852d(CropImageView.EnumC8502c enumC8502c) {
        this.f41477b.cropShape = enumC8502c;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C8511a m44853e(boolean z10) {
        this.f41477b.fixAspectRatio = z10;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C8511a m44854f(CropImageView.EnumC8503d enumC8503d) {
        this.f41477b.guidelines = enumC8503d;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C8511a m44855g(float f10) {
        this.f41477b.initialCropWindowPaddingRatio = f10;
        return this;
    }

    /* JADX INFO: renamed from: h */
    public C8511a m44856h(int i10) {
        this.f41477b.maxZoom = i10;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C8511a m44857i(int i10, int i11) {
        CropImageOptions cropImageOptions = this.f41477b;
        cropImageOptions.minCropWindowWidth = i10;
        cropImageOptions.minCropWindowHeight = i11;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public C8511a m44858j(boolean z10) {
        this.f41477b.multiTouchEnabled = z10;
        return this;
    }

    /* JADX INFO: renamed from: k */
    public C8511a m44859k(Bitmap.CompressFormat compressFormat) {
        this.f41477b.outputCompressFormat = compressFormat;
        return this;
    }

    /* JADX INFO: renamed from: l */
    public C8511a m44860l(int i10) {
        this.f41477b.outputCompressQuality = i10;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public C8511a m44861m(int i10, int i11) {
        return m44862n(i10, i11, CropImageView.EnumC8506g.RESIZE_INSIDE);
    }

    /* JADX INFO: renamed from: n */
    public C8511a m44862n(int i10, int i11, CropImageView.EnumC8506g enumC8506g) {
        CropImageOptions cropImageOptions = this.f41477b;
        cropImageOptions.outputRequestWidth = i10;
        cropImageOptions.outputRequestHeight = i11;
        cropImageOptions.outputRequestSizeOptions = enumC8506g;
        return this;
    }

    /* JADX INFO: renamed from: o */
    public C8511a m44863o(float f10) {
        this.f41477b.snapRadius = f10;
        return this;
    }

    /* JADX INFO: renamed from: p */
    public void m44864p(Activity activity) {
        this.f41477b.validate();
        activity.startActivityForResult(m44849a(activity), 203);
    }

    /* JADX INFO: renamed from: q */
    public void m44865q(Fragment fragment) {
        fragment.startActivityForResult(m44849a(fragment.requireActivity()), 203);
    }
}
