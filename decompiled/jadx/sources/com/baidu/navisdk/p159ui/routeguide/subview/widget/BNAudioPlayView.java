package com.baidu.navisdk.p159ui.routeguide.subview.widget;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes3.dex */
public class BNAudioPlayView extends ImageView {

    /* JADX INFO: renamed from: a */
    private AnimationDrawable f34249a;

    /* JADX INFO: renamed from: b */
    private Drawable f34250b;

    /* JADX INFO: renamed from: c */
    private boolean f34251c;

    public BNAudioPlayView(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public void m37508a() {
        AnimationDrawable animationDrawable = this.f34249a;
        if (animationDrawable != null) {
            animationDrawable.stop();
            this.f34249a.setCallback(null);
            this.f34249a = null;
        }
        this.f34250b = null;
        setImageDrawable(null);
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m37509b() {
        if (this.f34251c) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("scenic_broadcast", "v play ");
        }
        this.f34251c = true;
        if (this.f34249a == null) {
            this.f34249a = (AnimationDrawable) C7080b.m37806f(C4662R.drawable.nsdk_rg_audio_play_animation);
        }
        setImageDrawable(this.f34249a);
        this.f34249a.start();
    }

    /* JADX INFO: renamed from: c */
    public void m37510c() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("scenic_broadcast", "v stop ");
        }
        this.f34251c = false;
        AnimationDrawable animationDrawable = this.f34249a;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
        if (this.f34250b == null) {
            this.f34250b = C7080b.m37806f(C4662R.drawable.nsdk_drawable_audio_play);
        }
        setImageDrawable(this.f34250b);
    }

    public BNAudioPlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BNAudioPlayView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
