package p414jd;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import com.zijun.voicelib.llm.LlmConfig;
import p456ld.C15678a;
import p456ld.C15703m0;
import p456ld.C15710s;
import p755yc.C20609b;

/* JADX INFO: renamed from: jd.f0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14850f0 {

    /* JADX INFO: renamed from: A */
    public int f80949A;

    /* JADX INFO: renamed from: B */
    public int f80950B;

    /* JADX INFO: renamed from: C */
    public int f80951C;

    /* JADX INFO: renamed from: D */
    public int f80952D;

    /* JADX INFO: renamed from: E */
    public StaticLayout f80953E;

    /* JADX INFO: renamed from: F */
    public StaticLayout f80954F;

    /* JADX INFO: renamed from: G */
    public int f80955G;

    /* JADX INFO: renamed from: H */
    public int f80956H;

    /* JADX INFO: renamed from: I */
    public int f80957I;

    /* JADX INFO: renamed from: J */
    public Rect f80958J;

    /* JADX INFO: renamed from: a */
    public final float f80959a;

    /* JADX INFO: renamed from: b */
    public final float f80960b;

    /* JADX INFO: renamed from: c */
    public final float f80961c;

    /* JADX INFO: renamed from: d */
    public final float f80962d;

    /* JADX INFO: renamed from: e */
    public final float f80963e;

    /* JADX INFO: renamed from: f */
    public final TextPaint f80964f;

    /* JADX INFO: renamed from: g */
    public final Paint f80965g;

    /* JADX INFO: renamed from: h */
    public final Paint f80966h;

    /* JADX INFO: renamed from: i */
    public CharSequence f80967i;

    /* JADX INFO: renamed from: j */
    public Layout.Alignment f80968j;

    /* JADX INFO: renamed from: k */
    public Bitmap f80969k;

    /* JADX INFO: renamed from: l */
    public float f80970l;

    /* JADX INFO: renamed from: m */
    public int f80971m;

    /* JADX INFO: renamed from: n */
    public int f80972n;

    /* JADX INFO: renamed from: o */
    public float f80973o;

    /* JADX INFO: renamed from: p */
    public int f80974p;

    /* JADX INFO: renamed from: q */
    public float f80975q;

    /* JADX INFO: renamed from: r */
    public float f80976r;

    /* JADX INFO: renamed from: s */
    public int f80977s;

    /* JADX INFO: renamed from: t */
    public int f80978t;

    /* JADX INFO: renamed from: u */
    public int f80979u;

    /* JADX INFO: renamed from: v */
    public int f80980v;

    /* JADX INFO: renamed from: w */
    public int f80981w;

    /* JADX INFO: renamed from: x */
    public float f80982x;

    /* JADX INFO: renamed from: y */
    public float f80983y;

    /* JADX INFO: renamed from: z */
    public float f80984z;

    public C14850f0(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f80963e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f80962d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f80959a = fRound;
        this.f80960b = fRound;
        this.f80961c = fRound;
        TextPaint textPaint = new TextPaint();
        this.f80964f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f80965g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f80966h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m77160a(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence != charSequence2) {
            return charSequence != null && charSequence.equals(charSequence2);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m77161b(C20609b c20609b, C14841b c14841b, float f10, float f11, float f12, Canvas canvas, int i10, int i11, int i12, int i13) {
        int i14;
        boolean z10 = c20609b.f101393d == null;
        if (!z10) {
            i14 = -16777216;
        } else if (TextUtils.isEmpty(c20609b.f101390a)) {
            return;
        } else {
            i14 = c20609b.f101401l ? c20609b.f101402m : c14841b.f80898c;
        }
        if (m77160a(this.f80967i, c20609b.f101390a) && C15703m0.m80620c(this.f80968j, c20609b.f101391b) && this.f80969k == c20609b.f101393d && this.f80970l == c20609b.f101394e && this.f80971m == c20609b.f101395f && C15703m0.m80620c(Integer.valueOf(this.f80972n), Integer.valueOf(c20609b.f101396g)) && this.f80973o == c20609b.f101397h && C15703m0.m80620c(Integer.valueOf(this.f80974p), Integer.valueOf(c20609b.f101398i)) && this.f80975q == c20609b.f101399j && this.f80976r == c20609b.f101400k && this.f80977s == c14841b.f80896a && this.f80978t == c14841b.f80897b && this.f80979u == i14 && this.f80981w == c14841b.f80899d && this.f80980v == c14841b.f80900e && C15703m0.m80620c(this.f80964f.getTypeface(), c14841b.f80901f) && this.f80982x == f10 && this.f80983y == f11 && this.f80984z == f12 && this.f80949A == i10 && this.f80950B == i11 && this.f80951C == i12 && this.f80952D == i13) {
            m77163d(canvas, z10);
            return;
        }
        this.f80967i = c20609b.f101390a;
        this.f80968j = c20609b.f101391b;
        this.f80969k = c20609b.f101393d;
        this.f80970l = c20609b.f101394e;
        this.f80971m = c20609b.f101395f;
        this.f80972n = c20609b.f101396g;
        this.f80973o = c20609b.f101397h;
        this.f80974p = c20609b.f101398i;
        this.f80975q = c20609b.f101399j;
        this.f80976r = c20609b.f101400k;
        this.f80977s = c14841b.f80896a;
        this.f80978t = c14841b.f80897b;
        this.f80979u = i14;
        this.f80981w = c14841b.f80899d;
        this.f80980v = c14841b.f80900e;
        this.f80964f.setTypeface(c14841b.f80901f);
        this.f80982x = f10;
        this.f80983y = f11;
        this.f80984z = f12;
        this.f80949A = i10;
        this.f80950B = i11;
        this.f80951C = i12;
        this.f80952D = i13;
        if (z10) {
            C15678a.m80393e(this.f80967i);
            m77166g();
        } else {
            C15678a.m80393e(this.f80969k);
            m77165f();
        }
        m77163d(canvas, z10);
    }

    /* JADX INFO: renamed from: c */
    public final void m77162c(Canvas canvas) {
        canvas.drawBitmap(this.f80969k, (Rect) null, this.f80958J, this.f80966h);
    }

    /* JADX INFO: renamed from: d */
    public final void m77163d(Canvas canvas, boolean z10) {
        if (z10) {
            m77164e(canvas);
            return;
        }
        C15678a.m80393e(this.f80958J);
        C15678a.m80393e(this.f80969k);
        m77162c(canvas);
    }

    /* JADX INFO: renamed from: e */
    public final void m77164e(Canvas canvas) {
        Canvas canvas2;
        StaticLayout staticLayout = this.f80953E;
        StaticLayout staticLayout2 = this.f80954F;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.f80955G, this.f80956H);
        if (Color.alpha(this.f80979u) > 0) {
            this.f80965g.setColor(this.f80979u);
            canvas2 = canvas;
            canvas2.drawRect(-this.f80957I, LlmConfig.TEMPERATURE_MIN, staticLayout.getWidth() + this.f80957I, staticLayout.getHeight(), this.f80965g);
        } else {
            canvas2 = canvas;
        }
        int i10 = this.f80981w;
        if (i10 == 1) {
            this.f80964f.setStrokeJoin(Paint.Join.ROUND);
            this.f80964f.setStrokeWidth(this.f80959a);
            this.f80964f.setColor(this.f80980v);
            this.f80964f.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas2);
        } else if (i10 == 2) {
            TextPaint textPaint = this.f80964f;
            float f10 = this.f80960b;
            float f11 = this.f80961c;
            textPaint.setShadowLayer(f10, f11, f11, this.f80980v);
        } else if (i10 == 3 || i10 == 4) {
            boolean z10 = i10 == 3;
            int i11 = z10 ? -1 : this.f80980v;
            int i12 = z10 ? this.f80980v : -1;
            float f12 = this.f80960b / 2.0f;
            this.f80964f.setColor(this.f80977s);
            this.f80964f.setStyle(Paint.Style.FILL);
            float f13 = -f12;
            this.f80964f.setShadowLayer(this.f80960b, f13, f13, i11);
            staticLayout2.draw(canvas2);
            this.f80964f.setShadowLayer(this.f80960b, f12, f12, i12);
        }
        this.f80964f.setColor(this.f80977s);
        this.f80964f.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas2);
        this.f80964f.setShadowLayer(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0);
        canvas2.restoreToCount(iSave);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0056  */
    /* JADX WARN: Code duplicated, block: B:16:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    /* JADX INFO: renamed from: f */
    public final void m77165f() {
        float f10;
        int i10;
        float f11;
        Bitmap bitmap = this.f80969k;
        int i11 = this.f80951C;
        int i12 = this.f80949A;
        int i13 = this.f80952D;
        int i14 = this.f80950B;
        float f12 = i11 - i12;
        float f13 = i12 + (this.f80973o * f12);
        float f14 = i13 - i14;
        float f15 = i14 + (this.f80970l * f14);
        int iRound = Math.round(f12 * this.f80975q);
        float f16 = this.f80976r;
        int iRound2 = f16 != -3.4028235E38f ? Math.round(f14 * f16) : Math.round(iRound * (bitmap.getHeight() / bitmap.getWidth()));
        int i15 = this.f80974p;
        if (i15 != 2) {
            if (i15 == 1) {
                f10 = iRound / 2;
            }
            int iRound3 = Math.round(f13);
            i10 = this.f80972n;
            if (i10 == 2) {
                if (i10 == 1) {
                    f11 = iRound2 / 2;
                }
                int iRound4 = Math.round(f15);
                this.f80958J = new Rect(iRound3, iRound4, iRound + iRound3, iRound2 + iRound4);
            }
            f11 = iRound2;
            f15 -= f11;
            int iRound5 = Math.round(f15);
            this.f80958J = new Rect(iRound3, iRound5, iRound + iRound3, iRound2 + iRound5);
        }
        f10 = iRound;
        f13 -= f10;
        int iRound6 = Math.round(f13);
        i10 = this.f80972n;
        if (i10 == 2) {
            if (i10 == 1) {
                f11 = iRound2 / 2;
            }
            int iRound7 = Math.round(f15);
            this.f80958J = new Rect(iRound6, iRound7, iRound + iRound6, iRound2 + iRound7);
        }
        f11 = iRound2;
        f15 -= f11;
        int iRound8 = Math.round(f15);
        this.f80958J = new Rect(iRound6, iRound8, iRound + iRound6, iRound2 + iRound8);
    }

    /* JADX INFO: renamed from: g */
    public final void m77166g() {
        int iMax;
        int iMin;
        int iRound;
        CharSequence charSequence = this.f80967i;
        SpannableStringBuilder spannableStringBuilder = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(this.f80967i);
        int i10 = this.f80951C - this.f80949A;
        int i11 = this.f80952D - this.f80950B;
        this.f80964f.setTextSize(this.f80982x);
        int i12 = (int) ((this.f80982x * 0.125f) + 0.5f);
        int i13 = i12 * 2;
        int i14 = i10 - i13;
        float f10 = this.f80975q;
        float f11 = -3.4028235E38f;
        if (f10 != -3.4028235E38f) {
            i14 = (int) (i14 * f10);
        }
        int i15 = i14;
        String str = "SubtitlePainter";
        if (i15 <= 0) {
            C15710s.m80717i("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        if (this.f80983y > LlmConfig.TEMPERATURE_MIN) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) this.f80983y), 0, spannableStringBuilder.length(), 16711680);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        if (this.f80981w == 1) {
            ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ForegroundColorSpan.class);
            int length = foregroundColorSpanArr.length;
            int i16 = 0;
            while (i16 < length) {
                spannableStringBuilder2.removeSpan(foregroundColorSpanArr[i16]);
                i16++;
                f11 = f11;
            }
        }
        float f12 = f11;
        if (Color.alpha(this.f80978t) > 0) {
            int i17 = this.f80981w;
            if (i17 == 0 || i17 == 2) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f80978t), 0, spannableStringBuilder.length(), 16711680);
            } else {
                spannableStringBuilder2.setSpan(new BackgroundColorSpan(this.f80978t), 0, spannableStringBuilder2.length(), 16711680);
            }
        }
        Layout.Alignment alignment = this.f80968j;
        if (alignment == null) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        Layout.Alignment alignment2 = alignment;
        StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, this.f80964f, i15, alignment2, this.f80962d, this.f80963e, true);
        this.f80953E = staticLayout;
        int height = staticLayout.getHeight();
        int lineCount = this.f80953E.getLineCount();
        int iMax2 = 0;
        int i18 = 0;
        while (i18 < lineCount) {
            iMax2 = Math.max((int) Math.ceil(this.f80953E.getLineWidth(i18)), iMax2);
            i18++;
            str = str;
        }
        String str2 = str;
        if (this.f80975q == f12 || iMax2 >= i15) {
            i15 = iMax2;
        }
        int i19 = i15 + i13;
        float f13 = this.f80973o;
        if (f13 != f12) {
            int iRound2 = Math.round(i10 * f13);
            int i20 = this.f80949A;
            int i21 = iRound2 + i20;
            int i22 = this.f80974p;
            if (i22 == 1) {
                i21 = ((i21 * 2) - i19) / 2;
            } else if (i22 == 2) {
                i21 -= i19;
            }
            iMax = Math.max(i21, i20);
            iMin = Math.min(i19 + iMax, this.f80951C);
        } else {
            iMax = ((i10 - i19) / 2) + this.f80949A;
            iMin = iMax + i19;
        }
        int i23 = iMin - iMax;
        if (i23 <= 0) {
            C15710s.m80717i(str2, "Skipped drawing subtitle cue (invalid horizontal positioning)");
            return;
        }
        float f14 = this.f80970l;
        if (f14 != f12) {
            if (this.f80971m == 0) {
                iRound = Math.round(i11 * f14) + this.f80950B;
                int i24 = this.f80972n;
                if (i24 == 2) {
                    iRound -= height;
                } else if (i24 == 1) {
                    iRound = ((iRound * 2) - height) / 2;
                }
            } else {
                int lineBottom = this.f80953E.getLineBottom(0) - this.f80953E.getLineTop(0);
                float f15 = this.f80970l;
                if (f15 >= LlmConfig.TEMPERATURE_MIN) {
                    iRound = Math.round(f15 * lineBottom) + this.f80950B;
                } else {
                    iRound = Math.round((f15 + 1.0f) * lineBottom) + this.f80952D;
                    iRound -= height;
                }
            }
            int i25 = iRound + height;
            int i26 = this.f80952D;
            if (i25 > i26) {
                iRound = i26 - height;
            } else {
                int i27 = this.f80950B;
                if (iRound < i27) {
                    iRound = i27;
                }
            }
        } else {
            iRound = (this.f80952D - height) - ((int) (i11 * this.f80984z));
        }
        this.f80953E = new StaticLayout(spannableStringBuilder, this.f80964f, i23, alignment2, this.f80962d, this.f80963e, true);
        this.f80954F = new StaticLayout(spannableStringBuilder2, this.f80964f, i23, alignment2, this.f80962d, this.f80963e, true);
        this.f80955G = iMax;
        this.f80956H = iRound;
        this.f80957I = i12;
    }
}
