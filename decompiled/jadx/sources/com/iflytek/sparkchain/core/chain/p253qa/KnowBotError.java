package com.iflytek.sparkchain.core.chain.p253qa;

import com.iflytek.sparkchain.core.chain.base.ChainError;

/* JADX INFO: loaded from: classes4.dex */
public interface KnowBotError extends ChainError {
    int getErrCode();

    String getErrMsg();

    Object getUserContext();
}
