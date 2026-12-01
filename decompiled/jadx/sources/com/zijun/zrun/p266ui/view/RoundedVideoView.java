package com.zijun.zrun.p266ui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.VideoView;
import androidx.cardview.widget.CardView;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p789zl.C21307o;

/* JADX INFO: loaded from: classes5.dex */
public final class RoundedVideoView extends CardView {

    /* JADX INFO: renamed from: j */
    public VideoView f72827j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundedVideoView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        C21307o.m99311b(10.0f);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.RoundedVideoView, 0, 0);
        try {
            float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.RoundedVideoView_cornerRadius, C21307o.m99311b(10.0f));
            typedArrayObtainStyledAttributes.recycle();
            setRadius(dimension);
            setCardElevation(LlmConfig.TEMPERATURE_MIN);
            setUseCompatPadding(false);
            m69632h();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m69632h() {
        VideoView videoView = new VideoView(getContext());
        videoView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f72827j = videoView;
        addView(videoView);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m69633e() {
        VideoView videoView = this.f72827j;
        if (videoView == null) {
            C15526s.m79949m("videoView");
            videoView = null;
        }
        return videoView.isPlaying();
    }

    /* JADX INFO: renamed from: f */
    public final void m69634f() {
        VideoView videoView = this.f72827j;
        if (videoView == null) {
            C15526s.m79949m("videoView");
            videoView = null;
        }
        videoView.pause();
    }

    /* JADX INFO: renamed from: g */
    public final void m69635g() {
        VideoView videoView = this.f72827j;
        if (videoView == null) {
            C15526s.m79949m("videoView");
            videoView = null;
        }
        videoView.resume();
    }

    public final float getCornerRadius() {
        return getRadius();
    }

    public final int getCurrentPosition() {
        VideoView videoView = this.f72827j;
        if (videoView == null) {
            C15526s.m79949m("videoView");
            videoView = null;
        }
        return videoView.getCurrentPosition();
    }

    public final int getDuration() {
        VideoView videoView = this.f72827j;
        if (videoView == null) {
            C15526s.m79949m("videoView");
            videoView = null;
        }
        return videoView.getDuration();
    }

    public final VideoView getVideoView() {
        VideoView videoView = this.f72827j;
        if (videoView != null) {
            return videoView;
        }
        C15526s.m79949m("videoView");
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final void m69636i() {
        VideoView videoView = this.f72827j;
        if (videoView == null) {
            C15526s.m79949m("videoView");
            videoView = null;
        }
        videoView.start();
    }

    /* JADX INFO: renamed from: j */
    public final void m69637j() {
        VideoView videoView = this.f72827j;
        if (videoView == null) {
            C15526s.m79949m("videoView");
            videoView = null;
        }
        videoView.stopPlayback();
    }

    public final void setCornerRadius(float f10) {
        setRadius(f10);
    }

    public final void setOnCompletionListener(MediaPlayer.OnCompletionListener onCompletionListener) {
        VideoView videoView = this.f72827j;
        if (videoView == null) {
            C15526s.m79949m("videoView");
            videoView = null;
        }
        videoView.setOnCompletionListener(onCompletionListener);
    }

    public final void setOnErrorListener(MediaPlayer.OnErrorListener onErrorListener) {
        VideoView videoView = this.f72827j;
        if (videoView == null) {
            C15526s.m79949m("videoView");
            videoView = null;
        }
        videoView.setOnErrorListener(onErrorListener);
    }

    public final void setOnInfoListener(MediaPlayer.OnInfoListener onInfoListener) {
        VideoView videoView = this.f72827j;
        if (videoView == null) {
            C15526s.m79949m("videoView");
            videoView = null;
        }
        videoView.setOnInfoListener(onInfoListener);
    }

    public final void setOnPreparedListener(MediaPlayer.OnPreparedListener onPreparedListener) {
        VideoView videoView = this.f72827j;
        if (videoView == null) {
            C15526s.m79949m("videoView");
            videoView = null;
        }
        videoView.setOnPreparedListener(onPreparedListener);
    }

    public final void setVideoPath(String str) {
        VideoView videoView = this.f72827j;
        if (videoView == null) {
            C15526s.m79949m("videoView");
            videoView = null;
        }
        videoView.setVideoPath(str);
    }

    public final void setVideoURI(Uri uri) {
        VideoView videoView = this.f72827j;
        if (videoView == null) {
            C15526s.m79949m("videoView");
            videoView = null;
        }
        videoView.setVideoURI(uri);
    }

    public /* synthetic */ RoundedVideoView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundedVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }
}
