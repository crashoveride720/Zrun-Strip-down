package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes4.dex */
public final class ri3 {

    /* JADX INFO: renamed from: a */
    public static int f55637a = 2;

    /* JADX INFO: renamed from: a */
    public static void m55126a(Context context) {
        context.registerReceiver(new qi3(), new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
    }

    /* JADX INFO: renamed from: b */
    public static int m55127b() {
        if (li3.m52298b() != ig3.CTV) {
            return 2;
        }
        return f55637a;
    }
}
