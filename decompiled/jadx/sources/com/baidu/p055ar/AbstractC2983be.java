package com.baidu.p055ar;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.baidu.p055ar.arplay.core.engine.ARPEngine;
import com.baidu.p055ar.arplay.core.engine.ARPEngineParams;
import com.baidu.p055ar.arplay.core.pixel.PixelReadListener;
import com.baidu.p055ar.arplay.core.pixel.PixelReadParams;
import com.baidu.p055ar.arplay.core.pixel.PixelRotation;
import com.baidu.p055ar.arplay.core.renderer.IARPRenderer;
import com.baidu.p055ar.arrender.Texture;
import com.baidu.p055ar.bean.RotationType;
import com.baidu.p055ar.bean.Size;
import com.baidu.p055ar.libloader.ILibLoader;
import java.io.File;
import java.lang.ref.SoftReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.be */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC2983be implements SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: F */
    C3140fs f14262F;

    /* JADX INFO: renamed from: ax */
    DuMixInput f14263ax;

    /* JADX INFO: renamed from: ay */
    DuMixOutput f14264ay;

    /* JADX INFO: renamed from: bk */
    String f14266bk;

    /* JADX INFO: renamed from: jD */
    private C2992bm f14267jD;

    /* JADX INFO: renamed from: jH */
    ARPEngine f14271jH;

    /* JADX INFO: renamed from: jJ */
    C2966az f14273jJ;

    /* JADX INFO: renamed from: jK */
    C2926ac f14274jK;

    /* JADX INFO: renamed from: jL */
    C2963aw f14275jL;

    /* JADX INFO: renamed from: jM */
    boolean f14276jM;

    /* JADX INFO: renamed from: jN */
    private String f14277jN;

    /* JADX INFO: renamed from: jO */
    private int f14278jO;

    /* JADX INFO: renamed from: jP */
    private Size f14279jP;

    /* JADX INFO: renamed from: jQ */
    protected EGLContext f14280jQ;

    /* JADX INFO: renamed from: jR */
    DuMixStateListener f14281jR;
    Context mContext;

    /* JADX INFO: renamed from: jE */
    private boolean f14268jE = false;

    /* JADX INFO: renamed from: jF */
    private boolean f14269jF = false;

    /* JADX INFO: renamed from: jG */
    private long f14270jG = 0;

    /* JADX INFO: renamed from: bf */
    String f14265bf = "filter_pipeline = function()\n\n    fm = ae.FilterManager:get_instance();\n\n    global_copy_filter = fm:create_filter(\"Tex2DFilter\", \"globalTex2DFilter\", true);\n    gl_makeup_filer = fm:create_filter(\"BeautyMakeupFilter\",\"globalBeautyMakeupFilter\",true);\n\n    skin_filter = fm:create_filter(\"SkinFilter\", \"globalSkinFilter\", true);\n    engine_filter = fm:create_filter(\"EngineFilter\", \"globalEngineFilter\", true);\n    fm:update_property_int(engine_filter, \"is_enable\", 0);\n    face_filter = fm:create_filter(\"FaceFilter\", \"globalFaceFilter\", true);\n    lut_filter = fm:create_filter(\"LUTFilter\", \"globalLutFilter\", true);\n    tune_color_filter = fm:create_filter(\"TuneColorFilter\", \"globalTuneColorFilter\", true);\n    fm:reset_pipeline();\n    fm:connect_filters_by_id(skin_filter, gl_makeup_filer);\n    fm:connect_filters_by_id(skin_filter, global_copy_filter);\n    fm:connect_filters_by_id(global_copy_filter, gl_makeup_filer);\n    fm:connect_filters_by_id(gl_makeup_filer, face_filter);\n    fm:connect_filters_by_id(face_filter, tune_color_filter);\n    fm:connect_filters_by_id(tune_color_filter, engine_filter);\n    fm:connect_filters_by_id(engine_filter, lut_filter);\n\n    fm:connect_filter_to_camera(skin_filter);\n    fm:connect_filter_to_output(lut_filter);\n\nend\nfilter_pipeline()\n\n";

    /* JADX INFO: renamed from: jI */
    volatile boolean f14272jI = false;
    String mCasePath = null;

    /* JADX INFO: renamed from: jS */
    private boolean f14282jS = false;

    /* JADX INFO: renamed from: jT */
    protected boolean f14283jT = false;

    /* JADX INFO: renamed from: jU */
    volatile boolean f14284jU = false;

    /* JADX INFO: renamed from: jV */
    volatile boolean f14285jV = false;

    /* JADX INFO: renamed from: jW */
    private boolean f14286jW = false;

    public AbstractC2983be(Context context, C3140fs c3140fs, EGLContext eGLContext, String str) {
        this.f14266bk = null;
        this.f14280jQ = null;
        C3264kf.m14459c("AbstractRenderer", "create start!!!");
        this.mContext = context;
        this.f14262F = c3140fs;
        this.f14280jQ = eGLContext;
        this.f14274jK = new C2926ac(context);
        this.f14275jL = C2963aw.m13047bi();
        this.f14273jJ = new C2966az(context);
        C3229iy.m14224b(this.f14262F);
        this.f14266bk = str;
        ARPEngine aRPEngine = ARPEngine.getInstance();
        this.f14271jH = aRPEngine;
        aRPEngine.setContext(new SoftReference<>(context));
        C3264kf.m14459c("AbstractRenderer", "create end!!!");
    }

    /* JADX INFO: renamed from: K */
    private void m13139K(String str) throws Throwable {
        C2963aw c2963aw = this.f14275jL;
        if (c2963aw != null) {
            c2963aw.m13058H(str);
            File file = new File(str, "res/webview");
            if (file.exists()) {
                File file2 = new File(this.mContext.getFilesDir(), "ar/res/webview");
                C3271km.m14483d(file2);
                C3271km.m14481b(file, file2, true);
            }
        }
    }

    /* JADX INFO: renamed from: bC */
    private void m13144bC() {
        this.f14271jH.getARPRenderer().connectCameraWithTarget();
    }

    /* JADX INFO: renamed from: bD */
    private void m13145bD() {
        this.f14271jH.getARPRenderer().runLuaScriptStr(this.f14265bf);
    }

    /* JADX INFO: renamed from: bE */
    private void m13146bE() {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null && aRPEngine.getARPRenderer() != null) {
            this.f14271jH.getARPRenderer().runSyncOnRenderContext(new Runnable() { // from class: com.baidu.ar.be.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        DuMixInput duMixInput = AbstractC2983be.this.f14263ax;
                        if (duMixInput == null || duMixInput.getInputSurface() == null) {
                            return;
                        }
                        AbstractC2983be.this.f14285jV = false;
                        AbstractC2983be.this.f14263ax.getInputSurface().detachFromGLContext();
                    } catch (Exception unused) {
                        C3264kf.m14466u("AbstractRenderer", "releaseInput() surfaceTexture.detachFromGLContext() fail!!!");
                    }
                }
            });
        }
        DuMixInput duMixInput = this.f14263ax;
        if (duMixInput != null && duMixInput.getInputSurface() != null) {
            this.f14263ax.getInputSurface().setOnFrameAvailableListener(null);
            if (this.f14268jE) {
                this.f14263ax.getInputSurface().release();
            }
        }
        ARPEngine aRPEngine2 = this.f14271jH;
        if (aRPEngine2 == null || aRPEngine2.getARPRenderer() == null || this.f14270jG <= 0) {
            return;
        }
        this.f14271jH.getARPRenderer().destroyTexture(this.f14270jG);
    }

    /* JADX INFO: renamed from: bF */
    private void m13147bF() {
        DuMixOutput duMixOutput = this.f14264ay;
        if (duMixOutput != null && duMixOutput.getOutputSurface() != null && this.f14269jF) {
            boolean z10 = this.f14264ay.getOutputSurface() instanceof Surface;
            DuMixOutput duMixOutput2 = this.f14264ay;
            if (z10) {
                ((Surface) duMixOutput2.getOutputSurface()).release();
            } else if (duMixOutput2.getOutputSurface() instanceof SurfaceTexture) {
                ((SurfaceTexture) this.f14264ay.getOutputSurface()).release();
            }
        }
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || aRPEngine.getARPRenderer() == null || this.f14267jD == null) {
            return;
        }
        this.f14271jH.getARPRenderer().removeOutputTargetByAddr(this.f14267jD.m13178bQ());
    }

    /* JADX INFO: renamed from: bG */
    private void m13148bG() {
        IARPRenderer aRPRenderer;
        String strM13178bQ;
        PixelRotation pixelRotation;
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || aRPEngine.getARPRenderer() == null || this.f14267jD == null) {
            return;
        }
        boolean zIsScreenOrientationLandscape = C3278kt.isScreenOrientationLandscape(this.mContext);
        ARPEngine aRPEngine2 = this.f14271jH;
        if (zIsScreenOrientationLandscape) {
            aRPRenderer = aRPEngine2.getARPRenderer();
            strM13178bQ = this.f14267jD.m13178bQ();
            pixelRotation = PixelRotation.RotateLeft;
        } else {
            aRPRenderer = aRPEngine2.getARPRenderer();
            strM13178bQ = this.f14267jD.m13178bQ();
            pixelRotation = PixelRotation.NoRotation;
        }
        aRPRenderer.updateOutputSurfaceRotation(strM13178bQ, pixelRotation);
    }

    /* JADX INFO: renamed from: bz */
    private void m13149bz() {
        this.f14271jH.getARPRenderer().runSyncOnRenderContext(new Runnable() { // from class: com.baidu.ar.be.2
            @Override // java.lang.Runnable
            public void run() {
                int iCreateTexture = (int) AbstractC2983be.this.f14271jH.getARPRenderer().createTexture(3553, AbstractC2983be.this.f14264ay.getOutputWidth(), AbstractC2983be.this.f14264ay.getOutputHeight());
                C3264kf.m14459c("AbstractRenderer", "setup outputTextureId = " + iCreateTexture);
                AbstractC2983be.this.f14264ay.setOutputSurface(new SurfaceTexture(iCreateTexture));
            }
        });
    }

    /* JADX INFO: renamed from: J */
    public void mo13112J(String str) throws Throwable {
        C3264kf.m14459c("AbstractRenderer", "createCase() casePath = " + str);
        C2966az c2966az = this.f14273jJ;
        if (c2966az != null) {
            c2966az.m13073bm();
        }
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null) {
            aRPEngine.loadCaseWithResPath(str);
            DuMixOutput duMixOutput = this.f14264ay;
            if (duMixOutput != null) {
                changeOutputSize(duMixOutput.getOutputWidth(), this.f14264ay.getOutputHeight());
            }
        }
        this.mCasePath = str;
        m13139K(str);
    }

    /* JADX INFO: renamed from: a */
    public void m13152a(DuMixOutput duMixOutput, Object obj) {
        String strAddOutputSurface;
        Surface surface;
        if (duMixOutput.getOutputTexture() == null || duMixOutput.getOutputTexture().getId() == -1) {
            Surface surfaceM13142b = m13142b(duMixOutput, obj);
            strAddOutputSurface = this.f14271jH.getARPRenderer().addOutputSurface(surfaceM13142b, duMixOutput.getOutputWidth(), duMixOutput.getOutputHeight(), C2969ba.m13078a(duMixOutput.getRotationType(), duMixOutput.getMirriorType()), C2969ba.m13080a(duMixOutput.getScaleType()));
            surface = surfaceM13142b;
        } else {
            strAddOutputSurface = this.f14271jH.getARPRenderer().addOutputTarget(duMixOutput.getOutputTexture().getType(), duMixOutput.getOutputTexture().getId(), duMixOutput.getOutputWidth(), duMixOutput.getOutputHeight(), C2969ba.m13078a(this.f14264ay.getRotationType(), this.f14264ay.getMirriorType()));
            surface = null;
        }
        C2992bm c2992bm = new C2992bm(duMixOutput);
        this.f14267jD = c2992bm;
        c2992bm.setSurface(surface);
        this.f14267jD.m13177M(strAddOutputSurface);
        if (duMixOutput.isFitScreenAuto()) {
            m13148bG();
        }
        Size sizeM13151a = m13151a(m13150a(this.f14263ax), this.f14264ay);
        this.f14271jH.setWindowSize(sizeM13151a.getWidth(), sizeM13151a.getHeight());
    }

    /* JADX INFO: renamed from: b */
    public void mo13120b(Object obj, int i10, int i11) {
        if (obj == null || i10 <= 0 || i11 <= 0 || this.f14264ay == null || !this.f14272jI) {
            C3264kf.m14458b("AbstractRenderer", "changeOutputSurface error!!!");
            return;
        }
        m13147bF();
        if (obj instanceof SurfaceTexture) {
            this.f14264ay.setOutputSurface((SurfaceTexture) obj);
        } else if (obj instanceof SurfaceHolder) {
            this.f14264ay.setOutputSurface((SurfaceHolder) obj);
        } else {
            if (!(obj instanceof Surface)) {
                C3264kf.m14458b("AbstractRenderer", "changeOutputSurface error!!! As outputSurface is not a surface!!!");
                return;
            }
            this.f14264ay.setOutputSurface((Surface) obj);
        }
        this.f14264ay.setOutputWidth(i10);
        this.f14264ay.setOutputHeight(i11);
        DuMixInput duMixInput = this.f14263ax;
        if (duMixInput == null || duMixInput.getInputSurface() != null || this.f14263ax.getInputTexture() != null) {
            m13152a(this.f14264ay, obj);
            return;
        }
        Surface surface = new Surface((SurfaceTexture) obj);
        String strAddOutputSurface = ARPEngine.getInstance().getARPRenderer().addOutputSurface(surface, i10, i11, C3278kt.isScreenOrientationLandscape(this.mContext) ? PixelRotation.RotateLeft : PixelRotation.NoRotation);
        C2992bm c2992bm = new C2992bm(this.f14264ay);
        this.f14267jD = c2992bm;
        c2992bm.setSurface(surface);
        this.f14267jD.m13177M(strAddOutputSurface);
    }

    /* JADX INFO: renamed from: bA */
    public void m13153bA() {
        this.f14282jS = true;
        C3135fn.require("dumixar");
        C3135fn.setLibReadyListener("dumixar", new ILibLoader.InterfaceC3297c() { // from class: com.baidu.ar.be.3
            @Override // com.baidu.p055ar.libloader.ILibLoader.InterfaceC3297c
            public void onError() {
            }

            @Override // com.baidu.p055ar.libloader.ILibLoader.InterfaceC3297c
            public void onReady() throws Throwable {
                AbstractC2983be.this.f14282jS = false;
                AbstractC2983be abstractC2983be = AbstractC2983be.this;
                if (abstractC2983be.f14283jT) {
                    return;
                }
                abstractC2983be.m13154bB();
            }
        });
    }

    /* JADX INFO: renamed from: bB */
    public void m13154bB() throws Throwable {
        if (this.f14271jH != null) {
            boolean zIsEmpty = TextUtils.isEmpty(this.f14277jN);
            ARPEngine aRPEngine = this.f14271jH;
            try {
                if (zIsEmpty) {
                    aRPEngine.setLocalDeviceGrade(this.f14278jO);
                } else {
                    aRPEngine.setConfig("grading", this.f14277jN);
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        m13145bD();
        mo13126bu();
    }

    /* JADX INFO: renamed from: bt */
    public void mo13125bt() {
        C3264kf.m14459c("AbstractRenderer", "destroyCase()");
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null) {
            aRPEngine.unloadCase();
        }
        m13145bD();
        ARPEngine aRPEngine2 = this.f14271jH;
        if (aRPEngine2 != null && aRPEngine2.getARPRenderer() != null) {
            this.f14271jH.getARPRenderer().purgeMemory();
        }
        this.mCasePath = null;
        C2963aw c2963aw = this.f14275jL;
        if (c2963aw != null) {
            c2963aw.m13058H(null);
        }
    }

    /* JADX INFO: renamed from: bu */
    public void mo13126bu() throws Throwable {
        DuMixInput duMixInput;
        C3264kf.m14459c("AbstractRenderer", "startARPEngine()");
        if (this.f14271jH == null) {
            this.f14271jH = ARPEngine.getInstance();
        }
        if (this.f14271jH != null && (duMixInput = this.f14263ax) != null && this.f14264ay != null) {
            Size sizeM13150a = m13150a(duMixInput);
            Size sizeM13151a = m13151a(sizeM13150a, this.f14264ay);
            ARPEngineParams aRPEngineParams = new ARPEngineParams();
            aRPEngineParams.setInputWidth(sizeM13150a.getWidth());
            aRPEngineParams.setInputHeight(sizeM13150a.getHeight());
            aRPEngineParams.setOutputWidth(sizeM13151a.getWidth());
            aRPEngineParams.setOutputHeight(sizeM13151a.getHeight());
            aRPEngineParams.setDensity(C3278kt.m14531w(this.mContext));
            if (this.f14263ax.isCameraInput()) {
                aRPEngineParams.setIsFrontCamera(this.f14263ax.isFrontCamera());
            }
            aRPEngineParams.setShaderDBPath(this.f14266bk);
            this.f14271jH.createEngine(aRPEngineParams);
        }
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null) {
            aRPEngine.resume();
        }
        C2966az c2966az = this.f14273jJ;
        if (c2966az != null) {
            c2966az.m13073bm();
        }
        try {
            C2926ac c2926ac = this.f14274jK;
            if (c2926ac != null) {
                c2926ac.start();
            }
        } catch (RuntimeException e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: bv */
    public void mo13127bv() {
        C3264kf.m14459c("AbstractRenderer", "stopARPEngine()");
        if (this.f14271jH == null || !this.f14272jI) {
            C3140fs c3140fs = this.f14262F;
            if (c3140fs != null) {
                c3140fs.handleMessage(7, 0, null);
            }
        } else {
            this.f14271jH.destroyEngine();
            this.f14272jI = false;
        }
        this.f14273jJ = null;
        C2926ac c2926ac = this.f14274jK;
        if (c2926ac != null) {
            c2926ac.release();
        }
    }

    /* JADX INFO: renamed from: bw */
    public boolean mo13128bw() {
        return this.f14282jS;
    }

    /* JADX INFO: renamed from: bx */
    public abstract void mo13138bx();

    /* JADX INFO: renamed from: c */
    public void m13155c(DuMixInput duMixInput) {
        if (duMixInput.getInputTexture() == null) {
            if (duMixInput.getInputSurface() != null) {
                m13140a(duMixInput.getInputSurface(), duMixInput.isCameraInput() ? 36197 : 3553, duMixInput.getInputWidth(), duMixInput.getInputHeight());
            }
        } else {
            if (duMixInput.getInputTexture().getId() == -1) {
                long jCreateTexture = this.f14271jH.getARPRenderer().createTexture(duMixInput.getInputTexture().getType(), duMixInput.getInputWidth(), duMixInput.getInputHeight());
                duMixInput.getInputTexture().setHandle(jCreateTexture);
                duMixInput.getInputTexture().setId(this.f14271jH.getARPRenderer().getTextureId(jCreateTexture));
            }
            this.f14271jH.getARPRenderer().setInputTexture(duMixInput.getInputTexture().getType(), duMixInput.getInputTexture().getId(), duMixInput.getInputWidth(), duMixInput.getInputHeight());
        }
    }

    public void changeOutput(DuMixOutput duMixOutput) {
        m13147bF();
        this.f14264ay = duMixOutput;
        m13152a(duMixOutput, (Object) null);
    }

    public void changeOutputSize(int i10, int i11) {
        DuMixOutput duMixOutput;
        C2992bm c2992bm;
        if (this.f14263ax == null || (duMixOutput = this.f14264ay) == null) {
            return;
        }
        if (duMixOutput.getOutputHeight() == i11 && this.f14264ay.getOutputWidth() == i10) {
            return;
        }
        C3264kf.m14459c("AbstractRenderer", "changeOutputSize() size = " + i10 + "x" + i11);
        Object outputSurface = this.f14264ay.getOutputSurface();
        if (outputSurface instanceof SurfaceTexture) {
            ((SurfaceTexture) outputSurface).setDefaultBufferSize(i10, i11);
        }
        this.f14264ay.setOutputWidth(i10);
        this.f14264ay.setOutputHeight(i11);
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null && aRPEngine.getARPRenderer() != null && (c2992bm = this.f14267jD) != null && !TextUtils.isEmpty(c2992bm.m13178bQ())) {
            this.f14271jH.getARPRenderer().addOutputSurface(this.f14267jD.getSurface(), i10, i11);
        }
        if (this.f14271jH != null) {
            Size sizeM13151a = m13151a(m13150a(this.f14263ax), this.f14264ay);
            this.f14271jH.setWindowSize(sizeM13151a.getWidth(), sizeM13151a.getHeight());
        }
        if (this.f14264ay.isFitScreenAuto()) {
            m13148bG();
        }
    }

    public void createPixelReader(PixelReadParams pixelReadParams, PixelReadListener pixelReadListener) {
        ARPEngine aRPEngine;
        if (!this.f14272jI || (aRPEngine = this.f14271jH) == null || aRPEngine.getARPRenderer() == null) {
            return;
        }
        C2969ba.m13083a(this.mContext, this.f14263ax.isFrontCamera(), pixelReadParams);
        this.f14271jH.getARPRenderer().createPixelReaderByPreFilterID(pixelReadParams, pixelReadListener);
    }

    public void destroyPixelReader(PixelReadParams pixelReadParams, PixelReadListener pixelReadListener) {
        ARPEngine aRPEngine;
        if (!this.f14272jI || (aRPEngine = this.f14271jH) == null || aRPEngine.getARPRenderer() == null) {
            return;
        }
        this.f14271jH.getARPRenderer().destroyPixelReaderByPreFilterID(pixelReadParams, pixelReadListener);
    }

    /* JADX INFO: renamed from: o */
    public void mo13129o(boolean z10) {
        this.f14272jI = z10;
    }

    /* JADX INFO: renamed from: p */
    public void mo13130p(boolean z10) {
        DuMixInput duMixInput = this.f14263ax;
        if (duMixInput == null) {
            return;
        }
        this.f14286jW = z10;
        if (z10) {
            Size sizeM13086b = C2969ba.m13086b(this.f14264ay.getOutputWidth(), this.f14264ay.getOutputHeight(), this.f14263ax.getInputHeight(), this.f14263ax.getInputWidth());
            this.f14279jP = sizeM13086b;
            this.f14271jH.setPreviewSize(sizeM13086b.getWidth(), this.f14279jP.getHeight());
            this.f14271jH.setWindowSize(this.f14264ay.getOutputWidth(), this.f14264ay.getOutputHeight());
            return;
        }
        this.f14279jP = null;
        Size sizeM13150a = m13150a(duMixInput);
        Size sizeM13151a = m13151a(sizeM13150a, this.f14264ay);
        this.f14271jH.setPreviewSize(sizeM13150a.getWidth(), sizeM13150a.getHeight());
        this.f14271jH.setWindowSize(sizeM13151a.getWidth(), sizeM13151a.getHeight());
    }

    public void pause() {
        C3264kf.m14459c("AbstractRenderer", "pause()");
        C2926ac c2926ac = this.f14274jK;
        if (c2926ac != null) {
            c2926ac.release();
        }
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null) {
            aRPEngine.pause();
        }
    }

    /* JADX INFO: renamed from: q */
    public void mo13131q(boolean z10) {
        this.f14283jT = z10;
    }

    public void release() {
        C3264kf.m14459c("AbstractRenderer", "release() start!!!");
        this.f14284jU = true;
        pause();
        C2963aw c2963aw = this.f14275jL;
        if (c2963aw != null) {
            c2963aw.release();
            this.f14275jL = null;
        }
        C3229iy.m14225c(this.f14262F);
        mo13127bv();
        this.f14281jR = null;
        m13146bE();
        this.f14263ax = null;
        m13147bF();
        this.f14264ay = null;
        this.f14267jD = null;
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null) {
            aRPEngine.destroy();
            this.f14271jH = null;
        }
        ARPEngine.releaseInstance();
        this.mContext = null;
        this.f14280jQ = null;
        C3264kf.m14459c("AbstractRenderer", "release() end!!!");
    }

    public void resume() {
        C3264kf.m14459c("AbstractRenderer", "resume()");
        try {
            this.f14274jK.start();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null) {
            aRPEngine.resume();
        }
    }

    public void setLocalDeviceGrade(int i10) {
        this.f14278jO = i10;
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine != null) {
            try {
                aRPEngine.setLocalDeviceGrade(i10);
            } catch (Throwable unused) {
            }
        }
    }

    public void updatePixelReader(PixelReadParams pixelReadParams, PixelRotation pixelRotation) {
        ARPEngine aRPEngine;
        if (!this.f14272jI || (aRPEngine = this.f14271jH) == null || aRPEngine.getARPRenderer() == null) {
            return;
        }
        pixelReadParams.setPixelRotate(pixelRotation);
        C2969ba.m13083a(this.mContext, this.f14263ax.isFrontCamera(), pixelReadParams);
        this.f14271jH.getARPRenderer().setPixelReaderRotation(pixelReadParams, pixelReadParams.getPixelRotate());
    }

    /* JADX INFO: renamed from: b */
    private Surface m13142b(DuMixOutput duMixOutput, Object obj) {
        Surface surface;
        Object outputSurface = duMixOutput.getOutputSurface();
        if (obj == null) {
            obj = outputSurface;
        }
        if (obj == null) {
            m13149bz();
            obj = this.f14264ay.getOutputSurface();
            this.f14269jF = true;
        }
        if (obj instanceof SurfaceHolder) {
            SurfaceHolder surfaceHolder = (SurfaceHolder) obj;
            surface = surfaceHolder.getSurface();
            duMixOutput.setOutputSurface(surfaceHolder);
        } else if (obj instanceof SurfaceTexture) {
            SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
            surfaceTexture.setDefaultBufferSize(duMixOutput.getOutputWidth(), duMixOutput.getOutputHeight());
            surface = new Surface(surfaceTexture);
            duMixOutput.setOutputSurface(surfaceTexture);
        } else if (obj instanceof Surface) {
            surface = (Surface) obj;
            duMixOutput.setOutputSurface(surface);
        } else {
            surface = null;
        }
        if (surface == null) {
            C3264kf.m14458b("AbstractRenderer", "initOutputSurface outputSurface error!!!");
        }
        return surface;
    }

    /* JADX INFO: renamed from: b */
    private boolean m13143b(DuMixInput duMixInput) {
        try {
            this.f14271jH.getARPRenderer().setUpEGLEnv(this.f14280jQ);
            if (duMixInput.getInputTexture() == null && duMixInput.getInputSurface() == null) {
                this.f14271jH.getARPRenderer().createNoInputSource();
            } else {
                this.f14271jH.getARPRenderer().setCameraFace(duMixInput.isFrontCamera());
                PixelRotation pixelRotationM13079a = C2969ba.m13079a(duMixInput.isFitCameraAuto(), duMixInput.getRotationType(), duMixInput.getMirriorType());
                EnumC2938ao enumC2938ao = EnumC2938ao.INTERNAL_OES_TEX;
                if ((duMixInput.getInputTexture() != null && duMixInput.getInputTexture().getType() == 3553) || (duMixInput.getInputSurface() != null && !duMixInput.isCameraInput())) {
                    enumC2938ao = EnumC2938ao.INTERNAL_2D_TEX;
                }
                boolean zIsSyncInputContent = duMixInput.isSyncInputContent();
                ARPEngine aRPEngine = this.f14271jH;
                if (zIsSyncInputContent) {
                    aRPEngine.getARPRenderer().createSyncInputSource(pixelRotationM13079a, enumC2938ao);
                } else {
                    aRPEngine.getARPRenderer().createInputSource(pixelRotationM13079a, enumC2938ao);
                }
            }
            Size sizeM13150a = m13150a(this.f14263ax);
            this.f14271jH.setPreviewSize(sizeM13150a.getWidth(), sizeM13150a.getHeight());
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public Size m13151a(Size size, DuMixOutput duMixOutput) {
        int width;
        int height;
        int outputWidth;
        int outputHeight;
        if (C3278kt.isScreenOrientationLandscape(this.mContext)) {
            width = size.getWidth();
            height = size.getHeight();
            outputWidth = duMixOutput.getOutputHeight();
            outputHeight = duMixOutput.getOutputWidth();
        } else {
            width = size.getWidth();
            height = size.getHeight();
            outputWidth = duMixOutput.getOutputWidth();
            outputHeight = duMixOutput.getOutputHeight();
        }
        return C2969ba.m13081a(width, height, outputWidth, outputHeight);
    }

    /* JADX INFO: renamed from: a */
    private void m13140a(final SurfaceTexture surfaceTexture, int i10, int i11, int i12) {
        final int textureId = this.f14271jH.getARPRenderer().getTextureId(this.f14271jH.getARPRenderer().createTexture(i10, i11, i12));
        surfaceTexture.setOnFrameAvailableListener(this);
        this.f14271jH.getARPRenderer().setInputTexture(i10, textureId, i11, i12);
        try {
            surfaceTexture.detachFromGLContext();
        } catch (Exception unused) {
            C3264kf.m14467v("AbstractRenderer", "attachInputSurface surfaceTexture.detachFromGLContext() fail!!!");
        }
        this.f14271jH.getARPRenderer().runSyncOnRenderContext(new Runnable() { // from class: com.baidu.ar.be.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    surfaceTexture.attachToGLContext(textureId);
                    AbstractC2983be.this.f14285jV = true;
                    surfaceTexture.updateTexImage();
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
        });
        surfaceTexture.setDefaultBufferSize(i11, i12);
        DuMixStateListener duMixStateListener = this.f14281jR;
        if (duMixStateListener != null) {
            duMixStateListener.onInputSurfaceTextureAttach(surfaceTexture);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo13114a(DuMixInput duMixInput, DuMixOutput duMixOutput) {
        ARPEngine aRPEngine;
        C3264kf.m14459c("AbstractRenderer", "setup() start");
        if (duMixInput == null || duMixOutput == null || (aRPEngine = this.f14271jH) == null || aRPEngine.getARPRenderer() == null) {
            return;
        }
        this.f14263ax = duMixInput;
        this.f14264ay = duMixOutput;
        C3135fn.require("dumixar");
        mo13138bx();
        if (m13143b(duMixInput)) {
            m13155c(duMixInput);
            m13152a(duMixOutput, (Object) null);
            m13144bC();
            m13153bA();
            C3264kf.m14459c("AbstractRenderer", "setup() end");
        }
    }

    /* JADX INFO: renamed from: a */
    public Size m13150a(DuMixInput duMixInput) {
        if (duMixInput == null) {
            C3264kf.m14458b("AbstractRenderer", "getEngineInputSize duMixInput is null!!!");
            return null;
        }
        Size size = this.f14279jP;
        if (size != null && size.getWidth() != 0 && this.f14279jP.getHeight() != 0) {
            return this.f14279jP;
        }
        Size size2 = new Size(duMixInput.getInputHeight(), duMixInput.getInputWidth());
        if (!duMixInput.isCameraInput() && (duMixInput.getRotationType() == RotationType.ROTATE_0 || duMixInput.getRotationType() == RotationType.ROTATE_180)) {
            size2.setWidth(duMixInput.getInputWidth());
            size2.setHeight(duMixInput.getInputHeight());
        }
        return size2;
    }

    /* JADX INFO: renamed from: a */
    public void mo13117a(Object obj, int i10, int i11) {
        if (this.f14263ax == null || this.f14271jH == null) {
            return;
        }
        m13146bE();
        this.f14263ax.setInputWidth(i10);
        this.f14263ax.setInputHeight(i11);
        if (obj instanceof SurfaceTexture) {
            this.f14263ax.setInputSurface((SurfaceTexture) obj);
        } else if (obj instanceof Texture) {
            this.f14263ax.setInputTexture((Texture) obj);
        }
        m13155c(this.f14263ax);
        mo13130p(this.f14286jW);
    }

    /* JADX INFO: renamed from: a */
    public void mo13118a(JSONObject jSONObject) {
        if (this.f14271jH == null || jSONObject == null) {
            return;
        }
        String string = jSONObject.toString();
        this.f14277jN = string;
        try {
            this.f14271jH.setConfig("grading", string);
        } catch (Throwable unused) {
        }
    }
}
