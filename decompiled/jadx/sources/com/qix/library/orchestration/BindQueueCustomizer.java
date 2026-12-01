package com.qix.library.orchestration;

import com.qix.library.bean.BindResponse;

/* JADX INFO: loaded from: classes3.dex */
public interface BindQueueCustomizer {
    boolean buildQueue(BindResponse bindResponse, QueueSink queueSink);
}
