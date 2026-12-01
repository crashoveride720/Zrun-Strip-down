package com.baidu.p055ar.recg;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.p055ar.AbstractC3049d;
import com.baidu.p055ar.AbstractC3058dc;
import com.baidu.p055ar.C3069dk;
import com.baidu.p055ar.C3172gx;
import com.baidu.p055ar.C3173gy;
import com.baidu.p055ar.C3177hb;
import com.baidu.p055ar.C3180he;
import com.baidu.p055ar.C3181hf;
import com.baidu.p055ar.C3264kf;
import com.baidu.p055ar.C3271km;
import com.baidu.p055ar.C3275kq;
import com.baidu.p055ar.InterfaceC3061df;
import com.baidu.p055ar.bean.ARConfig;
import com.baidu.p055ar.camera.CameraManager;
import com.baidu.p055ar.statistic.StatisticApi;
import com.baidu.p055ar.statistic.StatisticConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class RecgAR extends AbstractC3049d implements IOnDeviceIR {

    /* JADX INFO: renamed from: vB */
    private ImageRecognitionManager f16018vB;

    /* JADX INFO: renamed from: vD */
    private C3177hb f16020vD;

    /* JADX INFO: renamed from: vE */
    private InterfaceC3061df f16021vE;

    /* JADX INFO: renamed from: vF */
    private IOnDeviceIRStateChangedListener f16022vF;

    /* JADX INFO: renamed from: ns */
    private ExecutorService f16017ns = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: vC */
    private int f16019vC = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public void m15079G(int i10) {
        this.f16019vC = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aY */
    public C3172gx m15084aY(String str) {
        C3172gx c3172gx = new C3172gx();
        c3172gx.f15054nB = false;
        c3172gx.f15055nC = str;
        return c3172gx;
    }

    public void initRecognition(Context context) {
        if (C3275kq.m14510p(context)) {
            this.f16018vB.initRecognition(context, new ImageRecognitionCallback() { // from class: com.baidu.ar.recg.RecgAR.2
                @Override // com.baidu.p055ar.recg.ImageRecognitionCallback
                public void onFeatureDBInit(boolean z10) {
                    ArrayList<File> arrayListM14488i;
                    RecgAR recgAR = RecgAR.this;
                    if (!z10) {
                        if (recgAR.f16022vF != null) {
                            RecgAR.this.f16022vF.onStateChanged(OnDeviceIRState.ERROR, RecgAR.this.m15084aY("特征库初始化失败"));
                        }
                        C3264kf.m14458b("bdar", "fea library init fail!");
                        return;
                    }
                    if (recgAR.f16022vF != null) {
                        RecgAR.this.f16022vF.onStateChanged(OnDeviceIRState.START, null);
                    }
                    RecgAR.this.m15079G(0);
                    if (TextUtils.isEmpty(ARConfig.sFeaPointsDir)) {
                        return;
                    }
                    File file = new File(ARConfig.sFeaPointsDir);
                    if (!file.exists() || !file.isDirectory() || (arrayListM14488i = C3271km.m14488i(file)) == null || arrayListM14488i.size() <= 0) {
                        return;
                    }
                    C3180he c3180he = new C3180he();
                    c3180he.m13929H(1280);
                    c3180he.m13930I(CameraManager.DEFAULTHEIGHT);
                    c3180he.m13931a(C3271km.m14480a(arrayListM14488i));
                    RecgAR.this.f16020vD.m13925b(c3180he);
                    RecgAR recgAR2 = RecgAR.this;
                    recgAR2.m13384a(recgAR2.f16020vD, RecgAR.this.f16021vE);
                }

                @Override // com.baidu.p055ar.recg.ImageRecognitionCallback
                public void onFeatureDownloadStart() {
                }

                @Override // com.baidu.p055ar.recg.ImageRecognitionCallback
                public void onRecognizeResult(boolean z10, String str, String str2) {
                    if (RecgAR.this.f16019vC == 4) {
                        return;
                    }
                    RecgAR.this.m15079G(TextUtils.isEmpty(str) ? 0 : 3);
                    if (!z10 || TextUtils.isEmpty(str)) {
                        return;
                    }
                    if (RecgAR.this.f16018vB != null) {
                        RecgAR.this.f16018vB.stopRecognition();
                    }
                    if (RecgAR.this.f16022vF != null) {
                        C3172gx c3172gx = new C3172gx();
                        c3172gx.f15054nB = true;
                        c3172gx.arKey = str;
                        c3172gx.arType = Integer.parseInt(str2);
                        StatisticApi.onEvent(StatisticConstants.DEVICE_SEARCH_SUCCESS);
                        RecgAR.this.f16022vF.onStateChanged(OnDeviceIRState.SUCCESS, c3172gx);
                    }
                }

                @Override // com.baidu.p055ar.recg.ImageRecognitionCallback
                public void onResourceDownload(boolean z10) {
                    RecgAR recgAR = RecgAR.this;
                    if (!z10) {
                        if (recgAR.f16022vF != null) {
                            RecgAR.this.f16022vF.onStateChanged(OnDeviceIRState.ERROR, RecgAR.this.m15084aY("特征库下载失败"));
                        }
                        C3264kf.m14458b("bdar", "fea library download fail!");
                    } else {
                        if (recgAR.f16018vB != null) {
                            RecgAR.this.f16018vB.startRecognition();
                        }
                        if (RecgAR.this.f16022vF != null) {
                            RecgAR.this.f16022vF.onStateChanged(OnDeviceIRState.START, null);
                        }
                    }
                }

                @Override // com.baidu.p055ar.recg.ImageRecognitionCallback
                public void onResourceRequest(boolean z10, int i10, String str) {
                    if (z10) {
                        return;
                    }
                    if (RecgAR.this.f16022vF != null) {
                        RecgAR.this.f16022vF.onStateChanged(OnDeviceIRState.ERROR, RecgAR.this.m15084aY(str));
                    }
                    C3264kf.m14458b("bdar", "request fail!");
                }

                @Override // com.baidu.p055ar.recg.ImageRecognitionCallback
                public void onSoLoadDownloadStart() {
                }

                @Override // com.baidu.p055ar.recg.ImageRecognitionCallback
                public void onSoLoadState(boolean z10) {
                }
            });
            return;
        }
        C3264kf.m14458b("bdar", "network disconnect！");
        IOnDeviceIRStateChangedListener iOnDeviceIRStateChangedListener = this.f16022vF;
        if (iOnDeviceIRStateChangedListener != null) {
            iOnDeviceIRStateChangedListener.onStateChanged(OnDeviceIRState.NO_NETWORK, null);
        }
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void onCaseCreate(String str) {
    }

    @Override // com.baidu.p055ar.AbstractC3049d, com.baidu.p055ar.cloud.ICloudIR
    public void pause() {
        super.pause();
        if (this.f16019vC != 3) {
            m15079G(4);
        }
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void release() {
        this.f16022vF = null;
        ImageRecognitionManager imageRecognitionManager = this.f16018vB;
        if (imageRecognitionManager != null) {
            imageRecognitionManager.release();
        }
        C3177hb c3177hb = this.f16020vD;
        if (c3177hb != null) {
            m13383a(c3177hb);
            this.f16020vD = null;
        }
        super.release();
    }

    @Override // com.baidu.p055ar.AbstractC3049d, com.baidu.p055ar.cloud.ICloudIR
    public void resume() {
        super.resume();
        if (this.f16019vC == 4) {
            m15079G(0);
        }
    }

    @Override // com.baidu.p055ar.recg.IOnDeviceIR
    public void retry() {
        initRecognition(getContext());
    }

    @Override // com.baidu.p055ar.recg.IOnDeviceIR
    public void setStateChangedListener(IOnDeviceIRStateChangedListener iOnDeviceIRStateChangedListener) {
        this.f16022vF = iOnDeviceIRStateChangedListener;
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void setup(HashMap<String, Object> map) {
        super.setup(map);
        this.f16018vB = new ImageRecognitionManager();
        this.f16020vD = new C3177hb();
        this.f16021vE = new InterfaceC3061df() { // from class: com.baidu.ar.recg.RecgAR.1

            /* JADX INFO: renamed from: vG */
            private int f16023vG = 0;

            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: a */
            public void mo13426a(AbstractC3058dc abstractC3058dc) {
                if (abstractC3058dc == null || !(abstractC3058dc instanceof C3181hf)) {
                    return;
                }
                C3173gy c3173gy = new C3173gy();
                c3173gy.m13904b(abstractC3058dc);
                RecgAR.this.f16018vB.onDetected(c3173gy);
            }

            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: b */
            public void mo13428b(C3069dk c3069dk) {
            }

            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: a */
            public void mo13427a(C3069dk c3069dk) {
                this.f16023vG = 0;
            }
        };
        initRecognition(getContext());
    }
}
