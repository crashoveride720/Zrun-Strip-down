package p308ei;

import android.content.Context;
import android.hardware.Camera;
import android.os.Build;
import android.util.Log;
import com.baidu.p057b.p060c.p061a.C3552j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p287di.C13112t;
import p287di.C13113u;
import p614rp.C18248r0;
import p705wg.C19714a;
import vg.C19503b;

/* JADX INFO: renamed from: ei.h */
/* JADX INFO: loaded from: classes4.dex */
public final class C13377h {

    /* JADX INFO: renamed from: n */
    public static final String f75235n = "h";

    /* JADX INFO: renamed from: a */
    public Camera f75236a;

    /* JADX INFO: renamed from: b */
    public Camera.CameraInfo f75237b;

    /* JADX INFO: renamed from: c */
    public C13370a f75238c;

    /* JADX INFO: renamed from: d */
    public C19503b f75239d;

    /* JADX INFO: renamed from: e */
    public boolean f75240e;

    /* JADX INFO: renamed from: f */
    public String f75241f;

    /* JADX INFO: renamed from: h */
    public C13382m f75243h;

    /* JADX INFO: renamed from: i */
    public C13112t f75244i;

    /* JADX INFO: renamed from: j */
    public C13112t f75245j;

    /* JADX INFO: renamed from: l */
    public Context f75247l;

    /* JADX INFO: renamed from: g */
    public C13378i f75242g = new C13378i();

    /* JADX INFO: renamed from: k */
    public int f75246k = -1;

    /* JADX INFO: renamed from: m */
    public final a f75248m = new a();

    /* JADX INFO: renamed from: ei.h$a */
    public final class a implements Camera.PreviewCallback {

        /* JADX INFO: renamed from: a */
        public InterfaceC13385p f75249a;

        /* JADX INFO: renamed from: b */
        public C13112t f75250b;

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public void m71876a(InterfaceC13385p interfaceC13385p) {
            this.f75249a = interfaceC13385p;
        }

        /* JADX INFO: renamed from: b */
        public void m71877b(C13112t c13112t) {
            this.f75250b = c13112t;
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
            C13112t c13112t = this.f75250b;
            InterfaceC13385p interfaceC13385p = this.f75249a;
            if (c13112t == null || interfaceC13385p == null) {
                Log.d(C13377h.f75235n, "Got preview callback, but no handler or resolution available");
                if (interfaceC13385p != null) {
                    interfaceC13385p.mo70459b(new Exception("No resolution available"));
                    return;
                }
                return;
            }
            try {
                if (bArr == null) {
                    throw new NullPointerException("No preview data received");
                }
                C13113u c13113u = new C13113u(bArr, c13112t.f73804a, c13112t.f73805b, camera.getParameters().getPreviewFormat(), C13377h.this.m71860f());
                if (C13377h.this.f75237b.facing == 1) {
                    c13113u.m70482e(true);
                }
                interfaceC13385p.mo70458a(c13113u);
            } catch (RuntimeException e10) {
                Log.e(C13377h.f75235n, "Camera preview failed", e10);
                interfaceC13385p.mo70459b(e10);
            }
        }
    }

    public C13377h(Context context) {
        this.f75247l = context;
    }

    /* JADX INFO: renamed from: i */
    public static List<C13112t> m71856i(Camera.Parameters parameters) {
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        if (supportedPreviewSizes == null) {
            Camera.Size previewSize = parameters.getPreviewSize();
            if (previewSize != null) {
                new C13112t(previewSize.width, previewSize.height);
                arrayList.add(new C13112t(previewSize.width, previewSize.height));
                return arrayList;
            }
        } else {
            for (Camera.Size size : supportedPreviewSizes) {
                arrayList.add(new C13112t(size.width, size.height));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final int m71857c() {
        int iM71899c = this.f75243h.m71899c();
        int i10 = 0;
        if (iM71899c != 0) {
            if (iM71899c == 1) {
                i10 = 90;
            } else if (iM71899c == 2) {
                i10 = 180;
            } else if (iM71899c == 3) {
                i10 = 270;
            }
        }
        Camera.CameraInfo cameraInfo = this.f75237b;
        int i11 = cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i10) % 360)) % 360 : ((cameraInfo.orientation - i10) + 360) % 360;
        Log.i(f75235n, "Camera Display Orientation: " + i11);
        return i11;
    }

    /* JADX INFO: renamed from: d */
    public void m71858d() {
        Camera camera = this.f75236a;
        if (camera != null) {
            camera.release();
            this.f75236a = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m71859e() {
        if (this.f75236a != null) {
            m71871r();
        } else {
            C3552j.m15396a("Camera not open");
        }
    }

    /* JADX INFO: renamed from: f */
    public int m71860f() {
        return this.f75246k;
    }

    /* JADX INFO: renamed from: g */
    public final Camera.Parameters m71861g() {
        Camera.Parameters parameters = this.f75236a.getParameters();
        String str = this.f75241f;
        if (str == null) {
            this.f75241f = parameters.flatten();
            return parameters;
        }
        parameters.unflatten(str);
        return parameters;
    }

    /* JADX INFO: renamed from: h */
    public C13112t m71862h() {
        if (this.f75245j == null) {
            return null;
        }
        boolean zM71863j = m71863j();
        C13112t c13112t = this.f75245j;
        return zM71863j ? c13112t.m70475b() : c13112t;
    }

    /* JADX INFO: renamed from: j */
    public boolean m71863j() {
        int i10 = this.f75246k;
        if (i10 != -1) {
            return i10 % 180 != 0;
        }
        C18248r0.m88772a("Rotation not calculated yet. Call configure() first.");
        return false;
    }

    /* JADX INFO: renamed from: k */
    public boolean m71864k() {
        String flashMode;
        Camera.Parameters parameters = this.f75236a.getParameters();
        return (parameters == null || (flashMode = parameters.getFlashMode()) == null || (!"on".equals(flashMode) && !"torch".equals(flashMode))) ? false : true;
    }

    /* JADX INFO: renamed from: l */
    public void m71865l() {
        Camera cameraM94223b = C19714a.m94223b(this.f75242g.m71879b());
        this.f75236a = cameraM94223b;
        if (cameraM94223b == null) {
            C3552j.m15396a("Failed to open camera");
            return;
        }
        int iM94222a = C19714a.m94222a(this.f75242g.m71879b());
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        this.f75237b = cameraInfo;
        Camera.getCameraInfo(iM94222a, cameraInfo);
    }

    /* JADX INFO: renamed from: m */
    public void m71866m(InterfaceC13385p interfaceC13385p) {
        Camera camera = this.f75236a;
        if (camera == null || !this.f75240e) {
            return;
        }
        this.f75248m.m71876a(interfaceC13385p);
        camera.setOneShotPreviewCallback(this.f75248m);
    }

    /* JADX INFO: renamed from: n */
    public final void m71867n(int i10) {
        this.f75236a.setDisplayOrientation(i10);
    }

    /* JADX INFO: renamed from: o */
    public void m71868o(C13378i c13378i) {
        this.f75242g = c13378i;
    }

    /* JADX INFO: renamed from: p */
    public final void m71869p(boolean z10) {
        Camera.Parameters parametersM71861g = m71861g();
        if (parametersM71861g == null) {
            Log.w(f75235n, "Device error: no camera parameters are available. Proceeding without configuration.");
            return;
        }
        String str = f75235n;
        Log.i(str, "Initial camera parameters: " + parametersM71861g.flatten());
        if (z10) {
            Log.w(str, "In camera config safe mode -- most settings will not be honored");
        }
        C13372c.m71820g(parametersM71861g, this.f75242g.m71878a(), z10);
        if (!z10) {
            C13372c.m71824k(parametersM71861g, false);
            if (this.f75242g.m71885h()) {
                C13372c.m71822i(parametersM71861g);
            }
            if (this.f75242g.m71882e()) {
                C13372c.m71816c(parametersM71861g);
            }
            if (this.f75242g.m71884g()) {
                C13372c.m71825l(parametersM71861g);
                C13372c.m71821h(parametersM71861g);
                C13372c.m71823j(parametersM71861g);
            }
        }
        List<C13112t> listM71856i = m71856i(parametersM71861g);
        if (listM71856i.size() == 0) {
            this.f75244i = null;
        } else {
            C13112t c13112tM71897a = this.f75243h.m71897a(listM71856i, m71863j());
            this.f75244i = c13112tM71897a;
            parametersM71861g.setPreviewSize(c13112tM71897a.f73804a, c13112tM71897a.f73805b);
        }
        if (Build.DEVICE.equals("glass-1")) {
            C13372c.m71818e(parametersM71861g);
        }
        Log.i(str, "Final camera parameters: " + parametersM71861g.flatten());
        this.f75236a.setParameters(parametersM71861g);
    }

    /* JADX INFO: renamed from: q */
    public void m71870q(C13382m c13382m) {
        this.f75243h = c13382m;
    }

    /* JADX INFO: renamed from: r */
    public final void m71871r() {
        try {
            int iM71857c = m71857c();
            this.f75246k = iM71857c;
            m71867n(iM71857c);
        } catch (Exception unused) {
            Log.w(f75235n, "Failed to set rotation.");
        }
        try {
            m71869p(false);
        } catch (Exception unused2) {
            try {
                m71869p(true);
            } catch (Exception unused3) {
                Log.w(f75235n, "Camera rejected even safe-mode parameters! No configuration");
            }
        }
        Camera.Size previewSize = this.f75236a.getParameters().getPreviewSize();
        if (previewSize == null) {
            this.f75245j = this.f75244i;
        } else {
            this.f75245j = new C13112t(previewSize.width, previewSize.height);
        }
        this.f75248m.m71877b(this.f75245j);
    }

    /* JADX INFO: renamed from: s */
    public void m71872s(C13379j c13379j) throws IOException {
        c13379j.m71888a(this.f75236a);
    }

    /* JADX INFO: renamed from: t */
    public void m71873t(boolean z10) {
        if (this.f75236a != null) {
            try {
                if (z10 != m71864k()) {
                    C13370a c13370a = this.f75238c;
                    if (c13370a != null) {
                        c13370a.m71812j();
                    }
                    Camera.Parameters parameters = this.f75236a.getParameters();
                    C13372c.m71824k(parameters, z10);
                    if (this.f75242g.m71883f()) {
                        C13372c.m71817d(parameters, z10);
                    }
                    this.f75236a.setParameters(parameters);
                    C13370a c13370a2 = this.f75238c;
                    if (c13370a2 != null) {
                        c13370a2.m71811i();
                    }
                }
            } catch (RuntimeException e10) {
                Log.e(f75235n, "Failed to set torch", e10);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public void m71874u() {
        Camera camera = this.f75236a;
        if (camera == null || this.f75240e) {
            return;
        }
        camera.startPreview();
        this.f75240e = true;
        this.f75238c = new C13370a(this.f75236a, this.f75242g);
        C19503b c19503b = new C19503b(this.f75247l, this, this.f75242g);
        this.f75239d = c19503b;
        c19503b.m93687c();
    }

    /* JADX INFO: renamed from: v */
    public void m71875v() {
        C13370a c13370a = this.f75238c;
        if (c13370a != null) {
            c13370a.m71812j();
            this.f75238c = null;
        }
        C19503b c19503b = this.f75239d;
        if (c19503b != null) {
            c19503b.m93688d();
            this.f75239d = null;
        }
        Camera camera = this.f75236a;
        if (camera == null || !this.f75240e) {
            return;
        }
        camera.stopPreview();
        this.f75248m.m71876a(null);
        this.f75240e = false;
    }
}
