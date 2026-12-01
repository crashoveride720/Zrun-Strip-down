package p495nd;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.WindowManager;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import md.InterfaceC15962k;
import p456ld.C15678a;
import p456ld.C15703m0;

/* JADX INFO: renamed from: nd.l */
/* JADX INFO: loaded from: classes3.dex */
public final class C16461l extends GLSurfaceView {

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ int f85911m = 0;

    /* JADX INFO: renamed from: a */
    public final CopyOnWriteArrayList<b> f85912a;

    /* JADX INFO: renamed from: b */
    public final SensorManager f85913b;

    /* JADX INFO: renamed from: c */
    public final Sensor f85914c;

    /* JADX INFO: renamed from: d */
    public final C16453d f85915d;

    /* JADX INFO: renamed from: e */
    public final Handler f85916e;

    /* JADX INFO: renamed from: f */
    public final ViewOnTouchListenerC16462m f85917f;

    /* JADX INFO: renamed from: g */
    public final C16458i f85918g;

    /* JADX INFO: renamed from: h */
    public SurfaceTexture f85919h;

    /* JADX INFO: renamed from: i */
    public Surface f85920i;

    /* JADX INFO: renamed from: j */
    public boolean f85921j;

    /* JADX INFO: renamed from: k */
    public boolean f85922k;

    /* JADX INFO: renamed from: l */
    public boolean f85923l;

    /* JADX INFO: renamed from: nd.l$a */
    public final class a implements GLSurfaceView.Renderer, ViewOnTouchListenerC16462m.a, C16453d.a {

        /* JADX INFO: renamed from: a */
        public final C16458i f85924a;

        /* JADX INFO: renamed from: d */
        public final float[] f85927d;

        /* JADX INFO: renamed from: e */
        public final float[] f85928e;

        /* JADX INFO: renamed from: f */
        public final float[] f85929f;

        /* JADX INFO: renamed from: g */
        public float f85930g;

        /* JADX INFO: renamed from: h */
        public float f85931h;

        /* JADX INFO: renamed from: b */
        public final float[] f85925b = new float[16];

        /* JADX INFO: renamed from: c */
        public final float[] f85926c = new float[16];

        /* JADX INFO: renamed from: i */
        public final float[] f85932i = new float[16];

        /* JADX INFO: renamed from: j */
        public final float[] f85933j = new float[16];

        public a(C16458i c16458i) {
            float[] fArr = new float[16];
            this.f85927d = fArr;
            float[] fArr2 = new float[16];
            this.f85928e = fArr2;
            float[] fArr3 = new float[16];
            this.f85929f = fArr3;
            this.f85924a = c16458i;
            Matrix.setIdentityM(fArr, 0);
            Matrix.setIdentityM(fArr2, 0);
            Matrix.setIdentityM(fArr3, 0);
            this.f85931h = 3.1415927f;
        }

        @Override // p495nd.C16453d.a
        /* JADX INFO: renamed from: a */
        public synchronized void mo82725a(float[] fArr, float f10) {
            float[] fArr2 = this.f85927d;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.f85931h = -f10;
            m82761d();
        }

        @Override // p495nd.ViewOnTouchListenerC16462m.a
        /* JADX INFO: renamed from: b */
        public synchronized void mo82759b(PointF pointF) {
            this.f85930g = pointF.y;
            m82761d();
            Matrix.setRotateM(this.f85929f, 0, -pointF.x, LlmConfig.TEMPERATURE_MIN, 1.0f, LlmConfig.TEMPERATURE_MIN);
        }

        /* JADX INFO: renamed from: c */
        public final float m82760c(float f10) {
            if (f10 > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f10))) * 2.0d);
            }
            return 90.0f;
        }

        /* JADX INFO: renamed from: d */
        public final void m82761d() {
            Matrix.setRotateM(this.f85928e, 0, -this.f85930g, (float) Math.cos(this.f85931h), (float) Math.sin(this.f85931h), LlmConfig.TEMPERATURE_MIN);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f85933j, 0, this.f85927d, 0, this.f85929f, 0);
                Matrix.multiplyMM(this.f85932i, 0, this.f85928e, 0, this.f85933j, 0);
            }
            Matrix.multiplyMM(this.f85926c, 0, this.f85925b, 0, this.f85932i, 0);
            this.f85924a.m82747c(this.f85926c, false);
        }

        @Override // p495nd.ViewOnTouchListenerC16462m.a
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return C16461l.this.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
            GLES20.glViewport(0, 0, i10, i11);
            float f10 = i10 / i11;
            Matrix.perspectiveM(this.f85925b, 0, m82760c(f10), f10, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            C16461l.this.m82756e(this.f85924a.m82748d());
        }
    }

    /* JADX INFO: renamed from: nd.l$b */
    public interface b {
        /* JADX INFO: renamed from: v */
        void mo82762v(Surface surface);

        /* JADX INFO: renamed from: y */
        void mo82763y(Surface surface);
    }

    public C16461l(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f85912a = new CopyOnWriteArrayList<>();
        this.f85916e = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) C15678a.m80393e(context.getSystemService(C11807bt.f67045ac));
        this.f85913b = sensorManager;
        Sensor defaultSensor = C15703m0.f83822a >= 18 ? sensorManager.getDefaultSensor(15) : null;
        this.f85914c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        C16458i c16458i = new C16458i();
        this.f85918g = c16458i;
        a aVar = new a(c16458i);
        ViewOnTouchListenerC16462m viewOnTouchListenerC16462m = new ViewOnTouchListenerC16462m(context, aVar, 25.0f);
        this.f85917f = viewOnTouchListenerC16462m;
        this.f85915d = new C16453d(((WindowManager) C15678a.m80393e((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), viewOnTouchListenerC16462m, aVar);
        this.f85921j = true;
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setOnTouchListener(viewOnTouchListenerC16462m);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m82751a(C16461l c16461l) {
        Surface surface = c16461l.f85920i;
        if (surface != null) {
            Iterator<b> it = c16461l.f85912a.iterator();
            while (it.hasNext()) {
                it.next().mo82762v(surface);
            }
        }
        m82754f(c16461l.f85919h, surface);
        c16461l.f85919h = null;
        c16461l.f85920i = null;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m82752b(C16461l c16461l, SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = c16461l.f85919h;
        Surface surface = c16461l.f85920i;
        Surface surface2 = new Surface(surfaceTexture);
        c16461l.f85919h = surfaceTexture;
        c16461l.f85920i = surface2;
        Iterator<b> it = c16461l.f85912a.iterator();
        while (it.hasNext()) {
            it.next().mo82763y(surface2);
        }
        m82754f(surfaceTexture2, surface);
    }

    /* JADX INFO: renamed from: f */
    public static void m82754f(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m82755d(b bVar) {
        this.f85912a.add(bVar);
    }

    /* JADX INFO: renamed from: e */
    public final void m82756e(final SurfaceTexture surfaceTexture) {
        this.f85916e.post(new Runnable() { // from class: nd.j
            @Override // java.lang.Runnable
            public final void run() {
                C16461l.m82752b(this.f85908a, surfaceTexture);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public void m82757g(b bVar) {
        this.f85912a.remove(bVar);
    }

    public InterfaceC16450a getCameraMotionListener() {
        return this.f85918g;
    }

    public InterfaceC15962k getVideoFrameMetadataListener() {
        return this.f85918g;
    }

    public Surface getVideoSurface() {
        return this.f85920i;
    }

    /* JADX INFO: renamed from: h */
    public final void m82758h() {
        boolean z10 = this.f85921j && this.f85922k;
        Sensor sensor = this.f85914c;
        if (sensor == null || z10 == this.f85923l) {
            return;
        }
        SensorManager sensorManager = this.f85913b;
        if (z10) {
            sensorManager.registerListener(this.f85915d, sensor, 0);
        } else {
            sensorManager.unregisterListener(this.f85915d);
        }
        this.f85923l = z10;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f85916e.post(new Runnable() { // from class: nd.k
            @Override // java.lang.Runnable
            public final void run() {
                C16461l.m82751a(this.f85910a);
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f85922k = false;
        m82758h();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f85922k = true;
        m82758h();
    }

    public void setDefaultStereoMode(int i10) {
        this.f85918g.m82749f(i10);
    }

    public void setUseSensorRotation(boolean z10) {
        this.f85921j = z10;
        m82758h();
    }

    public C16461l(Context context) {
        this(context, null);
    }
}
