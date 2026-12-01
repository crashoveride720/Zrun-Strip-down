package com.baidu.p055ar.baidumap;

import android.content.Context;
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
public class EglCoreDownloader {

    /* JADX INFO: renamed from: lD */
    private static volatile EglCoreDownloader f14188lD;

    /* JADX INFO: renamed from: lq */
    private InterfaceC3205ic f14189lq;

    private EglCoreDownloader(Context context) {
        InterfaceC3205ic interfaceC3205ic = (InterfaceC3205ic) C3276kr.m14520cq("com.baidu.ar.remoteres.EglCoreManager");
        this.f14189lq = interfaceC3205ic;
        if (interfaceC3205ic != null) {
            interfaceC3205ic.setup(context);
        }
    }

    public static EglCoreDownloader getInstance(Context context) {
        if (f14188lD == null) {
            synchronized (EglCoreDownloader.class) {
                try {
                    if (f14188lD == null) {
                        f14188lD = new EglCoreDownloader(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f14188lD;
    }

    private boolean isCoreFileExists(Context context) {
        if (!C3276kr.m14519a("com.baidu.ar.remoteres.RemoteResLoader", context.getClassLoader())) {
            return true;
        }
        File file = new File(DuMixController.getSoDownLoadDir(context), "libdumixar.so");
        return file.exists() && file.length() > 0;
    }

    public void download(final DownloadListener downloadListener) {
        InterfaceC3205ic interfaceC3205ic = this.f14189lq;
        if (interfaceC3205ic != null) {
            interfaceC3205ic.prepareEglCore(new ICallback() { // from class: com.baidu.ar.baidumap.EglCoreDownloader.1
                @Override // com.baidu.p055ar.callback.ICallback
                public void run() {
                    DownloadListener downloadListener2 = downloadListener;
                    if (downloadListener2 != null) {
                        downloadListener2.onDownloadComplete(true);
                    }
                }
            }, new IProgressCallback() { // from class: com.baidu.ar.baidumap.EglCoreDownloader.2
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
            }, new ICallbackWith<IDuMixResLoadTask>() { // from class: com.baidu.ar.baidumap.EglCoreDownloader.3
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

    public void release() {
        InterfaceC3205ic interfaceC3205ic = this.f14189lq;
        if (interfaceC3205ic != null) {
            interfaceC3205ic.release();
            this.f14189lq = null;
        }
        f14188lD = null;
    }

    public void setDownloadSoBusinessTag(BusinessSoType businessSoType) {
        InterfaceC3205ic interfaceC3205ic = this.f14189lq;
        if (interfaceC3205ic != null) {
            interfaceC3205ic.setBusinessTag(businessSoType.getBusiness());
        }
    }

    public boolean soIsReady() {
        InterfaceC3205ic interfaceC3205ic;
        boolean zIsEngineCreated = ARPEngine.isEngineCreated();
        boolean zM13830ey = C3153ge.m13827ew().m13830ey();
        C3264kf.m14459c("EglCoreDownloader", "isEngineCreated:" + zIsEngineCreated + " isDumixSDKCreated:" + zM13830ey);
        if (zIsEngineCreated || zM13830ey || (interfaceC3205ic = this.f14189lq) == null) {
            return false;
        }
        return interfaceC3205ic.isSoDownloadSuccess();
    }
}
