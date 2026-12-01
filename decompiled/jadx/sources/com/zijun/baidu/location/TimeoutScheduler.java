package com.zijun.baidu.location;

import no.InterfaceC16556a;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes5.dex */
public interface TimeoutScheduler {

    public interface CancelHandle {
        void cancel();
    }

    CancelHandle postDelayed(long j10, InterfaceC16556a<C20221e0> interfaceC16556a);
}
