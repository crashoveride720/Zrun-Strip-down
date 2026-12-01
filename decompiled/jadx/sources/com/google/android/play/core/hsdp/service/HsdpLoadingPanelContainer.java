package com.google.android.play.core.hsdp.service;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class HsdpLoadingPanelContainer extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public Runnable f63984a;

    public HsdpLoadingPanelContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Runnable runnable = this.f63984a;
        if (runnable != null) {
            removeCallbacks(runnable);
            post(this.f63984a);
        }
    }

    public void setOnConfigurationChangedListener(Runnable runnable) {
        this.f63984a = runnable;
    }
}
