package p731xf;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import com.google.android.material.R$styleable;
import com.zijun.voicelib.llm.LlmConfig;
import p426k1.C15182h;

/* JADX INFO: renamed from: xf.d */
/* JADX INFO: loaded from: classes4.dex */
public class C20157d {

    /* JADX INFO: renamed from: a */
    public final ColorStateList f99776a;

    /* JADX INFO: renamed from: b */
    public final ColorStateList f99777b;

    /* JADX INFO: renamed from: c */
    public final ColorStateList f99778c;

    /* JADX INFO: renamed from: d */
    public final String f99779d;

    /* JADX INFO: renamed from: e */
    public final int f99780e;

    /* JADX INFO: renamed from: f */
    public final int f99781f;

    /* JADX INFO: renamed from: g */
    public final boolean f99782g;

    /* JADX INFO: renamed from: h */
    public final float f99783h;

    /* JADX INFO: renamed from: i */
    public final float f99784i;

    /* JADX INFO: renamed from: j */
    public final float f99785j;

    /* JADX INFO: renamed from: k */
    public final boolean f99786k;

    /* JADX INFO: renamed from: l */
    public final float f99787l;

    /* JADX INFO: renamed from: m */
    public ColorStateList f99788m;

    /* JADX INFO: renamed from: n */
    public float f99789n;

    /* JADX INFO: renamed from: o */
    public final int f99790o;

    /* JADX INFO: renamed from: p */
    public boolean f99791p = false;

    /* JADX INFO: renamed from: q */
    public Typeface f99792q;

    /* JADX INFO: renamed from: xf.d$a */
    public class a extends C15182h.e {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC20159f f99793a;

        public a(AbstractC20159f abstractC20159f) {
            this.f99793a = abstractC20159f;
        }

        @Override // p426k1.C15182h.e
        /* JADX INFO: renamed from: f */
        public void mo2829f(int i10) {
            C20157d.this.f99791p = true;
            this.f99793a.mo60142a(i10);
        }

        @Override // p426k1.C15182h.e
        /* JADX INFO: renamed from: g */
        public void mo2830g(Typeface typeface) {
            C20157d c20157d = C20157d.this;
            c20157d.f99792q = Typeface.create(typeface, c20157d.f99780e);
            C20157d.this.f99791p = true;
            this.f99793a.mo60143b(C20157d.this.f99792q, false);
        }
    }

    /* JADX INFO: renamed from: xf.d$b */
    public class b extends AbstractC20159f {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f99795a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ TextPaint f99796b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC20159f f99797c;

        public b(Context context, TextPaint textPaint, AbstractC20159f abstractC20159f) {
            this.f99795a = context;
            this.f99796b = textPaint;
            this.f99797c = abstractC20159f;
        }

        @Override // p731xf.AbstractC20159f
        /* JADX INFO: renamed from: a */
        public void mo60142a(int i10) {
            this.f99797c.mo60142a(i10);
        }

        @Override // p731xf.AbstractC20159f
        /* JADX INFO: renamed from: b */
        public void mo60143b(Typeface typeface, boolean z10) {
            C20157d.this.m95387p(this.f99795a, this.f99796b, typeface);
            this.f99797c.mo60143b(typeface, z10);
        }
    }

    public C20157d(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, R$styleable.TextAppearance);
        m95383l(typedArrayObtainStyledAttributes.getDimension(R$styleable.TextAppearance_android_textSize, LlmConfig.TEMPERATURE_MIN));
        m95382k(C20156c.m95361a(context, typedArrayObtainStyledAttributes, R$styleable.TextAppearance_android_textColor));
        this.f99776a = C20156c.m95361a(context, typedArrayObtainStyledAttributes, R$styleable.TextAppearance_android_textColorHint);
        this.f99777b = C20156c.m95361a(context, typedArrayObtainStyledAttributes, R$styleable.TextAppearance_android_textColorLink);
        this.f99780e = typedArrayObtainStyledAttributes.getInt(R$styleable.TextAppearance_android_textStyle, 0);
        this.f99781f = typedArrayObtainStyledAttributes.getInt(R$styleable.TextAppearance_android_typeface, 1);
        int iM95367g = C20156c.m95367g(typedArrayObtainStyledAttributes, R$styleable.TextAppearance_fontFamily, R$styleable.TextAppearance_android_fontFamily);
        this.f99790o = typedArrayObtainStyledAttributes.getResourceId(iM95367g, 0);
        this.f99779d = typedArrayObtainStyledAttributes.getString(iM95367g);
        this.f99782g = typedArrayObtainStyledAttributes.getBoolean(R$styleable.TextAppearance_textAllCaps, false);
        this.f99778c = C20156c.m95361a(context, typedArrayObtainStyledAttributes, R$styleable.TextAppearance_android_shadowColor);
        this.f99783h = typedArrayObtainStyledAttributes.getFloat(R$styleable.TextAppearance_android_shadowDx, LlmConfig.TEMPERATURE_MIN);
        this.f99784i = typedArrayObtainStyledAttributes.getFloat(R$styleable.TextAppearance_android_shadowDy, LlmConfig.TEMPERATURE_MIN);
        this.f99785j = typedArrayObtainStyledAttributes.getFloat(R$styleable.TextAppearance_android_shadowRadius, LlmConfig.TEMPERATURE_MIN);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i10, R$styleable.MaterialTextAppearance);
        this.f99786k = typedArrayObtainStyledAttributes2.hasValue(R$styleable.MaterialTextAppearance_android_letterSpacing);
        this.f99787l = typedArrayObtainStyledAttributes2.getFloat(R$styleable.MaterialTextAppearance_android_letterSpacing, LlmConfig.TEMPERATURE_MIN);
        typedArrayObtainStyledAttributes2.recycle();
    }

    /* JADX INFO: renamed from: d */
    public final void m95375d() {
        String str;
        if (this.f99792q == null && (str = this.f99779d) != null) {
            this.f99792q = Typeface.create(str, this.f99780e);
        }
        if (this.f99792q == null) {
            int i10 = this.f99781f;
            if (i10 == 1) {
                this.f99792q = Typeface.SANS_SERIF;
            } else if (i10 == 2) {
                this.f99792q = Typeface.SERIF;
            } else if (i10 != 3) {
                this.f99792q = Typeface.DEFAULT;
            } else {
                this.f99792q = Typeface.MONOSPACE;
            }
            this.f99792q = Typeface.create(this.f99792q, this.f99780e);
        }
    }

    /* JADX INFO: renamed from: e */
    public Typeface m95376e() {
        m95375d();
        return this.f99792q;
    }

    /* JADX INFO: renamed from: f */
    public Typeface m95377f(Context context) {
        if (this.f99791p) {
            return this.f99792q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM78403h = C15182h.m78403h(context, this.f99790o);
                this.f99792q = typefaceM78403h;
                if (typefaceM78403h != null) {
                    this.f99792q = Typeface.create(typefaceM78403h, this.f99780e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e10) {
                Log.d("TextAppearance", "Error loading font " + this.f99779d, e10);
            }
        }
        m95375d();
        this.f99791p = true;
        return this.f99792q;
    }

    /* JADX INFO: renamed from: g */
    public void m95378g(Context context, TextPaint textPaint, AbstractC20159f abstractC20159f) {
        m95387p(context, textPaint, m95376e());
        m95379h(context, new b(context, textPaint, abstractC20159f));
    }

    /* JADX INFO: renamed from: h */
    public void m95379h(Context context, AbstractC20159f abstractC20159f) {
        if (m95384m(context)) {
            m95377f(context);
        } else {
            m95375d();
        }
        int i10 = this.f99790o;
        if (i10 == 0) {
            this.f99791p = true;
        }
        if (this.f99791p) {
            abstractC20159f.mo60143b(this.f99792q, true);
            return;
        }
        try {
            C15182h.m78405j(context, i10, new a(abstractC20159f), null);
        } catch (Resources.NotFoundException unused) {
            this.f99791p = true;
            abstractC20159f.mo60142a(1);
        } catch (Exception e10) {
            Log.d("TextAppearance", "Error loading font " + this.f99779d, e10);
            this.f99791p = true;
            abstractC20159f.mo60142a(-3);
        }
    }

    /* JADX INFO: renamed from: i */
    public ColorStateList m95380i() {
        return this.f99788m;
    }

    /* JADX INFO: renamed from: j */
    public float m95381j() {
        return this.f99789n;
    }

    /* JADX INFO: renamed from: k */
    public void m95382k(ColorStateList colorStateList) {
        this.f99788m = colorStateList;
    }

    /* JADX INFO: renamed from: l */
    public void m95383l(float f10) {
        this.f99789n = f10;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m95384m(Context context) {
        if (C20158e.m95388a()) {
            return true;
        }
        int i10 = this.f99790o;
        return (i10 != 0 ? C15182h.m78398c(context, i10) : null) != null;
    }

    /* JADX INFO: renamed from: n */
    public void m95385n(Context context, TextPaint textPaint, AbstractC20159f abstractC20159f) {
        m95386o(context, textPaint, abstractC20159f);
        ColorStateList colorStateList = this.f99788m;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f10 = this.f99785j;
        float f11 = this.f99783h;
        float f12 = this.f99784i;
        ColorStateList colorStateList2 = this.f99778c;
        textPaint.setShadowLayer(f10, f11, f12, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    /* JADX INFO: renamed from: o */
    public void m95386o(Context context, TextPaint textPaint, AbstractC20159f abstractC20159f) {
        if (m95384m(context)) {
            m95387p(context, textPaint, m95377f(context));
        } else {
            m95378g(context, textPaint, abstractC20159f);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m95387p(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceM95392a = C20163j.m95392a(context, typeface);
        if (typefaceM95392a != null) {
            typeface = typefaceM95392a;
        }
        textPaint.setTypeface(typeface);
        int i10 = this.f99780e & (~typeface.getStyle());
        textPaint.setFakeBoldText((i10 & 1) != 0);
        textPaint.setTextSkewX((i10 & 2) != 0 ? -0.25f : LlmConfig.TEMPERATURE_MIN);
        textPaint.setTextSize(this.f99789n);
        if (this.f99786k) {
            textPaint.setLetterSpacing(this.f99787l);
        }
    }
}
