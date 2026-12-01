package com.baidu.p055ar;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.opengl.Matrix;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import com.baidu.p055ar.arplay.core.engine.ARPEngine;
import com.baidu.p055ar.arplay.core.renderer.OnRenderFinishedListener;
import com.baidu.p055ar.arplay.core.renderer.OnRenderStartedListener;
import com.baidu.p055ar.arrender.FrameRenderListener;
import com.baidu.p055ar.arrender.IRenderer;
import com.baidu.p055ar.bean.RotationType;
import com.baidu.p055ar.bean.ScaleType;
import com.baidu.p055ar.bean.Size;
import com.baidu.p055ar.bean.StorageType;
import com.baidu.p055ar.bean.Watermark;
import com.baidu.p055ar.statistic.StatisticApi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.baidu.ar.bd */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractViewOnTouchListenerC2982bd extends AbstractC2983be implements View.OnTouchListener, OnRenderFinishedListener, OnRenderStartedListener, IRenderer {

    /* JADX INFO: renamed from: ad */
    private InterfaceC2985bf f14245ad;

    /* JADX INFO: renamed from: jA */
    private float[] f14246jA;

    /* JADX INFO: renamed from: jn */
    C2934ak f14247jn;

    /* JADX INFO: renamed from: jo */
    private boolean f14248jo;

    /* JADX INFO: renamed from: jp */
    private C3212ii f14249jp;

    /* JADX INFO: renamed from: jq */
    private C3237jf f14250jq;

    /* JADX INFO: renamed from: jr */
    private C3139fr f14251jr;

    /* JADX INFO: renamed from: js */
    private ConcurrentHashMap<DuMixOutput, C2992bm> f14252js;

    /* JADX INFO: renamed from: jt */
    private List<FrameRenderListener> f14253jt;

    /* JADX INFO: renamed from: ju */
    private C2986bg f14254ju;

    /* JADX INFO: renamed from: jv */
    protected boolean f14255jv;

    /* JADX INFO: renamed from: jw */
    private C2989bj f14256jw;

    /* JADX INFO: renamed from: jx */
    boolean f14257jx;

    /* JADX INFO: renamed from: jy */
    float[] f14258jy;

    /* JADX INFO: renamed from: jz */
    private float[] f14259jz;

    /* JADX INFO: renamed from: com.baidu.ar.bd$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: jC */
        static final /* synthetic */ int[] f14261jC;

        static {
            int[] iArr = new int[Watermark.CoordinateType.values().length];
            f14261jC = iArr;
            try {
                iArr[Watermark.CoordinateType.LEFT_TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14261jC[Watermark.CoordinateType.LEFT_BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14261jC[Watermark.CoordinateType.RIGHT_TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14261jC[Watermark.CoordinateType.RIGHT_BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public AbstractViewOnTouchListenerC2982bd(Context context, Looper looper, C3140fs c3140fs, EGLContext eGLContext, String str) {
        super(context, c3140fs, eGLContext, str);
        this.f14248jo = false;
        this.f14253jt = Collections.synchronizedList(new ArrayList());
        this.f14255jv = false;
        this.f14257jx = false;
        this.f14258jy = new float[16];
        this.f14247jn = new C2934ak(Looper.getMainLooper());
        C3212ii c3212ii = new C3212ii(context);
        this.f14249jp = c3212ii;
        c3212ii.m14141b(this.f14262F);
        C3139fr c3139fr = new C3139fr();
        this.f14251jr = c3139fr;
        c3139fr.m13742b(this.f14262F);
        C3237jf c3237jf = new C3237jf(context);
        this.f14250jq = c3237jf;
        c3237jf.m14246b(this.f14262F);
        this.f14252js = new ConcurrentHashMap<>();
        boolean zIsScreenOrientationLandscape = C3278kt.isScreenOrientationLandscape(this.mContext);
        this.f14255jv = zIsScreenOrientationLandscape;
        this.f14247jn.setScreenOrientationLandscape(zIsScreenOrientationLandscape);
        this.f14256jw = new C2989bj(looper, c3140fs.m13748ei(), this.f14271jH.getARPRenderer());
        Matrix.setIdentityM(this.f14258jy, 0);
        this.f14271jH.getARPRenderer().setOnRenderStartedListener(this);
        this.f14271jH.getARPRenderer().setOnRenderFinishedListener(this);
    }

    /* JADX INFO: renamed from: a */
    private float[] m13135a(Watermark watermark, float f10, float f11, float f12, float f13) {
        float[] fArr = new float[4];
        Point startPoint = watermark.getStartPoint();
        float width = watermark.getBitmap().getWidth() * watermark.getScale();
        float height = watermark.getBitmap().getHeight() * watermark.getScale();
        int i10 = AnonymousClass2.f14261jC[watermark.getCoordinateType().ordinal()];
        if (i10 == 1) {
            fArr[0] = (startPoint.x + f12) / f10;
            fArr[1] = (startPoint.y + f13) / f11;
        } else if (i10 == 2) {
            fArr[0] = (startPoint.x + f12) / f10;
            fArr[1] = (((f11 - f13) - startPoint.y) - height) / f11;
        } else if (i10 == 3) {
            fArr[0] = (((f10 - f12) - startPoint.x) - width) / f10;
            fArr[1] = (startPoint.y + f13) / f11;
        } else if (i10 == 4) {
            fArr[0] = (((f10 - f12) - startPoint.x) - width) / f10;
            fArr[1] = (((f11 - f13) - startPoint.y) - height) / f11;
        }
        fArr[2] = width / f10;
        fArr[3] = height / f11;
        return fArr;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX INFO: renamed from: b */
    private void m13136b(DuMixInput duMixInput, DuMixOutput duMixOutput) {
        int width;
        Watermark watermark = duMixOutput.getWatermark();
        if (watermark.getRenderRect() != null || watermark.getStartPoint() == null) {
            return;
        }
        int outputWidth = duMixOutput.getOutputWidth();
        int outputHeight = duMixOutput.getOutputHeight();
        RotationType rotationType = duMixOutput.getRotationType();
        RotationType rotationType2 = RotationType.ROTATE_90;
        if (rotationType != rotationType2 && duMixOutput.getRotationType() != RotationType.ROTATE_270) {
            outputHeight = outputWidth;
            outputWidth = outputHeight;
        }
        int height = 0;
        if (duMixOutput.getScaleType() != ScaleType.CENTER_CROP || duMixInput == null) {
            width = 0;
        } else {
            int inputWidth = duMixInput.getInputWidth();
            int inputHeight = duMixInput.getInputHeight();
            if (duMixInput.getRotationType() == rotationType2 || duMixInput.getRotationType() == RotationType.ROTATE_270) {
                inputHeight = inputWidth;
                inputWidth = inputHeight;
            }
            new Size(outputHeight, outputWidth);
            Size sizeM13081a = C2969ba.m13081a(inputWidth, inputHeight, outputHeight, outputWidth);
            if (sizeM13081a.getWidth() != inputWidth) {
                width = (outputHeight - sizeM13081a.getWidth()) / 2;
            } else if (sizeM13081a.getHeight() != inputHeight) {
                height = (outputWidth - sizeM13081a.getHeight()) / 2;
                width = 0;
            } else {
                width = 0;
            }
        }
        watermark.setRenderRect(m13135a(watermark, outputHeight, outputWidth, width, height));
    }

    /* JADX INFO: renamed from: by */
    private void m13137by() {
        ARPEngine aRPEngine;
        ARPEngine aRPEngine2 = this.f14271jH;
        int i10 = 0;
        if (aRPEngine2 != null && aRPEngine2.getARPRenderer() != null) {
            this.f14271jH.getARPRenderer().setIsRender(false);
        }
        while (true) {
            aRPEngine = this.f14271jH;
            if (i10 >= 5) {
                break;
            }
            if (aRPEngine != null && aRPEngine.getARPRenderer() != null) {
                this.f14271jH.getARPRenderer().render(System.currentTimeMillis());
            }
            i10++;
        }
        if (aRPEngine != null && aRPEngine.getARPRenderer() != null) {
            this.f14271jH.getARPRenderer().setIsRender(true);
        }
        ARPEngine aRPEngine3 = this.f14271jH;
        if (aRPEngine3 == null || aRPEngine3.getARPRenderer() == null) {
            return;
        }
        this.f14271jH.getARPRenderer().render(System.currentTimeMillis());
    }

    @Override // com.baidu.p055ar.AbstractC2983be
    /* JADX INFO: renamed from: J */
    public void mo13112J(String str) {
        C3264kf.m14459c("ARRendererBase", "createCase() casePath = " + str);
        super.mo13112J(str);
        C3139fr c3139fr = this.f14251jr;
        if (c3139fr != null) {
            c3139fr.m13741af();
        }
        C3237jf c3237jf = this.f14250jq;
        if (c3237jf != null) {
            c3237jf.switchCase(str);
        }
    }

    public void addFrameRenderListener(FrameRenderListener frameRenderListener) {
        List<FrameRenderListener> list;
        if (frameRenderListener == null || (list = this.f14253jt) == null) {
            return;
        }
        list.add(frameRenderListener);
    }

    public void addOutputSurface(DuMixOutput duMixOutput) {
        ARPEngine aRPEngine;
        if (duMixOutput == null || duMixOutput.getOutputSurface() == null || (aRPEngine = this.f14271jH) == null || aRPEngine.getARPRenderer() == null || !(duMixOutput.getOutputSurface() instanceof Surface)) {
            C3264kf.m14458b("ARRendererBase", "addOutputSurface duMixOutput is error!!!");
            return;
        }
        C3264kf.m14459c("ARRendererBase", "addOutputSurface() surface = " + duMixOutput.getOutputSurface().hashCode() + " & width*height = " + duMixOutput.getOutputWidth() + "*" + duMixOutput.getOutputHeight() + " & rotation = " + duMixOutput.getRotationType() + " & mode = " + duMixOutput.getScaleType());
        String strAddOutputSurface = this.f14271jH.getARPRenderer().addOutputSurface((Surface) duMixOutput.getOutputSurface(), duMixOutput.getOutputWidth(), duMixOutput.getOutputHeight(), C2969ba.m13078a(duMixOutput.getRotationType(), duMixOutput.getMirriorType()), C2969ba.m13080a(duMixOutput.getScaleType()));
        m13134a(strAddOutputSurface, this.f14263ax, duMixOutput);
        C2992bm c2992bm = new C2992bm(duMixOutput);
        c2992bm.m13177M(strAddOutputSurface);
        ConcurrentHashMap<DuMixOutput, C2992bm> concurrentHashMap = this.f14252js;
        if (concurrentHashMap != null) {
            concurrentHashMap.put(duMixOutput, c2992bm);
        }
    }

    /* JADX INFO: renamed from: bs */
    public C3237jf mo13124bs() {
        return this.f14250jq;
    }

    @Override // com.baidu.p055ar.AbstractC2983be
    /* JADX INFO: renamed from: bt */
    public void mo13125bt() {
        C3264kf.m14459c("ARRendererBase", "destroyCase()");
        super.mo13125bt();
        C2989bj c2989bj = this.f14256jw;
        if (c2989bj != null) {
            c2989bj.m13173bM();
            this.f14256jw.m13174bN();
        }
        C3212ii c3212ii = this.f14249jp;
        if (c3212ii != null) {
            c3212ii.reset();
        }
    }

    @Override // com.baidu.p055ar.AbstractC2983be
    /* JADX INFO: renamed from: bu */
    public void mo13126bu() {
        C3264kf.m14459c("ARRendererBase", "startARPEngine()");
        super.mo13126bu();
        C2934ak c2934ak = this.f14247jn;
        if (c2934ak != null) {
            c2934ak.m12963l(true);
        }
    }

    @Override // com.baidu.p055ar.AbstractC2983be
    /* JADX INFO: renamed from: bx */
    public void mo13138bx() {
        if (this.f14264ay.getOutputFPS() > 0) {
            this.f14254ju = new C2986bg(this.f14264ay.getOutputFPS());
        }
        C2989bj c2989bj = this.f14256jw;
        if (c2989bj != null) {
            c2989bj.m13175i(this.f14264ay.getOutputWidth(), this.f14264ay.getOutputHeight());
        }
    }

    public void cancelAysncRenderTask(Runnable runnable) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || aRPEngine.getARPRenderer() == null || runnable == null) {
            return;
        }
        this.f14271jH.getARPRenderer().cancelAysncRenderTask(runnable);
    }

    @Override // com.baidu.p055ar.AbstractC2983be
    public void changeOutput(DuMixOutput duMixOutput) {
        super.changeOutput(duMixOutput);
        this.f14248jo = false;
    }

    @Override // com.baidu.p055ar.AbstractC2983be
    public void changeOutputSize(int i10, int i11) {
        super.changeOutputSize(i10, i11);
        this.f14248jo = false;
    }

    public InterfaceC3175h getLuaApplicationState() {
        return this.f14251jr;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || aRPEngine.getARPRenderer() == null || this.f14284jU) {
            return;
        }
        C2986bg c2986bg = this.f14254ju;
        if (c2986bg != null && !c2986bg.m13157bH()) {
            this.f14271jH.getARPRenderer().runSyncOnRenderContext(new Runnable() { // from class: com.baidu.ar.bd.1
                @Override // java.lang.Runnable
                public void run() {
                    DuMixInput duMixInput = AbstractViewOnTouchListenerC2982bd.this.f14263ax;
                    if (duMixInput == null || duMixInput.getInputSurface() == null) {
                        return;
                    }
                    AbstractViewOnTouchListenerC2982bd.this.f14263ax.getInputSurface().updateTexImage();
                }
            });
        } else if (this.f14285jV) {
            StatisticApi.getPerformanceApi().onFrameIn();
            this.f14271jH.getARPRenderer().render(surfaceTexture.getTimestamp());
            StatisticApi.getPerformanceApi().onFrameOut();
        }
    }

    public void onRenderFinished(long j10) {
        List<FrameRenderListener> list = this.f14253jt;
        if (list != null) {
            Iterator<FrameRenderListener> it = list.iterator();
            while (it.hasNext()) {
                it.next().onRenderFinished(j10);
            }
        }
    }

    public void onRenderStarted(long j10) {
        ARPEngine aRPEngine;
        boolean z10;
        List<FrameRenderListener> list = this.f14253jt;
        if (list != null) {
            Iterator<FrameRenderListener> it = list.iterator();
            while (it.hasNext()) {
                it.next().onRenderStarted(j10);
            }
        }
        DuMixInput duMixInput = this.f14263ax;
        if (duMixInput != null && duMixInput.getInputSurface() != null) {
            this.f14263ax.getInputSurface().updateTexImage();
            this.f14263ax.getInputSurface().getTransformMatrix(this.f14258jy);
        }
        DuMixInput duMixInput2 = this.f14263ax;
        if (duMixInput2 == null || !duMixInput2.isCameraInput() || (aRPEngine = this.f14271jH) == null || aRPEngine.getARPRenderer() == null) {
            return;
        }
        boolean z11 = true;
        if (this.f14259jz == null) {
            float[] fArr = new float[16];
            this.f14259jz = fArr;
            float[] fArr2 = this.f14258jy;
            System.arraycopy(fArr2, 0, fArr, 0, fArr2.length);
            this.f14257jx = this.f14263ax.isFrontCamera();
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f14246jA == null) {
            this.f14246jA = new float[16];
        }
        if (Arrays.equals(this.f14258jy, this.f14259jz)) {
            z11 = false;
        } else {
            this.f14257jx = !this.f14257jx;
            float[] fArr3 = this.f14258jy;
            System.arraycopy(fArr3, 0, this.f14259jz, 0, fArr3.length);
        }
        if (z10 || z11) {
            C2969ba.m13084a(this.mContext, this.f14246jA, this.f14257jx);
            this.f14271jH.getARPRenderer().setInputMatrix(this.f14246jA);
            mo13121b(this.f14257jx);
        }
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        C2934ak c2934ak = this.f14247jn;
        if (c2934ak == null) {
            return false;
        }
        if (!this.f14248jo) {
            if (view != null) {
                c2934ak.m12962f(view.getWidth(), view.getHeight());
            } else {
                DuMixOutput duMixOutput = this.f14264ay;
                if (duMixOutput != null) {
                    c2934ak.m12962f(duMixOutput.getOutputWidth(), this.f14264ay.getOutputHeight());
                }
            }
            this.f14248jo = true;
        }
        try {
            this.f14247jn.onTouchEvent(motionEvent);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return true;
    }

    @Override // com.baidu.p055ar.AbstractC2983be
    public void pause() {
        C3264kf.m14459c("ARRendererBase", "pause()");
        C2934ak c2934ak = this.f14247jn;
        if (c2934ak != null) {
            c2934ak.onPause();
        }
        super.pause();
    }

    @Override // com.baidu.p055ar.AbstractC2983be
    public void release() {
        C3212ii c3212ii = this.f14249jp;
        if (c3212ii != null) {
            c3212ii.release();
            this.f14249jp = null;
        }
        ConcurrentHashMap<DuMixOutput, C2992bm> concurrentHashMap = this.f14252js;
        if (concurrentHashMap != null) {
            concurrentHashMap.clear();
            this.f14252js = null;
        }
        List<FrameRenderListener> list = this.f14253jt;
        if (list != null) {
            list.clear();
            this.f14253jt = null;
        }
        C2934ak c2934ak = this.f14247jn;
        if (c2934ak != null) {
            c2934ak.release();
            this.f14247jn = null;
        }
        C2989bj c2989bj = this.f14256jw;
        if (c2989bj != null) {
            c2989bj.release();
            this.f14256jw = null;
        }
        C3139fr c3139fr = this.f14251jr;
        if (c3139fr != null) {
            c3139fr.release();
            this.f14251jr = null;
        }
        C3237jf c3237jf = this.f14250jq;
        if (c3237jf != null) {
            c3237jf.release();
            this.f14250jq = null;
        }
        this.f14254ju = null;
        this.f14245ad = null;
        this.f14258jy = null;
        this.f14246jA = null;
        this.f14259jz = null;
        super.release();
    }

    public void removeFrameRenderListener(FrameRenderListener frameRenderListener) {
        List<FrameRenderListener> list;
        if (frameRenderListener == null || (list = this.f14253jt) == null) {
            return;
        }
        list.remove(frameRenderListener);
    }

    public void removeOutputSurface(DuMixOutput duMixOutput) {
        if (duMixOutput == null || duMixOutput.getOutputSurface() == null || !(duMixOutput.getOutputSurface() instanceof Surface)) {
            C3264kf.m14458b("ARRendererBase", "removeOutputSurface duMixOutput is error!!!");
            return;
        }
        if (this.f14252js != null) {
            C3264kf.m14459c("ARRendererBase", "removeOutputSurface() surface = " + duMixOutput.getOutputSurface().hashCode());
            C2992bm c2992bmRemove = this.f14252js.remove(duMixOutput);
            ARPEngine aRPEngine = this.f14271jH;
            if (aRPEngine == null || aRPEngine.getARPRenderer() == null || c2992bmRemove == null || TextUtils.isEmpty(c2992bmRemove.m13178bQ())) {
                return;
            }
            this.f14271jH.getARPRenderer().removeOutputTargetByAddr(c2992bmRemove.m13178bQ());
        }
    }

    public void render() {
        DuMixInput duMixInput = this.f14263ax;
        if (duMixInput != null && duMixInput.isSingleFrame()) {
            m13137by();
        }
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || aRPEngine.getARPRenderer() == null) {
            return;
        }
        this.f14271jH.getARPRenderer().render(System.currentTimeMillis());
    }

    @Override // com.baidu.p055ar.AbstractC2983be
    public void resume() {
        C3264kf.m14459c("ARRendererBase", "resume()");
        super.resume();
        C2934ak c2934ak = this.f14247jn;
        if (c2934ak != null) {
            c2934ak.onResume();
        }
    }

    public void runAsyncOnRenderContext(Runnable runnable) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || aRPEngine.getARPRenderer() == null || runnable == null) {
            return;
        }
        this.f14271jH.getARPRenderer().runAsyncOnRenderContext(runnable);
    }

    public void runSyncOnRenderContext(Runnable runnable) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || aRPEngine.getARPRenderer() == null || runnable == null) {
            return;
        }
        this.f14271jH.getARPRenderer().runSyncOnRenderContext(runnable);
    }

    public void setCameraSwitchListener(InterfaceC2985bf interfaceC2985bf) {
        this.f14245ad = interfaceC2985bf;
    }

    public void setDefaultPipeLine(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f14265bf = "filter_pipeline = function()\n\n    fm = ae.FilterManager:get_instance();\n\n    global_copy_filter = fm:create_filter(\"Tex2DFilter\", \"globalTex2DFilter\", true);\n    gl_makeup_filer = fm:create_filter(\"BeautyMakeupFilter\",\"globalBeautyMakeupFilter\",true);\n\n    skin_filter = fm:create_filter(\"SkinFilter\", \"globalSkinFilter\", true);\n    engine_filter = fm:create_filter(\"EngineFilter\", \"globalEngineFilter\", true);\n    fm:update_property_int(engine_filter, \"is_enable\", 0);\n    face_filter = fm:create_filter(\"FaceFilter\", \"globalFaceFilter\", true);\n    lut_filter = fm:create_filter(\"LUTFilter\", \"globalLutFilter\", true);\n    tune_color_filter = fm:create_filter(\"TuneColorFilter\", \"globalTuneColorFilter\", true);\n    fm:reset_pipeline();\n    fm:connect_filters_by_id(skin_filter, gl_makeup_filer);\n    fm:connect_filters_by_id(skin_filter, global_copy_filter);\n    fm:connect_filters_by_id(global_copy_filter, gl_makeup_filer);\n    fm:connect_filters_by_id(gl_makeup_filer, face_filter);\n    fm:connect_filters_by_id(face_filter, tune_color_filter);\n    fm:connect_filters_by_id(tune_color_filter, engine_filter);\n    fm:connect_filters_by_id(engine_filter, lut_filter);\n\n    fm:connect_filter_to_camera(skin_filter);\n    fm:connect_filter_to_output(lut_filter);\n\nend\nfilter_pipeline()\n\n";
        } else {
            this.f14265bf = str;
        }
    }

    public void setInputMatrix(float[] fArr) {
        ARPEngine aRPEngine = this.f14271jH;
        if (aRPEngine == null || aRPEngine.getARPRenderer() == null) {
            return;
        }
        this.f14271jH.getARPRenderer().setInputMatrix(fArr);
    }

    public void setStateListener(DuMixStateListener duMixStateListener) {
        this.f14281jR = duMixStateListener;
    }

    /* JADX INFO: renamed from: a */
    private void m13134a(String str, DuMixInput duMixInput, DuMixOutput duMixOutput) {
        if (duMixOutput == null || duMixOutput.getWatermark() == null) {
            return;
        }
        m13133a(duMixOutput.getWatermark());
        if (duMixOutput.getWatermark().getBitmap() == null) {
            C3264kf.m14458b("ARRendererBase", "setWatermark error!!! As no watermark image!!!");
            return;
        }
        m13136b(duMixInput, duMixOutput);
        if (this.f14271jH == null || duMixOutput.getWatermark().getRenderRect() == null || duMixOutput.getWatermark().getRenderRect().length != 4) {
            return;
        }
        this.f14271jH.setWatermark(str, duMixOutput.getWatermark().getBitmap(), duMixOutput.getWatermark().getRenderRect());
    }

    @Override // com.baidu.p055ar.AbstractC2983be
    /* JADX INFO: renamed from: b */
    public void mo13120b(Object obj, int i10, int i11) {
        super.mo13120b(obj, i10, i11);
        this.f14248jo = false;
    }

    /* JADX INFO: renamed from: a */
    private void m13133a(Watermark watermark) {
        Bitmap bitmapM14470i;
        if (watermark.getBitmap() == null && !TextUtils.isEmpty(watermark.getFilePath())) {
            if (watermark.getStorageType() == StorageType.SDCARD) {
                bitmapM14470i = BitmapFactory.decodeFile(watermark.getFilePath());
            } else {
                bitmapM14470i = watermark.getStorageType() == StorageType.ASSETS ? C3267ki.m14470i(this.mContext, watermark.getFilePath()) : null;
            }
            watermark.setBitmap(bitmapM14470i);
        }
        if (watermark.getBitmap() == null || watermark.getRotationType() == RotationType.ROTATE_0) {
            return;
        }
        watermark.setBitmap(C3267ki.rotateBitmap(watermark.getBitmap(), watermark.getRotationType().getDegree()));
    }

    /* JADX INFO: renamed from: b */
    public void mo13121b(boolean z10) {
        InterfaceC2985bf interfaceC2985bf = this.f14245ad;
        if (interfaceC2985bf != null) {
            interfaceC2985bf.mo13156b(z10);
        }
    }
}
