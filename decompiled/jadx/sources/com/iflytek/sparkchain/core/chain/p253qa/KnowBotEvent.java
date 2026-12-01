package com.iflytek.sparkchain.core.chain.p253qa;

import com.iflytek.sparkchain.core.chain.base.ChainEvent;

/* JADX INFO: loaded from: classes4.dex */
public interface KnowBotEvent extends ChainEvent {
    int getEventID();

    String getEventMsg();

    Object getUserContext();
}
