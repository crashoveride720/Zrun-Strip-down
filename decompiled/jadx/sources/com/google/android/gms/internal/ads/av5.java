package com.google.android.gms.internal.ads;

import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class av5 extends IOException {

    /* JADX INFO: renamed from: a */
    public final int f43080a;

    public av5(Throwable th2, int i10) {
        super(th2);
        this.f43080a = ARPMessageType.MSG_TYPE_MODEL_LOAD_PROGRESS;
    }
}
