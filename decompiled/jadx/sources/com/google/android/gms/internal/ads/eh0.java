package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class eh0 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final m12 f46950a;

    public /* synthetic */ eh0(bj0 bj0Var, m12 m12Var, di0 di0Var, byte[] bArr) {
        Objects.requireNonNull(bj0Var);
        this.f46950a = m12Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.f46950a.mo50593i(new Runnable(this) { // from class: com.google.android.gms.internal.ads.eg0
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                }
            });
        }
    }
}
