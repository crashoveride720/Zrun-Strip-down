package com.gowtham.library.utils;

import android.app.Activity;
import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import p630t1.C18590d;
import p765yn.C20803r;

/* JADX INFO: loaded from: classes4.dex */
public final class VideoResKt {
    public static final VideoRes fromDisplayName(String str) {
        str.getClass();
        for (VideoRes videoRes : VideoRes.values()) {
            if (C15526s.m79938b(videoRes.getDisplayName(), str)) {
                return videoRes;
            }
        }
        return null;
    }

    public static final List<String> getVideoResNames(Activity activity, Uri uri) {
        activity.getClass();
        uri.getClass();
        C18590d<Integer, Integer> videoRes = TrimmerUtils.getVideoRes(activity, uri);
        videoRes.getClass();
        Integer num = videoRes.f94413a;
        num.getClass();
        int iIntValue = num.intValue();
        Integer num2 = videoRes.f94414b;
        num2.getClass();
        VideoRes videoResClassifyResolution = TrimmerUtils.classifyResolution(iIntValue, num2.intValue());
        if (videoResClassifyResolution == VideoRes.LOWER_SD) {
            return C20803r.m97720g(videoResClassifyResolution.getDisplayName());
        }
        ArrayList arrayList = new ArrayList();
        for (VideoRes videoRes2 : VideoRes.values()) {
            if (videoRes2.ordinal() <= videoResClassifyResolution.ordinal() && videoRes2 != VideoRes.LOWER_SD) {
                arrayList.add(videoRes2.getDisplayName());
            }
        }
        return arrayList;
    }
}
