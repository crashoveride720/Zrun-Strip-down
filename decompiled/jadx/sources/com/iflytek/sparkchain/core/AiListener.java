package com.iflytek.sparkchain.core;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface AiListener {
    void onError(int i10, int i11, String str, Object obj);

    void onEvent(int i10, int i11, List<AiResponse> list, Object obj);

    void onResult(int i10, List<AiResponse> list, Object obj);
}
