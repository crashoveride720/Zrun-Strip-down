package com.baidu.navisdk.widget.photoview;

import android.annotation.TargetApi;
import android.view.View;

/* JADX INFO: renamed from: com.baidu.navisdk.widget.photoview.a */
/* JADX INFO: loaded from: classes3.dex */
class C7453a {
    /* JADX INFO: renamed from: a */
    public static void m39223a(View view, Runnable runnable) {
        m39224b(view, runnable);
    }

    @TargetApi(16)
    /* JADX INFO: renamed from: b */
    private static void m39224b(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }
}
