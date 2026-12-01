package com.blankj.utilcode.util;

import android.app.Activity;

/* JADX INFO: renamed from: com.blankj.utilcode.util.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C8189a {
    /* JADX INFO: renamed from: a */
    public static boolean m43365a(Activity activity) {
        return (activity == null || activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }
}
