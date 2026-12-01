package com.baidu.p055ar;

import android.content.Context;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.p055ar.ability.AbilityType;
import com.baidu.p055ar.arplay.core.engine.rotate.OrientationManager;
import com.baidu.p055ar.arplay.core.pixel.IPixelReader;
import com.baidu.p055ar.arplay.core.pixel.PixelReadListener;
import com.baidu.p055ar.arplay.core.pixel.PixelReadParams;
import com.baidu.p055ar.arplay.core.pixel.PixelRotation;
import com.baidu.p055ar.arrender.ARRenderFpsCallback;
import com.baidu.p055ar.arrender.FrameRenderListener;
import com.baidu.p055ar.arrender.IARRenderer;
import com.baidu.p055ar.arrender.IGLRenderer;
import com.baidu.p055ar.arrender.Texture;
import com.baidu.p055ar.auth.ARAuth;
import com.baidu.p055ar.auth.IAuthenticator;
import com.baidu.p055ar.auth.IDuMixAuthCallback;
import com.baidu.p055ar.auth.IOfflineAuthenticator;
import com.baidu.p055ar.bean.CaseModel;
import com.baidu.p055ar.bean.Watermark;
import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.content.IContentPlatform;
import com.baidu.p055ar.filter.FilterNode;
import com.baidu.p055ar.filter.FilterParam;
import com.baidu.p055ar.filter.FilterStateListener;
import com.baidu.p055ar.filter.IFilter;
import com.baidu.p055ar.libloader.ILibLoaderPlugin;
import com.baidu.p055ar.lua.LuaMsgListener;
import com.baidu.p055ar.photo.IPhoto;
import com.baidu.p055ar.photo.PhotoCallback;
import com.baidu.p055ar.record.IRecord;
import com.baidu.p055ar.record.RecordCallback;
import com.baidu.p055ar.statistic.StatisticApi;
import com.baidu.p055ar.statistic.StatisticConstants;
import com.baidu.p055ar.steploading.IStepLoading;
import com.zijun.voicelib.common.VoiceErrorCode;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class DuMixController implements IDuMix, IPixelReader, IFilter, IPhoto, IRecord {

    /* JADX INFO: renamed from: bA */
    private static volatile int f13722bA;

    /* JADX INFO: renamed from: bq */
    private static volatile DuMixController f13723bq;
    private static volatile Object sLock = new Object();

    /* JADX INFO: renamed from: D */
    private DefaultParams f13724D;

    /* JADX INFO: renamed from: F */
    private C3140fs f13725F;

    /* JADX INFO: renamed from: G */
    private C2980bb f13726G;

    /* JADX INFO: renamed from: W */
    private C3427p f13727W;

    /* JADX INFO: renamed from: aC */
    private C3006c f13728aC;

    /* JADX INFO: renamed from: ab */
    private C3101ej f13729ab;

    /* JADX INFO: renamed from: ax */
    private DuMixInput f13730ax;

    /* JADX INFO: renamed from: ay */
    private DuMixOutput f13731ay;

    /* JADX INFO: renamed from: az */
    protected DuMixCallback f13732az;

    /* JADX INFO: renamed from: br */
    private HandlerThread f13733br;

    /* JADX INFO: renamed from: bs */
    private Handler f13734bs;

    /* JADX INFO: renamed from: bt */
    private Handler f13735bt;

    /* JADX INFO: renamed from: bu */
    private DuMixCallback f13736bu;

    /* JADX INFO: renamed from: bv */
    private C3148g f13737bv;

    /* JADX INFO: renamed from: bw */
    private C3143fv f13738bw;

    /* JADX INFO: renamed from: bx */
    private OrientationManager f13739bx;

    /* JADX INFO: renamed from: by */
    private C3189hn f13740by;

    /* JADX INFO: renamed from: bz */
    private IContentPlatform f13741bz;

    /* JADX INFO: renamed from: k */
    private C3161gm f13742k;
    private Context mContext;

    /* JADX INFO: renamed from: com.baidu.ar.DuMixController$a */
    public class HandlerC2908a extends Handler {
        public HandlerC2908a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 3000:
                    DuMixController.this.m12750Q();
                    break;
                case 3001:
                    DuMixController.this.m12752S();
                    break;
                case 3002:
                    DuMixController.this.m12753T();
                    break;
                case 3003:
                    DuMixController.this.m12754U();
                    break;
                case VoiceErrorCode.LLM_RATE_LIMITED /* 3004 */:
                    DuMixController.this.m12762a((CaseModel) message.obj);
                    break;
                case VoiceErrorCode.LLM_INVALID_REQUEST /* 3005 */:
                    DuMixController.this.m12755V();
                    break;
                case 3006:
                    if (DuMixController.this.f13726G != null) {
                        DuMixController.this.f13726G.changeOutputSize(message.arg1, message.arg2);
                    }
                    break;
                case 3007:
                    DuMixController.this.f13731ay = (DuMixOutput) message.obj;
                    if (DuMixController.this.f13726G != null) {
                        DuMixController.this.f13726G.changeOutput(DuMixController.this.f13731ay);
                    }
                    break;
                case 3008:
                    if (DuMixController.this.f13726G != null) {
                        DuMixController.this.f13726G.pauseScene();
                    }
                    break;
                case 3009:
                    if (DuMixController.this.f13726G != null) {
                        DuMixController.this.f13726G.resumeScene();
                    }
                    break;
                case 3010:
                    if (DuMixController.this.f13726G != null) {
                        DuMixController.this.f13726G.mo13117a(message.obj, message.arg1, message.arg2);
                    }
                    break;
                case 3011:
                    if (DuMixController.this.f13726G != null) {
                        DuMixController.this.f13726G.addOutputSurface((DuMixOutput) message.obj);
                    }
                    break;
                case 3012:
                    if (DuMixController.this.f13726G != null) {
                        DuMixController.this.f13726G.removeOutputSurface((DuMixOutput) message.obj);
                    }
                    break;
            }
        }
    }

    private DuMixController(Context context, DefaultParams defaultParams) {
        this.mContext = context;
        if (defaultParams != null) {
            this.f13724D = defaultParams;
        } else {
            this.f13724D = new DefaultParams();
        }
        C3264kf.m14459c("DuMixController", "create DuMixController sState = " + f13722bA);
        if (f13722bA == 3) {
            synchronized (sLock) {
                try {
                    C3264kf.m14459c("DuMixController", "create DuMixController wait for release!");
                    sLock.wait(3000L);
                } catch (Exception unused) {
                    C3264kf.m14458b("DuMixController", "create DuMixController wait error!!!");
                }
            }
        }
        HandlerThread handlerThread = new HandlerThread("DuMixController");
        this.f13733br = handlerThread;
        handlerThread.start();
        this.f13734bs = new HandlerC2908a(this.f13733br.getLooper());
        C2994bo.m13179bR().m13180a(this.f13733br.getLooper());
        m12760a(this.mContext, this.f13724D);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public void m12750Q() {
        C3264kf.m14459c("DuMixController", "handleSetup() sState = " + f13722bA);
        if (f13722bA != 0 || this.f13737bv == null || this.f13726G == null || this.f13729ab == null || this.f13728aC == null || this.f13727W == null) {
            return;
        }
        f13722bA = 1;
        this.f13736bu = m12751R();
        this.f13737bv.m13800a(this.f13726G, this.f13728aC, this.f13729ab, this.f13725F);
        this.f13737bv.setup(this.f13730ax, this.f13731ay, this.f13736bu);
        StatisticApi.setPubParam(StatisticConstants.FRAME_DATA_FROM, this.f13730ax.isCameraInput() ? PixelReadParams.DEFAULT_FILTER_ID : "video");
        StatisticApi.onEventStart(StatisticConstants.EVENT_SDK_START);
        this.f13739bx.addOrientationListener(this.f13726G);
        this.f13739bx.enable();
        this.f13729ab.m13649a(this.f13726G);
        C3427p c3427p = this.f13727W;
        if (c3427p != null) {
            JSONObject jSONObjectM14984aq = c3427p.m14984aq();
            C2980bb c2980bb = this.f13726G;
            if (jSONObjectM14984aq != null) {
                c2980bb.mo13118a(jSONObjectM14984aq);
            } else {
                c2980bb.setLocalDeviceGrade(this.f13727W.m14985ar());
            }
        }
        this.f13728aC.m13274a(this.f13725F, this.f13726G);
        this.f13726G.mo13114a(this.f13730ax, this.f13731ay);
        this.f13737bv.m13801a(this.f13727W);
        this.f13737bv.m13796D();
    }

    /* JADX INFO: renamed from: R */
    private DuMixCallback m12751R() {
        return new DuMixCallback() { // from class: com.baidu.ar.DuMixController.1
            @Override // com.baidu.p055ar.DuMixCallback
            public void onCaseCreate(final boolean z10, final String str, final String str2) {
                if (DuMixController.this.f13735bt != null) {
                    DuMixController.this.f13735bt.post(new Runnable() { // from class: com.baidu.ar.DuMixController.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            DuMixCallback duMixCallback = DuMixController.this.f13732az;
                            if (duMixCallback != null) {
                                duMixCallback.onCaseCreate(z10, str, str2);
                            }
                        }
                    });
                }
            }

            @Override // com.baidu.p055ar.DuMixCallback
            public void onCaseDestroy() {
                if (DuMixController.this.f13735bt != null) {
                    DuMixController.this.f13735bt.post(new Runnable() { // from class: com.baidu.ar.DuMixController.1.3
                        @Override // java.lang.Runnable
                        public void run() {
                            DuMixCallback duMixCallback = DuMixController.this.f13732az;
                            if (duMixCallback != null) {
                                duMixCallback.onCaseDestroy();
                            }
                        }
                    });
                }
            }

            @Override // com.baidu.p055ar.DuMixCallback
            public void onError(final DuMixErrorType duMixErrorType, final String str, final String str2) {
                if (DuMixController.this.f13735bt != null) {
                    DuMixController.this.f13735bt.post(new Runnable() { // from class: com.baidu.ar.DuMixController.1.5
                        @Override // java.lang.Runnable
                        public void run() {
                            DuMixCallback duMixCallback = DuMixController.this.f13732az;
                            if (duMixCallback != null) {
                                duMixCallback.onError(duMixErrorType, str, str2);
                            }
                        }
                    });
                }
            }

            @Override // com.baidu.p055ar.DuMixCallback
            public void onRelease() {
                C3264kf.m14459c("DuMixController", "getDuMixCallbackProxy onRelease sState = " + DuMixController.f13722bA);
                int unused = DuMixController.f13722bA = 0;
                synchronized (DuMixController.sLock) {
                    try {
                        DuMixController.sLock.notifyAll();
                    } catch (Exception unused2) {
                        C3264kf.m14459c("DuMixController", "onRelease normal!!!");
                    }
                }
                if (DuMixController.this.f13735bt != null) {
                    DuMixController.this.f13735bt.post(new Runnable() { // from class: com.baidu.ar.DuMixController.1.4
                        @Override // java.lang.Runnable
                        public void run() {
                            DuMixCallback duMixCallback = DuMixController.this.f13732az;
                            if (duMixCallback != null) {
                                duMixCallback.onRelease();
                                DuMixController.this.f13732az = null;
                            }
                        }
                    });
                    DuMixController.this.f13735bt = null;
                }
            }

            @Override // com.baidu.p055ar.DuMixCallback
            public void onSetup(final boolean z10, final DuMixInput duMixInput, final DuMixOutput duMixOutput) {
                C3264kf.m14459c("DuMixController", "getDuMixCallbackProxy onSetup sState = " + DuMixController.f13722bA);
                int unused = DuMixController.f13722bA = z10 ? 2 : 0;
                if (DuMixController.this.f13737bv != null) {
                    DuMixController.this.f13737bv.m13797E();
                }
                if (DuMixController.this.f13735bt != null) {
                    DuMixController.this.f13735bt.post(new Runnable() { // from class: com.baidu.ar.DuMixController.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (DuMixController.this.f13732az != null) {
                                C3264kf.m14459c("DuMixController", "mDuMixCallback.onSetup()");
                                DuMixController.this.f13732az.onSetup(z10, duMixInput, duMixOutput);
                            }
                        }
                    });
                }
                synchronized (DuMixController.sLock) {
                    try {
                        DuMixController.sLock.notifyAll();
                    } catch (Exception unused2) {
                        C3264kf.m14459c("DuMixController", "onSetup normal!!!");
                    }
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public void m12752S() {
        if (f13722bA != 2) {
            return;
        }
        C3006c c3006c = this.f13728aC;
        if (c3006c != null) {
            c3006c.pause();
        }
        C2980bb c2980bb = this.f13726G;
        if (c2980bb != null) {
            c2980bb.pause();
        }
        OrientationManager orientationManager = this.f13739bx;
        if (orientationManager != null) {
            orientationManager.disable();
        }
        StatisticApi.pause();
        C3148g c3148g = this.f13737bv;
        if (c3148g != null) {
            c3148g.m13803o("pause");
        }
        C3161gm c3161gm = this.f13742k;
        if (c3161gm != null) {
            c3161gm.pause();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public void m12753T() {
        if (f13722bA != 2) {
            return;
        }
        C3148g c3148g = this.f13737bv;
        if (c3148g != null) {
            c3148g.m13803o("resume");
        }
        StatisticApi.resume();
        OrientationManager orientationManager = this.f13739bx;
        if (orientationManager != null) {
            orientationManager.enable();
        }
        C2980bb c2980bb = this.f13726G;
        if (c2980bb != null) {
            c2980bb.resume();
        }
        C3006c c3006c = this.f13728aC;
        if (c3006c != null) {
            c3006c.resume();
        }
        C3161gm c3161gm = this.f13742k;
        if (c3161gm != null) {
            c3161gm.resume();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public void m12754U() {
        C3264kf.m14459c("DuMixController", "handleRelease() sState = " + f13722bA);
        Handler handler = this.f13734bs;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f13734bs = null;
        }
        this.f13741bz = null;
        C3148g c3148g = this.f13737bv;
        if (c3148g != null) {
            c3148g.m13804v();
        }
        C3143fv c3143fv = this.f13738bw;
        if (c3143fv != null) {
            c3143fv.release();
            this.f13738bw = null;
        }
        C3101ej c3101ej = this.f13729ab;
        if (c3101ej != null) {
            c3101ej.clearAllFilter();
            this.f13729ab.release();
            this.f13729ab = null;
        }
        C3006c c3006c = this.f13728aC;
        if (c3006c != null) {
            c3006c.release();
            this.f13728aC = null;
        }
        C2980bb c2980bb = this.f13726G;
        if (c2980bb != null) {
            c2980bb.release();
            this.f13726G = null;
        }
        OrientationManager orientationManager = this.f13739bx;
        if (orientationManager != null) {
            orientationManager.destroy();
            this.f13739bx = null;
        }
        C3427p c3427p = this.f13727W;
        if (c3427p != null) {
            c3427p.release();
            this.f13727W = null;
        }
        C3135fn.release();
        ARAuth.release();
        StatisticApi.onEventEnd(StatisticConstants.EVENT_CASE_END);
        StatisticApi.onEventEnd(StatisticConstants.EVENT_SDK_END);
        StatisticApi.release();
        C3140fs c3140fs = this.f13725F;
        if (c3140fs != null) {
            c3140fs.destroy();
            this.f13725F = null;
        }
        C3148g c3148g2 = this.f13737bv;
        if (c3148g2 != null) {
            c3148g2.release();
            this.f13737bv = null;
        }
        C3161gm c3161gm = this.f13742k;
        if (c3161gm != null) {
            c3161gm.release();
            this.f13742k = null;
        }
        this.f13730ax = null;
        this.f13731ay = null;
        this.f13724D = null;
        this.f13736bu = null;
        this.mContext = null;
        C3264kf.m14459c("DuMixController", "handleRelease() end");
        HandlerThread handlerThread = this.f13733br;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.f13733br = null;
        }
        C3161gm c3161gm2 = this.f13742k;
        if (c3161gm2 != null) {
            c3161gm2.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public void m12755V() {
        if (this.f13737bv == null || f13722bA != 2) {
            C3264kf.m14458b("DuMixController", "handleClearCase DuMix has not setup!!!!!!");
        } else {
            this.f13737bv.clearCase();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m12760a(Context context, DefaultParams defaultParams) {
        C3264kf.m14459c("DuMixController", "createManagers start!!!");
        if (this.f13735bt == null) {
            this.f13735bt = new Handler(context.getMainLooper());
        }
        C3264kf.m14457ae(defaultParams.isLogEnable());
        C3263ke.setPackageName(context.getPackageName());
        if (this.f13739bx == null) {
            this.f13739bx = new OrientationManager(context);
        }
        StatisticApi.init(context);
        if (this.f13737bv == null) {
            C3148g c3148g = new C3148g(context, defaultParams, this.f13733br);
            this.f13737bv = c3148g;
            c3148g.m13798a(this);
        }
        if (this.f13727W == null) {
            C3427p c3427p = new C3427p(context);
            this.f13727W = c3427p;
            c3427p.m14987c(defaultParams.getGradingConfig());
        }
        if (this.f13729ab == null) {
            this.f13729ab = new C3101ej(defaultParams);
            this.f13728aC = new C3006c(context, this.f13733br.getLooper(), defaultParams, this.f13727W, this.f13729ab);
        }
        if (this.f13725F == null) {
            C3140fs c3140fs = new C3140fs(context);
            this.f13725F = c3140fs;
            c3140fs.setUserPlayAudio(defaultParams.isUserPlayAudio());
        }
        if (defaultParams.getOBRConfig() != null && this.f13742k == null) {
            this.f13742k = new C3161gm(this.mContext, this.f13725F, defaultParams.getOBRConfig());
        }
        if (this.f13726G == null) {
            boolean zIsUseTextureIO = defaultParams.isUseTextureIO();
            HandlerThread handlerThread = this.f13733br;
            this.f13726G = zIsUseTextureIO ? new C2981bc(context, handlerThread.getLooper(), this.f13725F, defaultParams.getShareContext(), defaultParams.get3dShaderDBPath()) : new C2980bb(context, handlerThread.getLooper(), this.f13725F, defaultParams.get3dShaderDBPath());
            if (!TextUtils.isEmpty(defaultParams.getRenderPipeline())) {
                this.f13726G.setDefaultPipeLine(defaultParams.getRenderPipeline());
            }
        }
        C3264kf.m14459c("DuMixController", "createManagers end!!!");
    }

    public static IAuthenticator getAsyncAuthenticator(String str, String str2, String str3) {
        return C2999bt.getAsyncAuthenticator(str, str2, str3);
    }

    public static IAuthenticator getAuthenticator() {
        return C2999bt.getAuthenticator();
    }

    public static DuMixController getInstance(Context context, DefaultParams defaultParams) {
        if (context == null) {
            C3264kf.m14458b("DuMixController", "getInstance() context must be set!!!");
            return null;
        }
        if (f13723bq == null) {
            synchronized (DuMixController.class) {
                try {
                    if (f13723bq == null) {
                        f13723bq = new DuMixController(context, defaultParams);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f13723bq;
    }

    public static IOfflineAuthenticator getOfflineAuthenticator() {
        return C2999bt.getOfflineAuthenticator();
    }

    public static String getSoDownLoadDir(Context context) {
        return C3148g.getSoDownLoadDir(context);
    }

    public static int getVersionCode() {
        return C3265kg.getVersionCode();
    }

    public static String getVersionName() {
        return C3265kg.getVersionName();
    }

    public boolean addAbility(String str, String str2, String str3) {
        C3006c c3006c = this.f13728aC;
        if (c3006c != null) {
            return c3006c.m13276a(str, Arrays.asList(str2), str3);
        }
        return false;
    }

    @Override // com.baidu.p055ar.IDuMix
    public void addFrameRenderListener(FrameRenderListener frameRenderListener) {
        C2980bb c2980bb = this.f13726G;
        if (c2980bb != null) {
            c2980bb.addFrameRenderListener(frameRenderListener);
        }
    }

    public boolean addLuaMsgListener(LuaMsgListener luaMsgListener) {
        C3140fs c3140fs = this.f13725F;
        if (c3140fs == null || c3140fs.m13748ei() == null) {
            return false;
        }
        return this.f13725F.m13748ei().addLuaMsgListener(luaMsgListener);
    }

    @Override // com.baidu.p055ar.IDuMix
    public void addOutput(DuMixOutput duMixOutput) {
        Handler handler;
        if (duMixOutput == null || (handler = this.f13734bs) == null) {
            return;
        }
        handler.sendMessage(handler.obtainMessage(3011, duMixOutput));
    }

    public boolean adjustAbility(AbilityType abilityType, HashMap<String, Object> map) {
        if (this.f13728aC == null || abilityType == null || f13722bA != 2) {
            return false;
        }
        return this.f13728aC.adjustAbility(abilityType.getTypeValue(), map);
    }

    @Override // com.baidu.p055ar.IDuMix
    public void changeInputSize(SurfaceTexture surfaceTexture, int i10, int i11) {
        C3264kf.m14459c("DuMixController", "changeInputSize width * height = " + i10 + " * " + i11 + " && texture = " + surfaceTexture);
        Handler handler = this.f13734bs;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(3010, i10, i11, surfaceTexture));
        }
    }

    @Override // com.baidu.p055ar.IDuMix
    public void changeOutput(DuMixOutput duMixOutput) {
        Handler handler;
        if (duMixOutput == null || (handler = this.f13734bs) == null) {
            return;
        }
        handler.sendMessage(handler.obtainMessage(3007, duMixOutput));
    }

    @Override // com.baidu.p055ar.IDuMix
    public void changeOutputObject(Object obj, int i10, int i11) {
        C2980bb c2980bb;
        if (obj == null || (c2980bb = this.f13726G) == null) {
            return;
        }
        c2980bb.mo13120b(obj, i10, i11);
    }

    @Override // com.baidu.p055ar.IDuMix
    public void changeOutputSize(int i10, int i11) {
        C3264kf.m14459c("DuMixController", "changeOutputSize width * height = " + i10 + " * " + i11);
        Handler handler = this.f13734bs;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(3006, i10, i11));
        }
    }

    @Deprecated
    public List<Integer> checkAuth(byte[] bArr, IDuMixAuthCallback iDuMixAuthCallback) {
        return ARAuth.checkAuth(this.mContext, bArr, iDuMixAuthCallback);
    }

    @Override // com.baidu.p055ar.filter.IFilter
    public void clearAllFilter() {
        if (this.f13729ab == null || f13722bA != 2) {
            return;
        }
        this.f13729ab.clearAllFilter();
    }

    @Override // com.baidu.p055ar.IDuMix
    public void clearCase() {
        C3264kf.m14459c("DuMixController", "AR clearCase");
        Handler handler = this.f13734bs;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(VoiceErrorCode.LLM_INVALID_REQUEST));
        }
    }

    @Override // com.baidu.p055ar.arplay.core.pixel.IPixelReader
    public void createPixelReader(PixelReadParams pixelReadParams, PixelReadListener pixelReadListener) {
        C3148g c3148g;
        C2980bb c2980bb;
        if ((f13722bA == 0 || f13722bA == 1) && (c3148g = this.f13737bv) != null) {
            c3148g.m13799a(pixelReadParams, pixelReadListener);
        } else {
            if (f13722bA != 2 || (c2980bb = this.f13726G) == null) {
                return;
            }
            c2980bb.createPixelReader(pixelReadParams, pixelReadListener);
        }
    }

    @Override // com.baidu.p055ar.arplay.core.pixel.IPixelReader
    public void destroyPixelReader(PixelReadParams pixelReadParams, PixelReadListener pixelReadListener) {
        C2980bb c2980bb = this.f13726G;
        if (c2980bb != null) {
            c2980bb.destroyPixelReader(pixelReadParams, pixelReadListener);
        }
    }

    public ARProxyManager getARProxyManager() {
        C3006c c3006c = this.f13728aC;
        if (c3006c != null) {
            return c3006c.getARProxyManager();
        }
        return null;
    }

    public IARRenderer getARRenderer() {
        C2980bb c2980bb = this.f13726G;
        if (c2980bb != null) {
            return c2980bb;
        }
        return null;
    }

    public List<String> getActiveAbilities() {
        if (this.f13728aC == null || f13722bA != 2) {
            return null;
        }
        return this.f13728aC.getActiveAbilities();
    }

    public IContentPlatform getContentPlatform() {
        if (this.f13741bz == null) {
            this.f13741bz = (IContentPlatform) C3276kr.m14516a("com.baidu.ar.content.ContentCloud", new Class[]{Context.class}, new Object[]{this.mContext});
        }
        return this.f13741bz;
    }

    public IGLRenderer getGLRenderer() {
        IARRenderer iARRenderer = this.f13726G;
        if (iARRenderer == null || !(iARRenderer instanceof IGLRenderer)) {
            return null;
        }
        return (IGLRenderer) iARRenderer;
    }

    public Map<String, Object> getGradingInfo() {
        C3427p c3427p = this.f13727W;
        if (c3427p != null) {
            return c3427p.getGradingInfo();
        }
        return null;
    }

    public IStepLoading getStepLoading() {
        C2980bb c2980bb = this.f13726G;
        if (c2980bb != null) {
            return c2980bb.mo13124bs();
        }
        return null;
    }

    public List<String> getSupportedAbilities() {
        if (this.f13728aC == null || f13722bA != 2) {
            return null;
        }
        return this.f13728aC.getSupportedAbilities();
    }

    public boolean isAbilityActive(AbilityType abilityType) {
        if (this.f13728aC == null || abilityType == null || f13722bA != 2) {
            return false;
        }
        return this.f13728aC.isAbilityActive(abilityType.getTypeValue());
    }

    public boolean isAbilitySupported(String str) {
        if (this.f13728aC == null || f13722bA != 2) {
            return false;
        }
        return this.f13728aC.isAbilitySupported(str);
    }

    @Override // com.baidu.p055ar.IDuMix
    public void loadCase(ARType aRType, String str, String str2) {
        C3264kf.m14459c("DuMixController", "AR loadCase");
        if (this.f13734bs != null) {
            CaseModel caseModel = new CaseModel(aRType, str, str2);
            Handler handler = this.f13734bs;
            handler.sendMessage(handler.obtainMessage(VoiceErrorCode.LLM_RATE_LIMITED, caseModel));
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.f13726G == null || f13722bA != 2) {
            return false;
        }
        return this.f13726G.onTouch(view, motionEvent);
    }

    @Override // com.baidu.p055ar.IDuMix
    public void pause() {
        C3264kf.m14459c("DuMixController", "AR pause");
        Handler handler = this.f13734bs;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(3001));
        }
    }

    @Override // com.baidu.p055ar.record.IRecord
    public void pauseRecord() {
        if (this.f13740by == null || f13722bA != 2) {
            return;
        }
        this.f13740by.pauseRecord();
    }

    @Override // com.baidu.p055ar.IDuMix
    public void pauseScene() {
        C3264kf.m14459c("DuMixController", "AR pauseScene");
        Handler handler = this.f13734bs;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(3008));
        }
    }

    @Override // com.baidu.p055ar.IDuMix
    public void release() {
        C3264kf.m14459c("DuMixController", "release() sState = " + f13722bA);
        C3153ge.m13827ew().release();
        if (f13722bA == 1) {
            C2980bb c2980bb = this.f13726G;
            if (c2980bb == null || !c2980bb.mo13128bw()) {
                synchronized (sLock) {
                    try {
                        C3264kf.m14459c("DuMixController", "release DuMixController wait for setup!");
                        sLock.wait(3000L);
                    } catch (Exception unused) {
                        C3264kf.m14458b("DuMixController", "release DuMixController wait error!!!");
                    }
                }
            } else {
                this.f13726G.mo13131q(true);
                Handler handler = this.f13734bs;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                    Handler handler2 = this.f13734bs;
                    handler2.sendMessage(handler2.obtainMessage(3003));
                }
                f13722bA = 0;
                f13723bq = null;
            }
        }
        if (f13722bA == 0) {
            f13723bq = null;
            return;
        }
        if (f13722bA == 3) {
            return;
        }
        if (f13722bA != 2) {
            C3264kf.m14458b("DuMixController", "release error!!!");
            return;
        }
        f13722bA = 3;
        Handler handler3 = this.f13734bs;
        if (handler3 != null) {
            handler3.removeCallbacksAndMessages(null);
            Handler handler4 = this.f13734bs;
            handler4.sendMessage(handler4.obtainMessage(3003));
        }
        f13723bq = null;
    }

    @Override // com.baidu.p055ar.IDuMix
    public void removeFrameRenderListener(FrameRenderListener frameRenderListener) {
        C2980bb c2980bb = this.f13726G;
        if (c2980bb != null) {
            c2980bb.removeFrameRenderListener(frameRenderListener);
        }
    }

    public boolean removeLuaMsgListener(LuaMsgListener luaMsgListener) {
        C3140fs c3140fs = this.f13725F;
        if (c3140fs == null || c3140fs.m13748ei() == null) {
            return false;
        }
        return this.f13725F.m13748ei().removeLuaMsgListener(luaMsgListener);
    }

    @Override // com.baidu.p055ar.IDuMix
    public void removeOutput(DuMixOutput duMixOutput) {
        Handler handler;
        if (duMixOutput == null || (handler = this.f13734bs) == null) {
            return;
        }
        handler.sendMessage(handler.obtainMessage(3012, duMixOutput));
    }

    @Override // com.baidu.p055ar.filter.IFilter
    public void resetAllFilter() {
        if (this.f13729ab == null || f13722bA != 2) {
            return;
        }
        this.f13729ab.resetAllFilter();
    }

    @Override // com.baidu.p055ar.IDuMix
    public void resume() {
        C3264kf.m14459c("DuMixController", "AR resume");
        Handler handler = this.f13734bs;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(3002));
        }
    }

    @Override // com.baidu.p055ar.record.IRecord
    public void resumeRecord() {
        if (this.f13740by == null || f13722bA != 2) {
            return;
        }
        this.f13740by.resumeRecord();
    }

    @Override // com.baidu.p055ar.IDuMix
    public void resumeScene() {
        C3264kf.m14459c("DuMixController", "AR resumeScene");
        Handler handler = this.f13734bs;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(3009));
        }
    }

    public boolean sendLuaScript2Engine(String str) {
        if (this.f13725F == null || f13722bA != 2) {
            return false;
        }
        this.f13725F.m13744aK(str);
        return true;
    }

    public boolean sendMsg2Lua(HashMap<String, Object> map) {
        if (this.f13725F == null || f13722bA != 2) {
            return false;
        }
        this.f13725F.m13745b(1902, map);
        return true;
    }

    public void setARRenderFpsCallback(ARRenderFpsCallback aRRenderFpsCallback) {
        C2980bb c2980bb = this.f13726G;
        if (c2980bb != null) {
            c2980bb.setARRenderFpsCallback(aRRenderFpsCallback);
        }
    }

    public void setAuthLicense(byte[] bArr, String str, String str2, String str3) {
        ARAuth.setAuthLicense(bArr, str, str2, str3);
    }

    public void setDefinedLuaListener(DefinedLuaListener definedLuaListener) {
        if (this.f13738bw == null) {
            this.f13738bw = new C3143fv(this.f13725F);
        }
        this.f13738bw.setDefinedLuaListener(definedLuaListener);
    }

    public void setDownloadComplete() {
        this.f13742k.setDownloadComplete();
    }

    @Override // com.baidu.p055ar.filter.IFilter
    public void setFilterStateListener(FilterStateListener filterStateListener) {
        C3101ej c3101ej = this.f13729ab;
        if (c3101ej != null) {
            c3101ej.setFilterStateListener(filterStateListener);
        }
    }

    public void setGLWebViewUseable(Context context, ViewGroup viewGroup) {
        C2980bb c2980bb = this.f13726G;
        if (c2980bb != null) {
            c2980bb.setGLWebViewUseable(context, viewGroup);
        }
    }

    public void setLibLoadPlugin(ILibLoaderPlugin iLibLoaderPlugin) {
        C3135fn.setLibLoadPlugin(iLibLoaderPlugin);
    }

    public void setMdlModelPath(String str) {
        C3006c c3006c = this.f13728aC;
        if (c3006c != null) {
            c3006c.setMdlModelPath(str);
        }
    }

    public void setNativeWebViewUseable(Context context, ViewGroup viewGroup) {
        C2980bb c2980bb = this.f13726G;
        if (c2980bb != null) {
            c2980bb.setNativeWebViewUseable(context, viewGroup);
        }
    }

    @Override // com.baidu.p055ar.record.IRecord
    public void setRecordWatermark(Watermark watermark) {
        if (f13722bA == 2) {
            if (this.f13740by == null && this.f13726G != null) {
                this.f13740by = new C3189hn(this.mContext, this.f13726G);
            }
            C3189hn c3189hn = this.f13740by;
            if (c3189hn != null) {
                c3189hn.setRecordWatermark(watermark);
            }
        }
    }

    @Override // com.baidu.p055ar.IDuMix
    public void setStateListener(DuMixStateListener duMixStateListener) {
        C2980bb c2980bb = this.f13726G;
        if (c2980bb != null) {
            c2980bb.setStateListener(duMixStateListener);
        }
    }

    @Override // com.baidu.p055ar.IDuMix
    public void setup(DuMixInput duMixInput, DuMixOutput duMixOutput, DuMixCallback duMixCallback) {
        C3153ge c3153geM13827ew;
        int i10;
        C3264kf.m14459c("DuMixController", "setup() sState = " + f13722bA);
        if (duMixInput == null || duMixOutput == null) {
            C3264kf.m14458b("DuMixController", "setup error!!! params maybe null!!!");
            if (duMixCallback != null) {
                duMixCallback.onSetup(false, duMixInput, duMixOutput);
                return;
            }
            return;
        }
        this.f13730ax = duMixInput;
        this.f13731ay = duMixOutput;
        this.f13732az = duMixCallback;
        DefaultParams defaultParams = this.f13724D;
        if (defaultParams == null || !defaultParams.isDigitalArEnable()) {
            c3153geM13827ew = C3153ge.m13827ew();
            i10 = 2;
        } else {
            c3153geM13827ew = C3153ge.m13827ew();
            i10 = 1;
        }
        c3153geM13827ew.m13828F(i10);
        Handler handler = this.f13734bs;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(3000));
        }
    }

    public boolean startAbility(AbilityType abilityType, HashMap<String, Object> map) {
        if (this.f13728aC == null || abilityType == null || f13722bA != 2) {
            return false;
        }
        return this.f13728aC.m13275a(abilityType.getTypeValue(), map, true);
    }

    @Override // com.baidu.p055ar.record.IRecord
    public void startRecord(String str, long j10, RecordCallback recordCallback) {
        DefaultParams defaultParams;
        if (f13722bA == 2) {
            if (this.f13740by == null && this.f13726G != null) {
                this.f13740by = new C3189hn(this.mContext, this.f13726G);
            }
            C3148g c3148g = this.f13737bv;
            if (c3148g != null) {
                c3148g.m13802n("start");
            }
            if (this.f13740by != null) {
                if (this.f13731ay != null && (defaultParams = this.f13724D) != null && defaultParams.isRecordAutoCrop()) {
                    this.f13740by.m14019l(this.f13731ay.getOutputWidth(), this.f13731ay.getOutputHeight());
                }
                this.f13740by.startRecord(str, j10, recordCallback);
            }
        }
    }

    public boolean stopAbility(AbilityType abilityType) {
        if (this.f13728aC == null || abilityType == null || f13722bA != 2) {
            return false;
        }
        return this.f13728aC.m13277a(abilityType.getTypeValue(), true);
    }

    @Override // com.baidu.p055ar.record.IRecord
    public void stopRecord() {
        if (f13722bA == 2) {
            C3189hn c3189hn = this.f13740by;
            if (c3189hn != null) {
                c3189hn.stopRecord();
                this.f13740by = null;
            }
            C3148g c3148g = this.f13737bv;
            if (c3148g != null) {
                c3148g.m13802n("stop");
            }
        }
    }

    @Override // com.baidu.p055ar.photo.IPhoto
    public void takePicture(String str, PhotoCallback photoCallback) {
        if (this.f13726G == null || f13722bA != 2) {
            return;
        }
        new C3165gq().m13889a(this.f13726G, str, photoCallback);
    }

    @Override // com.baidu.p055ar.filter.IFilter
    public void updateFaceFilterWithKneadJson(String str) {
        if (this.f13729ab == null || TextUtils.isEmpty(str) || f13722bA != 2) {
            return;
        }
        this.f13729ab.updateFilter(FilterNode.faceFilter.getNodeName(), FilterParam.FaceFilter.kneadJsonStr.getParamName(), str);
    }

    @Override // com.baidu.p055ar.filter.IFilter
    public void updateFilter(FilterParam filterParam, List<Point> list) {
        if (list == null || f13722bA != 2) {
            return;
        }
        float[] fArr = new float[list.size() * 2];
        for (int i10 = 0; i10 < list.size(); i10++) {
            int i11 = i10 * 2;
            fArr[i11] = list.get(i10).x;
            fArr[i11 + 1] = list.get(i10).y;
        }
        C3101ej c3101ej = this.f13729ab;
        if (c3101ej == null || filterParam == null) {
            return;
        }
        c3101ej.m13652a(filterParam.getFilterNode().getNodeName(), filterParam.getParamName(), Integer.valueOf(list.size()), "_count", false);
        this.f13729ab.m13651a(filterParam, fArr);
    }

    @Override // com.baidu.p055ar.filter.IFilter
    public String updateFilterCase(String str) {
        if (this.f13729ab == null || f13722bA != 2) {
            return null;
        }
        return this.f13729ab.updateFilterCase(str);
    }

    @Override // com.baidu.p055ar.arplay.core.pixel.IPixelReader
    public void updatePixelReader(PixelReadParams pixelReadParams, PixelRotation pixelRotation) {
        C2980bb c2980bb = this.f13726G;
        if (c2980bb != null) {
            c2980bb.updatePixelReader(pixelReadParams, pixelRotation);
        }
    }

    @Deprecated
    public List<Integer> checkAuth(byte[] bArr, ICallbackWith<List<Integer>> iCallbackWith, ICallbackWith<Integer> iCallbackWith2) {
        return ARAuth.checkAuth(this.mContext, bArr, iCallbackWith, iCallbackWith2);
    }

    public boolean addAbility(String str, String str2) {
        return addAbility(str, str2, null);
    }

    public boolean addAbility(String str, List<String> list) {
        C3006c c3006c = this.f13728aC;
        if (c3006c != null) {
            return c3006c.m13276a(str, list, (String) null);
        }
        return false;
    }

    public boolean adjustAbility(String str, HashMap<String, Object> map) {
        if (this.f13728aC == null || TextUtils.isEmpty(str) || f13722bA != 2) {
            return false;
        }
        return this.f13728aC.adjustAbility(str, map);
    }

    public boolean isAbilityActive(String str) {
        if (this.f13728aC == null || TextUtils.isEmpty(str) || f13722bA != 2) {
            return false;
        }
        return this.f13728aC.isAbilityActive(str);
    }

    public boolean startAbility(String str, HashMap<String, Object> map) {
        if (this.f13728aC == null || TextUtils.isEmpty(str) || f13722bA != 2) {
            return false;
        }
        return this.f13728aC.m13275a(str, map, true);
    }

    public boolean stopAbility(String str) {
        if (this.f13728aC == null || TextUtils.isEmpty(str) || f13722bA != 2) {
            return false;
        }
        return this.f13728aC.m13277a(str, true);
    }

    @Override // com.baidu.p055ar.IDuMix
    public void loadCase(String str, String str2) {
        loadCase(null, str, str2);
    }

    @Override // com.baidu.p055ar.IDuMix
    public void changeInputSize(int i10, int i11) {
        C3264kf.m14459c("DuMixController", "changeInputSize width * height = " + i10 + " * " + i11);
        Handler handler = this.f13734bs;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(3010, i10, i11, null));
        }
    }

    @Override // com.baidu.p055ar.IDuMix
    public void changeInputSize(Texture texture, int i10, int i11) {
        C3264kf.m14459c("DuMixController", "changeInputSize width * height = " + i10 + " * " + i11 + " && texture = " + texture);
        Handler handler = this.f13734bs;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(3010, i10, i11, texture));
        }
    }

    @Override // com.baidu.p055ar.filter.IFilter
    public void updateFilter(FilterParam filterParam, int i10) {
        if (this.f13729ab == null || f13722bA != 2) {
            return;
        }
        this.f13729ab.m13651a(filterParam, Integer.valueOf(i10));
    }

    @Override // com.baidu.p055ar.filter.IFilter
    public void updateFilter(FilterParam filterParam, String str) {
        if (this.f13729ab == null || f13722bA != 2) {
            return;
        }
        this.f13729ab.m13651a(filterParam, str);
    }

    @Override // com.baidu.p055ar.filter.IFilter
    public void updateFilter(FilterParam filterParam, float f10) {
        if (this.f13729ab == null || f13722bA != 2) {
            return;
        }
        this.f13729ab.m13651a(filterParam, Float.valueOf(f10));
    }

    @Override // com.baidu.p055ar.filter.IFilter
    public void updateFilter(FilterParam filterParam, float[] fArr) {
        if (this.f13729ab == null || f13722bA != 2) {
            return;
        }
        this.f13729ab.m13651a(filterParam, fArr);
    }

    @Override // com.baidu.p055ar.filter.IFilter
    public void updateFilter(String str, String str2, Object obj) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || this.f13729ab == null || f13722bA != 2) {
            return;
        }
        this.f13729ab.updateFilter(str, str2, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m12762a(CaseModel caseModel) {
        C2980bb c2980bb;
        DefaultParams defaultParams = this.f13724D;
        if (defaultParams != null && defaultParams.isDigitalArEnable() && (c2980bb = this.f13726G) != null) {
            c2980bb.setAvatarGestureConfig();
        }
        DefaultParams defaultParams2 = this.f13724D;
        if (defaultParams2 != null && defaultParams2.getOBRConfig() != null) {
            this.f13742k.m13884eL();
        }
        if (this.f13737bv != null && f13722bA == 2) {
            this.f13737bv.loadCase(caseModel.mCaseType, caseModel.mCasePath, caseModel.mCaseId);
            return;
        }
        C3264kf.m14458b("DuMixController", "handleLoadCase DuMix has not setup!!!!!!");
        DuMixCallback duMixCallback = this.f13736bu;
        if (duMixCallback != null) {
            duMixCallback.onCaseCreate(false, caseModel.mCasePath, caseModel.mCaseId);
        }
    }
}
