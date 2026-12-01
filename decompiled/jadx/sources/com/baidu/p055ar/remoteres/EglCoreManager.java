package com.baidu.p055ar.remoteres;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.p055ar.C3135fn;
import com.baidu.p055ar.C3137fp;
import com.baidu.p055ar.C3201hz;
import com.baidu.p055ar.C3203ia;
import com.baidu.p055ar.C3207ie;
import com.baidu.p055ar.C3208if;
import com.baidu.p055ar.C3264kf;
import com.baidu.p055ar.C3265kg;
import com.baidu.p055ar.C3271km;
import com.baidu.p055ar.DuMixController;
import com.baidu.p055ar.InterfaceC3205ic;
import com.baidu.p055ar.callback.ICallback;
import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.ihttp.IProgressCallback;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class EglCoreManager extends C3201hz implements InterfaceC3205ic {
    private File mLibDir;

    /* JADX INFO: renamed from: xQ */
    private C3203ia f16070xQ;

    /* JADX INFO: renamed from: xR */
    private String f16071xR;

    static {
        C3264kf.m14457ae(true);
    }

    /* JADX INFO: renamed from: a */
    private void m15130a(final ICallback iCallback, final IProgressCallback iProgressCallback) {
        final C3203ia c3203iaM15132fM = m15132fM();
        if (c3203iaM15132fM != null) {
            onReady(new Runnable() { // from class: com.baidu.ar.remoteres.EglCoreManager.3
                /* JADX INFO: renamed from: fN */
                private void m15135fN() {
                    iProgressCallback.onProgress(0, 0);
                    C3264kf.m14459c("EglCoreManager", "start downloading so:" + c3203iaM15132fM.getBusinessTag());
                    EglCoreManager.this.doDownloadRes(c3203iaM15132fM.getBusinessTag(), new ICallback() { // from class: com.baidu.ar.remoteres.EglCoreManager.3.1
                        @Override // com.baidu.p055ar.callback.ICallback
                        public void run() {
                            RunnableC34733 runnableC34733 = RunnableC34733.this;
                            EglCoreManager.this.updateModResVersion(c3203iaM15132fM);
                            c3203iaM15132fM.load(null, null, null);
                            DuMixResManager.setAREngienDownload(true);
                            ICallback iCallback2 = iCallback;
                            if (iCallback2 != null) {
                                iCallback2.run();
                            }
                        }
                    }, iProgressCallback);
                }

                @Override // java.lang.Runnable
                public void run() {
                    ICallback iCallback2;
                    boolean zIsEmpty = TextUtils.isEmpty(EglCoreManager.this.f16071xR);
                    EglCoreManager eglCoreManager = EglCoreManager.this;
                    if (zIsEmpty) {
                        if (eglCoreManager.isSoDownloadSuccess() && !EglCoreManager.this.isModHasNewVersion(c3203iaM15132fM.getBusinessTag())) {
                            iCallback2 = iCallback;
                            if (iCallback2 == null) {
                                return;
                            }
                            iCallback2.run();
                            return;
                        }
                        m15135fN();
                    }
                    if (eglCoreManager.isSoDownloadSuccess() && C3271km.m14479a(EglCoreManager.this.mLibDir, EglCoreManager.this.f16071xR) && !EglCoreManager.this.isModHasNewVersion(c3203iaM15132fM.getBusinessTag())) {
                        iCallback2 = iCallback;
                        if (iCallback2 == null) {
                            return;
                        }
                        iCallback2.run();
                        return;
                    }
                    m15135fN();
                }
            });
        } else if (iCallback != null) {
            iCallback.run();
        }
    }

    private void checkNewVersion() {
        String[] strArr = {m15132fM().getBusinessTag()};
        this.mDownloader.setErrorCallback(new ICallbackWith<String>() { // from class: com.baidu.ar.remoteres.EglCoreManager.1
            @Override // com.baidu.p055ar.callback.ICallbackWith
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public void run(String str) {
                EglCoreManager eglCoreManager = EglCoreManager.this;
                ICallbackWith<IDuMixResLoadTask> iCallbackWith = eglCoreManager.mErrorCallback;
                if (iCallbackWith != null) {
                    iCallbackWith.run(eglCoreManager.makeErrorObj(str));
                }
            }
        });
        this.mDownloader.m14116a(strArr, new ICallbackWith<Map<String, String>>() { // from class: com.baidu.ar.remoteres.EglCoreManager.2
            @Override // com.baidu.p055ar.callback.ICallbackWith
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void run(Map<String, String> map) {
                if (map != null) {
                    EglCoreManager.this.mBusinessResUrls.putAll(map);
                }
                EglCoreManager eglCoreManager = EglCoreManager.this;
                eglCoreManager.mIsChecked = true;
                eglCoreManager.executeReadyTask();
            }
        });
    }

    private void checkResSdkVersion(Context context) {
        C3208if c3208ifM14122i = C3208if.m14122i(context);
        if (c3208ifM14122i.m14124fQ() == C3265kg.getVersionCode()) {
            this.mResVersion = c3208ifM14122i;
        } else {
            C3271km.m14477a(this.mLibDir, true);
            this.mResVersion = C3208if.m14121fP();
        }
    }

    /* JADX INFO: renamed from: fM */
    private C3203ia m15132fM() {
        if (this.f16070xQ == null) {
            this.f16070xQ = new C3203ia();
        }
        return this.f16070xQ;
    }

    @Override // com.baidu.p055ar.InterfaceC3205ic
    public boolean isSoDownloadSuccess() {
        C3203ia c3203iaM15132fM = m15132fM();
        boolean z10 = false;
        if (c3203iaM15132fM != null) {
            if (c3203iaM15132fM.isReady(this.mLibDir, null) && C3271km.m14492m(this.mLibDir)) {
                z10 = true;
            }
            C3264kf.m14459c("EglCoreManager", "check so download success: isSoDownloadSuccess:" + z10);
        }
        return z10;
    }

    @Override // com.baidu.p055ar.InterfaceC3205ic
    public void prepareEglCore(ICallback iCallback, IProgressCallback iProgressCallback, ICallbackWith<IDuMixResLoadTask> iCallbackWith) {
        this.mErrorCallback = iCallbackWith;
        m15130a(iCallback, iProgressCallback);
    }

    @Override // com.baidu.p055ar.InterfaceC3205ic
    public void release() {
        onRelease();
    }

    @Override // com.baidu.p055ar.InterfaceC3205ic
    public void setBusinessTag(String str) {
        m15132fM().setBusinessTag(str);
    }

    @Override // com.baidu.p055ar.InterfaceC3205ic
    public void setSoName(String str) {
        this.f16071xR = str;
    }

    @Override // com.baidu.p055ar.InterfaceC3205ic
    public void setup(Context context) {
        this.mContext = context.getApplicationContext();
        this.mLibDir = new File(DuMixController.getSoDownLoadDir(context));
        if (!C3135fn.isRegistered()) {
            C3135fn.m13729a(new C3137fp(this.mLibDir.getAbsolutePath()));
        }
        checkResSdkVersion(context);
        C3271km.m14483d(this.mLibDir);
        this.mDownloader = new C3207ie(context.getApplicationContext(), this.mLibDir);
        checkNewVersion();
    }
}
