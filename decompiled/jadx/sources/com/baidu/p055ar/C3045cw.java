package com.baidu.p055ar;

import com.baidu.p055ar.bean.ARCaseBundleInfo;
import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.callback.IError;
import com.baidu.p055ar.content.ARResourceInfo;
import com.baidu.p055ar.content.ARResourceManager;
import com.baidu.p055ar.content.IARCaseInfo;
import com.baidu.p055ar.ihttp.Downloader;
import com.baidu.p055ar.ihttp.HttpException;
import com.baidu.p055ar.statistic.StatisticApi;
import com.baidu.p055ar.statistic.StatisticConstants;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;

/* JADX INFO: renamed from: com.baidu.ar.cw */
/* JADX INFO: loaded from: classes.dex */
public class C3045cw extends AbstractC3166gr<ARResourceInfo, IARCaseInfo> {

    /* JADX INFO: renamed from: oa */
    ARResourceManager f14557oa;

    /* JADX INFO: renamed from: ob */
    private InterfaceC3044cv f14558ob;

    public C3045cw(ARResourceManager aRResourceManager, InterfaceC3044cv interfaceC3044cv) {
        this.f14557oa = aRResourceManager;
        this.f14558ob = interfaceC3044cv;
    }

    @Override // com.baidu.p055ar.AbstractC3166gr
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo13373a(ARResourceInfo aRResourceInfo, ICallbackWith<IARCaseInfo> iCallbackWith, IError iError) {
        if (this.f14558ob == null) {
            return;
        }
        String[] strArr = aRResourceInfo.multiResourceUrl;
        if (strArr == null || strArr.length == 0) {
            iError.onError(104, "resource url is not exists", null);
            return;
        }
        try {
            int fileSize = new Downloader(strArr[0]).getFileSize();
            boolean zM13375a = m13375a(aRResourceInfo, fileSize, iCallbackWith);
            InterfaceC3044cv interfaceC3044cv = this.f14558ob;
            String str = aRResourceInfo.arKey;
            if (zM13375a) {
                interfaceC3044cv.mo12741a(str, false, LlmConfig.TEMPERATURE_MIN);
            } else {
                interfaceC3044cv.mo12741a(str, true, fileSize);
            }
        } catch (HttpException e10) {
            iError.onError(104, e10.getMessage(), e10);
        }
    }

    @Override // com.baidu.p055ar.AbstractC3166gr
    /* JADX INFO: renamed from: cK */
    public void mo13374cK() {
    }

    /* JADX INFO: renamed from: a */
    public boolean m13375a(ARResourceInfo aRResourceInfo, int i10, ICallbackWith<IARCaseInfo> iCallbackWith) {
        return m13376a(aRResourceInfo, i10, true, iCallbackWith);
    }

    /* JADX INFO: renamed from: a */
    public boolean m13376a(ARResourceInfo aRResourceInfo, int i10, boolean z10, ICallbackWith<IARCaseInfo> iCallbackWith) throws Throwable {
        if (!this.f14557oa.hasValidResource(aRResourceInfo, i10)) {
            return false;
        }
        if (z10) {
            try {
                this.f14557oa.unzipResource(aRResourceInfo);
            } catch (IOException unused) {
                StatisticApi.onEvent(StatisticConstants.FIRST_LOAD_FILE_MANAGE_FAILURE);
                return false;
            }
        }
        ARCaseBundleInfo aRCaseBundleInfo = new ARCaseBundleInfo();
        aRCaseBundleInfo.arKey = aRResourceInfo.arKey;
        aRCaseBundleInfo.arType = ARType.valueOf(aRResourceInfo.arType);
        aRCaseBundleInfo.caseDir = this.f14557oa.getCaseResourceDirPath(aRResourceInfo);
        aRResourceInfo.caseBundleInfo = aRCaseBundleInfo;
        StatisticApi.onEvent(StatisticConstants.FIRST_LOAD_FILE_MANAGE_SUCCESS);
        iCallbackWith.run(aRResourceInfo);
        return true;
    }
}
