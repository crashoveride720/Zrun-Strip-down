package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public final class ow5 {

    /* JADX INFO: renamed from: a */
    public static Boolean f54096a;

    /* JADX INFO: renamed from: a */
    public static int m54036a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        if (Build.VERSION.SDK_INT < 29) {
            return 0;
        }
        Boolean bool = f54096a;
        if (bool == null || !bool.booleanValue()) {
            return mw5.m53168a(videoCapabilities, i10, i11, d10);
        }
        return 0;
    }
}
