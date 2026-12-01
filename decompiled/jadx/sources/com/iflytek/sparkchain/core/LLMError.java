package com.iflytek.sparkchain.core;

/* JADX INFO: loaded from: classes4.dex */
public interface LLMError extends LLMBaseOutput {
    int getErrCode();

    String getErrMsg();
}
