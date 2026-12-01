package com.iflytek.sparkchain.core.chain.base;

import com.iflytek.sparkchain.core.chain.base.ChainError;
import com.iflytek.sparkchain.core.chain.base.ChainEvent;
import com.iflytek.sparkchain.core.chain.base.ChainResult;

/* JADX INFO: loaded from: classes4.dex */
public interface ChainCallbacks<R extends ChainResult, E extends ChainEvent, T extends ChainError> {
    void onError(T t10, Object obj);

    void onEvent(E e10, Object obj);

    void onOutput(R r10, Object obj);
}
