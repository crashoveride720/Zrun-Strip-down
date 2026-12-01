package com.baidu.p055ar;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.p055ar.arplay.core.message.ARPMessage;
import com.baidu.p055ar.bean.ARCaseBundleInfo;
import com.baidu.p055ar.bean.ARConfig;
import com.baidu.p055ar.callback.ICallback;
import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.callback.ICancellable;
import com.baidu.p055ar.callback.IError;
import com.baidu.p055ar.ihttp.IProgressCallback;
import com.baidu.p055ar.steploading.IStepLoading;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.jf */
/* JADX INFO: loaded from: classes.dex */
public class C3237jf implements InterfaceC3141ft, IStepLoading {

    /* JADX INFO: renamed from: Aa */
    private C3234jc f15329Aa;

    /* JADX INFO: renamed from: Ab */
    private String f15330Ab;

    /* JADX INFO: renamed from: Ac */
    private boolean f15331Ac;
    private Context mContext;
    private ICallbackWith<IStepLoading> mErrorCallback;

    /* JADX INFO: renamed from: zZ */
    private ARCaseBundleInfo f15332zZ;

    public C3237jf(Context context) {
        this.mContext = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static void m14241c(String str, int i10) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("request_id", str);
        map.put("ret", Integer.valueOf(i10));
        ARPMessage.getInstance().sendMessage(5003, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static void m14242d(String str, int i10) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("request_id", str);
        map.put("progress", Integer.valueOf(i10));
        ARPMessage.getInstance().sendMessage(5002, map);
    }

    /* JADX INFO: renamed from: q */
    private void m14245q(HashMap<String, Object> map) {
        String str = (String) map.get("res_path");
        final String str2 = (String) map.get("request_id");
        final boolean z10 = ((Integer) map.get("need_progress")).intValue() != 0;
        this.f15330Ab = str;
        m14240a(str, new ICallback() { // from class: com.baidu.ar.jf.1
            @Override // com.baidu.p055ar.callback.ICallback
            public void run() {
                if (z10) {
                    C3237jf.m14242d(str2, 100);
                }
                C3237jf.m14241c(str2, 0);
            }
        }, new IError() { // from class: com.baidu.ar.jf.2
            @Override // com.baidu.p055ar.callback.IError
            public void onError(int i10, String str3, Exception exc) {
                C3237jf.m14241c(str2, -1);
            }
        }, new IProgressCallback() { // from class: com.baidu.ar.jf.3
            @Override // com.baidu.p055ar.ihttp.IProgressCallback
            public void onProgress(int i10, int i11) {
                if (!z10 || i11 <= 0) {
                    return;
                }
                C3237jf.m14242d(str2, (int) (((i10 * 90) * 1.0f) / i11));
            }
        });
    }

    @Override // com.baidu.p055ar.InterfaceC3141ft
    /* JADX INFO: renamed from: a */
    public void mo13283a(int i10, int i11, HashMap<String, Object> map) {
        if (i10 == 5001) {
            if (map != null) {
                this.f15331Ac = false;
                m14245q(map);
                return;
            }
            return;
        }
        if (i10 == 1901 && C2956as.m13014a(map.get("id"), -1) == 3010) {
            this.f15331Ac = true;
            ICallbackWith<IStepLoading> iCallbackWith = this.mErrorCallback;
            if (iCallbackWith != null) {
                iCallbackWith.run(this);
            } else {
                cancel();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m14246b(C3140fs c3140fs) {
        c3140fs.m13746c(this);
    }

    @Override // com.baidu.p055ar.steploading.IStepLoading
    public void cancel() {
        if (!this.f15331Ac || TextUtils.isEmpty(this.f15330Ab)) {
            return;
        }
        this.f15331Ac = false;
        HashMap<String, Object> map = new HashMap<>();
        map.put("id", 3021);
        map.put("if_download", 0);
        map.put("download_batchid", this.f15330Ab);
        ARPMessage.getInstance().sendMessage(1902, map);
    }

    public void release() {
        this.f15331Ac = false;
        this.f15330Ab = null;
        this.mErrorCallback = null;
        this.mContext = null;
        this.f15332zZ = null;
        this.f15329Aa = null;
    }

    @Override // com.baidu.p055ar.steploading.IStepLoading
    public void retry() {
        if (!this.f15331Ac || TextUtils.isEmpty(this.f15330Ab)) {
            return;
        }
        this.f15331Ac = false;
        HashMap<String, Object> map = new HashMap<>();
        map.put("id", 3021);
        map.put("if_download", 1);
        map.put("download_batchid", this.f15330Ab);
        ARPMessage.getInstance().sendMessage(1902, map);
    }

    @Override // com.baidu.p055ar.steploading.IStepLoading
    public void setLoadErrorListener(ICallbackWith<IStepLoading> iCallbackWith) {
        this.mErrorCallback = iCallbackWith;
    }

    public void switchCase(String str) {
        ARCaseBundleInfo aRCaseBundleInfo = new ARCaseBundleInfo();
        this.f15332zZ = aRCaseBundleInfo;
        aRCaseBundleInfo.caseDir = str;
        aRCaseBundleInfo.arKey = ARConfig.getARKey();
        this.f15329Aa = new C3234jc(this.f15332zZ.caseDir);
    }

    /* JADX INFO: renamed from: a */
    private ICancellable m14240a(String str, ICallback iCallback, IError iError, IProgressCallback iProgressCallback) {
        return C3169gu.m13901b(new C3238jg(this.mContext, this.f15332zZ, this.f15329Aa), str).mo13900d(new C3236je(this.f15332zZ, str, this.f15329Aa, iProgressCallback)).mo13900d(new C3235jd(iCallback, iError));
    }

    @Override // com.baidu.p055ar.InterfaceC3141ft
    /* JADX INFO: renamed from: q */
    public List<Integer> mo13284q() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(5001);
        arrayList.add(1901);
        return arrayList;
    }
}
