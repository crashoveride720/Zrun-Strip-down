package com.baidu.platform.comapi.wnplatform.p223p;

import android.view.View;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.p.m */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractViewOnClickListenerC7862m implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    private static long f38281a;

    /* JADX INFO: renamed from: a */
    public abstract void mo41750a(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f38281a > 300) {
            f38281a = jCurrentTimeMillis;
            mo41750a(view);
        }
    }
}
