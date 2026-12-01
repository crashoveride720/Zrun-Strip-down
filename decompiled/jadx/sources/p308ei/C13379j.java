package p308ei;

import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.view.SurfaceHolder;
import java.io.IOException;
import p490n6.C16412h0;

/* JADX INFO: renamed from: ei.j */
/* JADX INFO: loaded from: classes4.dex */
public class C13379j {

    /* JADX INFO: renamed from: a */
    public SurfaceHolder f75266a;

    /* JADX INFO: renamed from: b */
    public SurfaceTexture f75267b;

    public C13379j(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != null) {
            this.f75266a = surfaceHolder;
        } else {
            C16412h0.m82600a("surfaceHolder may not be null");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m71888a(Camera camera) throws IOException {
        SurfaceHolder surfaceHolder = this.f75266a;
        if (surfaceHolder != null) {
            camera.setPreviewDisplay(surfaceHolder);
        } else {
            camera.setPreviewTexture(this.f75267b);
        }
    }

    public C13379j(SurfaceTexture surfaceTexture) {
        if (surfaceTexture != null) {
            this.f75267b = surfaceTexture;
        } else {
            C16412h0.m82600a("surfaceTexture may not be null");
            throw null;
        }
    }
}
