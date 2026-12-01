package p449l3;

import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.view.Surface;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p428k3.InterfaceC15225v;

/* JADX INFO: renamed from: l3.d */
/* JADX INFO: loaded from: classes.dex */
public final class C15630d extends GLSurfaceView {

    /* JADX INFO: renamed from: a */
    public final CopyOnWriteArrayList<a> f83580a;

    /* JADX INFO: renamed from: b */
    public final SensorManager f83581b;

    /* JADX INFO: renamed from: c */
    public final Sensor f83582c;

    /* JADX INFO: renamed from: d */
    public final Handler f83583d;

    /* JADX INFO: renamed from: e */
    public SurfaceTexture f83584e;

    /* JADX INFO: renamed from: f */
    public Surface f83585f;

    /* JADX INFO: renamed from: g */
    public boolean f83586g;

    /* JADX INFO: renamed from: h */
    public boolean f83587h;

    /* JADX INFO: renamed from: i */
    public boolean f83588i;

    /* JADX INFO: renamed from: l3.d$a */
    public interface a {
        /* JADX INFO: renamed from: v */
        void mo80226v(Surface surface);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m80222a(C15630d c15630d) {
        Surface surface = c15630d.f83585f;
        if (surface != null) {
            Iterator<a> it = c15630d.f83580a.iterator();
            while (it.hasNext()) {
                it.next().mo80226v(surface);
            }
        }
        m80223b(c15630d.f83584e, surface);
        c15630d.f83584e = null;
        c15630d.f83585f = null;
    }

    /* JADX INFO: renamed from: b */
    public static void m80223b(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m80224c(a aVar) {
        this.f83580a.remove(aVar);
    }

    /* JADX INFO: renamed from: d */
    public final void m80225d() {
        boolean z10 = this.f83586g && this.f83587h;
        Sensor sensor = this.f83582c;
        if (sensor == null || z10 == this.f83588i) {
            return;
        }
        SensorManager sensorManager = this.f83581b;
        if (z10) {
            sensorManager.registerListener((SensorEventListener) null, sensor, 0);
        } else {
            sensorManager.unregisterListener((SensorEventListener) null);
        }
        this.f83588i = z10;
    }

    public InterfaceC15627a getCameraMotionListener() {
        return null;
    }

    public InterfaceC15225v getVideoFrameMetadataListener() {
        return null;
    }

    public Surface getVideoSurface() {
        return this.f83585f;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f83583d.post(new Runnable() { // from class: l3.c
            @Override // java.lang.Runnable
            public final void run() {
                C15630d.m80222a(this.f83579a);
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f83587h = false;
        m80225d();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f83587h = true;
        m80225d();
    }

    public void setDefaultStereoMode(int i10) {
        throw null;
    }

    public void setUseSensorRotation(boolean z10) {
        this.f83586g = z10;
        m80225d();
    }
}
