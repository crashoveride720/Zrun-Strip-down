package com.baidu.p055ar.dumixhuman.dumix;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.baidu.p055ar.C3094ec;
import com.baidu.p055ar.C3097ef;
import com.baidu.p055ar.C3135fn;
import com.baidu.p055ar.C3137fp;
import com.baidu.p055ar.C3264kf;
import com.baidu.p055ar.DefaultParams;
import com.baidu.p055ar.DuMixCallback;
import com.baidu.p055ar.DuMixController;
import com.baidu.p055ar.DuMixErrorType;
import com.baidu.p055ar.DuMixInput;
import com.baidu.p055ar.DuMixOutput;
import com.baidu.p055ar.InterfaceC3152gd;
import com.baidu.p055ar.digital.IDigital;
import com.baidu.p055ar.dumixhuman.callback.DumixState;
import com.baidu.p055ar.dumixhuman.callback.IDigitalStateCallback;
import com.baidu.p055ar.dumixhuman.callback.IMessageLuaCallback;
import com.baidu.p055ar.dumixhuman.callback.IMessageSubtitleCallback;
import com.baidu.p055ar.dumixhuman.callback.IMessageWidgetCallback;
import com.baidu.p055ar.dumixhuman.callback.ISurfaceTouchCallback;
import com.baidu.p055ar.libloader.ILibLoader;
import com.baidu.p055ar.statistic.StatisticApi;
import com.baidu.p055ar.statistic.StatisticConstants;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class DigitalHuman implements InterfaceC3152gd {
    public static final String TAG = "DigitalHuman";
    private final boolean isDebug;
    private final boolean mCaseLoadFromServer;
    private String mCasePath;
    private Context mContext;
    private File mLibDir;

    /* JADX INFO: renamed from: qC */
    private ISurfaceTouchCallback f14704qC;

    /* JADX INFO: renamed from: qD */
    private IDigitalStateCallback f14705qD;

    /* JADX INFO: renamed from: qF */
    private final String f14707qF;

    /* JADX INFO: renamed from: qG */
    private final int f14708qG;

    /* JADX INFO: renamed from: qH */
    private final int f14709qH;

    /* JADX INFO: renamed from: qI */
    private boolean f14710qI;

    /* JADX INFO: renamed from: qJ */
    private boolean f14711qJ;

    /* JADX INFO: renamed from: qK */
    private TextureView f14712qK;

    /* JADX INFO: renamed from: qL */
    private boolean f14713qL;

    /* JADX INFO: renamed from: qM */
    private DuMixInput f14714qM;

    /* JADX INFO: renamed from: qN */
    private DuMixOutput f14715qN;

    /* JADX INFO: renamed from: qO */
    private DuMixController f14716qO;

    /* JADX INFO: renamed from: qP */
    private IDigital f14717qP;

    /* JADX INFO: renamed from: qA */
    private long f14702qA = 0;

    /* JADX INFO: renamed from: qB */
    private long f14703qB = 0;

    /* JADX INFO: renamed from: qE */
    private Set<IMessageLuaCallback> f14706qE = new HashSet();
    private final Handler mHandler = new Handler();

    /* JADX INFO: renamed from: dn */
    private boolean f14701dn = true;

    /* JADX INFO: renamed from: qQ */
    private boolean f14718qQ = false;

    public DigitalHuman(Context context, IMessageSubtitleCallback iMessageSubtitleCallback, IMessageWidgetCallback iMessageWidgetCallback, ISurfaceTouchCallback iSurfaceTouchCallback, IDigitalStateCallback iDigitalStateCallback, String str, String str2, int i10, int i11, boolean z10, boolean z11) {
        this.mContext = context;
        this.f14704qC = iSurfaceTouchCallback;
        this.f14705qD = iDigitalStateCallback;
        this.f14707qF = str;
        this.mCasePath = str2;
        this.isDebug = z10;
        this.mCaseLoadFromServer = z11;
        this.f14708qG = i10;
        this.f14709qH = i11;
        m13572dz();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m13562a(TextureView textureView) {
        DuMixOutput duMixOutput;
        if (this.f14716qO == null || (duMixOutput = this.f14715qN) == null || textureView == null) {
            return;
        }
        duMixOutput.setOutputWidth(this.f14712qK.getWidth());
        this.f14715qN.setOutputHeight(this.f14712qK.getHeight());
        if (this.f14710qI) {
            this.f14716qO.changeOutput(this.f14715qN);
            return;
        }
        this.f14715qN.setOutputSurface(new Surface(textureView.getSurfaceTexture()));
        this.f14710qI = true;
        this.f14716qO.addOutput(this.f14715qN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m13571d(Context context, String str) {
        DefaultParams defaultParams = new DefaultParams();
        defaultParams.setDigitalArEnable(true);
        defaultParams.setDigitalSocketEnable(false);
        defaultParams.setDigitalSocketUrl(str);
        defaultParams.setDigitalUnitAppId("i-kgqiz7g0gv22a");
        defaultParams.setDigitalUnitAppKey("2p78v82ihj8cg04edt17");
        defaultParams.setUseBeautyFilter(false);
        defaultParams.setUseFaceFilter(false);
        defaultParams.setUseMakeupFilter(false);
        defaultParams.setRenderPipeline("filter_pipeline = function()\n\n    fm = ae.FilterManager:get_instance();\n\n\n    engine_filter = fm:create_filter(\"EngineFilter\", \"globalEngineFilter\", true);\n    fm:reset_pipeline();\n\n\n    fm:connect_filter_to_camera(engine_filter);\n    fm:connect_filter_to_output(engine_filter);\n\nend\n\nfilter_pipeline()\n\n");
        DuMixController duMixController = DuMixController.getInstance(context, defaultParams);
        this.f14716qO = duMixController;
        this.f14717qP = duMixController.getARProxyManager().getDigitalAR();
    }

    /* JADX INFO: renamed from: dz */
    private void m13572dz() {
        File file = new File(DuMixController.getSoDownLoadDir(this.mContext));
        this.mLibDir = file;
        C3135fn.m13729a(new C3137fp(file.getAbsolutePath()));
        C3135fn.require("dumixar");
        C3135fn.setLibReadyListener("dumixar", new ILibLoader.InterfaceC3297c() { // from class: com.baidu.ar.dumixhuman.dumix.DigitalHuman.1
            @Override // com.baidu.p055ar.libloader.ILibLoader.InterfaceC3297c
            public void onError() {
                C3264kf.m14466u(DigitalHuman.TAG, "onError: load dumixar error");
            }

            @Override // com.baidu.p055ar.libloader.ILibLoader.InterfaceC3297c
            public void onReady() {
                C3264kf.m14466u(DigitalHuman.TAG, "onReady: load dumixar success");
                C3135fn.release();
                DigitalHuman digitalHuman = DigitalHuman.this;
                digitalHuman.m13571d(digitalHuman.mContext, DigitalHuman.this.f14707qF);
                DigitalHuman digitalHuman2 = DigitalHuman.this;
                digitalHuman2.m13579k(digitalHuman2.f14708qG, DigitalHuman.this.f14709qH);
                StatisticApi.init(DigitalHuman.this.mContext);
                StatisticApi.onEvent(StatisticConstants.EVENT_AR_DIGIT_START);
                C3264kf.m14466u(DigitalHuman.TAG, "SDK Version : 1.3.7.2 mDigitalStateCallback:" + DigitalHuman.this.f14705qD);
                DigitalHuman.this.f14702qA = System.currentTimeMillis();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m13579k(int i10, int i11) {
        this.f14714qM = new DuMixInput(i11, i10);
        this.f14715qN = new DuMixOutput(i10, i11);
        C3264kf.m14466u(TAG, "DigitalTime begin setup!!");
        this.f14716qO.setup(this.f14714qM, this.f14715qN, new DuMixCallback() { // from class: com.baidu.ar.dumixhuman.dumix.DigitalHuman.4
            @Override // com.baidu.p055ar.DuMixCallback
            public void onCaseCreate(boolean z10, String str, String str2) {
                C3264kf.m14466u(DigitalHuman.TAG, "DuMixCallback  onCaseCreate  result： " + z10 + " casePath:" + str);
                DigitalHuman.this.f14711qJ = true;
                StringBuilder sb2 = new StringBuilder("DigitalTime case load completed Time = ");
                sb2.append(((float) (System.currentTimeMillis() - DigitalHuman.this.f14703qB)) / 1000.0f);
                C3264kf.m14466u(DigitalHuman.TAG, sb2.toString());
                if (DigitalHuman.this.f14705qD == null || !z10) {
                    return;
                }
                DigitalHuman.this.f14705qD.onState(DumixState.CASE_LOAD_FINISH, null);
            }

            @Override // com.baidu.p055ar.DuMixCallback
            public void onCaseDestroy() {
                C3264kf.m14466u(DigitalHuman.TAG, "DigitalTime onCaseDestroy");
                C3264kf.m14466u(DigitalHuman.TAG, "DuMixCallback  onCaseDestroy  ");
            }

            @Override // com.baidu.p055ar.DuMixCallback
            public void onError(DuMixErrorType duMixErrorType, String str, String str2) {
                C3264kf.m14466u(DigitalHuman.TAG, "DigitalTime onError  errorType : " + duMixErrorType + "  errorMessage : " + str + " extra :" + str2);
                StringBuilder sb2 = new StringBuilder("DuMixCallback  onError  errorMessage : ");
                sb2.append(str);
                C3264kf.m14466u(DigitalHuman.TAG, sb2.toString());
            }

            @Override // com.baidu.p055ar.DuMixCallback
            public void onRelease() {
                C3264kf.m14466u(DigitalHuman.TAG, "DigitalTime onRelease");
                C3264kf.m14466u(DigitalHuman.TAG, "DuMixCallback  onRelease  ");
            }

            @Override // com.baidu.p055ar.DuMixCallback
            public void onSetup(boolean z10, DuMixInput duMixInput, DuMixOutput duMixOutput) {
                DigitalHuman.this.f14718qQ = z10;
                C3264kf.m14466u(DigitalHuman.TAG, "DigitalTime setup callback result :" + z10);
                C3264kf.m14466u(DigitalHuman.TAG, "DigitalTime setup completed Time = " + (((float) (System.currentTimeMillis() - DigitalHuman.this.f14702qA)) / 1000.0f));
                if (DigitalHuman.this.f14705qD != null) {
                    DigitalHuman.this.f14705qD.onState(DumixState.ENGINE_SETUP, "");
                }
                if (z10) {
                    DigitalHuman digitalHuman = DigitalHuman.this;
                    digitalHuman.loadCaseWithResPath(digitalHuman.mCasePath);
                }
            }
        });
    }

    public void addMessageLuaCallback(IMessageLuaCallback iMessageLuaCallback) {
        this.f14706qE.add(iMessageLuaCallback);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void addOutputView(TextureView textureView, boolean z10) {
        C3264kf.m14466u(TAG, "addOutputView: " + this.f14710qI + " mCaseLoadFinish:" + this.f14711qJ + " textureView:" + textureView);
        if (this.f14710qI || textureView == null) {
            return;
        }
        this.f14712qK = textureView;
        this.f14713qL = z10;
        if (textureView.isAvailable()) {
            m13562a(this.f14712qK);
        }
        this.f14712qK.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.baidu.ar.dumixhuman.dumix.DigitalHuman.2
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
                DigitalHuman digitalHuman = DigitalHuman.this;
                digitalHuman.m13562a(digitalHuman.f14712qK);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                if (DigitalHuman.this.f14712qK == null) {
                    return false;
                }
                DigitalHuman digitalHuman = DigitalHuman.this;
                digitalHuman.removeOutputView(digitalHuman.f14712qK);
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
                DigitalHuman digitalHuman = DigitalHuman.this;
                digitalHuman.m13562a(digitalHuman.f14712qK);
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }
        });
        if (this.f14713qL) {
            this.f14712qK.setOnTouchListener(new View.OnTouchListener() { // from class: com.baidu.ar.dumixhuman.dumix.DigitalHuman.3
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (DigitalHuman.this.f14716qO != null) {
                        return DigitalHuman.this.f14716qO.onTouch(view, motionEvent);
                    }
                    return false;
                }
            });
        }
    }

    public void changeAnimation(String str) {
        changeRenderParameter(new C3094ec().m13626w(1).m13625v(1).m13623ar("play").m13622aq(str).m13624du());
    }

    public void changeRenderParameter(HashMap<String, Object> map) {
        if (map != null) {
            C3264kf.m14466u(TAG, "changeRenderParameter Thread: params: " + map.toString());
            DuMixController duMixController = this.f14716qO;
            if (duMixController != null) {
                duMixController.sendMsg2Lua(map);
            }
        }
    }

    public void destroy() {
        this.f14718qQ = false;
        C3264kf.m14466u(TAG, "destroy");
        TextureView textureView = this.f14712qK;
        if (textureView != null) {
            textureView.setSurfaceTextureListener(null);
        }
        destroySDK();
        DuMixController duMixController = this.f14716qO;
        if (duMixController != null) {
            duMixController.release();
        }
        if (this.mLibDir != null) {
            this.mLibDir = null;
            C3135fn.release();
        }
        if (this.mContext != null) {
            this.mContext = null;
        }
    }

    public void destroySDK() {
        C3264kf.m14466u(TAG, "destroySDK mDigitalStateCallback:" + this.f14705qD);
        this.f14705qD = null;
        C3097ef.m13635dA().release();
    }

    public void finishRecordAudio() {
        IDigital iDigital = this.f14717qP;
        if (iDigital != null) {
            iDigital.stopRecord();
        }
    }

    public Context getContext() {
        return this.mContext;
    }

    public void interruptReading() {
        IDigital iDigital = this.f14717qP;
        if (iDigital != null) {
            iDigital.stop();
        }
    }

    public void loadCaseWithResPath(String str) {
        C3264kf.m14466u(TAG, "DigitalTime mSetupSuccess :" + this.f14718qQ);
        C3264kf.m14466u(TAG, "DigitalTime begin loadCase  path :" + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mCasePath = str;
        C3264kf.m14466u(TAG, "loadCaseWithResPath path:" + str);
        String strReplace = str.replace("/ar", "");
        this.f14703qB = System.currentTimeMillis();
        IDigitalStateCallback iDigitalStateCallback = this.f14705qD;
        if (iDigitalStateCallback != null) {
            iDigitalStateCallback.onState(DumixState.CASE_LOAD_START, "");
        }
        if (this.f14716qO == null || !this.f14718qQ) {
            return;
        }
        C3264kf.m14466u(TAG, "DigitalTime mDuMixController loadCase path :" + strReplace);
        this.f14716qO.loadCase(strReplace, "");
    }

    @Override // com.baidu.p055ar.InterfaceC3152gd
    public void onEngineCreate(int i10) {
        if (i10 == 1 || this.f14705qD == null) {
            return;
        }
        C3264kf.m14466u(TAG, "onEngineCreate : " + i10 + " Thread:" + Thread.currentThread().getName());
        this.f14705qD.onState(DumixState.MULT_ENGINE_SETUP, Integer.valueOf(i10));
    }

    public void pause() {
        C3264kf.m14466u(TAG, "pause");
        if (this.f14701dn) {
            return;
        }
        this.f14701dn = true;
        DuMixController duMixController = this.f14716qO;
        if (duMixController != null) {
            duMixController.pause();
        }
    }

    public void removeOutputView(TextureView textureView) {
        C3264kf.m14466u(TAG, "removeOutputView");
        if (textureView != null) {
            C3264kf.m14466u(TAG, "removeOutputView textureView hashcode:" + textureView.hashCode());
            DuMixController duMixController = this.f14716qO;
            if (duMixController != null) {
                this.f14718qQ = false;
                duMixController.removeOutput(this.f14715qN);
            }
        } else {
            C3264kf.m14466u(TAG, "removeOutputView textureView is null");
        }
        this.f14710qI = false;
    }

    public void resume() {
        C3264kf.m14466u(TAG, "resume");
        if (this.f14711qJ && this.f14701dn) {
            this.f14701dn = false;
            DuMixController duMixController = this.f14716qO;
            if (duMixController != null) {
                duMixController.resume();
            }
        }
    }

    public void sendChatMessage(String str) {
        C3264kf.m14466u(TAG, "sendChatMessage textMsg:" + str);
        IDigital iDigital = this.f14717qP;
        if (iDigital != null) {
            iDigital.sendChatMessage(str);
        }
    }

    public void sendReadingMessage(String str) {
        C3264kf.m14466u(TAG, "sendReadingMessage textMsg:" + str);
        IDigital iDigital = this.f14717qP;
        if (iDigital != null) {
            iDigital.sendReadingMessage(str);
        }
    }

    public void setOutputViewStatus(boolean z10) {
        this.f14710qI = z10;
    }

    public void startRecordAudio() {
        IDigital iDigital = this.f14717qP;
        if (iDigital != null) {
            iDigital.startRecord();
        }
    }

    public void unloadCase() {
        this.f14711qJ = false;
        C3264kf.m14466u(TAG, "unloadCase");
        DuMixController duMixController = this.f14716qO;
        if (duMixController != null) {
            duMixController.clearCase();
        }
    }
}
