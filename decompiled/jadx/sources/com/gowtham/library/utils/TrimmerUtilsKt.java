package com.gowtham.library.utils;

import android.app.Activity;
import android.net.Uri;

/* JADX INFO: loaded from: classes4.dex */
public final class TrimmerUtilsKt {
    public static final TrimmerUtilsKt INSTANCE = new TrimmerUtilsKt();

    private TrimmerUtilsKt() {
    }

    public static /* synthetic */ double estimateVideoSizeMb$default(TrimmerUtilsKt trimmerUtilsKt, Activity activity, Uri uri, int i10, Integer num, Integer num2, double d10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            num = null;
        }
        if ((i11 & 16) != 0) {
            num2 = null;
        }
        if ((i11 & 32) != 0) {
            d10 = 0.07d;
        }
        return trimmerUtilsKt.estimateVideoSizeMb(activity, uri, i10, num, num2, d10);
    }

    public final double estimateVideoSizeMb(Activity activity, Uri uri, int i10, Integer num, Integer num2, double d10) {
        activity.getClass();
        uri.getClass();
        long bitRate = TrimmerUtils.getBitRate(activity, uri);
        TrimmerUtils.getFrameRate(activity, uri);
        return ((bitRate * ((long) i10)) / 8.0d) / ((double) 1048576);
    }
}
