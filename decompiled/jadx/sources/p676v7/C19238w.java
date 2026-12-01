package p676v7;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.zijun.voicelib.llm.LlmConfig;
import p408j7.C14778a;
import p447l1.C15614i;
import p447l1.EnumC15606a;
import p614rp.C18248r0;

/* JADX INFO: renamed from: v7.w */
/* JADX INFO: loaded from: classes.dex */
public class C19238w {

    /* JADX INFO: renamed from: B */
    public static final Matrix f97172B = new Matrix();

    /* JADX INFO: renamed from: A */
    public C19217b f97173A;

    /* JADX INFO: renamed from: a */
    public Canvas f97174a;

    /* JADX INFO: renamed from: b */
    public a f97175b;

    /* JADX INFO: renamed from: c */
    public b f97176c;

    /* JADX INFO: renamed from: d */
    public RectF f97177d;

    /* JADX INFO: renamed from: e */
    public RectF f97178e;

    /* JADX INFO: renamed from: f */
    public Rect f97179f;

    /* JADX INFO: renamed from: g */
    public RectF f97180g;

    /* JADX INFO: renamed from: h */
    public RectF f97181h;

    /* JADX INFO: renamed from: i */
    public Rect f97182i;

    /* JADX INFO: renamed from: j */
    public RectF f97183j;

    /* JADX INFO: renamed from: k */
    public Paint f97184k;

    /* JADX INFO: renamed from: l */
    public Bitmap f97185l;

    /* JADX INFO: renamed from: m */
    public Canvas f97186m;

    /* JADX INFO: renamed from: n */
    public Rect f97187n;

    /* JADX INFO: renamed from: o */
    public C14778a f97188o;

    /* JADX INFO: renamed from: p */
    public Matrix f97189p;

    /* JADX INFO: renamed from: q */
    public float[] f97190q;

    /* JADX INFO: renamed from: r */
    public Bitmap f97191r;

    /* JADX INFO: renamed from: s */
    public Bitmap f97192s;

    /* JADX INFO: renamed from: t */
    public Canvas f97193t;

    /* JADX INFO: renamed from: u */
    public Canvas f97194u;

    /* JADX INFO: renamed from: v */
    public C14778a f97195v;

    /* JADX INFO: renamed from: w */
    public BlurMaskFilter f97196w;

    /* JADX INFO: renamed from: x */
    public float f97197x = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: y */
    public RenderNode f97198y;

    /* JADX INFO: renamed from: z */
    public RenderNode f97199z;

    /* JADX INFO: renamed from: v7.w$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f97200a;

        /* JADX INFO: renamed from: b */
        public EnumC15606a f97201b;

        /* JADX INFO: renamed from: c */
        public ColorFilter f97202c;

        /* JADX INFO: renamed from: d */
        public C19217b f97203d;

        public a() {
            m92865f();
        }

        /* JADX INFO: renamed from: a */
        public boolean m92860a() {
            EnumC15606a enumC15606a = this.f97201b;
            return (enumC15606a == null || enumC15606a == EnumC15606a.SRC_OVER) ? false : true;
        }

        /* JADX INFO: renamed from: b */
        public boolean m92861b() {
            return this.f97202c != null;
        }

        /* JADX INFO: renamed from: c */
        public boolean m92862c() {
            return this.f97203d != null;
        }

        /* JADX INFO: renamed from: d */
        public boolean m92863d() {
            return (m92864e() || m92860a() || m92862c() || m92861b()) ? false : true;
        }

        /* JADX INFO: renamed from: e */
        public boolean m92864e() {
            return this.f97200a < 255;
        }

        /* JADX INFO: renamed from: f */
        public void m92865f() {
            this.f97200a = 255;
            this.f97201b = null;
            this.f97202c = null;
            this.f97203d = null;
        }
    }

    /* JADX INFO: renamed from: v7.w$b */
    public enum b {
        DIRECT,
        SAVE_LAYER,
        BITMAP,
        RENDER_NODE
    }

    /* JADX INFO: renamed from: a */
    public final Bitmap m92851a(RectF rectF, Bitmap.Config config) {
        return Bitmap.createBitmap(Math.max((int) Math.ceil(((double) rectF.width()) * 1.05d), 1), Math.max((int) Math.ceil(((double) rectF.height()) * 1.05d), 1), config);
    }

    /* JADX INFO: renamed from: b */
    public final RectF m92852b(RectF rectF, C19217b c19217b) {
        if (this.f97178e == null) {
            this.f97178e = new RectF();
        }
        if (this.f97180g == null) {
            this.f97180g = new RectF();
        }
        this.f97178e.set(rectF);
        this.f97178e.offsetTo(rectF.left + c19217b.m92786f(), rectF.top + c19217b.m92787g());
        this.f97178e.inset(-c19217b.m92788h(), -c19217b.m92788h());
        this.f97180g.set(rectF);
        this.f97178e.union(this.f97180g);
        return this.f97178e;
    }

    /* JADX INFO: renamed from: c */
    public final b m92853c(Canvas canvas, a aVar) {
        if (aVar.m92863d()) {
            return b.DIRECT;
        }
        if (!aVar.m92862c()) {
            return b.SAVE_LAYER;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 29 || !canvas.isHardwareAccelerated()) {
            return b.BITMAP;
        }
        return i10 <= 31 ? b.BITMAP : b.RENDER_NODE;
    }

    /* JADX INFO: renamed from: d */
    public final void m92854d(Bitmap bitmap) {
        bitmap.recycle();
    }

    /* JADX INFO: renamed from: e */
    public void m92855e() {
        if (this.f97174a == null || this.f97175b == null || this.f97190q == null || this.f97177d == null) {
            C18248r0.m88772a("OffscreenBitmap: finish() call without matching start()");
            return;
        }
        int iOrdinal = this.f97176c.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            this.f97174a.restore();
        } else if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                if (this.f97198y == null) {
                    C18248r0.m88772a("RenderNode is not ready; should've been initialized at start() time");
                    return;
                }
                if (Build.VERSION.SDK_INT < 29) {
                    C18248r0.m88772a("RenderNode not supported but we chose it as render strategy");
                    return;
                }
                this.f97174a.save();
                Canvas canvas = this.f97174a;
                float[] fArr = this.f97190q;
                canvas.scale(1.0f / fArr[0], 1.0f / fArr[4]);
                this.f97198y.endRecording();
                if (this.f97175b.m92862c()) {
                    m92858h(this.f97174a, this.f97175b.f97203d);
                }
                this.f97174a.drawRenderNode(this.f97198y);
                this.f97174a.restore();
            }
        } else {
            if (this.f97185l == null) {
                C18248r0.m88772a("Bitmap is not ready; should've been initialized at start() time");
                return;
            }
            if (this.f97175b.m92862c()) {
                m92857g(this.f97174a, this.f97175b.f97203d);
            }
            if (this.f97187n == null) {
                this.f97187n = new Rect();
            }
            this.f97187n.set(0, 0, (int) (this.f97177d.width() * this.f97190q[0]), (int) (this.f97177d.height() * this.f97190q[4]));
            this.f97174a.drawBitmap(this.f97185l, this.f97187n, this.f97177d, this.f97184k);
        }
        this.f97174a = null;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m92856f(Bitmap bitmap, RectF rectF) {
        return bitmap == null || rectF.width() >= ((float) bitmap.getWidth()) || rectF.height() >= ((float) bitmap.getHeight()) || rectF.width() < ((float) bitmap.getWidth()) * 0.75f || rectF.height() < ((float) bitmap.getHeight()) * 0.75f;
    }

    /* JADX INFO: renamed from: g */
    public final void m92857g(Canvas canvas, C19217b c19217b) {
        C14778a c14778a;
        RectF rectF = this.f97177d;
        if (rectF == null || this.f97185l == null) {
            C18248r0.m88772a("Cannot render to bitmap outside a start()/finish() block");
            return;
        }
        RectF rectFM92852b = m92852b(rectF, c19217b);
        if (this.f97179f == null) {
            this.f97179f = new Rect();
        }
        this.f97179f.set((int) Math.floor(rectFM92852b.left), (int) Math.floor(rectFM92852b.top), (int) Math.ceil(rectFM92852b.right), (int) Math.ceil(rectFM92852b.bottom));
        float[] fArr = this.f97190q;
        float f10 = fArr != null ? fArr[0] : 1.0f;
        float f11 = fArr != null ? fArr[4] : 1.0f;
        if (this.f97181h == null) {
            this.f97181h = new RectF();
        }
        this.f97181h.set(rectFM92852b.left * f10, rectFM92852b.top * f11, rectFM92852b.right * f10, rectFM92852b.bottom * f11);
        if (this.f97182i == null) {
            this.f97182i = new Rect();
        }
        this.f97182i.set(0, 0, Math.round(this.f97181h.width()), Math.round(this.f97181h.height()));
        if (m92856f(this.f97191r, this.f97181h)) {
            Bitmap bitmap = this.f97191r;
            if (bitmap != null) {
                m92854d(bitmap);
            }
            Bitmap bitmap2 = this.f97192s;
            if (bitmap2 != null) {
                m92854d(bitmap2);
            }
            this.f97191r = m92851a(this.f97181h, Bitmap.Config.ARGB_8888);
            this.f97192s = m92851a(this.f97181h, Bitmap.Config.ALPHA_8);
            this.f97193t = new Canvas(this.f97191r);
            this.f97194u = new Canvas(this.f97192s);
        } else {
            Canvas canvas2 = this.f97193t;
            if (canvas2 == null || this.f97194u == null || (c14778a = this.f97188o) == null) {
                C18248r0.m88772a("If needNewBitmap() returns true, we should have a canvas and bitmap ready");
                return;
            } else {
                canvas2.drawRect(this.f97182i, c14778a);
                this.f97194u.drawRect(this.f97182i, this.f97188o);
            }
        }
        if (this.f97192s == null) {
            C18248r0.m88772a("Expected to have allocated a shadow mask bitmap");
            return;
        }
        if (this.f97195v == null) {
            this.f97195v = new C14778a(1);
        }
        RectF rectF2 = this.f97177d;
        this.f97194u.drawBitmap(this.f97185l, Math.round((rectF2.left - rectFM92852b.left) * f10), Math.round((rectF2.top - rectFM92852b.top) * f11), (Paint) null);
        if (this.f97196w == null || this.f97197x != c19217b.m92788h()) {
            float fM92788h = (c19217b.m92788h() * (f10 + f11)) / 2.0f;
            if (fM92788h > LlmConfig.TEMPERATURE_MIN) {
                this.f97196w = new BlurMaskFilter(fM92788h, BlurMaskFilter.Blur.NORMAL);
            } else {
                this.f97196w = null;
            }
            this.f97197x = c19217b.m92788h();
        }
        this.f97195v.setColor(c19217b.m92785e());
        float fM92788h2 = c19217b.m92788h();
        C14778a c14778a2 = this.f97195v;
        if (fM92788h2 > LlmConfig.TEMPERATURE_MIN) {
            c14778a2.setMaskFilter(this.f97196w);
        } else {
            c14778a2.setMaskFilter(null);
        }
        this.f97195v.setFilterBitmap(true);
        this.f97193t.drawBitmap(this.f97192s, Math.round(c19217b.m92786f() * f10), Math.round(c19217b.m92787g() * f11), this.f97195v);
        canvas.drawBitmap(this.f97191r, this.f97182i, this.f97179f, this.f97184k);
    }

    /* JADX INFO: renamed from: h */
    public final void m92858h(Canvas canvas, C19217b c19217b) {
        if (this.f97198y == null || this.f97199z == null) {
            C18248r0.m88772a("Cannot render to render node outside a start()/finish() block");
            return;
        }
        if (Build.VERSION.SDK_INT < 31) {
            C3552j.m15396a("RenderEffect is not supported on API level <31");
            return;
        }
        float[] fArr = this.f97190q;
        float f10 = fArr != null ? fArr[0] : 1.0f;
        float f11 = fArr != null ? fArr[4] : 1.0f;
        C19217b c19217b2 = this.f97173A;
        if (c19217b2 == null || !c19217b.m92790j(c19217b2)) {
            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new PorterDuffColorFilter(c19217b.m92785e(), PorterDuff.Mode.SRC_IN));
            if (c19217b.m92788h() > LlmConfig.TEMPERATURE_MIN) {
                float fM92788h = (c19217b.m92788h() * (f10 + f11)) / 2.0f;
                renderEffectCreateColorFilterEffect = RenderEffect.createBlurEffect(fM92788h, fM92788h, renderEffectCreateColorFilterEffect, Shader.TileMode.CLAMP);
            }
            this.f97199z.setRenderEffect(renderEffectCreateColorFilterEffect);
            this.f97173A = c19217b;
        }
        RectF rectFM92852b = m92852b(this.f97177d, c19217b);
        RectF rectF = new RectF(rectFM92852b.left * f10, rectFM92852b.top * f11, rectFM92852b.right * f10, rectFM92852b.bottom * f11);
        this.f97199z.setPosition(0, 0, (int) rectF.width(), (int) rectF.height());
        RecordingCanvas recordingCanvasBeginRecording = this.f97199z.beginRecording((int) rectF.width(), (int) rectF.height());
        recordingCanvasBeginRecording.translate((-rectF.left) + (c19217b.m92786f() * f10), (-rectF.top) + (c19217b.m92787g() * f11));
        recordingCanvasBeginRecording.drawRenderNode(this.f97198y);
        this.f97199z.endRecording();
        canvas.save();
        canvas.translate(rectF.left, rectF.top);
        canvas.drawRenderNode(this.f97199z);
        canvas.restore();
    }

    /* JADX INFO: renamed from: i */
    public Canvas m92859i(Canvas canvas, RectF rectF, a aVar) {
        if (this.f97174a != null) {
            C18248r0.m88772a("Cannot nest start() calls on a single OffscreenBitmap - call finish() first");
            return null;
        }
        if (this.f97190q == null) {
            this.f97190q = new float[9];
        }
        if (this.f97189p == null) {
            this.f97189p = new Matrix();
        }
        canvas.getMatrix(this.f97189p);
        this.f97189p.getValues(this.f97190q);
        float[] fArr = this.f97190q;
        float f10 = fArr[0];
        float f11 = fArr[4];
        if (this.f97183j == null) {
            this.f97183j = new RectF();
        }
        this.f97183j.set(rectF.left * f10, rectF.top * f11, rectF.right * f10, rectF.bottom * f11);
        this.f97174a = canvas;
        this.f97175b = aVar;
        this.f97176c = m92853c(canvas, aVar);
        if (this.f97177d == null) {
            this.f97177d = new RectF();
        }
        this.f97177d.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        if (this.f97184k == null) {
            this.f97184k = new C14778a();
        }
        this.f97184k.reset();
        int iOrdinal = this.f97176c.ordinal();
        if (iOrdinal == 0) {
            canvas.save();
            return canvas;
        }
        if (iOrdinal == 1) {
            this.f97184k.setAlpha(aVar.f97200a);
            this.f97184k.setColorFilter(aVar.f97202c);
            if (aVar.m92860a()) {
                C15614i.m80142b(this.f97184k, aVar.f97201b);
            }
            C19239x.m92880n(canvas, rectF, this.f97184k);
            return canvas;
        }
        if (iOrdinal == 2) {
            if (this.f97188o == null) {
                C14778a c14778a = new C14778a();
                this.f97188o = c14778a;
                c14778a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            if (m92856f(this.f97185l, this.f97183j)) {
                Bitmap bitmap = this.f97185l;
                if (bitmap != null) {
                    m92854d(bitmap);
                }
                this.f97185l = m92851a(this.f97183j, Bitmap.Config.ARGB_8888);
                this.f97186m = new Canvas(this.f97185l);
            } else {
                Canvas canvas2 = this.f97186m;
                if (canvas2 == null) {
                    C18248r0.m88772a("If needNewBitmap() returns true, we should have a canvas ready");
                    return null;
                }
                canvas2.setMatrix(f97172B);
                this.f97186m.drawRect(-1.0f, -1.0f, this.f97183j.width() + 1.0f, this.f97183j.height() + 1.0f, this.f97188o);
            }
            C15614i.m80142b(this.f97184k, aVar.f97201b);
            this.f97184k.setColorFilter(aVar.f97202c);
            this.f97184k.setAlpha(aVar.f97200a);
            Canvas canvas3 = this.f97186m;
            canvas3.scale(f10, f11);
            canvas3.translate(-rectF.left, -rectF.top);
            return canvas3;
        }
        if (iOrdinal != 3) {
            C3552j.m15396a("Invalid render strategy for OffscreenLayer");
            return null;
        }
        if (Build.VERSION.SDK_INT < 29) {
            C18248r0.m88772a("RenderNode not supported but we chose it as render strategy");
            return null;
        }
        if (this.f97198y == null) {
            this.f97198y = C19235t.m92848a("OffscreenLayer.main");
        }
        if (aVar.m92862c() && this.f97199z == null) {
            this.f97199z = C19235t.m92848a("OffscreenLayer.shadow");
            this.f97173A = null;
        }
        if (aVar.m92860a() || aVar.m92861b()) {
            if (this.f97184k == null) {
                this.f97184k = new C14778a();
            }
            this.f97184k.reset();
            C15614i.m80142b(this.f97184k, aVar.f97201b);
            this.f97184k.setColorFilter(aVar.f97202c);
            this.f97198y.setUseCompositingLayer(true, this.f97184k);
            if (aVar.m92862c()) {
                RenderNode renderNode = this.f97199z;
                if (renderNode == null) {
                    C18248r0.m88772a("Must initialize shadowRenderNode when we have shadow");
                    return null;
                }
                renderNode.setUseCompositingLayer(true, this.f97184k);
            }
        }
        this.f97198y.setAlpha(aVar.f97200a / 255.0f);
        if (aVar.m92862c()) {
            RenderNode renderNode2 = this.f97199z;
            if (renderNode2 == null) {
                C18248r0.m88772a("Must initialize shadowRenderNode when we have shadow");
                return null;
            }
            renderNode2.setAlpha(aVar.f97200a / 255.0f);
        }
        this.f97198y.setHasOverlappingRendering(true);
        RenderNode renderNode3 = this.f97198y;
        RectF rectF2 = this.f97183j;
        renderNode3.setPosition((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
        RecordingCanvas recordingCanvasBeginRecording = this.f97198y.beginRecording((int) this.f97183j.width(), (int) this.f97183j.height());
        recordingCanvasBeginRecording.setMatrix(f97172B);
        recordingCanvasBeginRecording.scale(f10, f11);
        recordingCanvasBeginRecording.translate(-rectF.left, -rectF.top);
        return recordingCanvasBeginRecording;
    }
}
