package com.github.gzuliyujiang.imagepicker;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.hjq.permissions.Permission;
import java.io.File;
import java.io.IOException;
import p278d8.C13026c;
import za.C21123c;

/* JADX INFO: loaded from: classes3.dex */
public class CropImageActivity extends FragmentActivity implements View.OnClickListener, CropImageView.InterfaceC8505f, CropImageView.InterfaceC8504e {

    /* JADX INFO: renamed from: a */
    public CropImageView f41396a;

    /* JADX INFO: renamed from: b */
    public Uri f41397b;

    /* JADX INFO: renamed from: c */
    public CropImageOptions f41398c;

    /* JADX INFO: renamed from: D */
    private void m44797D() {
        startActivityForResult(C21123c.m98641a(this), 200);
    }

    /* JADX INFO: renamed from: A */
    public void m44798A(int i10) {
        this.f41396a.m44818k(i10);
    }

    /* JADX INFO: renamed from: B */
    public void m44799B(Uri uri, Exception exc, int i10) {
        setResult(exc == null ? -1 : 204, m44805z(uri, exc, i10));
        finish();
    }

    /* JADX INFO: renamed from: C */
    public void m44800C() {
        setResult(0);
        finish();
    }

    @Override // com.github.gzuliyujiang.imagepicker.CropImageView.InterfaceC8505f
    /* JADX INFO: renamed from: l */
    public void mo44801l(CropImageView cropImageView, Uri uri, Exception exc) {
        if (exc != null) {
            m44799B(null, exc, 1);
            return;
        }
        Rect rect = this.f41398c.initialCropWindowRectangle;
        if (rect != null) {
            this.f41396a.setCropRect(rect);
        }
        int i10 = this.f41398c.initialRotation;
        if (i10 > -1) {
            this.f41396a.setRotatedDegrees(i10);
        }
    }

    @Override // com.github.gzuliyujiang.imagepicker.CropImageView.InterfaceC8504e
    /* JADX INFO: renamed from: m */
    public void mo44802m(CropImageView cropImageView, CropImageView.C8501b c8501b) {
        m44799B(c8501b.getUri(), c8501b.getError(), c8501b.getSampleSize());
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, android.app.Activity
    @SuppressLint({"NewApi"})
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 200) {
            if (i11 == 0) {
                m44800C();
            }
            if (i11 == -1) {
                Uri uriM98647g = C21123c.m98647g(this, intent);
                this.f41397b = uriM98647g;
                if (C21123c.m98651k(this, uriM98647g)) {
                    requestPermissions(new String[]{Permission.READ_EXTERNAL_STORAGE}, 201);
                } else {
                    this.f41396a.setImageUriAsync(this.f41397b);
                }
            }
        }
    }

    @Override // p269d.ActivityC12919j, android.app.Activity
    /* JADX INFO: renamed from: onBackPressed */
    public void m63284t0() {
        super.m63284t0();
        m44800C();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R$id.crop_image_back) {
            m44800C();
        } else if (id2 == R$id.crop_image_rotate) {
            m44798A(this.f41398c.rotationDegrees);
        } else if (id2 == R$id.crop_image_done) {
            m44803x();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setStatusBarColor(-16777216);
        getWindow().setNavigationBarColor(-16777216);
        if (Build.VERSION.SDK_INT >= 28) {
            getWindow().setNavigationBarDividerColor(-16777216);
        }
        setContentView(R$layout.crop_image_activity);
        findViewById(R$id.crop_image_back).setOnClickListener(this);
        View viewFindViewById = findViewById(R$id.crop_image_rotate);
        viewFindViewById.setOnClickListener(this);
        findViewById(R$id.crop_image_done).setOnClickListener(this);
        this.f41396a = (CropImageView) findViewById(R$id.crop_image_content);
        Intent intent = getIntent();
        this.f41397b = (Uri) intent.getParcelableExtra("CROP_IMAGE_EXTRA_SOURCE");
        CropImageOptions cropImageOptions = (CropImageOptions) intent.getParcelableExtra("CROP_IMAGE_EXTRA_OPTIONS");
        this.f41398c = cropImageOptions;
        this.f41396a.setCropImageOptions(cropImageOptions);
        if (!this.f41398c.allowRotation) {
            viewFindViewById.setVisibility(8);
        }
        if (bundle == null) {
            Uri uri = this.f41397b;
            if (uri == null || uri.equals(Uri.EMPTY)) {
                if (C21123c.m98650j(this)) {
                    requestPermissions(new String[]{Permission.CAMERA}, 2011);
                    return;
                } else {
                    m44797D();
                    return;
                }
            }
            if (C21123c.m98651k(this, this.f41397b)) {
                requestPermissions(new String[]{Permission.READ_EXTERNAL_STORAGE}, 201);
            } else {
                this.f41396a.setImageUriAsync(this.f41397b);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        if (i10 != 201) {
            if (i10 == 2011) {
                m44797D();
                return;
            }
            return;
        }
        Uri uri = this.f41397b;
        if (uri == null || iArr.length <= 0 || iArr[0] != 0) {
            m44800C();
        } else {
            this.f41396a.setImageUriAsync(uri);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.f41396a.setOnSetImageUriCompleteListener(this);
        this.f41396a.setOnCropImageCompleteListener(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.f41396a.setOnSetImageUriCompleteListener(null);
        this.f41396a.setOnCropImageCompleteListener(null);
    }

    /* JADX INFO: renamed from: x */
    public void m44803x() {
        if (this.f41398c.noOutputImage) {
            m44799B(null, null, 1);
            return;
        }
        Uri uriM44804y = m44804y();
        CropImageView cropImageView = this.f41396a;
        CropImageOptions cropImageOptions = this.f41398c;
        cropImageView.m44819l(uriM44804y, cropImageOptions.outputCompressFormat, cropImageOptions.outputCompressQuality, cropImageOptions.outputRequestWidth, cropImageOptions.outputRequestHeight, cropImageOptions.outputRequestSizeOptions);
    }

    /* JADX INFO: renamed from: y */
    public Uri m44804y() {
        String str;
        Uri uri = this.f41398c.outputUri;
        if (!uri.equals(Uri.EMPTY)) {
            return uri;
        }
        try {
            Bitmap.CompressFormat compressFormat = this.f41398c.outputCompressFormat;
            if (compressFormat == Bitmap.CompressFormat.JPEG) {
                str = ".jpg";
            } else {
                str = compressFormat == Bitmap.CompressFormat.PNG ? ".png" : ".webp";
            }
            return Uri.fromFile(File.createTempFile("cropped", str, getCacheDir()));
        } catch (IOException e10) {
            C13026c.m70180a("Failed to create temp file for output image", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: z */
    public Intent m44805z(Uri uri, Exception exc, int i10) {
        ActivityResult activityResult = new ActivityResult(null, uri, exc, this.f41396a.getCropPoints(), this.f41396a.getCropRect(), this.f41396a.getRotatedDegrees(), i10);
        Intent intent = new Intent();
        intent.putExtra("CROP_IMAGE_EXTRA_RESULT", activityResult);
        return intent;
    }
}
