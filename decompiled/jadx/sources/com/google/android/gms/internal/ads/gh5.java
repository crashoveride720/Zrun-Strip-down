package com.google.android.gms.internal.ads;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class gh5 extends jh5 {

    /* JADX INFO: renamed from: a */
    public final Logger f48342a;

    public gh5(String str) {
        this.f48342a = Logger.getLogger(str);
    }

    @Override // com.google.android.gms.internal.ads.jh5
    /* JADX INFO: renamed from: a */
    public final void mo48732a(String str) {
        this.f48342a.logp(Level.FINE, "com.googlecode.mp4parser.util.JuliLogger", "logDebug", str);
    }
}
