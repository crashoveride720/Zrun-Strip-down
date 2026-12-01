package ki;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.camera.core.ImageCapture;
import androidx.camera.view.CameraView;
import androidx.camera.view.video.OnVideoSavedCallback;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.InterfaceC1043n;
import androidx.lifecycle.LifecycleOwner;
import com.hjq.permissions.Permission;
import com.luck.picture.lib.C11592a;
import com.luck.picture.lib.R$color;
import com.luck.picture.lib.R$drawable;
import com.luck.picture.lib.R$id;
import com.luck.picture.lib.R$layout;
import com.luck.picture.lib.camera.view.CaptureLayout;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.yalantis.ucrop.R$string;
import dj.C13115a;
import dj.C13119e;
import dj.C13122h;
import dj.C13123i;
import dj.C13126l;
import dj.C13127m;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import li.InterfaceC15737a;
import li.InterfaceC15738b;
import li.InterfaceC15739c;
import li.InterfaceC15740d;
import li.InterfaceC15741e;
import p050cj.C2199a;
import p402j1.C14715a;
import p520oi.C16867a;
import p742y.C20355x0;

/* JADX INFO: renamed from: ki.g */
/* JADX INFO: loaded from: classes2.dex */
public class C15419g extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public int f83151a;

    /* JADX INFO: renamed from: b */
    public PictureSelectionConfig f83152b;

    /* JADX INFO: renamed from: c */
    public InterfaceC15737a f83153c;

    /* JADX INFO: renamed from: d */
    public InterfaceC15739c f83154d;

    /* JADX INFO: renamed from: e */
    public InterfaceC15740d f83155e;

    /* JADX INFO: renamed from: f */
    public CameraView f83156f;

    /* JADX INFO: renamed from: g */
    public ImageView f83157g;

    /* JADX INFO: renamed from: h */
    public ImageView f83158h;

    /* JADX INFO: renamed from: i */
    public ImageView f83159i;

    /* JADX INFO: renamed from: j */
    public CaptureLayout f83160j;

    /* JADX INFO: renamed from: k */
    public MediaPlayer f83161k;

    /* JADX INFO: renamed from: l */
    public TextureView f83162l;

    /* JADX INFO: renamed from: m */
    public long f83163m;

    /* JADX INFO: renamed from: n */
    public File f83164n;

    /* JADX INFO: renamed from: o */
    public File f83165o;

    /* JADX INFO: renamed from: p */
    public TextureView.SurfaceTextureListener f83166p;

    /* JADX INFO: renamed from: ki.g$a */
    public class a implements InterfaceC15738b {

        /* JADX INFO: renamed from: ki.g$a$a, reason: collision with other inner class name */
        public class C21740a implements OnVideoSavedCallback {
            public C21740a() {
            }
        }

        public a() {
        }

        @Override // li.InterfaceC15738b
        /* JADX INFO: renamed from: a */
        public void mo63502a(float f10) {
        }

        @Override // li.InterfaceC15738b
        /* JADX INFO: renamed from: b */
        public void mo63503b(long j10) {
            C15419g.this.f83163m = j10;
            C15419g.this.f83158h.setVisibility(0);
            C15419g.this.f83159i.setVisibility(0);
            C15419g.this.f83160j.m63499r();
            C15419g.this.f83160j.setTextWithAnimation(C15419g.this.getContext().getString(R$string.picture_recording_time_is_short));
            C15419g.this.f83156f.stopRecording();
        }

        @Override // li.InterfaceC15738b
        /* JADX INFO: renamed from: c */
        public void mo63504c() {
            C15419g.this.f83158h.setVisibility(4);
            C15419g.this.f83159i.setVisibility(4);
            C15419g.this.f83156f.setCaptureMode(CameraView.CaptureMode.VIDEO);
            C15419g c15419g = C15419g.this;
            c15419g.f83164n = c15419g.m79811w();
            C15419g.this.f83156f.startRecording(C15419g.this.f83164n, C14715a.m76426g(C15419g.this.getContext()), new C21740a());
        }

        @Override // li.InterfaceC15738b
        /* JADX INFO: renamed from: d */
        public void mo63505d() {
            if (C15419g.this.f83153c != null) {
                C15419g.this.f83153c.mo63288a(0, "An unknown error", null);
            }
        }

        @Override // li.InterfaceC15738b
        /* JADX INFO: renamed from: e */
        public void mo63506e(long j10) {
            C15419g.this.f83163m = j10;
            C15419g.this.f83156f.stopRecording();
        }

        @Override // li.InterfaceC15738b
        /* JADX INFO: renamed from: f */
        public void mo63507f() {
            C15419g.this.f83158h.setVisibility(4);
            C15419g.this.f83159i.setVisibility(4);
            C15419g.this.f83156f.setCaptureMode(CameraView.CaptureMode.IMAGE);
            File fileM79810v = C15419g.this.m79810v();
            if (fileM79810v == null) {
                return;
            }
            C15419g.this.f83165o = fileM79810v;
            C15419g.this.f83156f.takePicture(new ImageCapture.OutputFileOptions.C0654a(C15419g.this.f83165o).m3047a(), C14715a.m76426g(C15419g.this.getContext()), new d(C15419g.this.getContext(), C15419g.this.f83152b, fileM79810v, C15419g.this.f83157g, C15419g.this.f83160j, C15419g.this.f83155e, C15419g.this.f83153c));
        }
    }

    /* JADX INFO: renamed from: ki.g$b */
    public class b implements InterfaceC15741e {
        public b() {
        }

        @Override // li.InterfaceC15741e
        /* JADX INFO: renamed from: a */
        public void mo79815a() {
            CameraView.CaptureMode captureMode = C15419g.this.f83156f.getCaptureMode();
            CameraView.CaptureMode captureMode2 = CameraView.CaptureMode.VIDEO;
            C15419g c15419g = C15419g.this;
            if (captureMode == captureMode2) {
                if (c15419g.f83164n == null) {
                    return;
                }
                C15419g.this.m79809G();
                if (C15419g.this.f83153c == null && C15419g.this.f83164n.exists()) {
                    return;
                }
                C15419g.this.f83153c.mo63289b(C15419g.this.f83164n);
                return;
            }
            if (c15419g.f83165o == null || !C15419g.this.f83165o.exists()) {
                return;
            }
            C15419g.this.f83157g.setVisibility(4);
            if (C15419g.this.f83153c != null) {
                C15419g.this.f83153c.mo63290c(C15419g.this.f83165o);
            }
        }

        @Override // li.InterfaceC15741e
        public void cancel() {
            C15419g.this.m79809G();
            C15419g.this.m79806D();
        }
    }

    /* JADX INFO: renamed from: ki.g$c */
    public class c implements TextureView.SurfaceTextureListener {
        public c() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            C15419g c15419g = C15419g.this;
            c15419g.m79808F(c15419g.f83164n);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    /* JADX INFO: renamed from: ki.g$d */
    public static class d implements ImageCapture.OnImageSavedCallback {

        /* JADX INFO: renamed from: a */
        public WeakReference<Context> f83171a;

        /* JADX INFO: renamed from: b */
        public WeakReference<PictureSelectionConfig> f83172b;

        /* JADX INFO: renamed from: c */
        public WeakReference<File> f83173c;

        /* JADX INFO: renamed from: d */
        public WeakReference<ImageView> f83174d;

        /* JADX INFO: renamed from: e */
        public WeakReference<CaptureLayout> f83175e;

        /* JADX INFO: renamed from: f */
        public WeakReference<InterfaceC15740d> f83176f;

        /* JADX INFO: renamed from: g */
        public WeakReference<InterfaceC15737a> f83177g;

        /* JADX INFO: renamed from: ki.g$d$a */
        public class a extends C2199a.c<Boolean> {
            public a() {
            }

            @Override // p050cj.C2199a.d
            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public Boolean mo9326b() {
                return Boolean.valueOf(C13115a.m70486b((Context) d.this.f83171a.get(), (File) d.this.f83173c.get(), Uri.parse(((PictureSelectionConfig) d.this.f83172b.get()).cameraPath)));
            }

            @Override // p050cj.C2199a.d
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public void mo9329g(Boolean bool) {
                C2199a.m9312e(C2199a.m9317j());
            }
        }

        public d(Context context, PictureSelectionConfig pictureSelectionConfig, File file, ImageView imageView, CaptureLayout captureLayout, InterfaceC15740d interfaceC15740d, InterfaceC15737a interfaceC15737a) {
            this.f83171a = new WeakReference<>(context);
            this.f83172b = new WeakReference<>(pictureSelectionConfig);
            this.f83173c = new WeakReference<>(file);
            this.f83174d = new WeakReference<>(imageView);
            this.f83175e = new WeakReference<>(captureLayout);
            this.f83176f = new WeakReference<>(interfaceC15740d);
            this.f83177g = new WeakReference<>(interfaceC15737a);
        }

        @Override // androidx.camera.core.ImageCapture.OnImageSavedCallback
        /* JADX INFO: renamed from: c */
        public void mo3039c(ImageCapture.C0660f c0660f) {
            if (this.f83172b.get() != null && C13126l.m70566a() && C16867a.m84261e(this.f83172b.get().cameraPath)) {
                C2199a.m9315h(new a());
            }
            if (this.f83176f.get() != null && this.f83173c.get() != null && this.f83174d.get() != null) {
                this.f83176f.get().mo73060a(this.f83173c.get(), this.f83174d.get());
            }
            if (this.f83174d.get() != null) {
                this.f83174d.get().setVisibility(0);
            }
            if (this.f83175e.get() != null) {
                this.f83175e.get().m63501t();
            }
        }

        @Override // androidx.camera.core.ImageCapture.OnImageSavedCallback
        /* JADX INFO: renamed from: d */
        public void mo3040d(C20355x0 c20355x0) {
            if (this.f83177g.get() != null) {
                this.f83177g.get().mo63288a(c20355x0.m95990a(), c20355x0.getMessage(), c20355x0.getCause());
            }
        }
    }

    public C15419g(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f83151a = 35;
        this.f83163m = 0L;
        this.f83166p = new c();
        m79813y();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m79782a(LifecycleOwner lifecycleOwner, AbstractC1035j.a aVar) {
    }

    /* JADX INFO: renamed from: A */
    public final /* synthetic */ void m79803A(View view) {
        this.f83156f.toggleCamera();
    }

    /* JADX INFO: renamed from: B */
    public final /* synthetic */ void m79804B() {
        InterfaceC15739c interfaceC15739c = this.f83154d;
        if (interfaceC15739c != null) {
            interfaceC15739c.onClick();
        }
    }

    /* JADX INFO: renamed from: C */
    public final /* synthetic */ void m79805C(MediaPlayer mediaPlayer) {
        mediaPlayer.start();
        float videoWidth = (mediaPlayer.getVideoWidth() * 1.0f) / mediaPlayer.getVideoHeight();
        int width = this.f83162l.getWidth();
        ViewGroup.LayoutParams layoutParams = this.f83162l.getLayoutParams();
        layoutParams.height = (int) (width / videoWidth);
        this.f83162l.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: D */
    public final void m79806D() {
        if (this.f83156f.getCaptureMode() == CameraView.CaptureMode.VIDEO) {
            if (this.f83156f.isRecording()) {
                this.f83156f.stopRecording();
            }
            File file = this.f83164n;
            if (file != null && file.exists()) {
                this.f83164n.delete();
                if (C13126l.m70566a() && C16867a.m84261e(this.f83152b.cameraPath)) {
                    getContext().getContentResolver().delete(Uri.parse(this.f83152b.cameraPath), null, null);
                } else {
                    new C11592a(getContext(), this.f83164n.getAbsolutePath());
                }
            }
        } else {
            this.f83157g.setVisibility(4);
            File file2 = this.f83165o;
            if (file2 != null && file2.exists()) {
                this.f83165o.delete();
                if (C13126l.m70566a() && C16867a.m84261e(this.f83152b.cameraPath)) {
                    getContext().getContentResolver().delete(Uri.parse(this.f83152b.cameraPath), null, null);
                } else {
                    new C11592a(getContext(), this.f83165o.getAbsolutePath());
                }
            }
        }
        this.f83158h.setVisibility(0);
        this.f83159i.setVisibility(0);
        this.f83156f.setVisibility(0);
        this.f83160j.m63499r();
    }

    /* JADX INFO: renamed from: E */
    public final void m79807E() {
        switch (this.f83151a) {
            case 33:
                this.f83159i.setImageResource(R$drawable.picture_ic_flash_auto);
                this.f83156f.setFlash(0);
                break;
            case 34:
                this.f83159i.setImageResource(R$drawable.picture_ic_flash_on);
                this.f83156f.setFlash(1);
                break;
            case 35:
                this.f83159i.setImageResource(R$drawable.picture_ic_flash_off);
                this.f83156f.setFlash(2);
                break;
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m79808F(File file) {
        try {
            if (this.f83161k == null) {
                this.f83161k = new MediaPlayer();
            }
            this.f83161k.setDataSource(file.getAbsolutePath());
            this.f83161k.setSurface(new Surface(this.f83162l.getSurfaceTexture()));
            this.f83161k.setLooping(true);
            this.f83161k.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: ki.f
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer) {
                    this.f83150a.m79805C(mediaPlayer);
                }
            });
            this.f83161k.prepareAsync();
        } catch (IOException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m79809G() {
        MediaPlayer mediaPlayer = this.f83161k;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.f83161k.release();
            this.f83161k = null;
        }
        this.f83162l.setVisibility(8);
    }

    public CameraView getCameraView() {
        return this.f83156f;
    }

    public CaptureLayout getCaptureLayout() {
        return this.f83160j;
    }

    public void setBindToLifecycle(LifecycleOwner lifecycleOwner) {
        if (C14715a.m76420a(getContext(), Permission.CAMERA) == 0) {
            this.f83156f.bindToLifecycle(lifecycleOwner);
            lifecycleOwner.getLifecycle().mo5293a(new InterfaceC1043n() { // from class: ki.b
                @Override // androidx.lifecycle.InterfaceC1043n
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, AbstractC1035j.a aVar) {
                    C15419g.m79782a(lifecycleOwner2, aVar);
                }
            });
        }
    }

    public void setCameraListener(InterfaceC15737a interfaceC15737a) {
        this.f83153c = interfaceC15737a;
    }

    public void setImageCallbackListener(InterfaceC15740d interfaceC15740d) {
        this.f83155e = interfaceC15740d;
    }

    public void setOnClickListener(InterfaceC15739c interfaceC15739c) {
        this.f83154d = interfaceC15739c;
    }

    public void setPictureSelectionConfig(PictureSelectionConfig pictureSelectionConfig) {
        this.f83152b = pictureSelectionConfig;
    }

    public void setRecordVideoMaxTime(int i10) {
        this.f83160j.setDuration(i10 * 1000);
    }

    public void setRecordVideoMinTime(int i10) {
        this.f83160j.setMinDuration(i10 * 1000);
    }

    /* JADX INFO: renamed from: v */
    public File m79810v() {
        String strM70571d;
        String str;
        if (C13126l.m70566a()) {
            File file = new File(C13123i.m70544m(getContext()));
            if (!file.exists()) {
                file.mkdirs();
            }
            boolean zIsEmpty = TextUtils.isEmpty(this.f83152b.cameraFileName);
            String strReplaceAll = this.f83152b.suffixType.startsWith("image/") ? this.f83152b.suffixType.replaceAll("image/", ".") : ".jpeg";
            if (zIsEmpty) {
                str = C13119e.m70502d("IMG_") + strReplaceAll;
            } else {
                str = this.f83152b.cameraFileName;
            }
            File file2 = new File(file, str);
            Uri uriM79812x = m79812x(C16867a.m84273q());
            if (uriM79812x != null) {
                this.f83152b.cameraPath = uriM79812x.toString();
            }
            return file2;
        }
        if (TextUtils.isEmpty(this.f83152b.cameraFileName)) {
            strM70571d = "";
        } else {
            boolean zM84269m = C16867a.m84269m(this.f83152b.cameraFileName);
            PictureSelectionConfig pictureSelectionConfig = this.f83152b;
            pictureSelectionConfig.cameraFileName = !zM84269m ? C13127m.m70572e(pictureSelectionConfig.cameraFileName, ".jpeg") : pictureSelectionConfig.cameraFileName;
            PictureSelectionConfig pictureSelectionConfig2 = this.f83152b;
            boolean z10 = pictureSelectionConfig2.camera;
            strM70571d = pictureSelectionConfig2.cameraFileName;
            if (!z10) {
                strM70571d = C13127m.m70571d(strM70571d);
            }
        }
        Context context = getContext();
        int iM84273q = C16867a.m84273q();
        PictureSelectionConfig pictureSelectionConfig3 = this.f83152b;
        File fileM70537f = C13123i.m70537f(context, iM84273q, strM70571d, pictureSelectionConfig3.suffixType, pictureSelectionConfig3.outPutCameraPath);
        this.f83152b.cameraPath = fileM70537f.getAbsolutePath();
        return fileM70537f;
    }

    /* JADX INFO: renamed from: w */
    public File m79811w() {
        String strM70571d;
        String str;
        if (C13126l.m70566a()) {
            File file = new File(C13123i.m70547p(getContext()));
            if (!file.exists()) {
                file.mkdirs();
            }
            boolean zIsEmpty = TextUtils.isEmpty(this.f83152b.cameraFileName);
            String strReplaceAll = this.f83152b.suffixType.startsWith("video/") ? this.f83152b.suffixType.replaceAll("video/", ".") : ".mp4";
            if (zIsEmpty) {
                str = C13119e.m70502d("VID_") + strReplaceAll;
            } else {
                str = this.f83152b.cameraFileName;
            }
            File file2 = new File(file, str);
            Uri uriM79812x = m79812x(C16867a.m84275s());
            if (uriM79812x != null) {
                this.f83152b.cameraPath = uriM79812x.toString();
            }
            return file2;
        }
        if (TextUtils.isEmpty(this.f83152b.cameraFileName)) {
            strM70571d = "";
        } else {
            boolean zM84269m = C16867a.m84269m(this.f83152b.cameraFileName);
            PictureSelectionConfig pictureSelectionConfig = this.f83152b;
            pictureSelectionConfig.cameraFileName = !zM84269m ? C13127m.m70572e(pictureSelectionConfig.cameraFileName, ".mp4") : pictureSelectionConfig.cameraFileName;
            PictureSelectionConfig pictureSelectionConfig2 = this.f83152b;
            boolean z10 = pictureSelectionConfig2.camera;
            strM70571d = pictureSelectionConfig2.cameraFileName;
            if (!z10) {
                strM70571d = C13127m.m70571d(strM70571d);
            }
        }
        Context context = getContext();
        int iM84275s = C16867a.m84275s();
        PictureSelectionConfig pictureSelectionConfig3 = this.f83152b;
        File fileM70537f = C13123i.m70537f(context, iM84275s, strM70571d, pictureSelectionConfig3.suffixType, pictureSelectionConfig3.outPutCameraPath);
        this.f83152b.cameraPath = fileM70537f.getAbsolutePath();
        return fileM70537f;
    }

    /* JADX INFO: renamed from: x */
    public final Uri m79812x(int i10) {
        if (i10 == C16867a.m84275s()) {
            Context context = getContext();
            PictureSelectionConfig pictureSelectionConfig = this.f83152b;
            return C13122h.m70508c(context, pictureSelectionConfig.cameraFileName, pictureSelectionConfig.suffixType);
        }
        Context context2 = getContext();
        PictureSelectionConfig pictureSelectionConfig2 = this.f83152b;
        return C13122h.m70506a(context2, pictureSelectionConfig2.cameraFileName, pictureSelectionConfig2.suffixType);
    }

    /* JADX INFO: renamed from: y */
    public void m79813y() {
        setWillNotDraw(false);
        setBackgroundColor(C14715a.m76421b(getContext(), R$color.picture_color_black));
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.picture_camera_view, this);
        CameraView cameraViewFindViewById = viewInflate.findViewById(R$id.cameraView);
        this.f83156f = cameraViewFindViewById;
        cameraViewFindViewById.enableTorch(true);
        this.f83162l = (TextureView) viewInflate.findViewById(R$id.video_play_preview);
        this.f83157g = (ImageView) viewInflate.findViewById(R$id.image_preview);
        ImageView imageView = (ImageView) viewInflate.findViewById(R$id.image_switch);
        this.f83158h = imageView;
        imageView.setImageResource(R$drawable.picture_ic_camera);
        this.f83159i = (ImageView) viewInflate.findViewById(R$id.image_flash);
        m79807E();
        this.f83159i.setOnClickListener(new View.OnClickListener() { // from class: ki.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f83147a.m79814z(view);
            }
        });
        CaptureLayout captureLayout = (CaptureLayout) viewInflate.findViewById(R$id.capture_layout);
        this.f83160j = captureLayout;
        captureLayout.setDuration(15000);
        this.f83158h.setOnClickListener(new View.OnClickListener() { // from class: ki.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f83148a.m79803A(view);
            }
        });
        this.f83160j.setCaptureListener(new a());
        this.f83160j.setTypeListener(new b());
        this.f83160j.setLeftClickListener(new InterfaceC15739c() { // from class: ki.e
            @Override // li.InterfaceC15739c
            public final void onClick() {
                this.f83149a.m79804B();
            }
        });
    }

    /* JADX INFO: renamed from: z */
    public final /* synthetic */ void m79814z(View view) {
        int i10 = this.f83151a + 1;
        this.f83151a = i10;
        if (i10 > 35) {
            this.f83151a = 33;
        }
        m79807E();
    }

    public C15419g(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C15419g(Context context) {
        this(context, null);
    }
}
