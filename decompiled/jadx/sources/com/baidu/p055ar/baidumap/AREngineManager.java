package com.baidu.p055ar.baidumap;

import android.content.Context;
import com.baidu.p055ar.C3135fn;
import com.baidu.p055ar.C3137fp;
import com.baidu.p055ar.C3153ge;
import com.baidu.p055ar.C3264kf;
import com.baidu.p055ar.C3276kr;
import com.baidu.p055ar.DuMixController;
import com.baidu.p055ar.InterfaceC3205ic;
import com.baidu.p055ar.arplay.core.engine.ARPEngine;
import com.baidu.p055ar.callback.ICallback;
import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.ihttp.IProgressCallback;
import com.baidu.p055ar.marker.MarkerErrorCode;
import com.baidu.p055ar.remoteres.IDuMixResLoadTask;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class AREngineManager {

    /* JADX INFO: renamed from: lo */
    private static volatile AREngineManager f14176lo;

    /* JADX INFO: renamed from: lp */
    private OnEngineSoLoadedListener f14177lp;

    /* JADX INFO: renamed from: lq */
    private InterfaceC3205ic f14178lq;

    /* JADX INFO: renamed from: lr */
    private String f14179lr;
    private Context mContext;

    public interface OnEngineSoLoadedListener {
        void onLoadedError(Throwable th2);

        void onLoadedSuccess();
    }

    private AREngineManager() {
    }

    public static AREngineManager getInstance() {
        if (f14176lo == null) {
            synchronized (AREngineManager.class) {
                try {
                    if (f14176lo == null) {
                        synchronized (AREngineManager.class) {
                            f14176lo = new AREngineManager();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f14176lo;
    }

    private boolean isCoreFileExists(Context context) {
        if (!C3276kr.m14519a("com.baidu.ar.remoteres.RemoteResLoader", context.getClassLoader())) {
            return true;
        }
        File file = new File(this.f14179lr, "libdumixar-engine.so");
        return file.exists() && file.length() > 0;
    }

    public void download(final DownloadListener downloadListener) {
        InterfaceC3205ic interfaceC3205ic = this.f14178lq;
        if (interfaceC3205ic != null) {
            interfaceC3205ic.prepareEglCore(new ICallback() { // from class: com.baidu.ar.baidumap.AREngineManager.1
                @Override // com.baidu.p055ar.callback.ICallback
                public void run() {
                    DownloadListener downloadListener2 = downloadListener;
                    if (downloadListener2 != null) {
                        downloadListener2.onDownloadComplete(true);
                    }
                }
            }, new IProgressCallback() { // from class: com.baidu.ar.baidumap.AREngineManager.2
                @Override // com.baidu.p055ar.ihttp.IProgressCallback
                public void onProgress(int i10, int i11) {
                    DownloadListener downloadListener2 = downloadListener;
                    if (downloadListener2 != null) {
                        if (i10 == 0) {
                            downloadListener2.onDownloadStart(true);
                        } else {
                            downloadListener2.onDownloadProcess((int) ((i10 / i11) * 100.0f));
                        }
                    }
                }
            }, new ICallbackWith<IDuMixResLoadTask>() { // from class: com.baidu.ar.baidumap.AREngineManager.3
                @Override // com.baidu.p055ar.callback.ICallbackWith
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void run(IDuMixResLoadTask iDuMixResLoadTask) {
                    DownloadListener downloadListener2 = downloadListener;
                    if (downloadListener2 != null) {
                        downloadListener2.onDownloadError(MarkerErrorCode.ERROR_DOWNLOAD_SO, iDuMixResLoadTask.getError());
                    }
                }
            });
        } else if (downloadListener != null) {
            downloadListener.onDownloadComplete(true);
        }
    }

    public boolean engineFileExists(Context context) {
        if (context == null) {
            return false;
        }
        return isCoreFileExists(context);
    }

    public void loadEngineSo() {
        if (this.mContext == null) {
            OnEngineSoLoadedListener onEngineSoLoadedListener = this.f14177lp;
            if (onEngineSoLoadedListener != null) {
                onEngineSoLoadedListener.onLoadedError(new Throwable("context is null !!!"));
                return;
            }
            return;
        }
        C3135fn.m13729a(new C3137fp(this.f14179lr));
        try {
            C3135fn.require("dumixar-engine");
            OnEngineSoLoadedListener onEngineSoLoadedListener2 = this.f14177lp;
            if (onEngineSoLoadedListener2 != null) {
                onEngineSoLoadedListener2.onLoadedSuccess();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            OnEngineSoLoadedListener onEngineSoLoadedListener3 = this.f14177lp;
            if (onEngineSoLoadedListener3 != null) {
                onEngineSoLoadedListener3.onLoadedError(th2);
            }
        }
    }

    public void release() {
        InterfaceC3205ic interfaceC3205ic = this.f14178lq;
        if (interfaceC3205ic != null) {
            interfaceC3205ic.release();
            this.f14178lq = null;
        }
        f14176lo = null;
    }

    public void setOnEngineSoLoadedListener(OnEngineSoLoadedListener onEngineSoLoadedListener) {
        this.f14177lp = onEngineSoLoadedListener;
    }

    public void setup(Context context, BusinessSoType businessSoType) {
        this.mContext = context.getApplicationContext();
        this.f14178lq = (InterfaceC3205ic) C3276kr.m14520cq("com.baidu.ar.remoteres.EglCoreManager");
        this.f14179lr = DuMixController.getSoDownLoadDir(this.mContext);
        InterfaceC3205ic interfaceC3205ic = this.f14178lq;
        if (interfaceC3205ic != null) {
            interfaceC3205ic.setBusinessTag(businessSoType.getBusiness());
            this.f14178lq.setSoName("libdumixar-engine.so");
            this.f14178lq.setup(context);
        }
    }

    public boolean soIsReady() {
        InterfaceC3205ic interfaceC3205ic;
        boolean zIsEngineCreated = ARPEngine.isEngineCreated();
        boolean zM13830ey = C3153ge.m13827ew().m13830ey();
        C3264kf.m14459c("PanoDownloader", "isEngineCreated:" + zIsEngineCreated + " isDumixSDKCreated:" + zM13830ey);
        if (zIsEngineCreated || zM13830ey || (interfaceC3205ic = this.f14178lq) == null) {
            return false;
        }
        return interfaceC3205ic.isSoDownloadSuccess();
    }
}
