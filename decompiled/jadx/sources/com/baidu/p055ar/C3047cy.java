package com.baidu.p055ar;

import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.callback.IError;
import com.baidu.p055ar.content.ARResourceInfo;
import com.baidu.p055ar.content.ARResourceManager;
import com.baidu.p055ar.content.IARCaseInfo;
import com.baidu.p055ar.ihttp.Downloader;
import com.baidu.p055ar.ihttp.HttpException;
import com.baidu.p055ar.ihttp.IProgressCallback;
import com.baidu.p055ar.statistic.StatisticApi;
import com.baidu.p055ar.statistic.StatisticConstants;

/* JADX INFO: renamed from: com.baidu.ar.cy */
/* JADX INFO: loaded from: classes.dex */
public class C3047cy extends C3045cw {

    /* JADX INFO: renamed from: oe */
    private IProgressCallback f14560oe;

    public C3047cy(ARResourceManager aRResourceManager, IProgressCallback iProgressCallback) {
        super(aRResourceManager, null);
        this.f14560oe = iProgressCallback;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.baidu.p055ar.C3045cw, com.baidu.p055ar.AbstractC3166gr
    /* JADX INFO: renamed from: a */
    public void mo13373a(ARResourceInfo aRResourceInfo, ICallbackWith<IARCaseInfo> iCallbackWith, IError iError) throws Throwable {
        String[] strArr = aRResourceInfo.multiResourceUrl;
        if (strArr == null || strArr.length == 0) {
            iError.onError(102, "resource url is not exists", null);
            return;
        }
        Downloader downloader = new Downloader(strArr[0]);
        try {
            int fileSize = downloader.getFileSize();
            C3264kf.m14466u("DownloadARResourceHandler", "check new version case begin");
            boolean zM13376a = m13376a(aRResourceInfo, fileSize, false, iCallbackWith);
            C3264kf.m14466u("DownloadARResourceHandler", "check new version case: hasValid:" + zM13376a);
            if (zM13376a) {
                return;
            }
            String caseMainZipFile = this.f14557oa.getCaseMainZipFile(aRResourceInfo);
            C3264kf.m14466u("DownloadARResourceHandler", "start downloading new version case: versionCode=" + aRResourceInfo.versionCode);
            try {
                downloader.download(caseMainZipFile, this.f14560oe);
                StatisticApi.onEvent(StatisticConstants.LOAD_DOWNLOAD_SUCCESS);
                if (m13375a(aRResourceInfo, fileSize, iCallbackWith)) {
                    return;
                }
                iError.onError(102, "unzip fail", null);
            } catch (Exception e10) {
                StatisticApi.onEvent(StatisticConstants.LOAD_DOWNLOAD_FAILURE);
                iError.onError(102, e10.getMessage(), e10);
            }
        } catch (HttpException e11) {
            iError.onError(102, e11.getMessage(), e11);
        }
    }

    @Override // com.baidu.p055ar.C3045cw, com.baidu.p055ar.AbstractC3166gr
    /* JADX INFO: renamed from: cK */
    public void mo13374cK() {
    }
}
