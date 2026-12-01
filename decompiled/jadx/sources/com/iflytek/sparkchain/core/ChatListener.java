package com.iflytek.sparkchain.core;

/* JADX INFO: loaded from: classes4.dex */
public interface ChatListener {
    void onChatError(AIChatHandle aIChatHandle, int i10, String str);

    void onChatOutput(AIChatHandle aIChatHandle, String str, String str2, String str3, int i10);

    void onChatToken(AIChatHandle aIChatHandle, int i10, int i11, int i12);
}
