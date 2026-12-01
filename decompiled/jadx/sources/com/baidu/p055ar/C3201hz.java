package com.baidu.p055ar;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.p055ar.callback.ICallback;
import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.ihttp.IProgressCallback;
import com.baidu.p055ar.remoteres.IDuMixResLoadTask;
import com.baidu.p055ar.remoteres.IDuMixResProcessor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.ar.hz */
/* JADX INFO: loaded from: classes.dex */
public class C3201hz {
    private static final String TAG = "AbstractResManager";
    public Context mContext;
    protected C3207ie mDownloader;
    public ICallbackWith<IDuMixResLoadTask> mErrorCallback;
    protected C3208if mResVersion;
    public boolean mIsChecked = false;
    protected List<Runnable> mReadyTasks = new ArrayList();
    public Map<String, String> mBusinessResUrls = new HashMap();

    public void doDownloadRes(final String str, final ICallback iCallback, final IProgressCallback iProgressCallback) {
        if (this.mContext == null || !this.mBusinessResUrls.containsKey(str)) {
            return;
        }
        this.mDownloader.m14117fO();
        this.mDownloader.setErrorCallback(new ICallbackWith<String>() { // from class: com.baidu.ar.hz.1
            @Override // com.baidu.p055ar.callback.ICallbackWith
            /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
            public void run(final String str2) {
                ICallbackWith<IDuMixResLoadTask> iCallbackWith = C3201hz.this.mErrorCallback;
                if (iCallbackWith != null) {
                    iCallbackWith.run(new IDuMixResLoadTask() { // from class: com.baidu.ar.hz.1.1
                        @Override // com.baidu.p055ar.remoteres.IDuMixResLoadTask
                        public boolean canRetry() {
                            return true;
                        }

                        @Override // com.baidu.p055ar.remoteres.IDuMixResLoadTask
                        public String getError() {
                            return str2;
                        }

                        @Override // com.baidu.p055ar.remoteres.IDuMixResLoadTask
                        public void retry() {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            C3201hz.this.doDownloadRes(str, iCallback, iProgressCallback);
                        }
                    });
                }
            }
        });
        this.mDownloader.m14115a(this.mBusinessResUrls.get(str), iCallback, iProgressCallback);
    }

    public void executeReadyTask() {
        if (this.mReadyTasks.isEmpty()) {
            return;
        }
        int size = this.mReadyTasks.size();
        Runnable[] runnableArr = new Runnable[size];
        this.mReadyTasks.toArray(runnableArr);
        this.mReadyTasks.clear();
        for (int i10 = 0; i10 < size; i10++) {
            Runnable runnable = runnableArr[i10];
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public boolean isModHasNewVersion(String str) {
        Map<String, String> map = this.mBusinessResUrls;
        if (map == null || this.mResVersion == null) {
            return false;
        }
        String str2 = map.get(str);
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        String lowerCase = C3274kp.m14506cp(str2).toLowerCase();
        String strM14123by = this.mResVersion.m14123by(str);
        C3264kf.m14459c(TAG, "check so new version: business:" + str + " currentVersion:" + lowerCase + " oldVersion:" + strM14123by);
        return !lowerCase.equals(strM14123by);
    }

    public IDuMixResLoadTask makeErrorObj(final String str) {
        return new IDuMixResLoadTask() { // from class: com.baidu.ar.hz.2
            @Override // com.baidu.p055ar.remoteres.IDuMixResLoadTask
            public boolean canRetry() {
                return false;
            }

            @Override // com.baidu.p055ar.remoteres.IDuMixResLoadTask
            public String getError() {
                return str;
            }

            @Override // com.baidu.p055ar.remoteres.IDuMixResLoadTask
            public void retry() {
            }
        };
    }

    public void onReady(Runnable runnable) {
        if (this.mIsChecked) {
            runnable.run();
        } else {
            this.mReadyTasks.add(runnable);
        }
    }

    public void onRelease() {
        this.mErrorCallback = null;
        this.mContext = null;
        this.mBusinessResUrls.clear();
        this.mReadyTasks.clear();
        C3207ie c3207ie = this.mDownloader;
        if (c3207ie != null) {
            c3207ie.release();
        }
    }

    public void updateModResVersion(IDuMixResProcessor iDuMixResProcessor) {
        if (this.mContext != null) {
            String lowerCase = C3274kp.m14506cp(this.mBusinessResUrls.get(iDuMixResProcessor.getBusinessTag())).toLowerCase();
            C3264kf.m14459c(TAG, "update so complete: business:" + iDuMixResProcessor.getBusinessTag() + " newVersion:" + lowerCase);
            this.mResVersion.m14125s(iDuMixResProcessor.getBusinessTag(), lowerCase);
            C3208if.m14120a(this.mContext, this.mResVersion);
        }
    }
}
