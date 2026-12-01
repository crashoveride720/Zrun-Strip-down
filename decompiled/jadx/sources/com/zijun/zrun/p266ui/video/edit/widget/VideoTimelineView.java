package com.zijun.zrun.p266ui.video.edit.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.media.MediaMetadataRetriever;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.OverScroller;
import bo.InterfaceC2014e;
import co.C2524c;
import com.jieli.jl_rcsp.constant.Command;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p378hp.InterfaceC14411h;
import p467lq.C15836a;
import p562po.C17519b;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20771a0;
import p766yo.C20834e1;
import p766yo.C20840f2;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.InterfaceC20877n0;
import to.C18912h;

/* JADX INFO: loaded from: classes5.dex */
public final class VideoTimelineView extends View {

    /* JADX INFO: renamed from: x */
    public static final C12866a f72662x = new C12866a(null);

    /* JADX INFO: renamed from: a */
    public final InterfaceC20877n0 f72663a;

    /* JADX INFO: renamed from: b */
    public String f72664b;

    /* JADX INFO: renamed from: c */
    public final List<Bitmap> f72665c;

    /* JADX INFO: renamed from: d */
    public boolean f72666d;

    /* JADX INFO: renamed from: e */
    public int f72667e;

    /* JADX INFO: renamed from: f */
    public long f72668f;

    /* JADX INFO: renamed from: g */
    public long f72669g;

    /* JADX INFO: renamed from: h */
    public long f72670h;

    /* JADX INFO: renamed from: i */
    public long f72671i;

    /* JADX INFO: renamed from: j */
    public float f72672j;

    /* JADX INFO: renamed from: k */
    public float f72673k;

    /* JADX INFO: renamed from: l */
    public float f72674l;

    /* JADX INFO: renamed from: m */
    public final OverScroller f72675m;

    /* JADX INFO: renamed from: n */
    public VelocityTracker f72676n;

    /* JADX INFO: renamed from: o */
    public float f72677o;

    /* JADX INFO: renamed from: p */
    public boolean f72678p;

    /* JADX INFO: renamed from: q */
    public InterfaceC16571p<? super Long, ? super Long, C20221e0> f72679q;

    /* JADX INFO: renamed from: r */
    public InterfaceC16556a<C20221e0> f72680r;

    /* JADX INFO: renamed from: s */
    public final Paint f72681s;

    /* JADX INFO: renamed from: t */
    public final Paint f72682t;

    /* JADX INFO: renamed from: u */
    public final Paint f72683u;

    /* JADX INFO: renamed from: v */
    public final Path f72684v;

    /* JADX INFO: renamed from: w */
    public final Path f72685w;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.widget.VideoTimelineView$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.edit.widget.VideoTimelineView$loadThumbnailsParallel$1", m71961f = "VideoTimelineView.kt", m71962l = {162, Command.CMD_SPORTS_INFO_STATUS_SYNC, 171}, m71963m = "invokeSuspend")
    public static final class C12867b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f72686h;

        /* JADX INFO: renamed from: i */
        public Object f72687i;

        /* JADX INFO: renamed from: j */
        public Object f72688j;

        /* JADX INFO: renamed from: k */
        public Object f72689k;

        /* JADX INFO: renamed from: l */
        public Object f72690l;

        /* JADX INFO: renamed from: m */
        public Object f72691m;

        /* JADX INFO: renamed from: n */
        public Object f72692n;

        /* JADX INFO: renamed from: o */
        public Object f72693o;

        /* JADX INFO: renamed from: p */
        public long f72694p;

        /* JADX INFO: renamed from: q */
        public long f72695q;

        /* JADX INFO: renamed from: r */
        public int f72696r;

        /* JADX INFO: renamed from: s */
        public int f72697s;

        /* JADX INFO: renamed from: t */
        public int f72698t;

        /* JADX INFO: renamed from: u */
        public int f72699u;

        /* JADX INFO: renamed from: v */
        public int f72700v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f72701w;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ String f72703y;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.widget.VideoTimelineView$b$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.edit.widget.VideoTimelineView$loadThumbnailsParallel$1$2$1", m71961f = "VideoTimelineView.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72704h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ VideoTimelineView f72705i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(VideoTimelineView videoTimelineView, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72705i = videoTimelineView;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f72705i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f72704h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f72705i.invalidate();
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.widget.VideoTimelineView$b$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.edit.widget.VideoTimelineView$loadThumbnailsParallel$1$3", m71961f = "VideoTimelineView.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72706h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ VideoTimelineView f72707i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(VideoTimelineView videoTimelineView, InterfaceC2014e<? super b> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72707i = videoTimelineView;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f72707i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f72706h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f72707i.invalidate();
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.widget.VideoTimelineView$b$c */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.video.edit.widget.VideoTimelineView$loadThumbnailsParallel$1$jobs$1$1", m71961f = "VideoTimelineView.kt", m71962l = {415}, m71963m = "invokeSuspend")
        public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super Bitmap>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f72708h;

            /* JADX INFO: renamed from: i */
            public Object f72709i;

            /* JADX INFO: renamed from: j */
            public Object f72710j;

            /* JADX INFO: renamed from: k */
            public int f72711k;

            /* JADX INFO: renamed from: l */
            public int f72712l;

            /* JADX INFO: renamed from: m */
            public long f72713m;

            /* JADX INFO: renamed from: n */
            public int f72714n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ InterfaceC14411h f72715o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ VideoTimelineView f72716p;

            /* JADX INFO: renamed from: q */
            public final /* synthetic */ int f72717q;

            /* JADX INFO: renamed from: r */
            public final /* synthetic */ long f72718r;

            /* JADX INFO: renamed from: s */
            public final /* synthetic */ String f72719s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(InterfaceC14411h interfaceC14411h, VideoTimelineView videoTimelineView, int i10, long j10, String str, InterfaceC2014e<? super c> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72715o = interfaceC14411h;
                this.f72716p = videoTimelineView;
                this.f72717q = i10;
                this.f72718r = j10;
                this.f72719s = str;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new c(this.f72715o, this.f72716p, this.f72717q, this.f72718r, this.f72719s, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super Bitmap> interfaceC2014e) {
                return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                InterfaceC14411h interfaceC14411h;
                VideoTimelineView videoTimelineView;
                String str;
                int i10;
                long j10;
                Object objM10689f = C2524c.m10689f();
                int i11 = this.f72714n;
                if (i11 == 0) {
                    C20234p.m95621b(obj);
                    interfaceC14411h = this.f72715o;
                    videoTimelineView = this.f72716p;
                    int i12 = this.f72717q;
                    long j11 = this.f72718r;
                    str = this.f72719s;
                    this.f72708h = interfaceC14411h;
                    this.f72709i = videoTimelineView;
                    this.f72710j = str;
                    this.f72711k = i12;
                    this.f72713m = j11;
                    this.f72712l = 0;
                    this.f72714n = 1;
                    if (interfaceC14411h.m75293b(this) == objM10689f) {
                        return objM10689f;
                    }
                    i10 = i12;
                    j10 = j11;
                } else {
                    if (i11 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j10 = this.f72713m;
                    i10 = this.f72711k;
                    str = (String) this.f72710j;
                    videoTimelineView = (VideoTimelineView) this.f72709i;
                    interfaceC14411h = (InterfaceC14411h) this.f72708h;
                    C20234p.m95621b(obj);
                }
                try {
                    return !C20881o0.m98023g(videoTimelineView.f72663a) ? null : videoTimelineView.m69592n(str, ((long) i10) * j10 * ((long) 1000), i10);
                } finally {
                    interfaceC14411h.release();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12867b(String str, InterfaceC2014e<? super C12867b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f72703y = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            C12867b c12867b = VideoTimelineView.this.new C12867b(this.f72703y, interfaceC2014e);
            c12867b.f72701w = obj;
            return c12867b;
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12867b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x0192 A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:8:0x0026, B:63:0x02e3, B:65:0x02fa, B:76:0x0320, B:68:0x0305, B:69:0x030a, B:71:0x0310, B:73:0x0318, B:75:0x031c, B:15:0x0059, B:29:0x018c, B:31:0x0192, B:33:0x019a, B:34:0x019d, B:38:0x01f9, B:41:0x0209, B:43:0x0215, B:45:0x0220, B:50:0x0230, B:59:0x02a7, B:18:0x0097, B:21:0x00b4, B:23:0x0106, B:24:0x010d, B:25:0x0154, B:27:0x015a, B:28:0x0181), top: B:81:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x019a A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:8:0x0026, B:63:0x02e3, B:65:0x02fa, B:76:0x0320, B:68:0x0305, B:69:0x030a, B:71:0x0310, B:73:0x0318, B:75:0x031c, B:15:0x0059, B:29:0x018c, B:31:0x0192, B:33:0x019a, B:34:0x019d, B:38:0x01f9, B:41:0x0209, B:43:0x0215, B:45:0x0220, B:50:0x0230, B:59:0x02a7, B:18:0x0097, B:21:0x00b4, B:23:0x0106, B:24:0x010d, B:25:0x0154, B:27:0x015a, B:28:0x0181), top: B:81:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:36:0x01e5  */
        /* JADX WARN: Code duplicated, block: B:37:0x01e7  */
        /* JADX WARN: Code duplicated, block: B:40:0x0207 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:56:0x0296  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0283 -> B:54:0x0288). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r28) {
            /*
                Method dump skipped, instruction units count: 854
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zijun.zrun.p266ui.video.edit.widget.VideoTimelineView.C12867b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoTimelineView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        this.f72663a = C20881o0.m98017a(C20834e1.m97805c().mo6503f1(C20840f2.m97820b(null, 1, null)));
        this.f72665c = new ArrayList();
        this.f72675m = new OverScroller(context);
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(4.0f);
        this.f72681s = paint;
        this.f72682t = new Paint(1);
        Paint paint2 = new Paint(1);
        paint2.setColor(Color.parseColor("#404040"));
        paint2.setStyle(Paint.Style.FILL);
        this.f72683u = paint2;
        this.f72684v = new Path();
        this.f72685w = new Path();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f72675m.computeScrollOffset()) {
            this.f72672j = C18912h.m91899k(this.f72675m.getCurrX(), LlmConfig.TEMPERATURE_MIN, this.f72673k);
            m69595q();
            postInvalidateOnAnimation();
        }
    }

    public final InterfaceC16556a<C20221e0> getOnScrollStartListener() {
        return this.f72680r;
    }

    public final InterfaceC16571p<Long, Long, C20221e0> getOnTimeRangeChangedListener() {
        return this.f72679q;
    }

    /* JADX INFO: renamed from: h */
    public final void m69586h() {
        if (getWidth() == 0 || this.f72669g == 0 || this.f72668f == 0) {
            return;
        }
        float width = getWidth() - 48.0f;
        float f10 = this.f72668f / this.f72669g;
        float f11 = width * f10;
        this.f72674l = f11;
        this.f72673k = C18912h.m91891c(f11 - width, LlmConfig.TEMPERATURE_MIN);
        C15836a.f84054a.m80962q("VideoTimelineView").mo80953a("calculateDimensions: contentWidth=" + width + ", ratio=" + f10 + ", totalTrackWidth=" + this.f72674l, new Object[0]);
    }

    /* JADX INFO: renamed from: i */
    public final void m69587i() {
        for (Bitmap bitmap : this.f72665c) {
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
        this.f72665c.clear();
        this.f72666d = false;
    }

    /* JADX INFO: renamed from: j */
    public final void m69588j(Canvas canvas, float f10, float f11) {
        this.f72682t.setShader(new LinearGradient(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 44.0f, LlmConfig.TEMPERATURE_MIN, Color.parseColor("#FF000000"), 0, Shader.TileMode.CLAMP));
        canvas.drawRect(LlmConfig.TEMPERATURE_MIN, f10, 44.0f, f10 + f11, this.f72682t);
    }

    /* JADX INFO: renamed from: k */
    public final void m69589k(Canvas canvas, float f10, float f11, float f12) {
        float f13 = f10 - 44.0f;
        this.f72682t.setShader(new LinearGradient(f13, LlmConfig.TEMPERATURE_MIN, f10, LlmConfig.TEMPERATURE_MIN, 0, Color.parseColor("#FF000000"), Shader.TileMode.CLAMP));
        canvas.drawRect(f13, f11, f10, f11 + f12, this.f72682t);
    }

    /* JADX INFO: renamed from: l */
    public final void m69590l(Canvas canvas, float f10, float f11, float f12) {
        float f13 = f10 - 24.0f;
        this.f72684v.reset();
        this.f72684v.addRoundRect(24.0f, f11, f13, f11 + f12, 12.0f, 12.0f, Path.Direction.CW);
        canvas.drawPath(this.f72684v, this.f72681s);
        float f14 = 0.4f * f12;
        float f15 = 2;
        float f16 = f11 + ((f12 - f14) / f15);
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        float f17 = f16 + f14;
        canvas.drawRoundRect(new RectF(22.0f, f16, 40.0f, f17), 4.0f, 4.0f, paint);
        canvas.drawRoundRect(new RectF(f13 - 16.0f, f16, f13 + 2.0f, f17), 4.0f, 4.0f, paint);
        Paint paint2 = new Paint(1);
        paint2.setColor(Color.parseColor("#666666"));
        paint2.setStrokeWidth(2.0f);
        paint2.setStyle(Paint.Style.STROKE);
        float f18 = 0.5f * f14;
        float f19 = f16 + ((f14 - f18) / f15);
        float f20 = 16.0f / f15;
        float f21 = f20 + 24.0f;
        float f22 = f21 - 4.0f;
        float f23 = f19 + f18;
        canvas.drawLine(f22, f19, f22, f23, paint2);
        float f24 = f21 + 4.0f;
        canvas.drawLine(f24, f19, f24, f23, paint2);
        float f25 = f13 - f20;
        float f26 = f25 - 4.0f;
        canvas.drawLine(f26, f19, f26, f23, paint2);
        float f27 = f25 + 4.0f;
        canvas.drawLine(f27, f19, f27, f23, paint2);
    }

    /* JADX INFO: renamed from: m */
    public final void m69591m(Canvas canvas, float f10, float f11, float f12) {
        int i10 = this.f72667e;
        if (i10 != 0) {
            float f13 = this.f72674l;
            if (f13 == LlmConfig.TEMPERATURE_MIN) {
                return;
            }
            float f14 = f13 / i10;
            Rect rect = new Rect();
            RectF rectF = new RectF();
            int i11 = this.f72667e;
            for (int i12 = 0; i12 < i11; i12++) {
                float f15 = ((i12 * f14) + 24.0f) - this.f72672j;
                float f16 = f15 + f14;
                if (f16 >= 24.0f && f15 <= getWidth() - 24.0f) {
                    rectF.set(f15, f12, f16, f12 + f11);
                    Bitmap bitmap = (Bitmap) C20771a0.m97535a0(this.f72665c, i12);
                    if (bitmap != null) {
                        rect.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                        canvas.drawBitmap(bitmap, rect, rectF, (Paint) null);
                    } else {
                        canvas.drawRect(rectF, this.f72683u);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final Bitmap m69592n(String str, long j10, int i10) {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        Bitmap bitmapM69594p = null;
        try {
            try {
                mediaMetadataRetriever.setDataSource(str);
                Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(j10, 2);
                if (frameAtTime != null) {
                    bitmapM69594p = m69594p(frameAtTime, 80);
                }
            } catch (Exception e10) {
                C15836a.f84054a.m80962q("VideoTimelineView").mo80959n("提取缩略图[" + i10 + "]失败: " + e10.getMessage(), new Object[0]);
            }
            return bitmapM69594p;
        } finally {
            try {
                mediaMetadataRetriever.release();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m69593o(String str) {
        C20852i.m97865d(this.f72663a, null, null, new C12867b(str, null), 3, null);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C20881o0.m98020d(this.f72663a, null, 1, null);
        m69587i();
        VelocityTracker velocityTracker = this.f72676n;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
        this.f72676n = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        if (this.f72668f == 0 || this.f72669g == 0) {
            return;
        }
        float width = getWidth();
        float f10 = width - 48.0f;
        float height = getHeight() - 16.0f;
        canvas.save();
        this.f72685w.reset();
        this.f72685w.addRoundRect(24.0f, 8.0f, width - 24.0f, height + 8.0f, 12.0f, 12.0f, Path.Direction.CW);
        canvas.clipPath(this.f72685w);
        canvas.drawColor(Color.parseColor("#2A2A2A"));
        if (this.f72666d && this.f72667e > 0) {
            m69591m(canvas, f10, height, 8.0f);
        }
        canvas.restore();
        m69588j(canvas, 8.0f, height);
        m69589k(canvas, width, 8.0f, height);
        m69590l(canvas, width, 8.0f, height);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        m69586h();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    /* JADX WARN: Code duplicated, block: B:34:0x008a  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        VelocityTracker velocityTracker3;
        motionEvent.getClass();
        if (this.f72676n == null) {
            this.f72676n = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker4 = this.f72676n;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f72675m.forceFinished(true);
            this.f72677o = motionEvent.getX();
            this.f72678p = true;
            getParent().requestDisallowInterceptTouchEvent(true);
            InterfaceC16556a<C20221e0> interfaceC16556a = this.f72680r;
            if (interfaceC16556a != null) {
                interfaceC16556a.invoke();
            }
            return true;
        }
        float xVelocity = LlmConfig.TEMPERATURE_MIN;
        if (action == 1) {
            if (this.f72678p) {
                velocityTracker = this.f72676n;
                if (velocityTracker != null) {
                    velocityTracker.computeCurrentVelocity(1000);
                }
                velocityTracker2 = this.f72676n;
                if (velocityTracker2 != null) {
                    xVelocity = velocityTracker2.getXVelocity();
                }
                if (Math.abs(xVelocity) > 500.0f) {
                    this.f72675m.fling((int) this.f72672j, 0, -((int) xVelocity), 0, 0, (int) this.f72673k, 0, 0);
                    postInvalidateOnAnimation();
                }
                this.f72678p = false;
                getParent().requestDisallowInterceptTouchEvent(false);
                velocityTracker3 = this.f72676n;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                }
                this.f72676n = null;
                return true;
            }
        } else if (action != 2) {
            if (action == 3) {
                if (this.f72678p) {
                    velocityTracker = this.f72676n;
                    if (velocityTracker != null) {
                        velocityTracker.computeCurrentVelocity(1000);
                    }
                    velocityTracker2 = this.f72676n;
                    if (velocityTracker2 != null) {
                        xVelocity = velocityTracker2.getXVelocity();
                    }
                    if (Math.abs(xVelocity) > 500.0f) {
                        this.f72675m.fling((int) this.f72672j, 0, -((int) xVelocity), 0, 0, (int) this.f72673k, 0, 0);
                        postInvalidateOnAnimation();
                    }
                    this.f72678p = false;
                    getParent().requestDisallowInterceptTouchEvent(false);
                    velocityTracker3 = this.f72676n;
                    if (velocityTracker3 != null) {
                        velocityTracker3.recycle();
                    }
                    this.f72676n = null;
                    return true;
                }
            }
        } else if (this.f72678p) {
            this.f72672j = C18912h.m91899k(this.f72672j + (this.f72677o - motionEvent.getX()), LlmConfig.TEMPERATURE_MIN, this.f72673k);
            this.f72677o = motionEvent.getX();
            m69595q();
            invalidate();
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: p */
    public final Bitmap m69594p(Bitmap bitmap, int i10) {
        if (bitmap.getHeight() <= i10) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, C18912h.m91892d((int) (bitmap.getWidth() * (i10 / bitmap.getHeight())), 1), i10, false);
        bitmapCreateScaledBitmap.getClass();
        if (!C15526s.m79938b(bitmapCreateScaledBitmap, bitmap)) {
            bitmap.recycle();
        }
        return bitmapCreateScaledBitmap;
    }

    /* JADX INFO: renamed from: q */
    public final void m69595q() {
        long j10 = this.f72668f;
        if (j10 != 0) {
            long j11 = this.f72669g;
            if (j11 == 0) {
                return;
            }
            float f10 = this.f72673k;
            float f11 = LlmConfig.TEMPERATURE_MIN;
            if (f10 > LlmConfig.TEMPERATURE_MIN) {
                f11 = this.f72672j / f10;
            }
            long j12 = j10 - j11;
            long jM91901m = C18912h.m91901m(C17519b.m85533d(f11 * j12), 0L, C18912h.m91893e(j12, 0L));
            this.f72670h = jM91901m;
            this.f72671i = C18912h.m91897i(jM91901m + this.f72669g, this.f72668f);
            InterfaceC16571p<? super Long, ? super Long, C20221e0> interfaceC16571p = this.f72679q;
            if (interfaceC16571p != null) {
                interfaceC16571p.invoke(Long.valueOf(this.f72670h), Long.valueOf(this.f72671i));
            }
        }
    }

    public final void setOnScrollStartListener(InterfaceC16556a<C20221e0> interfaceC16556a) {
        this.f72680r = interfaceC16556a;
    }

    public final void setOnTimeRangeChangedListener(InterfaceC16571p<? super Long, ? super Long, C20221e0> interfaceC16571p) {
        this.f72679q = interfaceC16571p;
    }

    public final void setTargetDuration(long j10) {
        C15836a.f84054a.m80962q("VideoTimelineView").mo80953a("setTargetDuration: " + j10 + "ms", new Object[0]);
        this.f72669g = j10;
        if (this.f72668f > 0) {
            m69586h();
            this.f72670h = 0L;
            this.f72671i = C18912h.m91897i(this.f72669g, this.f72668f);
            this.f72672j = LlmConfig.TEMPERATURE_MIN;
            invalidate();
            InterfaceC16571p<? super Long, ? super Long, C20221e0> interfaceC16571p = this.f72679q;
            if (interfaceC16571p != null) {
                interfaceC16571p.invoke(Long.valueOf(this.f72670h), Long.valueOf(this.f72671i));
            }
            String str = this.f72664b;
            if (str != null) {
                m69593o(str);
            }
        }
    }

    public final void setTotalDuration(long j10) {
        C15836a.f84054a.m80962q("VideoTimelineView").mo80953a("setTotalDuration: " + j10 + "ms", new Object[0]);
        this.f72668f = j10;
        if (this.f72669g > 0) {
            m69586h();
            this.f72670h = 0L;
            this.f72671i = C18912h.m91897i(this.f72669g, j10);
            this.f72672j = LlmConfig.TEMPERATURE_MIN;
            invalidate();
            InterfaceC16571p<? super Long, ? super Long, C20221e0> interfaceC16571p = this.f72679q;
            if (interfaceC16571p != null) {
                interfaceC16571p.invoke(Long.valueOf(this.f72670h), Long.valueOf(this.f72671i));
            }
        }
    }

    public final void setVideoPath(String str) {
        str.getClass();
        C15836a.f84054a.m80962q("VideoTimelineView").mo80953a("setVideoPath: " + str, new Object[0]);
        this.f72664b = str;
        if (this.f72669g <= 0 || this.f72668f <= 0) {
            return;
        }
        m69593o(str);
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.video.edit.widget.VideoTimelineView$a */
    public static final class C12866a {
        public /* synthetic */ C12866a(C15509j c15509j) {
            this();
        }

        public C12866a() {
        }
    }

    public /* synthetic */ VideoTimelineView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoTimelineView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }
}
