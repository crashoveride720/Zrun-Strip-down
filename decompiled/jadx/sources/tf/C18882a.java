package tf;

import ag.C0218l;
import ag.C0219m;
import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.zijun.voicelib.llm.LlmConfig;
import p447l1.C15608c;
import p579qf.C17664d;

/* JADX INFO: renamed from: tf.a */
/* JADX INFO: loaded from: classes4.dex */
public class C18882a extends Drawable {

    /* JADX INFO: renamed from: b */
    public final Paint f95983b;

    /* JADX INFO: renamed from: h */
    public float f95989h;

    /* JADX INFO: renamed from: i */
    public int f95990i;

    /* JADX INFO: renamed from: j */
    public int f95991j;

    /* JADX INFO: renamed from: k */
    public int f95992k;

    /* JADX INFO: renamed from: l */
    public int f95993l;

    /* JADX INFO: renamed from: m */
    public int f95994m;

    /* JADX INFO: renamed from: o */
    public C0218l f95996o;

    /* JADX INFO: renamed from: p */
    public ColorStateList f95997p;

    /* JADX INFO: renamed from: a */
    public final C0219m f95982a = C0219m.m1066k();

    /* JADX INFO: renamed from: c */
    public final Path f95984c = new Path();

    /* JADX INFO: renamed from: d */
    public final Rect f95985d = new Rect();

    /* JADX INFO: renamed from: e */
    public final RectF f95986e = new RectF();

    /* JADX INFO: renamed from: f */
    public final RectF f95987f = new RectF();

    /* JADX INFO: renamed from: g */
    public final b f95988g = new b();

    /* JADX INFO: renamed from: n */
    public boolean f95995n = true;

    /* JADX INFO: renamed from: tf.a$b */
    public class b extends Drawable.ConstantState {
        public b() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return C18882a.this;
        }
    }

    public C18882a(C0218l c0218l) {
        this.f95996o = c0218l;
        Paint paint = new Paint(1);
        this.f95983b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    /* JADX INFO: renamed from: a */
    public final Shader m91791a() {
        Rect rect = this.f95985d;
        copyBounds(rect);
        float fHeight = this.f95989h / rect.height();
        return new LinearGradient(LlmConfig.TEMPERATURE_MIN, rect.top, LlmConfig.TEMPERATURE_MIN, rect.bottom, new int[]{C15608c.m80126g(this.f95990i, this.f95994m), C15608c.m80126g(this.f95991j, this.f95994m), C15608c.m80126g(C15608c.m80130k(this.f95991j, 0), this.f95994m), C15608c.m80126g(C15608c.m80130k(this.f95993l, 0), this.f95994m), C15608c.m80126g(this.f95993l, this.f95994m), C15608c.m80126g(this.f95992k, this.f95994m)}, new float[]{LlmConfig.TEMPERATURE_MIN, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP);
    }

    /* JADX INFO: renamed from: b */
    public RectF m91792b() {
        this.f95987f.set(getBounds());
        return this.f95987f;
    }

    /* JADX INFO: renamed from: c */
    public void m91793c(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f95994m = colorStateList.getColorForState(getState(), this.f95994m);
        }
        this.f95997p = colorStateList;
        this.f95995n = true;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: d */
    public void m91794d(float f10) {
        if (this.f95989h != f10) {
            this.f95989h = f10;
            this.f95983b.setStrokeWidth(f10 * 1.3333f);
            this.f95995n = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f95995n) {
            this.f95983b.setShader(m91791a());
            this.f95995n = false;
        }
        float strokeWidth = this.f95983b.getStrokeWidth() / 2.0f;
        copyBounds(this.f95985d);
        this.f95986e.set(this.f95985d);
        float fMin = Math.min(this.f95996o.m1026r().mo926a(m91792b()), this.f95986e.width() / 2.0f);
        if (this.f95996o.m1029u(m91792b())) {
            this.f95986e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f95986e, fMin, fMin, this.f95983b);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m91795e(int i10, int i11, int i12, int i13) {
        this.f95990i = i10;
        this.f95991j = i11;
        this.f95992k = i12;
        this.f95993l = i13;
    }

    /* JADX INFO: renamed from: f */
    public void m91796f(C0218l c0218l) {
        this.f95996o = c0218l;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f95988g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f95989h > LlmConfig.TEMPERATURE_MIN ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f95996o.m1029u(m91792b())) {
            outline.setRoundRect(getBounds(), this.f95996o.m1026r().mo926a(m91792b()));
        } else {
            copyBounds(this.f95985d);
            this.f95986e.set(this.f95985d);
            this.f95982a.m1071e(this.f95996o, 1.0f, this.f95986e, this.f95984c);
            C17664d.m86217j(outline, this.f95984c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        if (!this.f95996o.m1029u(m91792b())) {
            return true;
        }
        int iRound = Math.round(this.f95989h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f95997p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f95995n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f95997p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f95994m)) != this.f95994m) {
            this.f95995n = true;
            this.f95994m = colorForState;
        }
        if (this.f95995n) {
            invalidateSelf();
        }
        return this.f95995n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f95983b.setAlpha(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f95983b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
