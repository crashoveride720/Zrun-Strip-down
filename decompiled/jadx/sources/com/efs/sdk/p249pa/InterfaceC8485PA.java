package com.efs.sdk.p249pa;

import android.content.Context;
import android.view.View;

/* JADX INFO: renamed from: com.efs.sdk.pa.PA */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8485PA {
    void enableDumpToFile(String str);

    void enableLog(boolean z10);

    int endCalFPS(String str);

    long endCalTime(String str);

    void registerPAANRListener(Context context, PAANRListener pAANRListener);

    void registerPAANRListener(Context context, PAANRListener pAANRListener, long j10);

    void registerPAANRListener(Context context, PAANRListener pAANRListener, long j10, Thread thread);

    void registerPAMsgListener(PAMsgListener pAMsgListener);

    void start();

    void startCalFPS(String str, View view);

    void startCalTime(String str);

    void stop();

    void unRegisterPAMsgListener();

    void unregisterPAANRListener();
}
