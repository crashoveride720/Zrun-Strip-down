package com.baidu.p055ar.dumixhuman.util;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.baidu.p055ar.C3099eh;
import com.baidu.p055ar.C3264kf;
import com.baidu.p055ar.C3271km;
import com.baidu.p055ar.InterfaceC3098eg;
import com.baidu.p055ar.dumixhuman.util.casedownload.OnCaseDownloadListener;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class BARCaseResourceController {

    /* JADX INFO: renamed from: rc */
    private static BARCaseResourceController f14723rc;
    public OnCaseDownloadListener onCaseDownloadListener;

    /* JADX INFO: renamed from: rb */
    private C3099eh f14724rb;

    /* JADX INFO: renamed from: com.baidu.ar.dumixhuman.util.BARCaseResourceController$a */
    public class C3084a implements InterfaceC3098eg {

        /* JADX INFO: renamed from: rd */
        private BARCaseResourceController f14725rd;

        public C3084a(BARCaseResourceController bARCaseResourceController) {
            this.f14725rd = bARCaseResourceController;
        }

        @Override // com.baidu.p055ar.InterfaceC3098eg
        public void onDownloadFinish(boolean z10, String str, String str2, int i10, String str3) {
            C3264kf.m14463cl("onDownloadFinish:" + z10);
            BARCaseResourceController bARCaseResourceController = this.f14725rd;
            if (bARCaseResourceController != null) {
                bARCaseResourceController.m13583a(z10);
            }
        }

        @Override // com.baidu.p055ar.InterfaceC3098eg
        public void onDownloadProgress(int i10, String str) {
            BARCaseResourceController bARCaseResourceController = this.f14725rd;
            if (bARCaseResourceController != null) {
                bARCaseResourceController.m13584y(i10);
            }
        }

        @Override // com.baidu.p055ar.InterfaceC3098eg
        public void onRefused() {
        }
    }

    private BARCaseResourceController(Context context) {
        if (this.f14724rb == null) {
            this.f14724rb = new C3099eh(context);
        }
        this.f14724rb.m13640a(new C3084a(this));
    }

    /* JADX INFO: renamed from: a */
    private void m13582a(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        for (File file2 : file.listFiles()) {
            if (file2.isDirectory()) {
                m13582a(file2);
            } else {
                file2.delete();
            }
        }
        file.delete();
    }

    public static synchronized BARCaseResourceController getInstance(Context context) {
        try {
            if (f14723rc == null) {
                f14723rc = new BARCaseResourceController(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f14723rc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public void m13584y(int i10) {
        OnCaseDownloadListener onCaseDownloadListener = this.onCaseDownloadListener;
        if (onCaseDownloadListener != null) {
            onCaseDownloadListener.onDownloadProgress(i10);
        }
    }

    public void cancelAllDownLoadArCase() {
        C3099eh c3099eh = this.f14724rb;
        if (c3099eh != null) {
            c3099eh.m13642dB();
        }
    }

    public void cancelDownLoadArCase(String str) {
        if (this.f14724rb == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f14724rb.m13641au(str);
    }

    public void clearAllCache(Context context) {
        m13582a(context.getCacheDir());
        if (Environment.getExternalStorageState().equals("mounted")) {
            m13582a(context.getExternalFilesDir(""));
            m13582a(context.getFilesDir());
        }
    }

    public void clearArKeyCache(String str) {
        if (this.f14724rb == null || TextUtils.isEmpty(str)) {
            return;
        }
        m13582a(new File(this.f14724rb.getCasePath(str)));
    }

    public void downloadARCase(String str) {
        if (this.f14724rb == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f14724rb.m13641au(str);
        this.f14724rb.m13639N(str);
    }

    public String getCasePath(String str) {
        if (this.f14724rb != null && !TextUtils.isEmpty(str)) {
            String casePath = this.f14724rb.getCasePath(str);
            if (!TextUtils.isEmpty(casePath) && C3271km.m14492m(new File(casePath))) {
                C3264kf.m14466u("BARCaseResourceController", "getCasePath : " + casePath);
                return casePath;
            }
        }
        C3264kf.m14466u("BARCaseResourceController", "getCasePath empty");
        return "";
    }

    public void release() {
        C3099eh c3099eh = this.f14724rb;
        if (c3099eh != null) {
            c3099eh.release();
        }
        f14723rc = null;
    }

    public void setOnCaseDownloadListener(OnCaseDownloadListener onCaseDownloadListener) {
        this.onCaseDownloadListener = onCaseDownloadListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m13583a(boolean z10) {
        OnCaseDownloadListener onCaseDownloadListener = this.onCaseDownloadListener;
        if (onCaseDownloadListener != null) {
            onCaseDownloadListener.onDownloadResult(z10);
        }
    }
}
