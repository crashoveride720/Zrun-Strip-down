package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import com.umeng.analytics.pro.C11807bt;
import com.umeng.ccg.C11902a;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21148d2;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class lr0 extends nr0 implements TextureView.SurfaceTextureListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener {

    /* JADX INFO: renamed from: t */
    public static final Map f52130t;

    /* JADX INFO: renamed from: c */
    public final is0 f52131c;

    /* JADX INFO: renamed from: d */
    public final js0 f52132d;

    /* JADX INFO: renamed from: e */
    public final boolean f52133e;

    /* JADX INFO: renamed from: f */
    public final j22 f52134f;

    /* JADX INFO: renamed from: g */
    public int f52135g;

    /* JADX INFO: renamed from: h */
    public int f52136h;

    /* JADX INFO: renamed from: i */
    public MediaPlayer f52137i;

    /* JADX INFO: renamed from: j */
    public Uri f52138j;

    /* JADX INFO: renamed from: k */
    public int f52139k;

    /* JADX INFO: renamed from: l */
    public int f52140l;

    /* JADX INFO: renamed from: m */
    public int f52141m;

    /* JADX INFO: renamed from: n */
    public gs0 f52142n;

    /* JADX INFO: renamed from: o */
    public final boolean f52143o;

    /* JADX INFO: renamed from: p */
    public int f52144p;

    /* JADX INFO: renamed from: q */
    public mr0 f52145q;

    /* JADX INFO: renamed from: r */
    public boolean f52146r;

    /* JADX INFO: renamed from: s */
    public Integer f52147s;

    static {
        HashMap map = new HashMap();
        f52130t = map;
        map.put(-1004, "MEDIA_ERROR_IO");
        map.put(-1007, "MEDIA_ERROR_MALFORMED");
        map.put(-1010, "MEDIA_ERROR_UNSUPPORTED");
        map.put(-110, "MEDIA_ERROR_TIMED_OUT");
        map.put(3, "MEDIA_INFO_VIDEO_RENDERING_START");
        map.put(100, "MEDIA_ERROR_SERVER_DIED");
        map.put(1, "MEDIA_ERROR_UNKNOWN");
        map.put(1, "MEDIA_INFO_UNKNOWN");
        map.put(700, "MEDIA_INFO_VIDEO_TRACK_LAGGING");
        map.put(701, "MEDIA_INFO_BUFFERING_START");
        map.put(702, "MEDIA_INFO_BUFFERING_END");
        map.put(800, "MEDIA_INFO_BAD_INTERLEAVING");
        map.put(801, "MEDIA_INFO_NOT_SEEKABLE");
        map.put(802, "MEDIA_INFO_METADATA_UPDATE");
        map.put(901, "MEDIA_INFO_UNSUPPORTED_SUBTITLE");
        map.put(902, "MEDIA_INFO_SUBTITLE_TIMED_OUT");
    }

    public lr0(Context context, is0 is0Var, boolean z10, boolean z11, hs0 hs0Var, js0 js0Var, j22 j22Var) {
        super(context);
        this.f52135g = 0;
        this.f52136h = 0;
        this.f52146r = false;
        this.f52147s = null;
        this.f52131c = is0Var;
        this.f52132d = js0Var;
        this.f52143o = z10;
        this.f52133e = z11;
        if (js0Var != null) {
            js0Var.m51468a(this);
        }
        this.f52134f = j22Var;
    }

    /* JADX INFO: renamed from: C */
    private final void m52422C(boolean z10) {
        C21183m1.m98902k("AdMediaPlayerView release");
        gs0 gs0Var = this.f52142n;
        if (gs0Var != null) {
            gs0Var.m49864c();
            this.f52142n = null;
        }
        MediaPlayer mediaPlayer = this.f52137i;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
            this.f52137i.release();
            this.f52137i = null;
            m52426F(0);
            if (z10) {
                this.f52136h = 0;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    private final void m52423x() {
        j22 j22Var;
        C21183m1.m98902k("AdMediaPlayerView init MediaPlayer");
        SurfaceTexture surfaceTexture = getSurfaceTexture();
        if (this.f52138j == null || surfaceTexture == null) {
            return;
        }
        m52422C(false);
        try {
            C19070s.m92460z();
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.f52137i = mediaPlayer;
            mediaPlayer.setOnBufferingUpdateListener(this);
            this.f52137i.setOnCompletionListener(this);
            this.f52137i.setOnErrorListener(this);
            this.f52137i.setOnInfoListener(this);
            this.f52137i.setOnPreparedListener(this);
            this.f52137i.setOnVideoSizeChangedListener(this);
            this.f52141m = 0;
            if (this.f52143o) {
                if (((Boolean) C19327a0.m93451c().m58502d(b40.f44095qf)).booleanValue() && (j22Var = this.f52134f) != null) {
                    i22 i22VarM51083a = j22Var.m51083a();
                    i22VarM51083a.m50570c(C11902a.f67838w, "svp_ampv");
                    i22VarM51083a.m50571d();
                }
                gs0 gs0Var = new gs0(getContext());
                this.f52142n = gs0Var;
                gs0Var.m49862a(surfaceTexture, getWidth(), getHeight());
                gs0 gs0Var2 = this.f52142n;
                gs0Var2.start();
                SurfaceTexture surfaceTextureM49865d = gs0Var2.m49865d();
                if (surfaceTextureM49865d != null) {
                    surfaceTexture = surfaceTextureM49865d;
                } else {
                    this.f52142n.m49864c();
                    this.f52142n = null;
                }
            }
            this.f52137i.setDataSource(getContext(), this.f52138j);
            C19070s.m92431A();
            this.f52137i.setSurface(new Surface(surfaceTexture));
            this.f52137i.setAudioStreamType(3);
            this.f52137i.setScreenOnWhilePlaying(true);
            this.f52137i.prepareAsync();
            m52426F(1);
        } catch (IOException e10) {
            e = e10;
            C0195o.m908g("Failed to initialize MediaPlayer at ".concat(String.valueOf(this.f52138j)), e);
            onError(this.f52137i, 1, 0);
        } catch (IllegalArgumentException e11) {
            e = e11;
            C0195o.m908g("Failed to initialize MediaPlayer at ".concat(String.valueOf(this.f52138j)), e);
            onError(this.f52137i, 1, 0);
        } catch (IllegalStateException e12) {
            e = e12;
            C0195o.m908g("Failed to initialize MediaPlayer at ".concat(String.valueOf(this.f52138j)), e);
            onError(this.f52137i, 1, 0);
        } catch (SecurityException e13) {
            e = e13;
            C0195o.m908g("Failed to initialize MediaPlayer at ".concat(String.valueOf(this.f52138j)), e);
            onError(this.f52137i, 1, 0);
        }
    }

    /* JADX INFO: renamed from: D */
    public final boolean m52424D() {
        int i10;
        return (this.f52137i == null || (i10 = this.f52135g) == -1 || i10 == 0 || i10 == 1) ? false : true;
    }

    /* JADX INFO: renamed from: E */
    public final void m52425E(float f10) {
        MediaPlayer mediaPlayer = this.f52137i;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.setVolume(f10, f10);
            } catch (IllegalStateException unused) {
            }
        } else {
            int i10 = C21183m1.f102850b;
            C0195o.m907f("AdMediaPlayerView setMediaPlayerVolume() called before onPrepared().");
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m52426F(int i10) {
        if (i10 == 3) {
            js0 js0Var = this.f52132d;
            if (js0Var != null) {
                js0Var.m51472e();
            }
            this.f53472b.m53103d();
        } else if (this.f52135g == 3) {
            js0 js0Var2 = this.f52132d;
            if (js0Var2 != null) {
                js0Var2.m51473f();
            }
            this.f53472b.m53104e();
        }
        this.f52135g = i10;
    }

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ void m52427G(int i10) {
        mr0 mr0Var = this.f52145q;
        if (mr0Var != null) {
            mr0Var.onWindowVisibilityChanged(i10);
        }
    }

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ void m52428H(MediaPlayer mediaPlayer) {
        MediaFormat format;
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43506J2)).booleanValue() || this.f52131c == null || mediaPlayer == null) {
            return;
        }
        try {
            MediaPlayer.TrackInfo[] trackInfo = mediaPlayer.getTrackInfo();
            if (trackInfo != null) {
                HashMap map = new HashMap();
                for (MediaPlayer.TrackInfo trackInfo2 : trackInfo) {
                    if (trackInfo2 != null) {
                        int trackType = trackInfo2.getTrackType();
                        if (trackType == 1) {
                            MediaFormat format2 = trackInfo2.getFormat();
                            if (format2 != null) {
                                if (format2.containsKey("frame-rate")) {
                                    try {
                                        map.put("frameRate", String.valueOf(format2.getFloat("frame-rate")));
                                    } catch (ClassCastException unused) {
                                        map.put("frameRate", String.valueOf(format2.getInteger("frame-rate")));
                                    }
                                }
                                if (format2.containsKey("bitrate")) {
                                    Integer numValueOf = Integer.valueOf(format2.getInteger("bitrate"));
                                    this.f52147s = numValueOf;
                                    map.put("bitRate", String.valueOf(numValueOf));
                                }
                                if (format2.containsKey("width") && format2.containsKey("height")) {
                                    int integer = format2.getInteger("width");
                                    int integer2 = format2.getInteger("height");
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(integer).length() + 1 + String.valueOf(integer2).length());
                                    sb2.append(integer);
                                    sb2.append("x");
                                    sb2.append(integer2);
                                    map.put(C11807bt.f67118z, sb2.toString());
                                }
                                if (format2.containsKey("mime")) {
                                    map.put("videoMime", format2.getString("mime"));
                                }
                                if (Build.VERSION.SDK_INT >= 30 && format2.containsKey("codecs-string")) {
                                    map.put("videoCodec", format2.getString("codecs-string"));
                                }
                            }
                        } else if (trackType == 2 && (format = trackInfo2.getFormat()) != null) {
                            if (format.containsKey("mime")) {
                                map.put("audioMime", format.getString("mime"));
                            }
                            if (Build.VERSION.SDK_INT >= 30 && format.containsKey("codecs-string")) {
                                map.put("audioCodec", format.getString("codecs-string"));
                            }
                        }
                    }
                }
                if (map.isEmpty()) {
                    return;
                }
                this.f52131c.mo54430i("onMetadataEvent", map);
            }
        } catch (RuntimeException e10) {
            C19070s.m92446l().m57511l(e10, "AdMediaPlayerView.reportMetadata");
        }
    }

    /* JADX INFO: renamed from: I */
    public final /* synthetic */ mr0 m52429I() {
        return this.f52145q;
    }

    /* JADX INFO: renamed from: J */
    public final /* synthetic */ boolean m52430J() {
        return this.f52146r;
    }

    /* JADX INFO: renamed from: K */
    public final /* synthetic */ void m52431K(boolean z10) {
        this.f52146r = true;
    }

    @Override // com.google.android.gms.internal.ads.nr0, com.google.android.gms.internal.ads.ls0
    /* JADX INFO: renamed from: N0 */
    public final void mo47293N0() {
        m52425E(this.f53472b.m53102c());
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: g */
    public final String mo47314g() {
        return "MediaPlayer".concat(true != this.f52143o ? "" : " spherical");
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: h */
    public final void mo47315h(mr0 mr0Var) {
        this.f52145q = mr0Var;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: i */
    public final void mo47316i(String str) {
        Uri uri = Uri.parse(str);
        zzbic zzbicVarZza = zzbic.zza(uri);
        if (zzbicVarZza == null || zzbicVarZza.zza != null) {
            if (zzbicVarZza != null) {
                uri = Uri.parse(zzbicVarZza.zza);
            }
            this.f52138j = uri;
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43436F0)).booleanValue()) {
                Uri uri2 = this.f52138j;
                String scheme = uri2 == null ? null : uri2.getScheme();
                if (scheme == null || (!scheme.equals(SpeechSynthesizer.REQUEST_PROTOCOL_HTTP) && !scheme.equals(SpeechSynthesizer.REQUEST_PROTOCOL_HTTPS) && !scheme.equals("gcache"))) {
                    String strValueOf = String.valueOf(scheme);
                    int i10 = C21183m1.f102850b;
                    C0195o.m907f("Unsupported scheme: ".concat(strValueOf));
                    return;
                }
            }
            this.f52144p = 0;
            m52423x();
            requestLayout();
            invalidate();
        }
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: j */
    public final void mo47317j() {
        C21183m1.m98902k("AdMediaPlayerView stop");
        MediaPlayer mediaPlayer = this.f52137i;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.f52137i.release();
            this.f52137i = null;
            m52426F(0);
            this.f52136h = 0;
        }
        js0 js0Var = this.f52132d;
        if (js0Var != null) {
            js0Var.m51470c();
        }
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: k */
    public final void mo47318k() {
        C21183m1.m98902k("AdMediaPlayerView play");
        if (m52424D()) {
            this.f52137i.start();
            m52426F(3);
            this.f53471a.m47913a();
            C21148d2.f102776l.post(new ir0(this));
        }
        this.f52136h = 3;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: l */
    public final void mo47319l() {
        C21183m1.m98902k("AdMediaPlayerView pause");
        if (m52424D() && this.f52137i.isPlaying()) {
            this.f52137i.pause();
            m52426F(4);
            C21148d2.f102776l.post(new jr0(this));
        }
        this.f52136h = 4;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: m */
    public final int mo47320m() {
        if (m52424D()) {
            return this.f52137i.getDuration();
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: n */
    public final int mo47321n() {
        if (m52424D()) {
            return this.f52137i.getCurrentPosition();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: o */
    public final void mo47322o(int i10) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 23);
        sb2.append("AdMediaPlayerView seek ");
        sb2.append(i10);
        C21183m1.m98902k(sb2.toString());
        if (!m52424D()) {
            this.f52144p = i10;
        } else {
            this.f52137i.seekTo(i10);
            this.f52144p = 0;
        }
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setSurfaceTextureListener(this);
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public final void onBufferingUpdate(MediaPlayer mediaPlayer, int i10) {
        this.f52141m = i10;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        C21183m1.m98902k("AdMediaPlayerView completion");
        m52426F(5);
        this.f52136h = 5;
        C21148d2.f102776l.post(new dr0(this));
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
        Map map = f52130t;
        String str = (String) map.get(Integer.valueOf(i10));
        String str2 = (String) map.get(Integer.valueOf(i11));
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 38 + String.valueOf(str2).length());
        sb2.append("AdMediaPlayerView MediaPlayer error: ");
        sb2.append(str);
        sb2.append(SystemInfoUtil.COLON);
        sb2.append(str2);
        String string = sb2.toString();
        int i12 = C21183m1.f102850b;
        C0195o.m907f(string);
        m52426F(-1);
        this.f52136h = -1;
        C21148d2.f102776l.post(new er0(this, str, str2));
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i10, int i11) {
        Map map = f52130t;
        String str = (String) map.get(Integer.valueOf(i10));
        String str2 = (String) map.get(Integer.valueOf(i11));
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 37 + String.valueOf(str2).length());
        sb2.append("AdMediaPlayerView MediaPlayer info: ");
        sb2.append(str);
        sb2.append(SystemInfoUtil.COLON);
        sb2.append(str2);
        C21183m1.m98902k(sb2.toString());
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int defaultSize = View.getDefaultSize(this.f52139k, i10);
        int defaultSize2 = View.getDefaultSize(this.f52140l, i11);
        if (this.f52139k > 0 && this.f52140l > 0 && this.f52142n == null) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            int size2 = View.MeasureSpec.getSize(i11);
            if (mode != 1073741824) {
                if (mode == 1073741824) {
                    i15 = (this.f52140l * size) / this.f52139k;
                    if (mode2 == Integer.MIN_VALUE || i15 <= size2) {
                        defaultSize2 = i15;
                        defaultSize = size;
                    }
                    defaultSize = size;
                    defaultSize2 = size2;
                } else {
                    i12 = this.f52139k;
                    if (mode2 == 1073741824) {
                        i14 = (i12 * size2) / this.f52140l;
                        if (mode != Integer.MIN_VALUE && i14 > size) {
                            defaultSize = size;
                        }
                        defaultSize2 = size2;
                    } else {
                        i13 = this.f52140l;
                        if (mode2 == Integer.MIN_VALUE || i13 <= size2) {
                            size2 = i13;
                            i14 = i12;
                        } else {
                            i14 = (size2 * i12) / i13;
                        }
                        if (mode == Integer.MIN_VALUE && i14 > size) {
                            defaultSize2 = (i13 * size) / i12;
                            defaultSize = size;
                        }
                    }
                    defaultSize = i14;
                    defaultSize2 = size2;
                }
            } else if (mode2 == 1073741824) {
                int i16 = this.f52139k;
                int i17 = i16 * size2;
                int i18 = this.f52140l;
                int i19 = size * i18;
                if (i17 < i19) {
                    defaultSize = i17 / i18;
                } else {
                    if (i17 > i19) {
                        defaultSize2 = i19 / i16;
                        defaultSize = size;
                    }
                    defaultSize = size;
                }
                defaultSize2 = size2;
            } else {
                mode = 1073741824;
                if (mode == 1073741824) {
                    i15 = (this.f52140l * size) / this.f52139k;
                    if (mode2 == Integer.MIN_VALUE) {
                    }
                    defaultSize2 = i15;
                    defaultSize = size;
                } else {
                    i12 = this.f52139k;
                    if (mode2 == 1073741824) {
                        i14 = (i12 * size2) / this.f52140l;
                        if (mode != Integer.MIN_VALUE) {
                        }
                    } else {
                        i13 = this.f52140l;
                        if (mode2 == Integer.MIN_VALUE) {
                            size2 = i13;
                            i14 = i12;
                        } else {
                            size2 = i13;
                            i14 = i12;
                        }
                        if (mode == Integer.MIN_VALUE) {
                            defaultSize2 = (i13 * size) / i12;
                            defaultSize = size;
                        }
                    }
                    defaultSize = i14;
                    defaultSize2 = size2;
                }
            }
        }
        setMeasuredDimension(defaultSize, defaultSize2);
        gs0 gs0Var = this.f52142n;
        if (gs0Var != null) {
            gs0Var.m49863b(defaultSize, defaultSize2);
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        C21183m1.m98902k("AdMediaPlayerView prepared");
        m52426F(2);
        js0 js0Var = this.f52132d;
        if (js0Var != null) {
            js0Var.m51469b();
        }
        C21148d2.f102776l.post(new cr0(this, mediaPlayer));
        this.f52139k = mediaPlayer.getVideoWidth();
        this.f52140l = mediaPlayer.getVideoHeight();
        int i10 = this.f52144p;
        if (i10 != 0) {
            mo47322o(i10);
        }
        if (this.f52133e && m52424D() && this.f52137i.getCurrentPosition() > 0 && this.f52136h != 3) {
            C21183m1.m98902k("AdMediaPlayerView nudging MediaPlayer");
            m52425E(LlmConfig.TEMPERATURE_MIN);
            this.f52137i.start();
            int currentPosition = this.f52137i.getCurrentPosition();
            long jMo89628b = C19070s.m92449o().mo89628b();
            while (m52424D() && this.f52137i.getCurrentPosition() == currentPosition && C19070s.m92449o().mo89628b() - jMo89628b <= 250) {
            }
            this.f52137i.pause();
            mo47293N0();
        }
        int i11 = this.f52139k;
        int i12 = this.f52140l;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 40 + String.valueOf(i12).length());
        sb2.append("AdMediaPlayerView stream dimensions: ");
        sb2.append(i11);
        sb2.append(" x ");
        sb2.append(i12);
        C0195o.m906e(sb2.toString());
        if (this.f52136h == 3) {
            mo47318k();
        }
        mo47293N0();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        C21183m1.m98902k("AdMediaPlayerView surface created");
        m52423x();
        C21148d2.f102776l.post(new fr0(this));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C21183m1.m98902k("AdMediaPlayerView surface destroyed");
        MediaPlayer mediaPlayer = this.f52137i;
        if (mediaPlayer != null && this.f52144p == 0) {
            this.f52144p = mediaPlayer.getCurrentPosition();
        }
        gs0 gs0Var = this.f52142n;
        if (gs0Var != null) {
            gs0Var.m49864c();
        }
        C21148d2.f102776l.post(new hr0(this));
        m52422C(true);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        C21183m1.m98902k("AdMediaPlayerView surface changed");
        int i12 = this.f52136h;
        boolean z10 = false;
        if (this.f52139k == i10 && this.f52140l == i11) {
            z10 = true;
        }
        if (this.f52137i != null && i12 == 3 && z10) {
            int i13 = this.f52144p;
            if (i13 != 0) {
                mo47322o(i13);
            }
            mo47318k();
        }
        gs0 gs0Var = this.f52142n;
        if (gs0Var != null) {
            gs0Var.m49863b(i10, i11);
        }
        C21148d2.f102776l.post(new gr0(this, i10, i11));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        js0 js0Var = this.f52132d;
        if (js0Var != null) {
            js0Var.m51471d(this);
        }
        this.f53471a.m47914b(surfaceTexture, this.f52145q);
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i10, int i11) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 35 + String.valueOf(i11).length());
        sb2.append("AdMediaPlayerView size changed: ");
        sb2.append(i10);
        sb2.append(" x ");
        sb2.append(i11);
        C21183m1.m98902k(sb2.toString());
        this.f52139k = mediaPlayer.getVideoWidth();
        int videoHeight = mediaPlayer.getVideoHeight();
        this.f52140l = videoHeight;
        if (this.f52139k == 0 || videoHeight == 0) {
            return;
        }
        requestLayout();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(final int i10) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 47);
        sb2.append("AdMediaPlayerView window visibility changed to ");
        sb2.append(i10);
        C21183m1.m98902k(sb2.toString());
        C21148d2.f102776l.post(new Runnable() { // from class: com.google.android.gms.internal.ads.kr0
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f51566a.m52427G(i10);
            }
        });
        super.onWindowVisibilityChanged(i10);
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: p */
    public final void mo47323p(float f10, float f11) {
        gs0 gs0Var = this.f52142n;
        if (gs0Var != null) {
            gs0Var.m49866e(f10, f11);
        }
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: q */
    public final int mo47324q() {
        MediaPlayer mediaPlayer = this.f52137i;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: r */
    public final int mo47325r() {
        MediaPlayer mediaPlayer = this.f52137i;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: s */
    public final long mo47326s() {
        if (this.f52147s != null) {
            return (mo47328u() * ((long) this.f52141m)) / 100;
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: t */
    public final long mo47327t() {
        return 0L;
    }

    @Override // android.view.View
    public final String toString() {
        String name = lr0.class.getName();
        String hexString = Integer.toHexString(hashCode());
        StringBuilder sb2 = new StringBuilder(name.length() + 1 + String.valueOf(hexString).length());
        sb2.append(name);
        sb2.append("@");
        sb2.append(hexString);
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: u */
    public final long mo47328u() {
        if (this.f52147s != null) {
            return ((long) mo47320m()) * ((long) this.f52147s.intValue());
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.nr0
    /* JADX INFO: renamed from: v */
    public final int mo47329v() {
        if (m52424D()) {
            return this.f52137i.getMetrics().getInt("android.media.mediaplayer.dropped");
        }
        return -1;
    }
}
