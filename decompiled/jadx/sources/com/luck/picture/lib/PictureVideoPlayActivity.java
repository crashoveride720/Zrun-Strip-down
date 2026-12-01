package com.luck.picture.lib;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.TextView;
import android.widget.VideoView;
import bj.C1608b;
import com.jieli.component.audio.AudioConfig;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.style.PictureWindowAnimationStyle;
import dj.C13126l;
import fi.AbstractActivityC13690c;
import java.util.ArrayList;
import p520oi.C16867a;

/* JADX INFO: loaded from: classes2.dex */
public class PictureVideoPlayActivity extends AbstractActivityC13690c implements MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, View.OnClickListener {

    /* JADX INFO: renamed from: m */
    public String f66024m;

    /* JADX INFO: renamed from: n */
    public ImageButton f66025n;

    /* JADX INFO: renamed from: o */
    public MediaController f66026o;

    /* JADX INFO: renamed from: p */
    public VideoView f66027p;

    /* JADX INFO: renamed from: q */
    public TextView f66028q;

    /* JADX INFO: renamed from: r */
    public ImageView f66029r;

    /* JADX INFO: renamed from: s */
    public int f66030s = -1;

    /* JADX INFO: renamed from: com.luck.picture.lib.PictureVideoPlayActivity$a */
    public class C11591a extends ContextWrapper {
        public C11591a(Context context) {
            super(context);
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public Object getSystemService(String str) {
            return AudioConfig.DIR_AUDIO.equals(str) ? getApplicationContext().getSystemService(str) : super.getSystemService(str);
        }
    }

    @Override // fi.AbstractActivityC13690c
    /* JADX INFO: renamed from: I */
    public int mo63307I() {
        return R$layout.picture_activity_video_play;
    }

    @Override // fi.AbstractActivityC13690c
    /* JADX INFO: renamed from: O */
    public void mo63308O() {
        C1608b c1608b = PictureSelectionConfig.uiStyle;
    }

    @Override // fi.AbstractActivityC13690c
    /* JADX INFO: renamed from: P */
    public void mo63309P() {
        super.mo63309P();
        this.f66024m = getIntent().getStringExtra("videoPath");
        boolean booleanExtra = getIntent().getBooleanExtra("isExternalPreviewVideo", false);
        if (TextUtils.isEmpty(this.f66024m)) {
            LocalMedia localMedia = (LocalMedia) getIntent().getParcelableExtra("mediaKey");
            if (localMedia == null || TextUtils.isEmpty(localMedia.getPath())) {
                finish();
                return;
            }
            this.f66024m = localMedia.getPath();
        }
        if (TextUtils.isEmpty(this.f66024m)) {
            m73035E();
            return;
        }
        this.f66025n = (ImageButton) findViewById(R$id.pictureLeftBack);
        this.f66027p = (VideoView) findViewById(R$id.video_view);
        this.f66028q = (TextView) findViewById(R$id.tv_confirm);
        this.f66027p.setBackgroundColor(-16777216);
        this.f66029r = (ImageView) findViewById(R$id.iv_play);
        this.f66026o = new MediaController(this);
        this.f66027p.setOnCompletionListener(this);
        this.f66027p.setOnPreparedListener(this);
        this.f66027p.setMediaController(this.f66026o);
        this.f66025n.setOnClickListener(this);
        this.f66029r.setOnClickListener(this);
        this.f66028q.setOnClickListener(this);
        TextView textView = this.f66028q;
        PictureSelectionConfig pictureSelectionConfig = this.f76505a;
        textView.setVisibility((pictureSelectionConfig.selectionMode == 1 && pictureSelectionConfig.enPreviewVideo && !booleanExtra) ? 0 : 8);
    }

    @Override // fi.AbstractActivityC13690c
    /* JADX INFO: renamed from: Q */
    public boolean mo63479Q() {
        return false;
    }

    @Override // fi.AbstractActivityC13690c, androidx.appcompat.app.ActivityC0509d, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(new C11591a(context));
    }

    /* JADX INFO: renamed from: f0 */
    public final /* synthetic */ boolean m63480f0(MediaPlayer mediaPlayer, int i10, int i11) {
        if (i10 != 3) {
            return false;
        }
        this.f66027p.setBackgroundColor(0);
        return true;
    }

    @Override // fi.AbstractActivityC13690c, android.app.Activity
    public boolean isImmersive() {
        return false;
    }

    @Override // p269d.ActivityC12919j, android.app.Activity
    /* JADX INFO: renamed from: onBackPressed */
    public void m63284t0() {
        PictureWindowAnimationStyle pictureWindowAnimationStyle = PictureSelectionConfig.windowAnimationStyle;
        if (pictureWindowAnimationStyle == null || pictureWindowAnimationStyle.activityPreviewExitAnimation == 0) {
            m73035E();
        } else {
            finish();
            overridePendingTransition(0, PictureSelectionConfig.windowAnimationStyle.activityPreviewExitAnimation);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R$id.pictureLeftBack) {
            m63284t0();
            return;
        }
        if (id2 == R$id.iv_play) {
            this.f66027p.start();
            this.f66029r.setVisibility(4);
        } else if (id2 == R$id.tv_confirm) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            arrayList.add((LocalMedia) getIntent().getParcelableExtra("mediaKey"));
            setResult(-1, new Intent().putParcelableArrayListExtra("selectList", arrayList));
            m63284t0();
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        ImageView imageView = this.f66029r;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    @Override // fi.AbstractActivityC13690c, androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) {
        getWindow().addFlags(67108864);
        super.onCreate(bundle);
    }

    @Override // fi.AbstractActivityC13690c, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f66026o = null;
        this.f66027p = null;
        this.f66029r = null;
        super.onDestroy();
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        this.f66030s = this.f66027p.getCurrentPosition();
        this.f66027p.stopPlayback();
        super.onPause();
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        mediaPlayer.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: fi.k0
            @Override // android.media.MediaPlayer.OnInfoListener
            public final boolean onInfo(MediaPlayer mediaPlayer2, int i10, int i11) {
                return this.f76545a.m63480f0(mediaPlayer2, i10, i11);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int i10 = this.f66030s;
        if (i10 >= 0) {
            this.f66027p.seekTo(i10);
            this.f66030s = -1;
        }
        super.onResume();
    }

    @Override // androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        if (C13126l.m70566a() && C16867a.m84261e(this.f66024m)) {
            this.f66027p.setVideoURI(Uri.parse(this.f66024m));
        } else {
            this.f66027p.setVideoPath(this.f66024m);
        }
        this.f66027p.start();
        super.onStart();
    }
}
