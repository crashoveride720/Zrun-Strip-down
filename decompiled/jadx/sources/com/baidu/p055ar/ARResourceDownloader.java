package com.baidu.p055ar;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.p055ar.baidumap.CaseStateListener;

/* JADX INFO: loaded from: classes.dex */
public class ARResourceDownloader {
    public OnARResourceDownloadListener onARResourceDownloadListener;

    /* JADX INFO: renamed from: v */
    private C3004by f13698v;

    /* JADX INFO: renamed from: com.baidu.ar.ARResourceDownloader$a */
    public class C2906a implements CaseStateListener {

        /* JADX INFO: renamed from: w */
        private ARResourceDownloader f13700w;

        public C2906a(ARResourceDownloader aRResourceDownloader) {
            this.f13700w = aRResourceDownloader;
        }

        @Override // com.baidu.p055ar.baidumap.CaseStateListener
        public void onCaseCreated(boolean z10, String str, String str2) {
        }

        @Override // com.baidu.p055ar.baidumap.CaseStateListener
        public void onCaseDestroy() {
        }

        @Override // com.baidu.p055ar.baidumap.CaseDownloadListener
        public void onDownloadFinish(boolean z10, String str, String str2, int i10, String str3) {
            C3264kf.m14463cl("onDownloadFinish:" + z10);
            ARResourceDownloader aRResourceDownloader = this.f13700w;
            if (aRResourceDownloader != null) {
                aRResourceDownloader.m12749a(z10);
            }
        }

        @Override // com.baidu.p055ar.baidumap.CaseDownloadListener
        public void onDownloadProgress(int i10, String str) {
            C3264kf.m14463cl("onDownloadProgress:" + i10);
        }

        @Override // com.baidu.p055ar.baidumap.CaseDownloadListener
        public void onRefused() {
        }
    }

    public ARResourceDownloader(Context context) {
        if (this.f13698v == null) {
            this.f13698v = new C3004by(context);
        }
        this.f13698v.setCaseStateListener(new C2906a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m12749a(boolean z10) {
        OnARResourceDownloadListener onARResourceDownloadListener = this.onARResourceDownloadListener;
        if (onARResourceDownloadListener != null) {
            onARResourceDownloadListener.onDownloadResult(z10);
        }
    }

    public void downloadARResource(String str) {
        if (this.f13698v == null || TextUtils.isEmpty(str)) {
            return;
        }
        C3264kf.m14461cj("ARResourceDownloader::downloadARResource");
    }

    public void release() {
        if (this.f13698v != null) {
            C3264kf.m14461cj("ARResourceDownloader::release");
        }
    }

    public void setOnARResourceDownloadListener(OnARResourceDownloadListener onARResourceDownloadListener) {
        this.onARResourceDownloadListener = onARResourceDownloadListener;
    }
}
