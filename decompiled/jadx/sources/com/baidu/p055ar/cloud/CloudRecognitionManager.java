package com.baidu.p055ar.cloud;

import android.content.Context;
import com.baidu.p055ar.ARType;
import com.baidu.p055ar.C3038cp;
import com.baidu.p055ar.C3039cq;
import com.baidu.p055ar.C3041cs;
import com.baidu.p055ar.C3135fn;
import com.baidu.p055ar.C3263ke;
import com.baidu.p055ar.C3264kf;
import com.baidu.p055ar.C3269kk;
import com.baidu.p055ar.C3276kr;
import com.baidu.p055ar.DuMixController;
import com.baidu.p055ar.bean.ARConfig;
import com.baidu.p055ar.bean.DuMixARConfig;
import com.baidu.p055ar.callback.ICallback;
import com.baidu.p055ar.libloader.ILibLoader;
import com.baidu.p055ar.recognition.CloudAlgoController;
import com.baidu.p055ar.recognition.CloudRecognitionClient;
import com.baidu.p055ar.recognition.RecognitionAssembleCallback;
import com.baidu.p055ar.recognition.RequestRecognitionMode;
import com.baidu.p055ar.remoteres.DuMixResManager;
import com.baidu.p055ar.remoteres.IDuMixResProcessor;
import com.umeng.analytics.pro.C11869f;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.File;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class CloudRecognitionManager implements C3039cq.a, RecognitionAssembleCallback {
    public static final int CLOUD_RECOGNITION_NO_TARGET = 1057;
    public static final int COMMON_ERROR_CODE = -1;
    private Context mContext;

    /* JADX INFO: renamed from: nD */
    private C3039cq f14525nD;

    /* JADX INFO: renamed from: nE */
    private CloudRecognitionClient f14526nE;

    /* JADX INFO: renamed from: nG */
    private RequestRecognitionMode f14528nG;

    /* JADX INFO: renamed from: nI */
    private DuMixResManager f14530nI;

    /* JADX INFO: renamed from: nJ */
    private boolean f14531nJ;

    /* JADX INFO: renamed from: nq */
    private CloudCallback f14532nq;

    /* JADX INFO: renamed from: nF */
    private float[] f14527nF = {1200.0f, LlmConfig.TEMPERATURE_MIN, 640.0f, LlmConfig.TEMPERATURE_MIN, 1200.0f, 360.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f};

    /* JADX INFO: renamed from: nH */
    private float[] f14529nH = {LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN};

    /* JADX INFO: renamed from: a */
    private RequestRecognitionMode m13342a(byte[] bArr, int i10, int i11, float f10, float f11) {
        if (this.f14528nG == null) {
            this.f14528nG = new RequestRecognitionMode();
        }
        this.f14528nG.setImage(bArr);
        Object[] signatureAndTime = ARConfig.getSignatureAndTime();
        this.f14528nG.setSign((String) signatureAndTime[0]);
        this.f14528nG.setTimestamp(((Long) signatureAndTime[1]).longValue());
        this.f14528nG.setWidth(i10);
        this.f14528nG.setHeight(i11);
        this.f14528nG.setIsAip("3");
        this.f14528nG.setAppId(C3263ke.getPackageName());
        this.f14528nG.setAipAppId(DuMixARConfig.getAipAppId());
        this.f14528nG.setPolicy(0);
        this.f14528nG.setAppId(this.mContext.getPackageName());
        this.f14528nG.setCameraDistort(this.f14529nH);
        this.f14528nG.setGps(new float[]{f10, f11, LlmConfig.TEMPERATURE_MIN});
        UUID uuidM14471hg = new C3269kk(this.mContext).m14471hg();
        this.f14528nG.setCuid(uuidM14471hg != null ? uuidM14471hg.toString() : ARConfig.getCUID());
        this.f14528nG.setFrameChannels(1);
        this.f14528nG.setCameraIntrinsics(this.f14527nF);
        return this.f14528nG;
    }

    /* JADX INFO: renamed from: g */
    private void m13346g(Context context) {
        Object objM14516a = C3276kr.m14516a("com.baidu.ar.remoteres.RemoteResLoader", new Class[]{DuMixController.class, String.class}, new Object[]{null, getSoDownLoadDir(context)});
        if (objM14516a != null) {
            C3135fn.m13729a((ILibLoader) objM14516a);
        }
    }

    public static String getSoDownLoadDir(Context context) {
        if (context == null) {
            C3264kf.m14458b("CloudRecognitionManager", "get so download dir error");
            return null;
        }
        File file = new File(context.getFilesDir(), "arlibs");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    public boolean cloudAlgoIsReady() {
        return this.f14531nJ;
    }

    public void initCloudRecognition(Context context, CloudCallback cloudCallback) {
        this.mContext = context.getApplicationContext();
        this.f14532nq = cloudCallback;
        if (this.f14525nD == null) {
            this.f14525nD = new C3039cq();
        }
        CloudAlgoController cloudAlgoController = new CloudAlgoController();
        this.f14525nD.m13365a(this);
        cloudAlgoController.setRecognitionAssembleCallback(this);
        this.f14525nD.m13366cH();
        if (this.f14530nI == null) {
            this.f14530nI = new DuMixResManager(this.mContext.getApplicationContext());
        }
        this.f14530nI.downloadARRes(ARType.CLOUD_IR, new ICallback() { // from class: com.baidu.ar.cloud.CloudRecognitionManager.1
            @Override // com.baidu.p055ar.callback.ICallback
            public void run() {
                DuMixResManager duMixResManager = CloudRecognitionManager.this.f14530nI;
                ARType aRType = ARType.CLOUD_IR;
                if (duMixResManager.isARResReady(aRType)) {
                    String modelRoot = CloudRecognitionManager.this.f14530nI.getModelRoot();
                    String libRoot = CloudRecognitionManager.this.f14530nI.getLibRoot();
                    IDuMixResProcessor resProcessor = CloudRecognitionManager.this.f14530nI.getResProcessor(aRType);
                    File file = new File(modelRoot);
                    File file2 = new File(libRoot);
                    CloudRecognitionManager.this.f14531nJ = resProcessor.load(null, file2, file);
                    if (CloudRecognitionManager.this.f14526nE == null) {
                        CloudRecognitionManager.this.f14526nE = new CloudRecognitionClient();
                    }
                }
            }
        });
    }

    @Override // com.baidu.p055ar.recognition.RecognitionAssembleCallback
    public void onAssembleResult(byte[] bArr) {
        C3039cq c3039cq = this.f14525nD;
        if (c3039cq != null) {
            c3039cq.m13367d(bArr);
        }
    }

    @Override // com.baidu.p055ar.recognition.RecognitionAssembleCallback
    public void onProtobufParseResult(int i10, String str, String str2, String str3) {
        CloudCallback cloudCallback = this.f14532nq;
        if (cloudCallback != null) {
            cloudCallback.onRecognizeResult(i10, str, str2, str3);
        }
    }

    @Override // com.baidu.p055ar.C3039cq.a
    public void onRequestLibraryResult(String str) {
    }

    @Override // com.baidu.p055ar.C3039cq.a
    public void onResourceRequest(C3038cp c3038cp) {
        CloudCallback cloudCallback = this.f14532nq;
        if (cloudCallback != null) {
            if (c3038cp == null) {
                cloudCallback.onRecognizeResult(-1, "未知错误", "", "");
                return;
            }
            C3041cs c3041csM13355cF = c3038cp.m13355cF();
            CloudCallback cloudCallback2 = this.f14532nq;
            if (c3041csM13355cF != null) {
                cloudCallback2.onRecognizeResult(c3038cp.m13354cE(), c3038cp.getMessage(), c3038cp.m13355cF().getArKey(), c3038cp.m13355cF().m13370cJ());
            } else {
                cloudCallback2.onRecognizeResult(c3038cp.m13354cE(), c3038cp.getMessage(), "", "");
            }
        }
    }

    @Override // com.baidu.p055ar.C3039cq.a
    public void onResourceResponse(byte[] bArr) {
        if (bArr == null) {
            CloudCallback cloudCallback = this.f14532nq;
            if (cloudCallback != null) {
                cloudCallback.onRecognizeResult(-1, C11869f.f67394U, "", "");
                return;
            }
            return;
        }
        try {
            CloudRecognitionClient cloudRecognitionClient = this.f14526nE;
            if (cloudRecognitionClient != null) {
                cloudRecognitionClient.onServerReceiver(bArr);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void release() {
        C3039cq c3039cq = this.f14525nD;
        if (c3039cq != null) {
            c3039cq.release();
            this.f14525nD = null;
        }
        this.f14531nJ = false;
    }

    public void setYUVFile(byte[] bArr, int i10, int i11) {
        if (bArr != null || this.f14531nJ) {
            try {
                CloudRecognitionClient cloudRecognitionClient = this.f14526nE;
                if (cloudRecognitionClient != null) {
                    cloudRecognitionClient.recognition(m13342a(bArr, i10, i11, 40.019558f, 116.31966f));
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    public void setYUVFile(byte[] bArr, int i10, int i11, float f10, float f11) {
        if (bArr != null || this.f14531nJ) {
            try {
                CloudRecognitionClient cloudRecognitionClient = this.f14526nE;
                if (cloudRecognitionClient != null) {
                    cloudRecognitionClient.recognition(m13342a(bArr, i10, i11, f10, f11));
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    public void initCloudRecognition(Context context, CloudCallback cloudCallback, boolean z10) {
        if (z10) {
            m13346g(context);
        }
        initCloudRecognition(context, cloudCallback);
    }
}
