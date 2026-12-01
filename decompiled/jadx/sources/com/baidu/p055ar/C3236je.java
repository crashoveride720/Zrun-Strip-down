package com.baidu.p055ar;

import android.text.TextUtils;
import com.baidu.p055ar.bean.ARCaseBundleInfo;
import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.callback.IError;
import com.baidu.p055ar.ihttp.Downloader;
import com.baidu.p055ar.ihttp.HttpException;
import com.baidu.p055ar.ihttp.IProgressCallback;
import com.efs.sdk.base.Constants;
import java.io.File;

/* JADX INFO: renamed from: com.baidu.ar.je */
/* JADX INFO: loaded from: classes.dex */
class C3236je extends AbstractC3166gr<String, Void> {

    /* JADX INFO: renamed from: oe */
    private IProgressCallback f15325oe;

    /* JADX INFO: renamed from: zW */
    private ARCaseBundleInfo f15326zW;

    /* JADX INFO: renamed from: zX */
    private String f15327zX;

    /* JADX INFO: renamed from: zY */
    private C3234jc f15328zY;

    public C3236je(ARCaseBundleInfo aRCaseBundleInfo, String str, C3234jc c3234jc, IProgressCallback iProgressCallback) {
        this.f15326zW = aRCaseBundleInfo;
        this.f15327zX = str;
        this.f15328zY = c3234jc;
        this.f15325oe = iProgressCallback;
    }

    @Override // com.baidu.p055ar.AbstractC3166gr
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo13373a(String str, ICallbackWith<Void> iCallbackWith, IError iError) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            iError.onError(2, "res url is not exists", null);
            return;
        }
        if ("local".equals(str)) {
            iCallbackWith.run(null);
            return;
        }
        C3239jh c3239jhM14237bN = this.f15328zY.m14237bN(this.f15327zX);
        if (c3239jhM14237bN == null) {
            iError.onError(2, "res is not exists", null);
            return;
        }
        String strM14238a = m14238a(c3239jhM14237bN);
        if (strM14238a == null) {
            iError.onError(2, "未知的资源encoding", null);
            return;
        }
        Downloader downloader = new Downloader(str);
        try {
            int fileSize = downloader.getFileSize();
            if (!m14239a(strM14238a, c3239jhM14237bN, fileSize)) {
                try {
                    downloader.download(strM14238a, this.f15325oe);
                    if (!m14239a(strM14238a, c3239jhM14237bN, fileSize)) {
                        iError.onError(2, "download fail", null);
                        return;
                    }
                } catch (Exception e10) {
                    iError.onError(2, e10.getMessage(), e10);
                    return;
                }
            }
            iCallbackWith.run(null);
        } catch (HttpException e11) {
            iError.onError(2, e11.getMessage(), e11);
        }
    }

    @Override // com.baidu.p055ar.AbstractC3166gr
    /* JADX INFO: renamed from: cK */
    public void mo13374cK() {
    }

    /* JADX INFO: renamed from: a */
    private String m14238a(C3239jh c3239jh) {
        StringBuilder sb2;
        String str;
        String parent = new File(this.f15326zW.caseDir).getParent();
        if (Constants.CP_GZIP.equalsIgnoreCase(c3239jh.f15350Aj)) {
            str = String.format("/temp/%s.zip", c3239jh.f15349Ai);
            sb2 = new StringBuilder();
            sb2.append(parent);
        } else {
            if (!"identity".equalsIgnoreCase(c3239jh.f15350Aj)) {
                return null;
            }
            sb2 = new StringBuilder();
            sb2.append(parent);
            sb2.append(File.separator);
            str = c3239jh.f15348Ah;
        }
        sb2.append(str);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    private boolean m14239a(String str, C3239jh c3239jh, int i10) {
        File file = new File(str);
        if (!file.exists() || file.length() != i10) {
            return false;
        }
        if (Constants.CP_GZIP.equalsIgnoreCase(c3239jh.f15350Aj)) {
            return C3282kx.m14555b(new File(str), new File(this.f15326zW.caseDir).getParentFile());
        }
        return true;
    }
}
