package com.zijun.zrun.p266ui.video;

import android.content.Intent;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMetadataRetriever;
import android.media.MediaMuxer;
import android.net.Uri;
import android.os.Environment;
import android.view.View;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1049q;
import bm.AbstractC1671c4;
import bo.InterfaceC2014e;
import co.C2524c;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.video.VideoConverterActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import jo.C15098b;
import jo.C15099c;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16571p;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p317f.AbstractC13451b;
import p317f.InterfaceC13450a;
import p340g.C13804f;
import p467lq.C15836a;
import p614rp.C18248r0;
import p687vo.C19606c0;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p765yn.C20803r;
import p766yo.AbstractC20858j0;
import p766yo.AbstractC20875m2;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
public final class VideoConverterActivity extends AbstractActivityC12349a<AbstractC1671c4> {

    /* JADX INFO: renamed from: k */
    public static final C12852a f72579k = new C12852a(null);

    /* JADX INFO: renamed from: h */
    public Uri f72580h;

    /* JADX INFO: renamed from: i */
    public boolean f72581i;

    /* JADX INFO: renamed from: j */
    public final AbstractC13451b<Intent> f72582j = registerForActivityResult(new C13804f(), new InterfaceC13450a() { // from class: mn.a
        @Override // p317f.InterfaceC13450a
        /* JADX INFO: renamed from: a */
        public final void mo4908a(Object obj) {
            VideoConverterActivity.m69511N(this.f85418a, (ActivityResult) obj);
        }
    });

    /* JADX INFO: renamed from: com.zijun.zrun.ui.video.VideoConverterActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.VideoConverterActivity", m71961f = "VideoConverterActivity.kt", m71962l = {187}, m71963m = "convertMp4ToAvi-gIAlu-s")
    public static final class C12853b extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f72583h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f72584i;

        /* JADX INFO: renamed from: k */
        public int f72586k;

        public C12853b(InterfaceC2014e<? super C12853b> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.f72584i = obj;
            this.f72586k |= Integer.MIN_VALUE;
            Object objM69518T = VideoConverterActivity.this.m69518T(null, this);
            return objM69518T == C2524c.m10689f() ? objM69518T : C20233o.m95610a(objM69518T);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.video.VideoConverterActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.VideoConverterActivity$startConversion$1$1", m71961f = "VideoConverterActivity.kt", m71962l = {152, 153, 170}, m71963m = "invokeSuspend")
    public static final class C12855d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f72590h;

        /* JADX INFO: renamed from: i */
        public int f72591i;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Uri f72593k;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.video.VideoConverterActivity$d$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.VideoConverterActivity$startConversion$1$1$1", m71961f = "VideoConverterActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72594h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ VideoConverterActivity f72595i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Object f72596j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(VideoConverterActivity videoConverterActivity, Object obj, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72595i = videoConverterActivity;
                this.f72596j = obj;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f72595i, this.f72596j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f72594h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f72595i.f72581i = false;
                this.f72595i.m69527d0();
                boolean zM95617h = C20233o.m95617h(this.f72596j);
                VideoConverterActivity videoConverterActivity = this.f72595i;
                if (zM95617h) {
                    Object obj2 = this.f72596j;
                    if (C20233o.m95616g(obj2)) {
                        obj2 = null;
                    }
                    Toast.makeText(videoConverterActivity, "转换成功！文件保存至: " + obj2, 1).show();
                    C15836a.b bVarM80962q = C15836a.f84054a.m80962q(this.f72595i.getTAG());
                    Object obj3 = this.f72596j;
                    bVarM80962q.mo80953a("转换成功！文件保存至: " + (C20233o.m95616g(obj3) ? null : obj3), new Object[0]);
                } else {
                    Throwable thM95614e = C20233o.m95614e(this.f72596j);
                    Toast.makeText(videoConverterActivity, "转换失败: " + (thM95614e != null ? thM95614e.getMessage() : null), 1).show();
                }
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.video.VideoConverterActivity$d$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.VideoConverterActivity$startConversion$1$1$2", m71961f = "VideoConverterActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72597h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ VideoConverterActivity f72598i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Exception f72599j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(VideoConverterActivity videoConverterActivity, Exception exc, InterfaceC2014e<? super b> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72598i = videoConverterActivity;
                this.f72599j = exc;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f72598i, this.f72599j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f72597h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f72598i.f72581i = false;
                this.f72598i.m69527d0();
                Toast.makeText(this.f72598i, "转换失败: " + this.f72599j.getMessage(), 1).show();
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12855d(Uri uri, InterfaceC2014e<? super C12855d> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f72593k = uri;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return VideoConverterActivity.this.new C12855d(this.f72593k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12855d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
        
            if (p766yo.C20842g.m97842g(r1, r5, r7) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
        
            if (p766yo.C20842g.m97842g(r1, r4, r7) == r0) goto L24;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM69518T;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72591i;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    VideoConverterActivity videoConverterActivity = VideoConverterActivity.this;
                    Uri uri = this.f72593k;
                    this.f72591i = 1;
                    objM69518T = videoConverterActivity.m69518T(uri, this);
                    if (objM69518T == objM10689f) {
                    }
                    return objM10689f;
                }
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                    objM69518T = ((C20233o) obj).m95619j();
                } else if (i10 == 2) {
                    C20234p.m95621b(obj);
                } else {
                    if (i10 != 3) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
                AbstractC20875m2 abstractC20875m2M97805c = C20834e1.m97805c();
                a aVar = new a(VideoConverterActivity.this, objM69518T, null);
                this.f72590h = C13441l.m71974a(objM69518T);
                this.f72591i = 2;
            } catch (Exception e10) {
                AbstractC20875m2 abstractC20875m2M97805c2 = C20834e1.m97805c();
                b bVar = new b(VideoConverterActivity.this, e10, null);
                this.f72590h = C13441l.m71974a(e10);
                this.f72591i = 3;
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m69509K(VideoConverterActivity videoConverterActivity, View view) {
        videoConverterActivity.m69526c0("");
    }

    /* JADX INFO: renamed from: M */
    public static void m69510M(VideoConverterActivity videoConverterActivity, View view) {
        if (videoConverterActivity.f72580h == null || videoConverterActivity.f72581i) {
            return;
        }
        videoConverterActivity.m69525b0();
    }

    /* JADX INFO: renamed from: N */
    public static void m69511N(VideoConverterActivity videoConverterActivity, ActivityResult activityResult) {
        Intent data;
        Uri data2;
        activityResult.getClass();
        if (activityResult.getResultCode() != -1 || (data = activityResult.getData()) == null || (data2 = data.getData()) == null) {
            return;
        }
        videoConverterActivity.f72580h = data2;
        videoConverterActivity.m69527d0();
    }

    /* JADX INFO: renamed from: a0 */
    private final void m69517a0() {
        getMBind().f7572A.setOnClickListener(new View.OnClickListener() { // from class: mn.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoConverterActivity.m69509K(this.f85419a, view);
            }
        });
        getMBind().f7573B.setOnClickListener(new View.OnClickListener() { // from class: mn.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoConverterActivity.m69510M(this.f85420a, view);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: T */
    public final Object m69518T(Uri uri, InterfaceC2014e<? super C20233o<String>> interfaceC2014e) throws Throwable {
        C12853b c12853b;
        if (interfaceC2014e instanceof C12853b) {
            c12853b = (C12853b) interfaceC2014e;
            int i10 = c12853b.f72586k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12853b.f72586k = i10 - Integer.MIN_VALUE;
            } else {
                c12853b = new C12853b(interfaceC2014e);
            }
        } else {
            c12853b = new C12853b(interfaceC2014e);
        }
        Object objM97842g = c12853b.f72584i;
        Object objM10689f = C2524c.m10689f();
        int i11 = c12853b.f72586k;
        if (i11 == 0) {
            C20234p.m95621b(objM97842g);
            AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
            C12854c c12854c = new C12854c(uri, null);
            c12853b.f72583h = C13441l.m71974a(uri);
            c12853b.f72586k = 1;
            objM97842g = C20842g.m97842g(abstractC20858j0M97804b, c12854c, c12853b);
            if (objM97842g == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objM97842g);
        }
        return ((C20233o) objM97842g).m95619j();
    }

    /* JADX INFO: renamed from: U */
    public final void m69519U(Uri uri, File file) throws IllegalAccessException, IOException, InvocationTargetException {
        InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    C15098b.m78091b(inputStreamOpenInputStream, fileOutputStream, 0, 2, null);
                    C15099c.m78093a(fileOutputStream, null);
                    C15099c.m78093a(inputStreamOpenInputStream, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C15099c.m78093a(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    C15099c.m78093a(inputStreamOpenInputStream, th4);
                    throw th5;
                }
            }
        }
    }

    /* JADX INFO: renamed from: V */
    public final MediaFormat m69520V(MediaFormat mediaFormat) {
        int i10;
        int integer = mediaFormat.getInteger("sample-rate");
        int integer2 = mediaFormat.getInteger("channel-count");
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", integer, integer2);
        mediaFormatCreateAudioFormat.getClass();
        try {
            mediaFormatCreateAudioFormat.setInteger("bitrate", mediaFormat.getInteger("bitrate"));
        } catch (Exception unused) {
            if (integer2 != 1) {
                i10 = integer2 != 2 ? 192000 : 128000;
            } else {
                i10 = 64000;
            }
            mediaFormatCreateAudioFormat.setInteger("bitrate", i10);
        }
        mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
        return mediaFormatCreateAudioFormat;
    }

    /* JADX INFO: renamed from: W */
    public final MediaFormat m69521W(MediaFormat mediaFormat) {
        int i10;
        int integer = mediaFormat.getInteger("width");
        int integer2 = mediaFormat.getInteger("height");
        String string = mediaFormat.getString("mime");
        if (string == null) {
            string = "video/avc";
        }
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(m69523Y(string) ? string : "video/avc", integer, integer2);
        mediaFormatCreateVideoFormat.getClass();
        try {
            mediaFormatCreateVideoFormat.setInteger("frame-rate", mediaFormat.getInteger("frame-rate"));
        } catch (Exception unused) {
            mediaFormatCreateVideoFormat.setInteger("frame-rate", 30);
        }
        try {
            mediaFormatCreateVideoFormat.setInteger("bitrate", mediaFormat.getInteger("bitrate"));
        } catch (Exception unused2) {
            int i11 = integer * integer2;
            if (i11 >= 2073600) {
                i10 = 8000000;
            } else {
                i10 = i11 >= 921600 ? 5000000 : 2000000;
            }
            mediaFormatCreateVideoFormat.setInteger("bitrate", i10);
        }
        return mediaFormatCreateVideoFormat;
    }

    /* JADX INFO: renamed from: X */
    public final String m69522X(Uri uri) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(this, uri);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
            String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
            String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(9);
            String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(20);
            mediaMetadataRetriever.release();
            return "视频信息:\n分辨率: " + strExtractMetadata + "x" + strExtractMetadata2 + "\n时长: " + ((strExtractMetadata3 != null ? Long.parseLong(strExtractMetadata3) : 0L) / ((long) 1000)) + "秒\n码率: " + strExtractMetadata4 + "bps";
        } catch (Exception e10) {
            C15836a.f84054a.mo80955c(e10, "获取视频信息失败", new Object[0]);
            return "无法获取视频信息";
        }
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m69523Y(String str) {
        return C20803r.m97728o("video/avc", "video/hevc", "video/x-vnd.on2.vp8", "video/x-vnd.on2.vp9").contains(str);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x021c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0237 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:138:0x0278 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:160:0x021e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x025a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x029b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x028c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x024b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: Z */
    public final boolean m69524Z(String str, String str2) throws Throwable {
        String str3;
        Throwable th2;
        MediaExtractor mediaExtractor;
        MediaMuxer mediaMuxer;
        boolean z10;
        boolean z11;
        int i10;
        boolean z12;
        int i11;
        Object obj;
        String str4 = "释放资源时发生未知错误";
        Object obj2 = null;
        boolean z13 = false;
        try {
            mediaExtractor = new MediaExtractor();
            try {
                mediaExtractor.setDataSource(str);
                mediaMuxer = new MediaMuxer(str2, 0);
                try {
                    int trackCount = mediaExtractor.getTrackCount();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int i12 = 0;
                    while (true) {
                        i10 = 2;
                        if (i12 >= trackCount) {
                            break;
                        }
                        try {
                            MediaFormat trackFormat = mediaExtractor.getTrackFormat(i12);
                            trackFormat.getClass();
                            String string = trackFormat.getString("mime");
                            if (string == null) {
                                str3 = str4;
                                i11 = i12;
                                obj = obj2;
                            } else {
                                i11 = i12;
                                if (C19606c0.m93828U(string, "video/", z13, 2, obj2)) {
                                    MediaFormat mediaFormatM69521W = m69521W(trackFormat);
                                    linkedHashMap.put(Integer.valueOf(i11), Integer.valueOf(mediaMuxer.addTrack(mediaFormatM69521W)));
                                    C15836a.f84054a.mo80953a("添加视频轨道: " + string + " -> " + mediaFormatM69521W.getString("mime"), new Object[0]);
                                    str3 = str4;
                                    obj = null;
                                } else {
                                    str3 = str4;
                                    obj = null;
                                    try {
                                        try {
                                            if (C19606c0.m93828U(string, "audio/", false, 2, null)) {
                                                MediaFormat mediaFormatM69520V = m69520V(trackFormat);
                                                linkedHashMap.put(Integer.valueOf(i11), Integer.valueOf(mediaMuxer.addTrack(mediaFormatM69520V)));
                                                C15836a.f84054a.mo80953a("添加音频轨道: " + string + " -> " + mediaFormatM69520V.getString("mime"), new Object[0]);
                                            } else {
                                                continue;
                                            }
                                        } catch (Exception e10) {
                                            e = e10;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        th2 = th;
                                        str3 = str3;
                                        z10 = false;
                                        if (z10) {
                                            try {
                                                try {
                                                    mediaMuxer.stop();
                                                } catch (Exception e11) {
                                                    C15836a.f84054a.mo80955c(e11, "最终停止muxer时发生错误", new Object[0]);
                                                }
                                            } catch (Exception e12) {
                                                C15836a.f84054a.mo80955c(e12, str3, new Object[0]);
                                                throw th2;
                                            }
                                        }
                                        if (mediaMuxer != null) {
                                            try {
                                                mediaMuxer.release();
                                            } catch (Exception e13) {
                                                C15836a.f84054a.mo80955c(e13, "释放muxer时发生错误", new Object[0]);
                                            }
                                        }
                                        if (mediaExtractor == null) {
                                            throw th2;
                                        }
                                        try {
                                            mediaExtractor.release();
                                            C20221e0 c20221e0 = C20221e0.f100007a;
                                            throw th2;
                                        } catch (Exception e14) {
                                            C15836a.f84054a.mo80955c(e14, "释放extractor时发生错误", new Object[0]);
                                            C20221e0 c20221e1 = C20221e0.f100007a;
                                            throw th2;
                                        }
                                    }
                                }
                            }
                            obj2 = obj;
                            z13 = false;
                            i12 = i11 + 1;
                            str4 = str3;
                        } catch (Exception e15) {
                            e = e15;
                            str3 = str4;
                        } catch (Throwable th4) {
                            th = th4;
                            str3 = str4;
                        }
                        e = e10;
                        str3 = str3;
                        z11 = false;
                        try {
                            C15836a.f84054a.mo80955c(e, "视频转换过程中发生错误", new Object[0]);
                            if (z11) {
                                if (mediaMuxer != null) {
                                    try {
                                        mediaMuxer.stop();
                                    } catch (Exception e16) {
                                        C15836a.f84054a.mo80955c(e16, "停止muxer时发生错误", new Object[0]);
                                    }
                                }
                                z11 = false;
                            }
                            if (z11 && mediaMuxer != null) {
                                try {
                                    try {
                                        mediaMuxer.stop();
                                    } catch (Exception e17) {
                                        C15836a.f84054a.mo80955c(e17, "最终停止muxer时发生错误", new Object[0]);
                                    }
                                } catch (Exception e18) {
                                    C15836a.f84054a.mo80955c(e18, str3, new Object[0]);
                                    return false;
                                }
                            }
                            if (mediaMuxer != null) {
                                try {
                                    mediaMuxer.release();
                                } catch (Exception e19) {
                                    C15836a.f84054a.mo80955c(e19, "释放muxer时发生错误", new Object[0]);
                                }
                            }
                            if (mediaExtractor != null) {
                                try {
                                    mediaExtractor.release();
                                    C20221e0 c20221e2 = C20221e0.f100007a;
                                } catch (Exception e20) {
                                    C15836a.f84054a.mo80955c(e20, "释放extractor时发生错误", new Object[0]);
                                    C20221e0 c20221e3 = C20221e0.f100007a;
                                }
                            }
                            return false;
                        } catch (Throwable th5) {
                            boolean z14 = z11;
                            th2 = th5;
                            z10 = z14;
                            if (z10 && mediaMuxer != null) {
                                mediaMuxer.stop();
                            }
                            if (mediaMuxer != null) {
                                mediaMuxer.release();
                            }
                            if (mediaExtractor == null) {
                                throw th2;
                            }
                            mediaExtractor.release();
                            C20221e0 c20221e4 = C20221e0.f100007a;
                            throw th2;
                        }
                    }
                    str3 = str4;
                    try {
                        mediaMuxer.start();
                        try {
                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(1048576);
                            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                            int i13 = 0;
                            while (i13 < trackCount) {
                                try {
                                    if (linkedHashMap.containsKey(Integer.valueOf(i13))) {
                                        mediaExtractor.selectTrack(i13);
                                        mediaExtractor.seekTo(0L, i10);
                                        Object obj3 = linkedHashMap.get(Integer.valueOf(i13));
                                        obj3.getClass();
                                        int iIntValue = ((Number) obj3).intValue();
                                        int i14 = 0;
                                        while (true) {
                                            byteBufferAllocate.clear();
                                            z12 = true;
                                            try {
                                                int sampleData = mediaExtractor.readSampleData(byteBufferAllocate, 0);
                                                if (sampleData < 0) {
                                                    break;
                                                }
                                                bufferInfo.offset = 0;
                                                bufferInfo.size = sampleData;
                                                bufferInfo.presentationTimeUs = mediaExtractor.getSampleTime();
                                                bufferInfo.flags = mediaExtractor.getSampleFlags();
                                                mediaMuxer.writeSampleData(iIntValue, byteBufferAllocate, bufferInfo);
                                                mediaExtractor.advance();
                                                i14++;
                                            } catch (Exception e21) {
                                                e = e21;
                                                z11 = z12;
                                                str3 = str3;
                                                C15836a.f84054a.mo80955c(e, "视频转换过程中发生错误", new Object[0]);
                                                if (z11) {
                                                    if (mediaMuxer != null) {
                                                        mediaMuxer.stop();
                                                    }
                                                    z11 = false;
                                                }
                                                if (z11) {
                                                    mediaMuxer.stop();
                                                }
                                                if (mediaMuxer != null) {
                                                    mediaMuxer.release();
                                                }
                                                if (mediaExtractor != null) {
                                                    mediaExtractor.release();
                                                    C20221e0 c20221e5 = C20221e0.f100007a;
                                                }
                                                return false;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                th2 = th;
                                                str3 = str3;
                                                z10 = z12;
                                                if (z10) {
                                                    mediaMuxer.stop();
                                                }
                                                if (mediaMuxer != null) {
                                                    mediaMuxer.release();
                                                }
                                                if (mediaExtractor == null) {
                                                    throw th2;
                                                }
                                                mediaExtractor.release();
                                                C20221e0 c20221e6 = C20221e0.f100007a;
                                                throw th2;
                                            }
                                        }
                                        C15836a.f84054a.mo80953a("轨道 " + i13 + " 处理完成，共 " + i14 + " 个样本", new Object[0]);
                                        mediaExtractor.unselectTrack(i13);
                                    }
                                    i13++;
                                    i10 = 2;
                                } catch (Exception e22) {
                                    e = e22;
                                    z12 = true;
                                } catch (Throwable th7) {
                                    th = th7;
                                    z12 = true;
                                }
                            }
                            z12 = true;
                            try {
                                C15836a.f84054a.mo80956h("视频转换成功完成", new Object[0]);
                                try {
                                    try {
                                        mediaMuxer.stop();
                                    } catch (Exception e23) {
                                        C15836a.f84054a.mo80955c(e23, "最终停止muxer时发生错误", new Object[0]);
                                    }
                                    try {
                                        mediaMuxer.release();
                                    } catch (Exception e24) {
                                        C15836a.f84054a.mo80955c(e24, "释放muxer时发生错误", new Object[0]);
                                    }
                                    try {
                                        mediaExtractor.release();
                                        C20221e0 c20221e7 = C20221e0.f100007a;
                                    } catch (Exception e25) {
                                        C15836a.f84054a.mo80955c(e25, "释放extractor时发生错误", new Object[0]);
                                        C20221e0 c20221e8 = C20221e0.f100007a;
                                    }
                                } catch (Exception e26) {
                                    C15836a.f84054a.mo80955c(e26, str3, new Object[0]);
                                }
                                return true;
                            } catch (Exception e27) {
                                e = e27;
                                z11 = z12;
                                C15836a.f84054a.mo80955c(e, "视频转换过程中发生错误", new Object[0]);
                                if (z11) {
                                    if (mediaMuxer != null) {
                                        mediaMuxer.stop();
                                    }
                                    z11 = false;
                                }
                                if (z11) {
                                    mediaMuxer.stop();
                                }
                                if (mediaMuxer != null) {
                                    mediaMuxer.release();
                                }
                                if (mediaExtractor != null) {
                                    mediaExtractor.release();
                                    C20221e0 c20221e9 = C20221e0.f100007a;
                                }
                                return false;
                            } catch (Throwable th8) {
                                th = th8;
                                th2 = th;
                                z10 = z12;
                                if (z10) {
                                    mediaMuxer.stop();
                                }
                                if (mediaMuxer != null) {
                                    mediaMuxer.release();
                                }
                                if (mediaExtractor == null) {
                                    throw th2;
                                }
                                mediaExtractor.release();
                                C20221e0 c20221e10 = C20221e0.f100007a;
                                throw th2;
                            }
                        } catch (Exception e28) {
                            e = e28;
                            z12 = true;
                        } catch (Throwable th9) {
                            th = th9;
                            z12 = true;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        str3 = str3;
                        th2 = th;
                        z10 = false;
                        if (z10) {
                            mediaMuxer.stop();
                        }
                        if (mediaMuxer != null) {
                            mediaMuxer.release();
                        }
                        if (mediaExtractor == null) {
                            throw th2;
                        }
                        mediaExtractor.release();
                        C20221e0 c20221e11 = C20221e0.f100007a;
                        throw th2;
                    }
                } catch (Exception e29) {
                    e = e29;
                    str3 = str4;
                } catch (Throwable th11) {
                    th = th11;
                    str3 = str4;
                }
            } catch (Exception e30) {
                e = e30;
                str3 = "释放资源时发生未知错误";
                mediaMuxer = null;
            } catch (Throwable th12) {
                str3 = "释放资源时发生未知错误";
                th2 = th12;
                mediaMuxer = null;
            }
        } catch (Exception e31) {
            e = e31;
            str3 = "释放资源时发生未知错误";
            mediaExtractor = null;
            mediaMuxer = null;
        } catch (Throwable th13) {
            str3 = "释放资源时发生未知错误";
            th2 = th13;
            mediaExtractor = null;
            mediaMuxer = null;
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m69525b0() {
        Uri uri = this.f72580h;
        if (uri != null) {
            this.f72581i = true;
            m69527d0();
            C20852i.m97865d(C1049q.m5330a(this), null, null, new C12855d(uri, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m69526c0(String str) {
    }

    /* JADX INFO: renamed from: d0 */
    public final void m69527d0() {
        Uri uri = this.f72580h;
        if (uri != null) {
            getMBind().f7576E.setText(m69522X(uri));
            getMBind().f7573B.setEnabled(true);
        } else {
            getMBind().f7576E.setText("请选择MP4视频文件");
            getMBind().f7573B.setEnabled(false);
        }
        getMBind().f7572A.setEnabled(true ^ this.f72581i);
        getMBind().f7573B.setText(this.f72581i ? "转换中..." : "开始转换");
        getMBind().f7574C.setVisibility(this.f72581i ? 0 : 8);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_video_converter;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        Toolbar toolbar = getMBind().f7575D.f8961D;
        toolbar.getClass();
        m66921J("视频转换器", toolbar);
        m69517a0();
        m69527d0();
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.video.VideoConverterActivity$a */
    public static final class C12852a {
        public /* synthetic */ C12852a(C15509j c15509j) {
            this();
        }

        public C12852a() {
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.video.VideoConverterActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.VideoConverterActivity$convertMp4ToAvi$2", m71961f = "VideoConverterActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C12854c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20233o<? extends String>>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72587h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Uri f72589j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12854c(Uri uri, InterfaceC2014e<? super C12854c> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f72589j = uri;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return VideoConverterActivity.this.new C12854c(this.f72589j, interfaceC2014e);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20233o<String>> interfaceC2014e) {
            return ((C12854c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM95611b;
            C2524c.m10689f();
            if (this.f72587h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            try {
                File file = new File(VideoConverterActivity.this.getExternalFilesDir(Environment.DIRECTORY_MOVIES), "converted");
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, "converted_" + System.currentTimeMillis() + ".mp4");
                File file3 = new File(VideoConverterActivity.this.getCacheDir(), "temp_input.mp4");
                VideoConverterActivity.this.m69519U(this.f72589j, file3);
                VideoConverterActivity videoConverterActivity = VideoConverterActivity.this;
                String absolutePath = file3.getAbsolutePath();
                absolutePath.getClass();
                String absolutePath2 = file2.getAbsolutePath();
                absolutePath2.getClass();
                boolean zM69524Z = videoConverterActivity.m69524Z(absolutePath, absolutePath2);
                file3.delete();
                if (zM69524Z) {
                    C20233o.a aVar = C20233o.f100018b;
                    objM95611b = C20233o.m95611b(file2.getAbsolutePath());
                } else {
                    C20233o.a aVar2 = C20233o.f100018b;
                    objM95611b = C20233o.m95611b(C20234p.m95620a(new Exception("视频转换失败")));
                }
            } catch (Exception e10) {
                C15836a.f84054a.mo80955c(e10, "视频转换异常", new Object[0]);
                C20233o.a aVar3 = C20233o.f100018b;
                objM95611b = C20233o.m95611b(C20234p.m95620a(e10));
            }
            return C20233o.m95610a(objM95611b);
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20233o<? extends String>> interfaceC2014e) {
            return invoke2(interfaceC20877n0, (InterfaceC2014e<? super C20233o<String>>) interfaceC2014e);
        }
    }
}
