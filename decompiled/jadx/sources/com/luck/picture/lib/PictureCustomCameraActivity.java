package com.luck.picture.lib;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.camera.view.CameraView;
import androidx.lifecycle.LifecycleOwner;
import bj.C1608b;
import com.hjq.permissions.Permission;
import com.luck.picture.lib.camera.view.CaptureLayout;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.yalantis.ucrop.R$string;
import java.io.File;
import java.lang.ref.WeakReference;
import ki.C15419g;
import li.InterfaceC15737a;
import li.InterfaceC15739c;
import li.InterfaceC15740d;
import p520oi.C16867a;
import p582qi.DialogC17700b;
import p608ri.InterfaceC18148b;
import p786zi.C21254a;

/* JADX INFO: loaded from: classes2.dex */
public class PictureCustomCameraActivity extends PictureSelectorCameraEmptyActivity {

    /* JADX INFO: renamed from: o */
    public static final String f65909o = "PictureCustomCameraActivity";

    /* JADX INFO: renamed from: m */
    public C15419g f65910m;

    /* JADX INFO: renamed from: n */
    public boolean f65911n;

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureCustomCameraActivity$a */
    public class C11576a implements InterfaceC15737a {
        public C11576a() {
        }

        @Override // li.InterfaceC15737a
        /* JADX INFO: renamed from: a */
        public void mo63288a(int i10, String str, Throwable th2) {
            Log.i(PictureCustomCameraActivity.f65909o, "onError: " + str);
        }

        @Override // li.InterfaceC15737a
        /* JADX INFO: renamed from: b */
        public void mo63289b(File file) {
            PictureCustomCameraActivity.this.f76505a.cameraMimeType = C16867a.m84275s();
            Intent intent = new Intent();
            intent.putExtra("mediaPath", file.getAbsolutePath());
            intent.putExtra("PictureSelectorConfig", PictureCustomCameraActivity.this.f76505a);
            PictureCustomCameraActivity pictureCustomCameraActivity = PictureCustomCameraActivity.this;
            if (pictureCustomCameraActivity.f76505a.camera) {
                pictureCustomCameraActivity.m63466h0(intent);
            } else {
                pictureCustomCameraActivity.setResult(-1, intent);
                PictureCustomCameraActivity.this.m63284t0();
            }
        }

        @Override // li.InterfaceC15737a
        /* JADX INFO: renamed from: c */
        public void mo63290c(File file) {
            PictureCustomCameraActivity.this.f76505a.cameraMimeType = C16867a.m84273q();
            Intent intent = new Intent();
            intent.putExtra("mediaPath", file.getAbsolutePath());
            intent.putExtra("PictureSelectorConfig", PictureCustomCameraActivity.this.f76505a);
            PictureCustomCameraActivity pictureCustomCameraActivity = PictureCustomCameraActivity.this;
            if (pictureCustomCameraActivity.f76505a.camera) {
                pictureCustomCameraActivity.m63466h0(intent);
            } else {
                pictureCustomCameraActivity.setResult(-1, intent);
                PictureCustomCameraActivity.this.m63284t0();
            }
        }
    }

    @Override // fi.AbstractActivityC13690c, android.app.Activity
    public boolean isImmersive() {
        return false;
    }

    @Override // com.luck.picture.lib.PictureSelectorCameraEmptyActivity, p269d.ActivityC12919j, android.app.Activity
    /* JADX INFO: renamed from: onBackPressed, reason: merged with bridge method [inline-methods] */
    public void m63284t0() {
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        if (pictureSelectionConfig != null && pictureSelectionConfig.camera) {
            C1608b c1608b = PictureSelectionConfig.uiStyle;
        }
        m73035E();
    }

    @Override // com.luck.picture.lib.PictureSelectorCameraEmptyActivity, fi.AbstractActivityC13690c, androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) {
        getWindow().setFlags(1024, 1024);
        getWindow().setFlags(67108864, 67108864);
        getWindow().setFlags(134217728, 134217728);
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            getWindow().setAttributes(attributes);
        }
        getWindow().addFlags(128);
        super.onCreate(bundle);
        if (C21254a.m99093a(this, Permission.CAMERA)) {
            m63281q0();
        } else {
            C21254a.m99096d(this, new String[]{Permission.CAMERA}, 2);
        }
    }

    @Override // com.luck.picture.lib.PictureSelectorCameraEmptyActivity, fi.AbstractActivityC13690c, androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        if (i10 != 2) {
            return;
        }
        if (iArr.length <= 0 || iArr[0] != 0) {
            m63287w0(true, getString(R$string.picture_camera));
        } else {
            m63281q0();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f65911n) {
            if (C21254a.m99093a(this, Permission.CAMERA)) {
                m63281q0();
            } else {
                m63287w0(false, getString(R$string.picture_camera));
            }
            this.f65911n = false;
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final void m63281q0() {
        if (this.f65910m == null) {
            C15419g c15419g = new C15419g(m73037G());
            this.f65910m = c15419g;
            setContentView(c15419g);
            m63282r0();
        }
    }

    /* JADX INFO: renamed from: r0 */
    public void m63282r0() {
        this.f65910m.setPictureSelectionConfig(this.f76505a);
        this.f65910m.setBindToLifecycle((LifecycleOwner) new WeakReference(this).get());
        int i10 = this.f76505a.recordVideoSecond;
        if (i10 > 0) {
            this.f65910m.setRecordVideoMaxTime(i10);
        }
        int i11 = this.f76505a.recordVideoMinSecond;
        if (i11 > 0) {
            this.f65910m.setRecordVideoMinTime(i11);
        }
        CameraView cameraView = this.f65910m.getCameraView();
        if (cameraView != null && this.f76505a.isCameraAroundState) {
            cameraView.toggleCamera();
        }
        CaptureLayout captureLayout = this.f65910m.getCaptureLayout();
        if (captureLayout != null) {
            captureLayout.setButtonFeatures(this.f76505a.buttonFeatures);
        }
        this.f65910m.setImageCallbackListener(new InterfaceC15740d() { // from class: fi.g
            @Override // li.InterfaceC15740d
            /* JADX INFO: renamed from: a */
            public final void mo73060a(File file, ImageView imageView) {
                this.f76533a.m63283s0(file, imageView);
            }
        });
        this.f65910m.setCameraListener(new C11576a());
        this.f65910m.setOnClickListener(new InterfaceC15739c() { // from class: fi.h
            @Override // li.InterfaceC15739c
            public final void onClick() {
                this.f76536a.m63284t0();
            }
        });
    }

    /* JADX INFO: renamed from: s0 */
    public final /* synthetic */ void m63283s0(File file, ImageView imageView) {
        InterfaceC18148b interfaceC18148b;
        if (this.f76505a == null || (interfaceC18148b = PictureSelectionConfig.imageEngine) == null || file == null) {
            return;
        }
        interfaceC18148b.mo1261c(m73037G(), file.getAbsolutePath(), imageView);
    }

    /* JADX INFO: renamed from: u0 */
    public final /* synthetic */ void m63285u0(DialogC17700b dialogC17700b, View view) {
        if (!isFinishing()) {
            dialogC17700b.dismiss();
        }
        C1608b c1608b = PictureSelectionConfig.uiStyle;
        m73035E();
    }

    /* JADX INFO: renamed from: v0 */
    public final /* synthetic */ void m63286v0(DialogC17700b dialogC17700b, View view) {
        if (!isFinishing()) {
            dialogC17700b.dismiss();
        }
        C21254a.m99095c(m73037G());
        this.f65911n = true;
    }

    /* JADX INFO: renamed from: w0 */
    public void m63287w0(boolean z10, String str) {
        if (isFinishing()) {
            return;
        }
        final DialogC17700b dialogC17700b = new DialogC17700b(m73037G(), R$layout.picture_wind_base_dialog);
        dialogC17700b.setCancelable(false);
        dialogC17700b.setCanceledOnTouchOutside(false);
        Button button = (Button) dialogC17700b.findViewById(R$id.btn_cancel);
        Button button2 = (Button) dialogC17700b.findViewById(R$id.btn_commit);
        button2.setText(getString(R$string.picture_go_setting));
        TextView textView = (TextView) dialogC17700b.findViewById(R$id.tvTitle);
        TextView textView2 = (TextView) dialogC17700b.findViewById(R$id.tv_content);
        textView.setText(getString(R$string.picture_prompt));
        textView2.setText(str);
        button.setOnClickListener(new View.OnClickListener() { // from class: fi.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f76526a.m63285u0(dialogC17700b, view);
            }
        });
        button2.setOnClickListener(new View.OnClickListener() { // from class: fi.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f76530a.m63286v0(dialogC17700b, view);
            }
        });
        dialogC17700b.show();
    }
}
