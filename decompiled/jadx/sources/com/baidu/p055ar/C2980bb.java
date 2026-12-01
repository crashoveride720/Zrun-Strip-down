package com.baidu.p055ar;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.p055ar.arplay.core.engine.ARPDataInteraction;
import com.baidu.p055ar.arplay.core.engine.ARPEngine;
import com.baidu.p055ar.arplay.core.engine.engine3d.IARPCamera;
import com.baidu.p055ar.arplay.core.engine.engine3d.IARPNode;
import com.baidu.p055ar.arplay.core.engine.engine3d.IARPScene;
import com.baidu.p055ar.arplay.core.engine.rotate.Orientation;
import com.baidu.p055ar.arplay.core.engine.rotate.OrientationManager;
import com.baidu.p055ar.arplay.core.pixel.PixelReadListener;
import com.baidu.p055ar.arplay.core.pixel.PixelReadParams;
import com.baidu.p055ar.arplay.core.pixel.PixelRotation;
import com.baidu.p055ar.arplay.core.renderer.OnNeedCacheFrameListener;
import com.baidu.p055ar.arplay.core.renderer.TakePictureCallback;
import com.baidu.p055ar.arplay.representation.Matrixf4x4;
import com.baidu.p055ar.arplay.representation.Quaternion;
import com.baidu.p055ar.arplay.representation.Vector3f;
import com.baidu.p055ar.arplay.representation.Vector4f;
import com.baidu.p055ar.arrender.ARRenderFpsCallback;
import com.baidu.p055ar.arrender.FrameRenderListener;
import com.baidu.p055ar.arrender.IARRenderer;
import com.baidu.p055ar.databasic.AlgoHandleAdapter;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.bb */
/* JADX INFO: loaded from: classes.dex */
public class C2980bb extends AbstractViewOnTouchListenerC2982bd implements OrientationManager.OrientationListener, IARRenderer {

    /* JADX INFO: renamed from: U */
    private List<String> f14220U;

    /* JADX INFO: renamed from: ar */
    private b f14221ar;

    /* JADX INFO: renamed from: iU */
    private a f14222iU;

    /* JADX INFO: renamed from: iV */
    private Runnable f14223iV;

    /* JADX INFO: renamed from: iW */
    private C2991bl f14224iW;

    /* JADX INFO: renamed from: iX */
    protected Runnable f14225iX;

    /* JADX INFO: renamed from: iY */
    protected C2988bi f14226iY;

    /* JADX INFO: renamed from: iZ */
    private Runnable f14227iZ;

    /* JADX INFO: renamed from: ja */
    private C2990bk f14228ja;

    /* JADX INFO: renamed from: jb */
    private Runnable f14229jb;

    /* JADX INFO: renamed from: jc */
    private float f14230jc;

    /* JADX INFO: renamed from: jd */
    private int f14231jd;

    /* JADX INFO: renamed from: je */
    private boolean f14232je;

    /* JADX INFO: renamed from: jf */
    private int f14233jf;

    /* JADX INFO: renamed from: jg */
    private ARRenderFpsCallback f14234jg;

    /* JADX INFO: renamed from: com.baidu.ar.bb$6, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass6 {

        /* JADX INFO: renamed from: jk */
        static final /* synthetic */ int[] f14242jk;

        static {
            int[] iArr = new int[C2987bh.a.values().length];
            f14242jk = iArr;
            try {
                iArr[C2987bh.a.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14242jk[C2987bh.a.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14242jk[C2987bh.a.FLOAT_ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14242jk[C2987bh.a.STRING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.ar.bb$a */
    public interface a {
        void onInputSizeChange(int i10, int i11);
    }

    /* JADX INFO: renamed from: com.baidu.ar.bb$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo13132a(int i10, int i11);
    }

    public C2980bb(Context context, Looper looper, C3140fs c3140fs, EGLContext eGLContext, String str) {
        super(context, looper, c3140fs, eGLContext, str);
        this.f14231jd = 0;
        this.f14232je = true;
        this.f14233jf = 0;
    }

    /* JADX INFO: renamed from: br */
    private void m13108br() {
        int i10;
        if (this.f14272jI && (i10 = this.f14231jd) >= 0 && this.f14232je) {
            if (i10 == 3) {
                this.f14271jH.setEngineBlendState(0);
            } else if (i10 == 0) {
                this.f14271jH.setEngineBlendState(1);
            }
            this.f14231jd--;
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m13110c(C3345n c3345n) {
        return c3345n.m14750an() && c3345n.m14751ao() != this.f14257jx;
    }

    /* JADX INFO: renamed from: n */
    private void m13111n(boolean z10) {
        if (this.f14262F == null) {
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("id", Integer.valueOf(ErrorCode.MSP_ERROR_NET_GENERAL));
        map.put("front_camera", Integer.valueOf(!z10 ? 1 : 0));
        this.f14262F.m13745b(1902, map);
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.AbstractC2983be
    /* JADX INFO: renamed from: J */
    public /* bridge */ /* synthetic */ void mo13112J(String str) {
        super.mo13112J(str);
    }

    /* JADX INFO: renamed from: a */
    public void m13113a(Bitmap bitmap, float f10, float f11, float f12, float f13) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null) {
            aRPEngine.setAuthPic(bitmap, new float[]{f10, f11, f12, f13});
        }
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void addAlgoCache(int i10, boolean z10) {
        if (this.f14271jH == null || i10 < 0) {
            return;
        }
        C3264kf.m14459c("ARRenderer", "addAlgoCache type = " + i10 + " && sync = " + z10);
        this.f14271jH.addAlgoType(new int[]{i10}, z10 ? 1 : 0);
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.arrender.IRenderer
    public /* bridge */ /* synthetic */ void addFrameRenderListener(FrameRenderListener frameRenderListener) {
        super.addFrameRenderListener(frameRenderListener);
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.arrender.IRenderer
    public /* bridge */ /* synthetic */ void addOutputSurface(DuMixOutput duMixOutput) {
        super.addOutputSurface(duMixOutput);
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd
    /* JADX INFO: renamed from: b */
    public void mo13121b(boolean z10) {
        C3264kf.m14459c("ARRenderer", "onCameraSwitch front = " + z10);
        super.mo13121b(z10);
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null && aRPEngine.getARPRenderer() != null) {
            this.f14271jH.getARPRenderer().setCameraFace(z10);
        }
        ARPEngine aRPEngine2 = this.f14271jH;
        if (aRPEngine2 != null) {
            aRPEngine2.setIsFrontCamera(z10);
        }
        DuMixInput duMixInput = this.f14263ax;
        if (duMixInput != null && duMixInput.isCameraInput()) {
            this.f14263ax.setFrontCamera(z10);
        }
        m13111n(!z10);
        updateDeviceOrientation();
        this.f14231jd = 3;
    }

    /* JADX INFO: renamed from: bp */
    public DuMixInput m13122bp() {
        return this.f14263ax;
    }

    /* JADX INFO: renamed from: bq */
    public DuMixOutput m13123bq() {
        return this.f14264ay;
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd
    /* JADX INFO: renamed from: bs */
    public /* bridge */ /* synthetic */ C3237jf mo13124bs() {
        return super.mo13124bs();
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.AbstractC2983be
    /* JADX INFO: renamed from: bt */
    public /* bridge */ /* synthetic */ void mo13125bt() {
        super.mo13125bt();
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.AbstractC2983be
    /* JADX INFO: renamed from: bu */
    public /* bridge */ /* synthetic */ void mo13126bu() {
        super.mo13126bu();
    }

    @Override // com.baidu.p055ar.AbstractC2983be
    /* JADX INFO: renamed from: bv */
    public /* bridge */ /* synthetic */ void mo13127bv() {
        super.mo13127bv();
    }

    @Override // com.baidu.p055ar.AbstractC2983be
    /* JADX INFO: renamed from: bw */
    public /* bridge */ /* synthetic */ boolean mo13128bw() {
        return super.mo13128bw();
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void calibrationTouchAngle() {
        C2926ac c2926ac = this.f14274jK;
        if (c2926ac != null) {
            c2926ac.calibrationTouchAngle();
        }
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.arrender.IRenderer
    public /* bridge */ /* synthetic */ void cancelAysncRenderTask(Runnable runnable) {
        super.cancelAysncRenderTask(runnable);
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.AbstractC2983be
    public /* bridge */ /* synthetic */ void changeOutput(DuMixOutput duMixOutput) {
        super.changeOutput(duMixOutput);
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.AbstractC2983be
    public void changeOutputSize(int i10, int i11) {
        super.changeOutputSize(i10, i11);
        b bVar = this.f14221ar;
        if (bVar != null) {
            bVar.mo13132a(i10, i11);
        }
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void clearAlgoCache() {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null) {
            aRPEngine.clearAlgoCache();
        }
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void clearCaseLutFilter() {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null) {
            aRPEngine.disableCaseLutTexture();
        }
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void convertAlgo2ScreenPoint(PointF pointF, boolean z10) {
        C2969ba.m13085a(pointF, z10, this.f14263ax, this.f14264ay, this.f14255jv);
    }

    @Override // com.baidu.p055ar.AbstractC2983be
    public /* bridge */ /* synthetic */ void createPixelReader(PixelReadParams pixelReadParams, PixelReadListener pixelReadListener) {
        super.createPixelReader(pixelReadParams, pixelReadListener);
    }

    @Override // com.baidu.p055ar.AbstractC2983be
    public /* bridge */ /* synthetic */ void destroyPixelReader(PixelReadParams pixelReadParams, PixelReadListener pixelReadListener) {
        super.destroyPixelReader(pixelReadParams, pixelReadListener);
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void enableSyncFaceLandmark(boolean z10) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null) {
            aRPEngine.setFaceLandMarkFrameAcheMode(z10 ? 1 : 0);
        }
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void enableSyncRender(boolean z10) {
        C3264kf.m14466u("ARRenderer", "enableSyncRender enable = " + z10);
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || aRPEngine.getARPRenderer() == null) {
            return;
        }
        this.f14271jH.getARPRenderer().setSourceSyncProperty(z10);
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public String getCurrentCasePath() {
        return this.mCasePath;
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public Matrixf4x4 getInitialTransform() {
        IARPScene currentScene;
        IARPCamera activeCamera;
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || (currentScene = aRPEngine.getCurrentScene()) == null || (activeCamera = currentScene.getActiveCamera()) == null) {
            return null;
        }
        return activeCamera.getInitialTransform();
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.arrender.IARRenderer
    public /* bridge */ /* synthetic */ InterfaceC3175h getLuaApplicationState() {
        return super.getLuaApplicationState();
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void getSnapShot(TakePictureCallback takePictureCallback) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || aRPEngine.getARPRenderer() == null) {
            return;
        }
        this.f14271jH.getARPRenderer().getSnapShot(takePictureCallback, this.f14264ay.getOutputWidth(), this.f14264ay.getOutputHeight(), OrientationManager.getGlobalOrientation().getDegree());
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void initWorldAxis() {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null) {
            aRPEngine.initWorldAxis();
        }
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public boolean isDriverdByARPVersion() {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null) {
            return aRPEngine.isDriverdByARPVersion();
        }
        return false;
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public float[] location2ScreenPoint(float[] fArr) {
        IARPScene currentScene;
        ARPEngine aRPEngine = this.f14271jH;
        return (aRPEngine == null || (currentScene = aRPEngine.getCurrentScene()) == null) ? new float[0] : currentScene.sceneProject(fArr);
    }

    @Override // com.baidu.p055ar.AbstractC2983be
    /* JADX INFO: renamed from: o */
    public /* bridge */ /* synthetic */ void mo13129o(boolean z10) {
        super.mo13129o(z10);
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, android.graphics.SurfaceTexture.OnFrameAvailableListener
    public /* bridge */ /* synthetic */ void onFrameAvailable(SurfaceTexture surfaceTexture) {
        super.onFrameAvailable(surfaceTexture);
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.arplay.core.renderer.OnRenderFinishedListener
    public void onRenderFinished(long j10) {
        ARRenderFpsCallback aRRenderFpsCallback = this.f14234jg;
        if (aRRenderFpsCallback != null && (aRRenderFpsCallback.listenType() & 2) != 0) {
            this.f14234jg.onRenderFinished();
        }
        super.onRenderFinished(j10);
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.arplay.core.renderer.OnRenderStartedListener
    public void onRenderStarted(long j10) {
        ARRenderFpsCallback aRRenderFpsCallback = this.f14234jg;
        if (aRRenderFpsCallback != null && (aRRenderFpsCallback.listenType() & 1) != 0) {
            this.f14234jg.onRenderStarted();
        }
        super.onRenderStarted(j10);
        m13108br();
    }

    @Override // com.baidu.ar.arplay.core.engine.rotate.OrientationManager.OrientationListener
    public void onRotateOrientation(Orientation orientation) {
        if (this.f14262F != null) {
            C3264kf.m14459c("ARRenderer", "sendOrientation2Render orientation = " + orientation);
            this.f14262F.m13745b(4001, C2969ba.m13082a(orientation));
        }
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, android.view.View.OnTouchListener
    public /* bridge */ /* synthetic */ boolean onTouch(View view, MotionEvent motionEvent) {
        return super.onTouch(view, motionEvent);
    }

    @Override // com.baidu.p055ar.AbstractC2983be
    /* JADX INFO: renamed from: p */
    public /* bridge */ /* synthetic */ void mo13130p(boolean z10) {
        super.mo13130p(z10);
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.AbstractC2983be
    public /* bridge */ /* synthetic */ void pause() {
        super.pause();
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void pauseScene() {
        C3264kf.m14459c("ARRenderer", "pauseScene()");
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null) {
            this.f14276jM = true;
            aRPEngine.pauseScene();
        }
    }

    @Override // com.baidu.p055ar.AbstractC2983be
    /* JADX INFO: renamed from: q */
    public /* bridge */ /* synthetic */ void mo13131q(boolean z10) {
        super.mo13131q(z10);
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.AbstractC2983be
    public void release() {
        this.f14220U = null;
        this.f14221ar = null;
        this.f14222iU = null;
        this.f14234jg = null;
        super.release();
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void removeAlgoCache(int i10) {
        if (this.f14271jH == null || i10 < 0) {
            return;
        }
        C3264kf.m14459c("ARRenderer", "removeAlgoCache type = " + i10);
        this.f14271jH.removeAlgoType(new int[]{i10});
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.arrender.IRenderer
    public /* bridge */ /* synthetic */ void removeFrameRenderListener(FrameRenderListener frameRenderListener) {
        super.removeFrameRenderListener(frameRenderListener);
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.arrender.IRenderer
    public /* bridge */ /* synthetic */ void removeOutputSurface(DuMixOutput duMixOutput) {
        super.removeOutputSurface(duMixOutput);
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void render(long j10) {
        if (this.f14271jH == null || !this.f14272jI) {
            return;
        }
        this.f14271jH.getARPRenderer().render(j10);
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.AbstractC2983be
    public /* bridge */ /* synthetic */ void resume() {
        super.resume();
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void resumeScene() {
        C3264kf.m14459c("ARRenderer", "resumeScene()");
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null) {
            aRPEngine.resumeScene();
            this.f14276jM = false;
        }
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.arrender.IRenderer
    public /* bridge */ /* synthetic */ void runAsyncOnRenderContext(Runnable runnable) {
        super.runAsyncOnRenderContext(runnable);
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.arrender.IRenderer
    public /* bridge */ /* synthetic */ void runSyncOnRenderContext(Runnable runnable) {
        super.runSyncOnRenderContext(runnable);
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void sceneRelocate() {
        IARPScene currentScene;
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || (currentScene = aRPEngine.getCurrentScene()) == null) {
            return;
        }
        currentScene.relocate();
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void sceneRotateToCamera() {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null) {
            aRPEngine.sceneRotateToCamera();
        }
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void sceneWorldPositionToOrigin() {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null) {
            aRPEngine.sceneWorldPositionToOrigin();
        }
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public boolean set3DModelVisible(boolean z10) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || aRPEngine.getCurrentScene() == null) {
            return false;
        }
        return this.f14271jH.getCurrentScene().setVisible(z10);
    }

    public void setARRenderFpsCallback(ARRenderFpsCallback aRRenderFpsCallback) {
        this.f14234jg = aRRenderFpsCallback;
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void setAlgoHandleData(long j10, String str) {
        if (this.f14271jH == null || j10 <= 0 || TextUtils.isEmpty(str)) {
            return;
        }
        C3345n c3345n = new C3345n();
        c3345n.m14756u(str);
        c3345n.setTimestamp(AlgoHandleAdapter.getHandleTimeStamp(j10));
        c3345n.m14754i(AlgoHandleAdapter.getHandleIsFront(j10));
        c3345n.m14753h(AlgoHandleAdapter.getHandleEnableSync(j10));
        if (m13119a(c3345n)) {
            return;
        }
        this.f14271jH.setAlgoDataHandle(j10);
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void setAvatarGestureConfig() {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null) {
            aRPEngine.setAvatarGestureConfig();
        }
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void setBlendShape(HashMap<String, Double> map) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null) {
            aRPEngine.setBlendShape(map);
        }
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void setCacheFrameListener(OnNeedCacheFrameListener onNeedCacheFrameListener) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || aRPEngine.getARPRenderer() == null) {
            return;
        }
        this.f14271jH.getARPRenderer().setOnNeedCacheFrameListener(onNeedCacheFrameListener);
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.arrender.IRenderer
    public /* bridge */ /* synthetic */ void setCameraSwitchListener(InterfaceC2985bf interfaceC2985bf) {
        super.setCameraSwitchListener(interfaceC2985bf);
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.arrender.IRenderer
    public /* bridge */ /* synthetic */ void setDefaultPipeLine(String str) {
        super.setDefaultPipeLine(str);
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void setEnabledAbilities(List<String> list) {
        this.f14220U = list;
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void setEnvironmentDataPipKV(final String str, final Object obj) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || aRPEngine.getARPRenderer() == null) {
            return;
        }
        this.f14271jH.getARPRenderer().runAsyncOnRenderContext(new Runnable() { // from class: com.baidu.ar.bb.5
            @Override // java.lang.Runnable
            public void run() {
                C2966az c2966az = C2980bb.this.f14273jJ;
                if (c2966az != null) {
                    c2966az.setDataPipKV(str, obj);
                }
            }
        });
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void setFieldOfView(float f10) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || aRPEngine.getARPRenderer() == null) {
            return;
        }
        this.f14230jc = f10;
        if (this.f14229jb == null) {
            this.f14229jb = new Runnable() { // from class: com.baidu.ar.bb.4
                @Override // java.lang.Runnable
                public void run() {
                    IARPCamera activeCamera;
                    IARPScene currentScene = C2980bb.this.f14271jH.getCurrentScene();
                    if (currentScene == null || (activeCamera = currentScene.getActiveCamera()) == null) {
                        return;
                    }
                    activeCamera.setFieldOfView(C2980bb.this.f14230jc);
                }
            };
        }
        this.f14271jH.getARPRenderer().cancelAysncRenderTask(this.f14229jb);
        this.f14271jH.getARPRenderer().runAsyncOnRenderContext(this.f14229jb);
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void setGLWebViewUseable(Context context, ViewGroup viewGroup) {
        C2963aw c2963aw = this.f14275jL;
        if (c2963aw != null) {
            c2963aw.m13059a(context, viewGroup, this);
        }
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void setImuType(EnumC3124fd enumC3124fd) {
        C2926ac c2926ac = this.f14274jK;
        if (c2926ac != null) {
            c2926ac.m12862e(enumC3124fd.getTypeValue());
        }
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.arrender.IRenderer
    public /* bridge */ /* synthetic */ void setInputMatrix(float[] fArr) {
        super.setInputMatrix(fArr);
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void setInteractionCallback(ARPDataInteraction.InterfaceC2947b interfaceC2947b) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null) {
            aRPEngine.setInteraction(interfaceC2947b);
        }
    }

    @Override // com.baidu.p055ar.AbstractC2983be
    public /* bridge */ /* synthetic */ void setLocalDeviceGrade(int i10) {
        super.setLocalDeviceGrade(i10);
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void setNativeWebViewUseable(Context context, ViewGroup viewGroup) {
        C2963aw c2963aw = this.f14275jL;
        if (c2963aw != null) {
            c2963aw.m13060b(context, viewGroup, null);
        }
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void setOffScreenGuideWork(boolean z10) {
        IARPScene currentScene;
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || (currentScene = aRPEngine.getCurrentScene()) == null) {
            return;
        }
        currentScene.setOffScreenGuideWork(z10);
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void setRenderBlendInput(boolean z10) {
        this.f14232je = z10;
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null) {
            aRPEngine.setEngineBlendState(z10 ? 3 : 2);
        }
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void setRootNodeEulerAngle(float f10, float f11, float f12) {
        IARPNode rootNode;
        if (this.f14271jH == null) {
            return;
        }
        Vector3f vector3f = new Vector3f((float) ((((double) f10) * 3.141592653589793d) / 180.0d), (float) ((((double) f11) * 3.141592653589793d) / 180.0d), (float) ((((double) f12) * 3.141592653589793d) / 180.0d));
        IARPScene currentScene = this.f14271jH.getCurrentScene();
        if (currentScene == null || (rootNode = currentScene.getRootNode()) == null) {
            return;
        }
        rootNode.setEulerAnges(vector3f);
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void setRootNodeRotation(float f10, float f11, float f12) {
        IARPNode rootNode;
        if (this.f14271jH == null) {
            return;
        }
        Quaternion quaternion = new Quaternion();
        Quaternion quaternion2 = new Quaternion();
        quaternion2.setAxisAngle(new Vector3f(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f), f10);
        Quaternion quaternion3 = new Quaternion();
        quaternion3.setAxisAngle(new Vector3f(1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN), f11);
        Quaternion quaternion4 = new Quaternion();
        quaternion4.setAxisAngle(new Vector3f(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f), f12);
        quaternion.multiplyByQuat(quaternion2);
        quaternion.multiplyByQuat(quaternion3);
        quaternion.multiplyByQuat(quaternion4);
        Vector4f vector4f = new Vector4f();
        quaternion.toAxisAngle(vector4f);
        vector4f.setW((float) Math.toRadians(vector4f.getW()));
        IARPScene currentScene = this.f14271jH.getCurrentScene();
        if (currentScene == null || (rootNode = currentScene.getRootNode()) == null) {
            return;
        }
        rootNode.setRotation(vector4f);
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void setSkeletonData(HashMap<String, List<Double>> map) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null) {
            aRPEngine.setSkeletionData(map);
        }
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.arrender.IRenderer
    public /* bridge */ /* synthetic */ void setStateListener(DuMixStateListener duMixStateListener) {
        super.setStateListener(duMixStateListener);
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void setSyncFrameTimestamp(long j10) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || aRPEngine.getARPRenderer() == null) {
            return;
        }
        this.f14271jH.getARPRenderer().setAlgoPts(j10);
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void setTouchEnable(boolean z10) {
        C2934ak c2934ak = this.f14247jn;
        if (c2934ak != null) {
            c2934ak.m12964m(z10);
        }
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void updateDeviceOrientation() {
        onRotateOrientation(OrientationManager.getGlobalOrientation());
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public String updateFilterCase(String str) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null) {
            return aRPEngine.adjustFilterWithCasePathParam(str);
        }
        return null;
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void updateFilterData(C2987bh c2987bh) {
        if (this.f14271jH == null || c2987bh == null || m13119a(c2987bh) || this.f14283jT) {
            C3264kf.m14458b("ARRenderer", "updateFilterData error!!!");
            return;
        }
        int i10 = AnonymousClass6.f14242jk[c2987bh.m13163bK().ordinal()];
        if (i10 == 1) {
            this.f14271jH.adjustFilterWithIntParam(c2987bh.getFilterName(), c2987bh.m13161bI(), ((Integer) c2987bh.m13162bJ()).intValue(), c2987bh.getTimestamp());
            return;
        }
        if (i10 == 2) {
            Object objM13162bJ = c2987bh.m13162bJ();
            this.f14271jH.adjustFilterWithFloatParam(c2987bh.getFilterName(), c2987bh.m13161bI(), objM13162bJ instanceof Double ? (float) ((Double) objM13162bJ).doubleValue() : ((Float) objM13162bJ).floatValue(), c2987bh.getTimestamp());
        } else if (i10 == 3) {
            this.f14271jH.adjustFilterWithFloatArrayParam(c2987bh.getFilterName(), c2987bh.m13161bI(), (float[]) c2987bh.m13162bJ(), c2987bh.getTimestamp());
        } else if (i10 != 4) {
            C3264kf.m14458b("ARRenderer", "updateFilterData filterData.getAdjustValueType() error!!!");
        } else {
            this.f14271jH.adjustFilterWithStringParam(c2987bh.getFilterName(), c2987bh.m13161bI(), (String) c2987bh.m13162bJ(), c2987bh.getTimestamp());
        }
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void updateFilterNodeData(C2988bi c2988bi) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || aRPEngine.getARPRenderer() == null || c2988bi == null) {
            C3264kf.m14458b("ARRenderer", "updateFilterNodeData error!!!");
            return;
        }
        this.f14226iY = c2988bi;
        if (this.f14225iX == null) {
            this.f14225iX = new Runnable() { // from class: com.baidu.ar.bb.2
                @Override // java.lang.Runnable
                public void run() {
                    C2988bi c2988bi2 = C2980bb.this.f14226iY;
                    if (c2988bi2 == null || TextUtils.isEmpty(c2988bi2.getNodeName()) || C2980bb.this.f14226iY.m13164bL() == null) {
                        return;
                    }
                    C2980bb c2980bb = C2980bb.this;
                    if (c2980bb.f14271jH == null || c2980bb.m13119a(c2980bb.f14226iY)) {
                        return;
                    }
                    C2980bb c2980bb2 = C2980bb.this;
                    c2980bb2.f14271jH.updateNodeUniform(c2980bb2.f14226iY.getNodeName(), C2980bb.this.f14226iY.m13164bL());
                }
            };
        }
        this.f14271jH.getARPRenderer().cancelAysncRenderTask(this.f14225iX);
        this.f14271jH.getARPRenderer().runAsyncOnRenderContext(this.f14225iX);
    }

    @Override // com.baidu.p055ar.AbstractC2983be
    public /* bridge */ /* synthetic */ void updatePixelReader(PixelReadParams pixelReadParams, PixelRotation pixelRotation) {
        super.updatePixelReader(pixelReadParams, pixelRotation);
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void updateRenderCameraData(C2990bk c2990bk) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || aRPEngine.getARPRenderer() == null || c2990bk == null || m13119a(c2990bk)) {
            C3264kf.m14458b("ARRenderer", "updateRenderCameraData error!!!");
            return;
        }
        this.f14228ja = c2990bk;
        if (this.f14227iZ == null) {
            this.f14227iZ = new Runnable() { // from class: com.baidu.ar.bb.3
                @Override // java.lang.Runnable
                public void run() {
                    IARPCamera activeCamera;
                    IARPScene currentScene = C2980bb.this.f14271jH.getCurrentScene();
                    if (currentScene == null || (activeCamera = currentScene.getActiveCamera()) == null) {
                        return;
                    }
                    activeCamera.setViewMatrix(C2980bb.this.f14228ja.getMatrix());
                }
            };
        }
        this.f14271jH.getARPRenderer().cancelAysncRenderTask(this.f14227iZ);
        this.f14271jH.getARPRenderer().runAsyncOnRenderContext(this.f14227iZ);
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void updateRenderNodeData(C2991bl c2991bl, boolean z10) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || aRPEngine.getARPRenderer() == null || c2991bl == null || m13119a(c2991bl)) {
            C3264kf.m14458b("ARRenderer", "updateRenderNodeData error!!!");
            return;
        }
        if (!z10) {
            this.f14271jH.updateAlgoDataToNode(c2991bl.getWidth(), c2991bl.getHeight(), c2991bl.m13176bP());
            return;
        }
        this.f14224iW = c2991bl;
        if (this.f14223iV == null) {
            this.f14223iV = new Runnable() { // from class: com.baidu.ar.bb.1
                @Override // java.lang.Runnable
                public void run() {
                    C2980bb c2980bb = C2980bb.this;
                    c2980bb.f14271jH.updateAlgoDataToNode(c2980bb.f14224iW.getWidth(), C2980bb.this.f14224iW.getHeight(), C2980bb.this.f14224iW.m13176bP());
                }
            };
        }
        this.f14271jH.getARPRenderer().cancelAysncRenderTask(this.f14223iV);
        this.f14271jH.getARPRenderer().runAsyncOnRenderContext(this.f14223iV);
    }

    @Override // com.baidu.p055ar.arrender.IARRenderer
    public void updateTransforms(Matrixf4x4 matrixf4x4) {
        IARPScene currentScene;
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || (currentScene = aRPEngine.getCurrentScene()) == null) {
            return;
        }
        currentScene.getActiveCamera().setTransform(matrixf4x4);
    }

    public C2980bb(Context context, Looper looper, C3140fs c3140fs, String str) {
        this(context, looper, c3140fs, null, str);
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.arrender.IRenderer
    public /* bridge */ /* synthetic */ void render() {
        super.render();
    }

    @Override // com.baidu.p055ar.AbstractC2983be
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo13114a(DuMixInput duMixInput, DuMixOutput duMixOutput) {
        super.mo13114a(duMixInput, duMixOutput);
    }

    /* JADX INFO: renamed from: a */
    public void m13115a(a aVar) {
        this.f14222iU = aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m13116a(b bVar) {
        this.f14221ar = bVar;
    }

    @Override // com.baidu.p055ar.AbstractC2983be
    /* JADX INFO: renamed from: a */
    public void mo13117a(Object obj, int i10, int i11) {
        super.mo13117a(obj, i10, i11);
        a aVar = this.f14222iU;
        if (aVar != null) {
            aVar.onInputSizeChange(i10, i11);
        }
    }

    @Override // com.baidu.p055ar.AbstractC2983be
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo13118a(JSONObject jSONObject) {
        super.mo13118a(jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public boolean m13119a(C3345n c3345n) {
        if (c3345n.m14752ap()) {
            return false;
        }
        return m13107b(c3345n) || m13110c(c3345n);
    }

    @Override // com.baidu.p055ar.AbstractViewOnTouchListenerC2982bd, com.baidu.p055ar.AbstractC2983be
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ void mo13120b(Object obj, int i10, int i11) {
        super.mo13120b(obj, i10, i11);
    }

    /* JADX INFO: renamed from: b */
    private boolean m13107b(C3345n c3345n) {
        List<String> list = this.f14220U;
        return list == null || !list.contains(c3345n.m14749am());
    }
}
