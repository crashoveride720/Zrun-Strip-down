package com.baidu.p055ar;

import android.content.Context;
import com.baidu.p055ar.callback.ICancellable;
import com.baidu.p055ar.content.ContentCloud;
import com.baidu.p055ar.content.IARCaseInfo;
import com.baidu.p055ar.content.IRequestCallback;
import com.baidu.p055ar.ihttp.IProgressCallback;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.baidu.ar.eh */
/* JADX INFO: loaded from: classes.dex */
public class C3099eh {

    /* JADX INFO: renamed from: lw */
    private ContentCloud f14778lw;

    /* JADX INFO: renamed from: lz */
    private ConcurrentHashMap<String, ICancellable> f14779lz = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: rh */
    private InterfaceC3098eg f14780rh;

    /* JADX INFO: renamed from: ri */
    private a f14781ri;

    /* JADX INFO: renamed from: com.baidu.ar.eh$a */
    public interface a {
        /* JADX INFO: renamed from: b */
        void m13644b(IARCaseInfo iARCaseInfo);
    }

    public C3099eh(Context context) {
        this.f14778lw = new ContentCloud(context);
    }

    /* JADX INFO: renamed from: N */
    public void m13639N(final String str) {
        if (this.f14778lw == null) {
            return;
        }
        C3264kf.m14466u("CaseDownloader", "start downloading case,arkey:" + str);
        this.f14779lz.put(str, this.f14778lw.downloadCase(str, new IRequestCallback<IARCaseInfo>() { // from class: com.baidu.ar.eh.1
            @Override // com.baidu.p055ar.content.IRequestCallback
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResponse(IARCaseInfo iARCaseInfo) {
                C3099eh.this.f14779lz.remove(iARCaseInfo.getARKey());
                if (C3099eh.this.f14781ri != null) {
                    C3099eh.this.f14781ri.m13644b(iARCaseInfo);
                }
                if (C3099eh.this.f14780rh != null) {
                    if (iARCaseInfo.isRefused() || !iARCaseInfo.isHardwareSatisfied()) {
                        C3099eh.this.f14780rh.onRefused();
                    } else {
                        C3099eh.this.f14780rh.onDownloadFinish(true, iARCaseInfo.getARKey(), iARCaseInfo.getArCasePath(), 0, "ar case download success!!!");
                    }
                }
            }

            @Override // com.baidu.p055ar.content.IRequestCallback
            public void onFail(int i10, String str2) {
                if (C3099eh.this.f14780rh != null) {
                    C3099eh.this.f14780rh.onDownloadFinish(false, str, null, i10, str2);
                }
                C3099eh.this.f14779lz.remove(str);
            }
        }, new IProgressCallback() { // from class: com.baidu.ar.eh.2
            @Override // com.baidu.p055ar.ihttp.IProgressCallback
            public void onProgress(int i10, int i11) {
                if (C3099eh.this.f14780rh != null) {
                    C3099eh.this.f14780rh.onDownloadProgress(i11 != 0 ? (i10 * 100) / i11 : 100, str);
                }
            }
        }));
    }

    /* JADX INFO: renamed from: au */
    public void m13641au(String str) {
        ICancellable iCancellable = this.f14779lz.get(str);
        if (iCancellable != null) {
            iCancellable.cancel();
            this.f14779lz.remove(str);
        }
    }

    /* JADX INFO: renamed from: dB */
    public void m13642dB() {
        Iterator<Map.Entry<String, ICancellable>> it = this.f14779lz.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().cancel();
        }
        this.f14779lz.clear();
    }

    public String getCasePath(String str) {
        ContentCloud contentCloud = this.f14778lw;
        if (contentCloud != null) {
            return contentCloud.getCasePath(str);
        }
        return null;
    }

    public void release() {
        this.f14780rh = null;
        m13642dB();
        this.f14778lw.release();
        this.f14778lw = null;
    }

    /* JADX INFO: renamed from: a */
    public void m13640a(InterfaceC3098eg interfaceC3098eg) {
        this.f14780rh = interfaceC3098eg;
    }
}
