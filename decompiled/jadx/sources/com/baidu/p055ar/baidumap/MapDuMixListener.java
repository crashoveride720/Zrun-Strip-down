package com.baidu.p055ar.baidumap;

/* JADX INFO: loaded from: classes.dex */
public interface MapDuMixListener {
    void onCaseLoadEnd(String str);

    void onCaseLoadStart(String str);

    void onResDownloadFinish(boolean z10, int i10, String str);

    void onResDownloadStart(String str);

    void onSoDownloadFinish(boolean z10, int i10, String str);

    void onSoDownloadStart(String str);
}
