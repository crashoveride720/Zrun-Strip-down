package com.baidu.p055ar.recg;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.p055ar.C3173gy;
import com.baidu.p055ar.C3183hh;
import com.baidu.p055ar.C3185hj;
import com.baidu.p055ar.C3188hm;
import com.baidu.p055ar.C3264kf;
import com.baidu.p055ar.C3265kg;
import com.baidu.p055ar.C3271km;
import com.baidu.p055ar.C3277ks;
import com.baidu.p055ar.C3281kw;
import com.baidu.p055ar.InterfaceC3187hl;
import com.baidu.p055ar.bean.ARConfig;
import com.baidu.p055ar.constants.HttpConstants;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class ImageRecognitionManager implements InterfaceC3187hl {
    private static final String TAG = "ImageRecognitionManager";

    /* JADX INFO: renamed from: vs */
    private static volatile boolean f16009vs = false;
    private Context mContext;

    /* JADX INFO: renamed from: vq */
    private C3188hm f16010vq = new C3188hm();

    /* JADX INFO: renamed from: vr */
    private ImageRecognitionCallback f16011vr;

    /* JADX INFO: renamed from: vt */
    private String f16012vt;

    /* JADX INFO: renamed from: vu */
    private String f16013vu;

    /* JADX INFO: renamed from: vv */
    private String f16014vv;

    /* JADX INFO: renamed from: vw */
    private C3185hj f16015vw;

    /* JADX INFO: renamed from: vx */
    private String f16016vx;

    /* JADX INFO: renamed from: B */
    private static void m15078B(boolean z10) {
        f16009vs = z10;
    }

    public void initRecognition(Context context, ImageRecognitionCallback imageRecognitionCallback) {
        this.mContext = context;
        this.f16011vr = imageRecognitionCallback;
        this.f16016vx = C3271km.m14494o(context);
        C3188hm c3188hm = this.f16010vq;
        if (c3188hm != null) {
            c3188hm.m13995a(this);
            HashMap<String, Object> map = new HashMap<>();
            C3277ks.m14522a(context, map);
            map.put(HttpConstants.HTTP_ENGINE_VERSION, String.valueOf(C3265kg.getVersionCode()));
            map.put(HttpConstants.OS_CPU_ABI, Build.CPU_ABI);
            this.f16010vq.m13997b(C3281kw.m14544hr(), map);
        }
    }

    public void onDetected(C3173gy c3173gy) {
        this.f16010vq.onDetected(c3173gy);
    }

    @Override // com.baidu.p055ar.InterfaceC3187hl
    public void onFeatureFilesInit(boolean z10) {
        m15078B(z10);
        ImageRecognitionCallback imageRecognitionCallback = this.f16011vr;
        if (imageRecognitionCallback != null) {
            imageRecognitionCallback.onFeatureDBInit(z10);
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3187hl
    public void onFeatureFilesUnzip(boolean z10) {
        if (!z10) {
            C3264kf.m14461cj("unzip failed");
            return;
        }
        C3188hm c3188hm = this.f16010vq;
        if (c3188hm != null) {
            c3188hm.m13999q(this.f16013vu, this.f16014vv);
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3187hl
    public void onFeatureJsonParse(boolean z10) {
    }

    @Override // com.baidu.p055ar.InterfaceC3187hl
    public void onFeaturesClear(boolean z10) {
        m15078B(!z10);
    }

    @Override // com.baidu.p055ar.InterfaceC3187hl
    public void onResourceDownload(boolean z10, String str) {
        if (z10) {
            new C3183hh(this.mContext).m13935aZ(str);
        }
        ImageRecognitionCallback imageRecognitionCallback = this.f16011vr;
        if (imageRecognitionCallback != null) {
            imageRecognitionCallback.onResourceDownload(z10);
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3187hl
    public void onResourceRequest(C3185hj c3185hj) {
        ImageRecognitionCallback imageRecognitionCallback;
        if (c3185hj == null || this.mContext == null || (imageRecognitionCallback = this.f16011vr) == null) {
            C3264kf.m14463cl("onResourceRequest error!!! response == null");
            return;
        }
        try {
            this.f16015vw = c3185hj;
            imageRecognitionCallback.onSoLoadDownloadStart();
            if (this.f16015vw.isSuccess()) {
                String strM13936eX = new C3183hh(this.mContext).m13936eX();
                String strM13941fa = this.f16015vw.m13946fc().m13941fa();
                String strSubstring = this.f16015vw.m13946fc().m13940eZ().substring(this.f16015vw.m13946fc().m13940eZ().lastIndexOf(WatchConstant.FAT_FS_ROOT));
                this.f16012vt = this.f16016vx + "/feature";
                this.f16013vu = this.f16012vt + "/fea.json";
                String str = this.f16012vt + "/fea";
                this.f16014vv = str;
                ARConfig.sFeaPointsDir = str;
                File file = new File(this.f16012vt + WatchConstant.FAT_FS_ROOT + strSubstring);
                if (this.f16010vq != null) {
                    if (!TextUtils.isEmpty(strM13936eX) && strM13936eX.equals(strM13941fa) && file.exists()) {
                        this.f16010vq.m13996b(this.f16015vw.m13946fc(), this.f16012vt);
                    } else {
                        ImageRecognitionCallback imageRecognitionCallback2 = this.f16011vr;
                        if (imageRecognitionCallback2 != null) {
                            imageRecognitionCallback2.onFeatureDownloadStart();
                        }
                        this.f16010vq.m13994a(this.f16015vw.m13946fc(), this.f16012vt);
                    }
                }
            }
            ImageRecognitionCallback imageRecognitionCallback3 = this.f16011vr;
            if (imageRecognitionCallback3 != null) {
                imageRecognitionCallback3.onResourceRequest(this.f16015vw.isSuccess(), this.f16015vw.getErrorCode(), this.f16015vw.m13945fb());
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3187hl
    public void onThreadQuit() {
    }

    @Override // com.baidu.p055ar.InterfaceC3187hl
    public void onYuvImageSearch(boolean z10, String str, String str2) {
        ImageRecognitionCallback imageRecognitionCallback = this.f16011vr;
        if (imageRecognitionCallback != null) {
            imageRecognitionCallback.onRecognizeResult(z10, str, str2);
        }
    }

    public void recognizeFrame(int i10, int i11, byte[] bArr) {
        C3188hm c3188hm;
        if (!f16009vs || (c3188hm = this.f16010vq) == null) {
            return;
        }
        c3188hm.m13993a(i10, i11, bArr);
    }

    public void release() {
        this.mContext = null;
        this.f16011vr = null;
    }

    public void startRecognition() {
        C3188hm c3188hm;
        if (TextUtils.isEmpty(this.f16013vu) || TextUtils.isEmpty(this.f16014vv) || (c3188hm = this.f16010vq) == null) {
            return;
        }
        c3188hm.m13995a(this);
        this.f16010vq.m13999q(this.f16013vu, this.f16014vv);
    }

    public void stopRecognition() {
        C3188hm c3188hm = this.f16010vq;
        if (c3188hm != null) {
            c3188hm.m13998fe();
            this.f16010vq.quit();
        }
    }
}
