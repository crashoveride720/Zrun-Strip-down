package com.iflytek.sparkchain.core;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface AiResponseListener {
    void onError(String str, int i10, int i11, String str2, Object obj);

    void onEvent(String str, int i10, int i11, List<AiResponse> list, Object obj);

    void onResult(String str, int i10, List<AiResponse> list, Object obj);
}
