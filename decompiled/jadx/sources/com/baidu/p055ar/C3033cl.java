package com.baidu.p055ar;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.p055ar.arplay.core.pixel.FramePixels;
import com.baidu.p055ar.arplay.core.pixel.PixelReadParams;
import com.baidu.p055ar.arplay.core.pixel.PixelType;
import com.baidu.p055ar.bean.ARConfig;
import com.baidu.p055ar.camera.CameraManager;
import com.baidu.p055ar.cloud.CloudCallback;
import com.baidu.p055ar.cloud.CloudRecognitionManager;
import java.nio.ByteBuffer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.cl */
/* JADX INFO: loaded from: classes.dex */
public class C3033cl extends AbstractC3064di implements CloudCallback {
    private Context mContext;

    /* JADX INFO: renamed from: np */
    private CloudRecognitionManager f14509np;

    /* JADX INFO: renamed from: nq */
    private CloudCallback f14510nq;

    /* JADX INFO: renamed from: nr */
    private int f14511nr = -1;

    /* JADX INFO: renamed from: ns */
    private ExecutorService f14512ns = Executors.newSingleThreadExecutor();

    public C3033cl(Context context) {
        this.mContext = context;
        PixelReadParams pixelReadParams = new PixelReadParams(PixelType.NV21);
        this.f14645oW = pixelReadParams;
        pixelReadParams.setOutputWidth(1280);
        this.f14645oW.setOutputHeight(CameraManager.DEFAULTHEIGHT);
    }

    @Override // com.baidu.p055ar.AbstractC3064di
    /* JADX INFO: renamed from: a */
    public boolean mo13337a(FramePixels framePixels) {
        CloudCallback cloudCallback;
        ByteBuffer pixelsAddress = framePixels.getPixelsAddress();
        int iRemaining = pixelsAddress.remaining();
        final byte[] bArr = new byte[iRemaining];
        pixelsAddress.get(bArr);
        if (iRemaining <= 0 || this.f14511nr != -1) {
            return true;
        }
        if (TextUtils.isEmpty(ARConfig.getARKey()) && (cloudCallback = this.f14510nq) != null) {
            cloudCallback.onStart();
        }
        this.f14511nr = 2;
        this.f14512ns.execute(new Runnable() { // from class: com.baidu.ar.cl.1
            @Override // java.lang.Runnable
            public void run() {
                if (C3033cl.this.f14509np != null) {
                    C3033cl.this.f14509np.setYUVFile(bArr, C3033cl.this.f14645oW.getOutputWidth(), C3033cl.this.f14645oW.getOutputHeight());
                }
            }
        });
        return true;
    }

    @Override // com.baidu.p055ar.AbstractC3064di
    /* JADX INFO: renamed from: cB */
    public void mo13338cB() {
        CloudRecognitionManager cloudRecognitionManager = new CloudRecognitionManager();
        this.f14509np = cloudRecognitionManager;
        cloudRecognitionManager.initCloudRecognition(this.mContext, this);
    }

    @Override // com.baidu.p055ar.AbstractC3064di
    /* JADX INFO: renamed from: cC */
    public void mo13339cC() {
        m13340cD();
    }

    /* JADX INFO: renamed from: cD */
    public void m13340cD() {
        CloudRecognitionManager cloudRecognitionManager = this.f14509np;
        if (cloudRecognitionManager != null) {
            cloudRecognitionManager.release();
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3068dj
    public String getName() {
        return "CloudDetector";
    }

    public void onPause() {
        CloudRecognitionManager cloudRecognitionManager = this.f14509np;
        if (cloudRecognitionManager != null) {
            cloudRecognitionManager.release();
        }
        this.f14511nr = 2;
    }

    @Override // com.baidu.p055ar.cloud.CloudCallback
    public void onRecognizeResult(final int i10, final String str, final String str2, final String str3) {
        if (i10 == 0) {
            this.f14511nr = 0;
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            C3280kv.runOnUiThread(new Runnable() { // from class: com.baidu.ar.cl.2
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("ar_key", str2);
                        jSONObject.put("ar_type", str3);
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                    if (C3033cl.this.f14510nq != null) {
                        C3033cl.this.f14510nq.onRecognizeResult(i10, str, str2, str3);
                    }
                }
            });
            return;
        }
        if (i10 == 1054 || i10 == 1057) {
            this.f14511nr = -1;
        } else {
            this.f14511nr = 2;
            C3280kv.runOnUiThread(new Runnable() { // from class: com.baidu.ar.cl.3
                @Override // java.lang.Runnable
                public void run() {
                    TextUtils.isEmpty(str);
                    if (C3033cl.this.f14510nq != null) {
                        C3033cl.this.f14510nq.onRecognizeResult(i10, str, "", "");
                    }
                }
            });
        }
    }

    public void onResume() {
        this.f14509np.initCloudRecognition(this.mContext, this);
        this.f14511nr = -1;
    }

    @Override // com.baidu.p055ar.cloud.CloudCallback
    public void onStart() {
        CloudCallback cloudCallback = this.f14510nq;
        if (cloudCallback != null) {
            cloudCallback.onStart();
        }
    }

    public void setProcessFlag(int i10) {
        this.f14511nr = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m13336a(CloudCallback cloudCallback) {
        this.f14510nq = cloudCallback;
    }
}
