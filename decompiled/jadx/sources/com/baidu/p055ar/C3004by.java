package com.baidu.p055ar;

import android.content.Context;
import com.baidu.p055ar.baidumap.CaseDownloadListener;
import com.baidu.p055ar.baidumap.CaseStateListener;
import com.baidu.p055ar.callback.ICancellable;
import com.baidu.p055ar.content.ContentCloud;
import com.baidu.p055ar.content.IARCaseInfo;
import com.baidu.p055ar.content.IRequestCallback;
import com.baidu.p055ar.ihttp.IProgressCallback;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.baidu.ar.by */
/* JADX INFO: loaded from: classes.dex */
public class C3004by {

    /* JADX INFO: renamed from: lw */
    private ContentCloud f14353lw;

    /* JADX INFO: renamed from: lx */
    private CaseStateListener f14354lx;

    /* JADX INFO: renamed from: ly */
    private a f14355ly;

    /* JADX INFO: renamed from: lz */
    private ConcurrentHashMap<String, ICancellable> f14356lz = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.baidu.ar.by$a */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo13103b(IARCaseInfo iARCaseInfo);
    }

    public C3004by(Context context) {
        this.f14353lw = new ContentCloud(context);
    }

    /* JADX INFO: renamed from: N */
    public void m13222N(final String str) {
        this.f14356lz.put(str, this.f14353lw.downloadCase(str, new IRequestCallback<IARCaseInfo>() { // from class: com.baidu.ar.by.1
            @Override // com.baidu.p055ar.content.IRequestCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResponse(IARCaseInfo iARCaseInfo) {
                C3004by.this.f14356lz.remove(iARCaseInfo.getARKey());
                if (C3004by.this.f14355ly != null) {
                    C3004by.this.f14355ly.mo13103b(iARCaseInfo);
                }
                if (C3004by.this.f14354lx != null) {
                    if (iARCaseInfo.isRefused() || !iARCaseInfo.isHardwareSatisfied()) {
                        C3004by.this.f14354lx.onRefused();
                    } else {
                        C3004by.this.f14354lx.onDownloadFinish(true, iARCaseInfo.getARKey(), iARCaseInfo.getArCasePath(), 0, "ar case download success!!!");
                    }
                }
            }

            @Override // com.baidu.p055ar.content.IRequestCallback
            public void onFail(int i10, String str2) {
                if (C3004by.this.f14354lx != null) {
                    C3004by.this.f14354lx.onDownloadFinish(false, str, null, i10, str2);
                }
                C3004by.this.f14356lz.remove(str);
            }
        }, new IProgressCallback() { // from class: com.baidu.ar.by.2
            @Override // com.baidu.p055ar.ihttp.IProgressCallback
            public void onProgress(int i10, int i11) {
                if (C3004by.this.f14354lx != null) {
                    C3004by.this.f14354lx.onDownloadProgress(i11 != 0 ? (i10 * 100) / i11 : 100, str);
                }
            }
        }));
    }

    /* JADX INFO: renamed from: O */
    public void m13223O(String str) {
        ICancellable iCancellable = this.f14356lz.get(str);
        if (iCancellable != null) {
            iCancellable.cancel();
            this.f14356lz.remove(str);
        }
    }

    public void cancel() {
        Iterator<Map.Entry<String, ICancellable>> it = this.f14356lz.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().cancel();
        }
        this.f14356lz.clear();
    }

    public void checkCaseUpdate(String str, InterfaceC3044cv interfaceC3044cv) {
        this.f14353lw.checkCaseUpdate(str, interfaceC3044cv);
    }

    public void downloadCase(final String str, final CaseDownloadListener caseDownloadListener) {
        this.f14356lz.put(str, this.f14353lw.downloadCase(str, new IRequestCallback<IARCaseInfo>() { // from class: com.baidu.ar.by.3
            @Override // com.baidu.p055ar.content.IRequestCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResponse(IARCaseInfo iARCaseInfo) {
                if (caseDownloadListener != null) {
                    if (iARCaseInfo.isRefused() || !iARCaseInfo.isHardwareSatisfied()) {
                        C3004by.this.f14354lx.onRefused();
                        return;
                    }
                    caseDownloadListener.onDownloadFinish(true, iARCaseInfo.getARKey(), iARCaseInfo.getArCasePath(), 0, "ar case download success!!!");
                }
                C3004by.this.f14356lz.remove(iARCaseInfo.getARKey());
            }

            @Override // com.baidu.p055ar.content.IRequestCallback
            public void onFail(int i10, String str2) {
                CaseDownloadListener caseDownloadListener2 = caseDownloadListener;
                if (caseDownloadListener2 != null) {
                    caseDownloadListener2.onDownloadFinish(false, str, null, i10, str2);
                }
                C3004by.this.f14356lz.remove(str);
            }
        }, new IProgressCallback() { // from class: com.baidu.ar.by.4
            @Override // com.baidu.p055ar.ihttp.IProgressCallback
            public void onProgress(int i10, int i11) {
                CaseDownloadListener caseDownloadListener2 = caseDownloadListener;
                if (caseDownloadListener2 != null) {
                    caseDownloadListener2.onDownloadProgress(i11 != 0 ? (i10 * 100) / i11 : 100, str);
                }
            }
        }));
    }

    public void release() {
        this.f14354lx = null;
        cancel();
        this.f14353lw.release();
        this.f14353lw = null;
    }

    public void setCaseStateListener(CaseStateListener caseStateListener) {
        this.f14354lx = caseStateListener;
    }

    /* JADX INFO: renamed from: a */
    public void m13224a(a aVar) {
        this.f14355ly = aVar;
    }
}
