package com.baidu.p055ar.baidumap;

/* JADX INFO: loaded from: classes.dex */
public interface CaseDownloadListener {
    void onDownloadFinish(boolean z10, String str, String str2, int i10, String str3);

    void onDownloadProgress(int i10, String str);

    void onRefused();
}
