package com.iflytek.sparkchain.core.chain.p253qa;

import com.iflytek.sparkchain.core.chain.base.ChainResult;

/* JADX INFO: loaded from: classes4.dex */
public interface KnowBotResult extends ChainResult {
    String getMsg();

    String getResult();

    int getStatus();

    Object getUserContext();
}
