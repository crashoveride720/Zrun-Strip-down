package com.gowtham.library.p252ui;

import android.R;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.MimeTypeMap;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AbstractC0506a;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.C0758b2;
import androidx.core.view.C0762c1;
import androidx.core.view.C0808n1;
import androidx.core.view.InterfaceC0795k0;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.bumptech.glide.ComponentCallbacks2C8200b;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.p251ui.StyledPlayerView;
import com.google.gson.Gson;
import com.gowtham.library.C10686R;
import com.gowtham.library.p252ui.seekbar.interfaces.OnRangeSeekbarChangeListener;
import com.gowtham.library.p252ui.seekbar.interfaces.OnRangeSeekbarFinalValueListener;
import com.gowtham.library.p252ui.seekbar.interfaces.OnSeekbarFinalValueListener;
import com.gowtham.library.p252ui.seekbar.widgets.CrystalRangeSeekbar;
import com.gowtham.library.p252ui.seekbar.widgets.CrystalSeekbar;
import com.gowtham.library.utils.CompressOption;
import com.gowtham.library.utils.CustomProgressView;
import com.gowtham.library.utils.FileUtilKt;
import com.gowtham.library.utils.LocaleHelper;
import com.gowtham.library.utils.LogMessage;
import com.gowtham.library.utils.TrimVideo;
import com.gowtham.library.utils.TrimVideoOptions;
import com.gowtham.library.utils.TrimmerUtils;
import com.gowtham.library.utils.VideoRes;
import com.gowtham.library.utils.VideoResKt;
import com.gowtham.library.utils.ViewUtil;
import com.hjq.permissions.Permission;
import id.C14607u;
import id.C14612z;
import java.io.File;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executors;
import kg.AbstractC15407z;
import md.C15977z;
import p302e9.C13318i;
import p382i1.C14437c;
import p400j.C14704d;
import p402j1.C14715a;
import p438kd.C15325v;
import p447l1.C15613h;
import p567q2.C17590w;
import p603rc.C18055d0;
import p603rc.C18081q0;
import p630t1.C18590d;
import p640tb.AbstractC18809l3;
import p640tb.C18758b2;
import p640tb.C18818n2;
import p640tb.C18825p;
import p640tb.C18833q2;
import p640tb.C18834q3;
import p640tb.C18863x1;
import p640tb.InterfaceC18838r2;
import p640tb.InterfaceC18840s;
import p679vb.C19292e;
import p718x2.C19873k2;
import p720x4.C19960e2;
import p720x4.C19964f1;
import p720x4.C19971g3;
import p720x4.C19991l;
import p720x4.C20010p2;
import p720x4.C20013q1;
import p720x4.C20017r1;
import p720x4.C20030u2;
import p720x4.C20039x;
import p720x4.C20047z;
import p724x8.C20102h;
import p750y7.AbstractActivityC20560a;

/* JADX INFO: loaded from: classes4.dex */
public class ActVideoTrimmer extends AbstractActivityC20560a {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int PER_REQ_CODE = 115;
    private Bundle bundle;
    private CompressOption compressOption;
    private long currentDuration;
    private Dialog dialog;
    private String fileName;
    private Uri fileUri;
    private long fixedGap;
    private boolean hidePlayerSeek;
    private ImageView imagePlayPause;
    private ImageView[] imageViews;
    private boolean isAccurateCut;
    private boolean isCompressionEnabled;
    private boolean isVideoEnded;
    private long lastClickedTime;
    private String local;
    private long maxToGap;
    private MenuItem menuDone;
    private long minFromGap;
    private long minGap;
    private String outputPath;
    private StyledPlayerView playerView;
    private ProgressBar progressBar;
    Runnable progressRunnable;
    private CustomProgressView progressView;
    private TextView resChangeSpinner;
    private Handler seekHandler;
    private CrystalRangeSeekbar seekbar;
    private CrystalSeekbar seekbarController;
    private VideoRes selectedRes;
    private boolean showFileLocationAlert;
    private long totalDuration;
    C20030u2 transformer;
    private int trimType;
    private TrimVideoOptions trimVideoOptions;
    private TextView txtEndDuration;
    private TextView txtFileSize;
    private TextView txtProgress;
    private TextView txtStartDuration;
    private InterfaceC18840s videoPlayer;
    private long lastMinValue = 0;
    private long lastMaxValue = 0;
    private boolean isValidVideo = true;
    Runnable updateSeekbar = new Runnable() { // from class: com.gowtham.library.ui.ActVideoTrimmer.1
        @Override // java.lang.Runnable
        public void run() {
            Handler handler;
            try {
                ActVideoTrimmer actVideoTrimmer = ActVideoTrimmer.this;
                actVideoTrimmer.currentDuration = actVideoTrimmer.videoPlayer.getCurrentPosition() / 1000;
                boolean zMo91548n = ActVideoTrimmer.this.videoPlayer.mo91548n();
                ActVideoTrimmer actVideoTrimmer2 = ActVideoTrimmer.this;
                if (zMo91548n) {
                    long j10 = actVideoTrimmer2.currentDuration;
                    long j11 = ActVideoTrimmer.this.lastMaxValue;
                    ActVideoTrimmer actVideoTrimmer3 = ActVideoTrimmer.this;
                    if (j10 <= j11) {
                        actVideoTrimmer3.seekbarController.setMinStartValue((int) ActVideoTrimmer.this.currentDuration).apply();
                    } else {
                        actVideoTrimmer3.videoPlayer.mo91544h(false);
                    }
                    handler = ActVideoTrimmer.this.seekHandler;
                } else {
                    handler = actVideoTrimmer2.seekHandler;
                }
                handler.postDelayed(ActVideoTrimmer.this.updateSeekbar, 1000L);
            } catch (Throwable th2) {
                ActVideoTrimmer.this.seekHandler.postDelayed(ActVideoTrimmer.this.updateSeekbar, 1000L);
                throw th2;
            }
        }
    };
    C20030u2.e transformerListener = new C106926();

    /* JADX INFO: renamed from: com.gowtham.library.ui.ActVideoTrimmer$6 */
    public class C106926 implements C20030u2.e {
        public C106926() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onError$0() {
            Toast.makeText(ActVideoTrimmer.this, "Failed to trim", 0).show();
        }

        @Override // p720x4.C20030u2.e
        public void onCompleted(C19991l c19991l, C20017r1 c20017r1) {
            ActVideoTrimmer.this.dialog.dismiss();
            if (ActVideoTrimmer.this.showFileLocationAlert) {
                ActVideoTrimmer.this.showLocationAlert();
                return;
            }
            Intent intent = new Intent();
            intent.putExtra(TrimVideo.TRIMMED_VIDEO_PATH, ActVideoTrimmer.this.outputPath);
            ActVideoTrimmer.this.setResult(-1, intent);
            ActVideoTrimmer.this.finish();
        }

        @Override // p720x4.C20030u2.e
        public void onError(C19991l c19991l, C20017r1 c20017r1, C20013q1 c20013q1) {
            if (ActVideoTrimmer.this.dialog.isShowing()) {
                ActVideoTrimmer.this.dialog.dismiss();
            }
            Log.e("ActVideoTrimmer:: ", "Composition onError: " + c19991l);
            Log.e("ActVideoTrimmer:: ", "ExportResult onError: " + c20017r1);
            Log.e("ActVideoTrimmer:: ", "ExportException onError: ", c20013q1);
            ActVideoTrimmer.this.runOnUiThread(new Runnable() { // from class: com.gowtham.library.ui.o
                @Override // java.lang.Runnable
                public final void run() {
                    this.f64057a.lambda$onError$0();
                }
            });
        }

        @Override // p720x4.C20030u2.e
        public /* bridge */ /* synthetic */ void onFallbackApplied(C19991l c19991l, C20010p2 c20010p2, C20010p2 c20010p3) {
            super.onFallbackApplied(c19991l, c20010p2, c20010p3);
        }
    }

    private double bitsToMbs(long j10) {
        return ((j10 / 8.0d) / 1024.0d) / 1024.0d;
    }

    private void buildMediaSource() {
        try {
            this.videoPlayer.mo91575J(new C18055d0.b(new C15325v.a(this)).m88089b(C18863x1.m91608d(this.fileUri)));
            this.videoPlayer.mo91538a();
            this.videoPlayer.mo91544h(true);
            this.videoPlayer.mo91530O(new InterfaceC18838r2.d() { // from class: com.gowtham.library.ui.ActVideoTrimmer.4
                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onAudioAttributesChanged(C19292e c19292e) {
                    super.onAudioAttributesChanged(c19292e);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i10) {
                    super.onAudioSessionIdChanged(i10);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(InterfaceC18838r2.b bVar) {
                    super.onAvailableCommandsChanged(bVar);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onCues(List list) {
                    super.onCues(list);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onDeviceInfoChanged(C18825p c18825p) {
                    super.onDeviceInfoChanged(c18825p);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i10, boolean z10) {
                    super.onDeviceVolumeChanged(i10, z10);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onEvents(InterfaceC18838r2 interfaceC18838r2, InterfaceC18838r2.c cVar) {
                    super.onEvents(interfaceC18838r2, cVar);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z10) {
                    super.onIsLoadingChanged(z10);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z10) {
                    super.onIsPlayingChanged(z10);
                }

                @Override // p640tb.InterfaceC18838r2.d
                @Deprecated
                public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z10) {
                    super.onLoadingChanged(z10);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j10) {
                    super.onMaxSeekToPreviousPositionChanged(j10);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onMediaItemTransition(C18863x1 c18863x1, int i10) {
                    super.onMediaItemTransition(c18863x1, i10);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onMediaMetadataChanged(C18758b2 c18758b2) {
                    super.onMediaMetadataChanged(c18758b2);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onMetadata(Metadata metadata) {
                    super.onMetadata(metadata);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public void onPlayWhenReadyChanged(boolean z10, int i10) {
                    ActVideoTrimmer.this.imagePlayPause.setVisibility(z10 ? 8 : 0);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(C18833q2 c18833q2) {
                    super.onPlaybackParametersChanged(c18833q2);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public void onPlaybackStateChanged(int i10) {
                    if (i10 == 1) {
                        LogMessage.m61698v("onPlayerStateChanged: STATE_IDLE.");
                        return;
                    }
                    if (i10 == 2) {
                        LogMessage.m61698v("onPlayerStateChanged: STATE_BUFFERING.");
                        return;
                    }
                    if (i10 == 3) {
                        ActVideoTrimmer.this.isVideoEnded = false;
                        ActVideoTrimmer.this.imagePlayPause.setVisibility(8);
                        ActVideoTrimmer.this.startProgress();
                        LogMessage.m61698v("onPlayerStateChanged: Ready to play.");
                        return;
                    }
                    if (i10 != 4) {
                        return;
                    }
                    LogMessage.m61698v("onPlayerStateChanged: Video ended.");
                    ActVideoTrimmer.this.imagePlayPause.setVisibility(0);
                    ActVideoTrimmer.this.isVideoEnded = true;
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i10) {
                    super.onPlaybackSuppressionReasonChanged(i10);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onPlayerError(C18818n2 c18818n2) {
                    super.onPlayerError(c18818n2);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onPlayerErrorChanged(C18818n2 c18818n2) {
                    super.onPlayerErrorChanged(c18818n2);
                }

                @Override // p640tb.InterfaceC18838r2.d
                @Deprecated
                public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z10, int i10) {
                    super.onPlayerStateChanged(z10, i10);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(C18758b2 c18758b2) {
                    super.onPlaylistMetadataChanged(c18758b2);
                }

                @Override // p640tb.InterfaceC18838r2.d
                @Deprecated
                public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i10) {
                    super.onPositionDiscontinuity(i10);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
                    super.onRenderedFirstFrame();
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i10) {
                    super.onRepeatModeChanged(i10);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j10) {
                    super.onSeekBackIncrementChanged(j10);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j10) {
                    super.onSeekForwardIncrementChanged(j10);
                }

                @Override // p640tb.InterfaceC18838r2.d
                @Deprecated
                public /* bridge */ /* synthetic */ void onSeekProcessed() {
                    super.onSeekProcessed();
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z10) {
                    super.onShuffleModeEnabledChanged(z10);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z10) {
                    super.onSkipSilenceEnabledChanged(z10);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i10, int i11) {
                    super.onSurfaceSizeChanged(i10, i11);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onTimelineChanged(AbstractC18809l3 abstractC18809l3, int i10) {
                    super.onTimelineChanged(abstractC18809l3, i10);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(C14612z c14612z) {
                    super.onTrackSelectionParametersChanged(c14612z);
                }

                @Override // p640tb.InterfaceC18838r2.d
                @Deprecated
                public /* bridge */ /* synthetic */ void onTracksChanged(C18081q0 c18081q0, C14607u c14607u) {
                    super.onTracksChanged(c18081q0, c14607u);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onTracksInfoChanged(C18834q3 c18834q3) {
                    super.onTracksInfoChanged(c18834q3);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onVideoSizeChanged(C15977z c15977z) {
                    super.onVideoSizeChanged(c15977z);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onVolumeChanged(float f10) {
                    super.onVolumeChanged(f10);
                }

                @Override // p640tb.InterfaceC18838r2.d
                public /* bridge */ /* synthetic */ void onPositionDiscontinuity(InterfaceC18838r2.e eVar, InterfaceC18838r2.e eVar2, int i10) {
                    super.onPositionDiscontinuity(eVar, eVar2, i10);
                }
            });
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private boolean checkPermission(String... strArr) {
        boolean z10 = false;
        for (String str : strArr) {
            z10 = C14715a.m76420a(this, str) == 0;
            if (!z10) {
                break;
            }
        }
        if (z10) {
            return true;
        }
        C14437c.m75378q(this, strArr, PER_REQ_CODE);
        return false;
    }

    private boolean checkStoragePermission() throws Throwable {
        String actualFileUri = FileUtilKt.getActualFileUri(this, this.fileUri);
        if (actualFileUri != null && new File(actualFileUri).canRead()) {
            Log.e("VideoTrimmer", "checkStoragePermission: has no permission");
            return true;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 34) {
            if (i10 == 33) {
                return checkPermission(Permission.READ_MEDIA_VIDEO);
            }
            return i10 >= 29 ? checkPermission(Permission.READ_EXTERNAL_STORAGE) : checkPermission(Permission.READ_EXTERNAL_STORAGE);
        }
        if (C14715a.m76420a(this, Permission.READ_MEDIA_VISUAL_USER_SELECTED) == 0 || C14715a.m76420a(this, Permission.READ_MEDIA_VIDEO) == 0) {
            return true;
        }
        return checkPermission(Permission.READ_MEDIA_VIDEO);
    }

    private String getFileName() {
        String path = getExternalFilesDir("TrimmedVideo").getPath();
        Calendar calendar = Calendar.getInstance();
        String str = calendar.get(1) + JNISearchConst.LAYER_ID_DIVIDER + calendar.get(2) + JNISearchConst.LAYER_ID_DIVIDER + calendar.get(5) + JNISearchConst.LAYER_ID_DIVIDER + calendar.get(11) + JNISearchConst.LAYER_ID_DIVIDER + calendar.get(12) + JNISearchConst.LAYER_ID_DIVIDER + calendar.get(13);
        String str2 = this.fileName;
        String str3 = (str2 == null || str2.isEmpty()) ? "trimmed_video_" : this.fileName;
        String type = getContentResolver().getType(this.fileUri);
        return String.valueOf(new File(path + File.separator + str3 + str + "." + (type != null ? MimeTypeMap.getSingleton().getExtensionFromMimeType(type) : null)));
    }

    private void initPlayer() {
        try {
            this.videoPlayer = new InterfaceC18840s.b(this).m91583e();
            this.playerView.setResizeMode(0);
            this.playerView.setPlayer(this.videoPlayer);
            this.videoPlayer.mo91576f(new C19292e.d().m93209f(1).m93206c(3).m93204a(), true);
        } catch (Exception e10) {
            Log.e("TAG", "initPlayer: ", e10);
        }
    }

    private void initTrimData() {
        try {
            int trimType = TrimmerUtils.getTrimType(this.trimVideoOptions.trimType);
            this.trimType = trimType;
            TrimVideoOptions trimVideoOptions = this.trimVideoOptions;
            this.fileName = trimVideoOptions.fileName;
            this.hidePlayerSeek = trimVideoOptions.hideSeekBar;
            this.local = trimVideoOptions.local;
            this.compressOption = trimVideoOptions.compressOption;
            this.showFileLocationAlert = trimVideoOptions.showFileLocationAlert;
            long j10 = trimVideoOptions.fixedDuration;
            this.fixedGap = j10;
            if (j10 == 0) {
                j10 = this.totalDuration;
            }
            this.fixedGap = j10;
            long j11 = trimVideoOptions.minDuration;
            this.minGap = j11;
            if (j11 == 0) {
                j11 = this.totalDuration;
            }
            this.minGap = j11;
            if (trimType == 3) {
                long[] jArr = trimVideoOptions.minToMax;
                long j12 = jArr[0];
                this.minFromGap = j12;
                long j13 = jArr[1];
                this.maxToGap = j13;
                if (j12 == 0) {
                    j12 = this.totalDuration;
                }
                this.minFromGap = j12;
                if (j13 == 0) {
                    j13 = this.totalDuration;
                }
                this.maxToGap = j13;
            }
        } catch (IllegalArgumentException e10) {
            e10.printStackTrace();
        }
        String str = this.local;
        if (str == null) {
            str = "en";
        }
        setLanguage(new Locale(str));
    }

    private boolean isPermissionOk(int... iArr) {
        for (int i10 : iArr) {
            if (i10 != 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDataInView$1(View view) {
        onVideoClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDataInView$2(View view) {
        onVideoClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDataInView$3() {
        LogMessage.m61698v("VideoPath:: fileUri: " + this.fileUri);
        this.progressBar.setVisibility(8);
        this.totalDuration = TrimmerUtils.getDuration(this, this.fileUri);
        this.imagePlayPause.setOnClickListener(new View.OnClickListener() { // from class: com.gowtham.library.ui.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f64052a.lambda$setDataInView$1(view);
            }
        });
        View videoSurfaceView = this.playerView.getVideoSurfaceView();
        Objects.requireNonNull(videoSurfaceView);
        videoSurfaceView.setOnClickListener(new View.OnClickListener() { // from class: com.gowtham.library.ui.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f64053a.lambda$setDataInView$2(view);
            }
        });
        initTrimData();
        buildMediaSource();
        loadThumbnails();
        setUpSeekBar();
        setUpResChanger();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDataInView$4() {
        runOnUiThread(new Runnable() { // from class: com.gowtham.library.ui.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f64054a.lambda$setDataInView$3();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpSeekBar$6(Number number, Number number2) {
        if (this.hidePlayerSeek) {
            return;
        }
        this.seekbarController.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpSeekBar$7(Number number, Number number2) {
        Long l10 = (Long) number;
        long jLongValue = l10.longValue();
        long jLongValue2 = ((Long) number2).longValue();
        if (this.lastMinValue != jLongValue) {
            seekTo(l10.longValue());
            if (!this.hidePlayerSeek) {
                this.seekbarController.setVisibility(4);
            }
        }
        this.lastMinValue = jLongValue;
        this.lastMaxValue = jLongValue2;
        this.txtStartDuration.setText(TrimmerUtils.formatSeconds(jLongValue));
        this.txtEndDuration.setText(TrimmerUtils.formatSeconds(jLongValue2));
        if (this.trimType == 3) {
            setDoneColor(jLongValue, jLongValue2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpSeekBar$8(Number number) {
        long jLongValue = ((Long) number).longValue();
        long j10 = this.lastMaxValue;
        if (jLongValue < j10 && jLongValue > this.lastMinValue) {
            seekTo(jLongValue);
            return;
        }
        if (jLongValue > j10) {
            this.seekbarController.setMinStartValue((int) j10).apply();
            return;
        }
        long j11 = this.lastMinValue;
        if (jLongValue < j11) {
            this.seekbarController.setMinStartValue((int) j11).apply();
            if (this.videoPlayer.mo91548n()) {
                seekTo(this.lastMinValue);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showLocationAlert$11(DialogInterface dialogInterface) {
        Intent intent = new Intent();
        intent.putExtra(TrimVideo.TRIMMED_VIDEO_PATH, this.outputPath);
        setResult(-1, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showLocationAlert$9(DialogInterface dialogInterface, int i10) {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        Uri uri = Uri.parse(this.outputPath);
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setDataAndType(uri, "*/*");
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showProcessingDialog$12(View view) {
        this.dialog.dismiss();
        this.transformer.m95074E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$showResolutionMenu$5(TextView textView, MenuItem menuItem) {
        Log.e("TAG", "showResolutionMenu: " + menuItem.getTitle().toString());
        VideoRes videoResFromDisplayName = VideoResKt.fromDisplayName(menuItem.getTitle().toString());
        this.selectedRes = videoResFromDisplayName;
        textView.setText(videoResFromDisplayName.getDisplayName());
        return true;
    }

    private void loadThumbnails() {
        try {
            long j10 = this.totalDuration;
            ImageView[] imageViewArr = this.imageViews;
            long length = j10 / ((long) imageViewArr.length);
            int i10 = 1;
            for (ImageView imageView : imageViewArr) {
                long j11 = i10;
                ComponentCallbacks2C8200b.m43550v(this).m43643l(this.fileUri).mo43621a(new C13318i().m71625m(length * j11 * 1000000)).m43620S0(C20102h.m95309j(300)).m43606D0(imageView);
                if (j11 < this.totalDuration) {
                    i10++;
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private void onVideoClicked() {
        try {
            if (this.isVideoEnded) {
                seekTo(this.lastMinValue);
                this.videoPlayer.mo91544h(true);
            } else {
                if (this.currentDuration - this.lastMaxValue > 0) {
                    seekTo(this.lastMinValue);
                }
                InterfaceC18840s interfaceC18840s = this.videoPlayer;
                interfaceC18840s.mo91544h(true ^ interfaceC18840s.mo91548n());
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private void seekTo(long j10) {
        InterfaceC18840s interfaceC18840s = this.videoPlayer;
        if (interfaceC18840s != null) {
            interfaceC18840s.seekTo(j10 * 1000);
        }
    }

    private void setDataInView(String str) {
        try {
            setSelectedVideoRes(str);
            Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.gowtham.library.ui.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f64046a.lambda$setDataInView$4();
                }
            });
        } catch (Exception e10) {
            Log.e("VideoTrimmer", "", e10);
        }
    }

    private void setDoneColor(long j10, long j11) {
        try {
            MenuItem menuItem = this.menuDone;
            if (menuItem == null) {
                return;
            }
            if (j11 - j10 <= this.maxToGap) {
                menuItem.getIcon().setColorFilter(new PorterDuffColorFilter(C14715a.m76421b(this, C10686R.color.colorWhite), PorterDuff.Mode.SRC_IN));
                this.isValidVideo = true;
            } else {
                menuItem.getIcon().setColorFilter(new PorterDuffColorFilter(C14715a.m76421b(this, C10686R.color.colorWhiteLt), PorterDuff.Mode.SRC_IN));
                this.isValidVideo = false;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private void setSelectedVideoRes(String str) {
        try {
            C18590d<Integer, Integer> videoRes = TrimmerUtils.getVideoRes(this, this.fileUri);
            VideoRes videoResClassifyResolution = (str == null || str.isEmpty()) ? TrimmerUtils.classifyResolution(videoRes.f94413a.intValue(), videoRes.f94414b.intValue()) : VideoResKt.fromDisplayName(str);
            this.selectedRes = videoResClassifyResolution;
            this.resChangeSpinner.setText(videoResClassifyResolution.getDisplayName());
        } catch (Exception e10) {
            Log.e("VideoTrimmer", "", e10);
        }
    }

    private void setUpResChanger() {
        this.resChangeSpinner.setOnClickListener(new View.OnClickListener() { // from class: com.gowtham.library.ui.ActVideoTrimmer.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ActVideoTrimmer actVideoTrimmer = ActVideoTrimmer.this;
                actVideoTrimmer.showResolutionMenu(actVideoTrimmer.resChangeSpinner);
            }
        });
    }

    private void setUpSeekBar() {
        this.seekbar.setVisibility(0);
        this.txtStartDuration.setVisibility(0);
        this.txtEndDuration.setVisibility(0);
        this.seekbarController.setMaxValue(this.totalDuration).apply();
        this.seekbar.setMaxValue(this.totalDuration).apply();
        this.seekbar.setMaxStartValue(this.totalDuration).apply();
        int i10 = this.trimType;
        if (i10 == 1) {
            this.seekbar.setFixGap(this.fixedGap).apply();
            this.lastMaxValue = this.totalDuration;
        } else if (i10 == 2) {
            this.seekbar.setMaxStartValue(this.minGap);
            this.seekbar.setGap(this.minGap).apply();
            this.lastMaxValue = this.totalDuration;
        } else {
            CrystalRangeSeekbar crystalRangeSeekbar = this.seekbar;
            if (i10 == 3) {
                crystalRangeSeekbar.setMaxStartValue(this.maxToGap);
                this.seekbar.setGap(this.minFromGap).apply();
                this.lastMaxValue = this.maxToGap;
            } else {
                crystalRangeSeekbar.setGap(2.0f).apply();
                this.lastMaxValue = this.totalDuration;
            }
        }
        if (this.hidePlayerSeek) {
            this.seekbarController.setVisibility(8);
        }
        this.seekbar.setOnRangeSeekbarFinalValueListener(new OnRangeSeekbarFinalValueListener() { // from class: com.gowtham.library.ui.f
            @Override // com.gowtham.library.p252ui.seekbar.interfaces.OnRangeSeekbarFinalValueListener
            public final void finalValue(Number number, Number number2) {
                this.f64047a.lambda$setUpSeekBar$6(number, number2);
            }
        });
        this.seekbar.setOnRangeSeekbarChangeListener(new OnRangeSeekbarChangeListener() { // from class: com.gowtham.library.ui.g
            @Override // com.gowtham.library.p252ui.seekbar.interfaces.OnRangeSeekbarChangeListener
            public final void valueChanged(Number number, Number number2) {
                this.f64048a.lambda$setUpSeekBar$7(number, number2);
            }
        });
        this.seekbarController.setOnSeekbarFinalValueListener(new OnSeekbarFinalValueListener() { // from class: com.gowtham.library.ui.h
            @Override // com.gowtham.library.p252ui.seekbar.interfaces.OnSeekbarFinalValueListener
            public final void finalValue(Number number) {
                this.f64049a.lambda$setUpSeekBar$8(number);
            }
        });
    }

    private void setUpToolBar(AbstractC0506a abstractC0506a, String str) {
        try {
            abstractC0506a.mo1935r(true);
            abstractC0506a.mo1936s(true);
            if (str == null) {
                str = getString(C10686R.string.txt_edt_video);
            }
            abstractC0506a.mo1939v(str);
        } catch (Exception e10) {
            Log.e("TAG", "initPlayer: ", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLocationAlert() {
        final AlertDialog alertDialogCreate = new AlertDialog.Builder(this).create();
        alertDialogCreate.setTitle(getString(C10686R.string.open_file_location));
        alertDialogCreate.setCancelable(true);
        alertDialogCreate.setButton(-1, getString(C10686R.string.yes), new DialogInterface.OnClickListener() { // from class: com.gowtham.library.ui.m
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                this.f64055a.lambda$showLocationAlert$9(dialogInterface, i10);
            }
        });
        alertDialogCreate.setButton(-2, getString(C10686R.string.f64040no), new DialogInterface.OnClickListener() { // from class: com.gowtham.library.ui.n
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                alertDialogCreate.dismiss();
            }
        });
        alertDialogCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.gowtham.library.ui.b
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f64043a.lambda$showLocationAlert$11(dialogInterface);
            }
        });
        alertDialogCreate.show();
    }

    private void showProcessingDialog() {
        try {
            Dialog dialog = new Dialog(this);
            this.dialog = dialog;
            dialog.setCancelable(false);
            this.dialog.setContentView(C10686R.layout.alert_convert);
            TextView textView = (TextView) this.dialog.findViewById(C10686R.id.txt_cancel);
            this.txtProgress = (TextView) this.dialog.findViewById(C10686R.id.txt_process);
            this.dialog.setCancelable(false);
            this.dialog.getWindow().setLayout(-1, -2);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.gowtham.library.ui.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f64044a.lambda$showProcessingDialog$12(view);
                }
            });
            this.dialog.show();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showResolutionMenu(final TextView textView) {
        PopupMenu popupMenu = new PopupMenu(new C14704d(this, C10686R.style.AppTheme_PopupMenu), textView);
        Log.e("TAG", "showResolutionMenu: " + popupMenu.getGravity());
        Iterator<String> it = VideoResKt.getVideoResNames(this, this.fileUri).iterator();
        while (it.hasNext()) {
            popupMenu.getMenu().add(it.next());
        }
        popupMenu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() { // from class: com.gowtham.library.ui.i
            @Override // android.widget.PopupMenu.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return this.f64050a.lambda$showResolutionMenu$5(textView, menuItem);
            }
        });
        popupMenu.show();
    }

    private void trimVideo() {
        Long l10;
        if (!this.isValidVideo) {
            Toast.makeText(this, getString(C10686R.string.txt_smaller) + " " + TrimmerUtils.getLimitedTimeFormatted(this.maxToGap), 0).show();
            return;
        }
        this.outputPath = getFileName();
        LogMessage.m61698v("outputPath::" + this.outputPath + new File(this.outputPath).exists());
        StringBuilder sb2 = new StringBuilder("sourcePath::");
        sb2.append(this.fileUri);
        LogMessage.m61698v(sb2.toString());
        this.videoPlayer.mo91544h(false);
        showProcessingDialog();
        C17590w c17590wM85843a = new C17590w.c().m85852j(this.fileUri).m85844b(new C17590w.d.a().m85865k(this.lastMinValue * 1000).m85863i(this.lastMaxValue * 1000).m85861g()).m85843a();
        C18590d<Integer, Integer> videoRes = TrimmerUtils.getVideoRes(this, this.fileUri);
        C20047z c20047zM95152a = new C20047z.b(c17590wM85843a).m95154c(new C19964f1(AbstractC15407z.m79719C(), AbstractC15407z.m79720D(C19873k2.m94502k(videoRes.f94413a.intValue(), videoRes.f94414b.intValue(), 0)))).m95152a();
        long bitRate = TrimmerUtils.getBitRate(this, this.fileUri);
        if (this.isCompressionEnabled && (l10 = TrimmerUtils.getResBitRate(this, this.fileUri).get(this.selectedRes)) != null) {
            bitRate = l10.longValue();
        }
        C20030u2 c20030u2M95101c = new C20030u2.c(this).m95100b(this.transformerListener).m95103e(new C20039x.b(this).m95145i(new C19971g3.b().m94777b(Math.toIntExact(bitRate)).m94776a()).m95144h()).m95101c();
        this.transformer = c20030u2M95101c;
        c20030u2M95101c.m95076G(new C19960e2());
        this.transformer.m95094Y(c20047zM95152a, this.outputPath);
        final C19960e2 c19960e2 = new C19960e2();
        final Handler handler = new Handler(Looper.getMainLooper());
        Runnable runnable = this.progressRunnable;
        if (runnable != null) {
            handler.removeCallbacks(runnable);
        }
        Runnable runnable2 = new Runnable() { // from class: com.gowtham.library.ui.ActVideoTrimmer.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    int iM95076G = ActVideoTrimmer.this.transformer.m95076G(c19960e2);
                    if (iM95076G == 2) {
                        String str = ActVideoTrimmer.this.getString(C10686R.string.txt_trimming_video) + " " + c19960e2.f99006a + "%";
                        if (ActVideoTrimmer.this.txtProgress != null) {
                            ActVideoTrimmer.this.txtProgress.setText(str);
                        }
                    }
                    if (iM95076G != 0) {
                        handler.postDelayed(this, 300L);
                    }
                } catch (Exception e10) {
                    Log.e("TAG", "run: ", e10);
                }
            }
        };
        this.progressRunnable = runnable2;
        handler.post(runnable2);
    }

    @Override // p750y7.AbstractActivityC20560a, androidx.appcompat.app.ActivityC0509d, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(LocaleHelper.onAttach(context, "en"));
    }

    @Override // p750y7.AbstractActivityC20560a, androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C0808n1.m4223b(getWindow(), false);
        setContentView(C10686R.layout.act_video_trimmer);
        final Toolbar toolbar = (Toolbar) findViewById(C10686R.id.toolbar);
        setSupportActionBar(toolbar);
        this.bundle = getIntent().getExtras();
        this.trimVideoOptions = (TrimVideoOptions) new Gson().fromJson(this.bundle.getString(TrimVideo.TRIM_VIDEO_OPTION), TrimVideoOptions.class);
        toolbar.getNavigationIcon().setTint(C14715a.m76421b(this, C10686R.color.colorWhite));
        setUpToolBar(getSupportActionBar(), this.trimVideoOptions.title);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.gowtham.library.ui.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f64045a.lambda$onCreate$0(view);
            }
        });
        this.progressView = new CustomProgressView(this);
        final View viewFindViewById = findViewById(C10686R.id.view_thumbnails);
        final View viewFindViewById2 = findViewById(C10686R.id.view_timer);
        if (Build.VERSION.SDK_INT >= 29) {
            getWindow().setNavigationBarContrastEnforced(false);
        }
        final View viewFindViewById3 = findViewById(R.id.content);
        C0762c1.m3955B0(toolbar, new InterfaceC0795k0() { // from class: com.gowtham.library.ui.ActVideoTrimmer.2
            @Override // androidx.core.view.InterfaceC0795k0
            public C0758b2 onApplyWindowInsets(View view, C0758b2 c0758b2) {
                C15613h c15613hM3866f = c0758b2.m3866f(C0758b2.l.m3922a() | C0758b2.l.m3927f());
                C15613h c15613hM3866f2 = c0758b2.m3866f(C0758b2.l.m3926e());
                int i10 = c15613hM3866f.f83544a;
                if (i10 == 0) {
                    i10 = c15613hM3866f2.f83544a;
                }
                int i11 = c15613hM3866f.f83546c;
                if (i11 == 0) {
                    i11 = c15613hM3866f2.f83546c;
                }
                viewFindViewById3.setPadding(i10, 0, i11, 0);
                Toolbar toolbar2 = toolbar;
                toolbar2.setPadding(toolbar2.getPaddingLeft(), c15613hM3866f.f83545b, toolbar.getPaddingRight(), toolbar.getPaddingBottom());
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams();
                marginLayoutParams.bottomMargin = c15613hM3866f2.f83547d + ViewUtil.dpToPx(80);
                viewFindViewById.setLayoutParams(marginLayoutParams);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) viewFindViewById2.getLayoutParams();
                marginLayoutParams2.bottomMargin = c15613hM3866f2.f83547d + ViewUtil.dpToPx(58);
                viewFindViewById2.setLayoutParams(marginLayoutParams2);
                return c0758b2;
            }
        });
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C10686R.menu.menu_done, menu);
        return true;
    }

    @Override // androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            InterfaceC18840s interfaceC18840s = this.videoPlayer;
            if (interfaceC18840s != null) {
                interfaceC18840s.release();
            }
            CustomProgressView customProgressView = this.progressView;
            if (customProgressView != null && customProgressView.isShowing()) {
                this.progressView.dismiss();
            }
            File file = new File(getCacheDir(), "temp_video_file");
            if (file.exists()) {
                file.delete();
            }
            stopRepeatingTask();
            this.transformer.m95074E();
        } catch (Exception e10) {
            LogMessage.m61697e(Log.getStackTraceString(e10));
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != C10686R.id.action_done) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (SystemClock.elapsedRealtime() - this.lastClickedTime < 800) {
            return true;
        }
        this.lastClickedTime = SystemClock.elapsedRealtime();
        trimVideo();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.videoPlayer.mo91544h(false);
    }

    @Override // androidx.appcompat.app.ActivityC0509d, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        this.playerView = (StyledPlayerView) findViewById(C10686R.id.player_view_lib);
        this.imagePlayPause = (ImageView) findViewById(C10686R.id.image_play_pause);
        this.seekbar = (CrystalRangeSeekbar) findViewById(C10686R.id.range_seek_bar);
        this.txtStartDuration = (TextView) findViewById(C10686R.id.txt_start_duration);
        this.txtEndDuration = (TextView) findViewById(C10686R.id.txt_end_duration);
        this.seekbarController = (CrystalSeekbar) findViewById(C10686R.id.seekbar_controller);
        this.progressBar = (ProgressBar) findViewById(C10686R.id.progress_circular);
        ImageView imageView = (ImageView) findViewById(C10686R.id.image_one);
        ImageView imageView2 = (ImageView) findViewById(C10686R.id.image_two);
        ImageView imageView3 = (ImageView) findViewById(C10686R.id.image_three);
        ImageView imageView4 = (ImageView) findViewById(C10686R.id.image_four);
        ImageView imageView5 = (ImageView) findViewById(C10686R.id.image_five);
        ImageView imageView6 = (ImageView) findViewById(C10686R.id.image_six);
        ImageView imageView7 = (ImageView) findViewById(C10686R.id.image_seven);
        ImageView imageView8 = (ImageView) findViewById(C10686R.id.image_eight);
        ImageView imageView9 = (ImageView) findViewById(C10686R.id.image_nine);
        ImageView imageView10 = (ImageView) findViewById(C10686R.id.image_ten);
        this.resChangeSpinner = (TextView) findViewById(C10686R.id.txt_change_res);
        this.txtFileSize = (TextView) findViewById(C10686R.id.txt_file_size);
        ViewUtil.systemGestureExclusionRects(findViewById(C10686R.id.root_view), findViewById(C10686R.id.view_thumbnails));
        this.imageViews = new ImageView[]{imageView, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7, imageView8, imageView9, imageView10};
        this.seekHandler = new Handler();
        initPlayer();
        this.fileUri = Uri.parse(this.bundle.getString(TrimVideo.TRIM_VIDEO_URI));
        boolean z10 = this.bundle.getBoolean(TrimVideo.ENABLE_COMPRESSION, true);
        this.isCompressionEnabled = z10;
        if (!z10) {
            this.resChangeSpinner.setVisibility(8);
        }
        String string = bundle != null ? bundle.getString("selectedRes") : "";
        if (checkStoragePermission()) {
            setDataInView(string);
        }
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        this.menuDone = menu.findItem(C10686R.id.action_done);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        if (i10 == PER_REQ_CODE) {
            if (isPermissionOk(iArr)) {
                setDataInView("");
            } else {
                Toast.makeText(this, "Storage permission denied", 0).show();
                finish();
            }
        }
    }

    @Override // p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("selectedRes", this.selectedRes.getDisplayName());
    }

    public void startProgress() {
        this.updateSeekbar.run();
    }

    public void stopRepeatingTask() {
        this.seekHandler.removeCallbacks(this.updateSeekbar);
    }
}
