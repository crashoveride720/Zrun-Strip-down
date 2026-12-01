package ag;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import com.google.android.material.R$attr;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.BitSet;
import p517of.C16836a;
import p579qf.C17664d;
import p605rf.C18137a;
import p614rp.C18248r0;
import p630t1.C18589c;
import p783zf.C21246a;

/* JADX INFO: renamed from: ag.h */
/* JADX INFO: loaded from: classes4.dex */
public class C0214h extends Drawable implements InterfaceC0221o {

    /* JADX INFO: renamed from: x */
    public static final String f806x = "h";

    /* JADX INFO: renamed from: y */
    public static final Paint f807y;

    /* JADX INFO: renamed from: a */
    public c f808a;

    /* JADX INFO: renamed from: b */
    public final C0220n.g[] f809b;

    /* JADX INFO: renamed from: c */
    public final C0220n.g[] f810c;

    /* JADX INFO: renamed from: d */
    public final BitSet f811d;

    /* JADX INFO: renamed from: e */
    public boolean f812e;

    /* JADX INFO: renamed from: f */
    public final Matrix f813f;

    /* JADX INFO: renamed from: g */
    public final Path f814g;

    /* JADX INFO: renamed from: h */
    public final Path f815h;

    /* JADX INFO: renamed from: i */
    public final RectF f816i;

    /* JADX INFO: renamed from: j */
    public final RectF f817j;

    /* JADX INFO: renamed from: k */
    public final Region f818k;

    /* JADX INFO: renamed from: l */
    public final Region f819l;

    /* JADX INFO: renamed from: m */
    public C0218l f820m;

    /* JADX INFO: renamed from: n */
    public final Paint f821n;

    /* JADX INFO: renamed from: o */
    public final Paint f822o;

    /* JADX INFO: renamed from: p */
    public final C21246a f823p;

    /* JADX INFO: renamed from: q */
    public final C0219m.b f824q;

    /* JADX INFO: renamed from: r */
    public final C0219m f825r;

    /* JADX INFO: renamed from: s */
    public PorterDuffColorFilter f826s;

    /* JADX INFO: renamed from: t */
    public PorterDuffColorFilter f827t;

    /* JADX INFO: renamed from: u */
    public int f828u;

    /* JADX INFO: renamed from: v */
    public final RectF f829v;

    /* JADX INFO: renamed from: w */
    public boolean f830w;

    /* JADX INFO: renamed from: ag.h$a */
    public class a implements C0219m.b {
        public a() {
        }

        @Override // ag.C0219m.b
        /* JADX INFO: renamed from: a */
        public void mo999a(C0220n c0220n, Matrix matrix, int i10) {
            C0214h.this.f811d.set(i10 + 4, c0220n.m1084e());
            C0214h.this.f810c[i10] = c0220n.m1085f(matrix);
        }

        @Override // ag.C0219m.b
        /* JADX INFO: renamed from: b */
        public void mo1000b(C0220n c0220n, Matrix matrix, int i10) {
            C0214h.this.f811d.set(i10, c0220n.m1084e());
            C0214h.this.f809b[i10] = c0220n.m1085f(matrix);
        }
    }

    /* JADX INFO: renamed from: ag.h$b */
    public class b implements C0218l.c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ float f832a;

        public b(float f10) {
            this.f832a = f10;
        }

        @Override // ag.C0218l.c
        /* JADX INFO: renamed from: a */
        public InterfaceC0210d mo1001a(InterfaceC0210d interfaceC0210d) {
            return interfaceC0210d instanceof C0216j ? interfaceC0210d : new C0208b(this.f832a, interfaceC0210d);
        }
    }

    static {
        Paint paint = new Paint(1);
        f807y = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public C0214h(c cVar) {
        this.f809b = new C0220n.g[4];
        this.f810c = new C0220n.g[4];
        this.f811d = new BitSet(8);
        this.f813f = new Matrix();
        this.f814g = new Path();
        this.f815h = new Path();
        this.f816i = new RectF();
        this.f817j = new RectF();
        this.f818k = new Region();
        this.f819l = new Region();
        Paint paint = new Paint(1);
        this.f821n = paint;
        Paint paint2 = new Paint(1);
        this.f822o = paint2;
        this.f823p = new C21246a();
        this.f825r = Looper.getMainLooper().getThread() == Thread.currentThread() ? C0219m.m1066k() : new C0219m();
        this.f829v = new RectF();
        this.f830w = true;
        this.f808a = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m984m0();
        m983l0(getState());
        this.f824q = new a();
    }

    /* JADX INFO: renamed from: V */
    public static int m934V(int i10, int i11) {
        return (i10 * (i11 + (i11 >>> 7))) >>> 8;
    }

    /* JADX INFO: renamed from: m */
    public static C0214h m939m(Context context, float f10, ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(C16836a.m84140c(context, R$attr.colorSurface, C0214h.class.getSimpleName()));
        }
        C0214h c0214h = new C0214h();
        c0214h.m956Q(context);
        c0214h.m966b0(colorStateList);
        c0214h.m965a0(f10);
        return c0214h;
    }

    /* JADX INFO: renamed from: A */
    public int m940A() {
        return this.f828u;
    }

    /* JADX INFO: renamed from: B */
    public int m941B() {
        c cVar = this.f808a;
        return (int) (((double) cVar.f852s) * Math.sin(Math.toRadians(cVar.f853t)));
    }

    /* JADX INFO: renamed from: C */
    public int m942C() {
        c cVar = this.f808a;
        return (int) (((double) cVar.f852s) * Math.cos(Math.toRadians(cVar.f853t)));
    }

    /* JADX INFO: renamed from: D */
    public int m943D() {
        return this.f808a.f851r;
    }

    /* JADX INFO: renamed from: E */
    public C0218l m944E() {
        return this.f808a.f834a;
    }

    /* JADX INFO: renamed from: F */
    public ColorStateList m945F() {
        return this.f808a.f838e;
    }

    /* JADX INFO: renamed from: G */
    public final float m946G() {
        return m955P() ? this.f822o.getStrokeWidth() / 2.0f : LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: H */
    public float m947H() {
        return this.f808a.f845l;
    }

    /* JADX INFO: renamed from: I */
    public ColorStateList m948I() {
        return this.f808a.f840g;
    }

    /* JADX INFO: renamed from: J */
    public float m949J() {
        return this.f808a.f834a.m1026r().mo926a(m993u());
    }

    /* JADX INFO: renamed from: K */
    public float m950K() {
        return this.f808a.f834a.m1028t().mo926a(m993u());
    }

    /* JADX INFO: renamed from: L */
    public float m951L() {
        return this.f808a.f849p;
    }

    /* JADX INFO: renamed from: M */
    public float m952M() {
        return m995w() + m951L();
    }

    /* JADX INFO: renamed from: N */
    public final boolean m953N() {
        c cVar = this.f808a;
        int i10 = cVar.f850q;
        if (i10 == 1 || cVar.f851r <= 0) {
            return false;
        }
        return i10 == 2 || m962X();
    }

    /* JADX INFO: renamed from: O */
    public final boolean m954O() {
        Paint.Style style = this.f808a.f855v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m955P() {
        Paint.Style style = this.f808a.f855v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f822o.getStrokeWidth() > LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: Q */
    public void m956Q(Context context) {
        this.f808a.f835b = new C18137a(context);
        m986n0();
    }

    /* JADX INFO: renamed from: R */
    public final void m957R() {
        super.invalidateSelf();
    }

    /* JADX INFO: renamed from: S */
    public boolean m958S() {
        C18137a c18137a = this.f808a.f835b;
        return c18137a != null && c18137a.m88412d();
    }

    /* JADX INFO: renamed from: T */
    public boolean m959T() {
        return this.f808a.f834a.m1029u(m993u());
    }

    /* JADX INFO: renamed from: U */
    public final void m960U(Canvas canvas) {
        if (m953N()) {
            canvas.save();
            m961W(canvas);
            if (!this.f830w) {
                m985n(canvas);
                canvas.restore();
                return;
            }
            int iWidth = (int) (this.f829v.width() - getBounds().width());
            int iHeight = (int) (this.f829v.height() - getBounds().height());
            if (iWidth < 0 || iHeight < 0) {
                C18248r0.m88772a("Invalid shadow bounds. Check that the treatments result in a valid path.");
                return;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.f829v.width()) + (this.f808a.f851r * 2) + iWidth, ((int) this.f829v.height()) + (this.f808a.f851r * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f10 = (getBounds().left - this.f808a.f851r) - iWidth;
            float f11 = (getBounds().top - this.f808a.f851r) - iHeight;
            canvas2.translate(-f10, -f11);
            m985n(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f10, f11, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m961W(Canvas canvas) {
        canvas.translate(m941B(), m942C());
    }

    /* JADX INFO: renamed from: X */
    public boolean m962X() {
        return (m959T() || this.f814g.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    /* JADX INFO: renamed from: Y */
    public void m963Y(float f10) {
        setShapeAppearanceModel(this.f808a.f834a.m1031w(f10));
    }

    /* JADX INFO: renamed from: Z */
    public void m964Z(InterfaceC0210d interfaceC0210d) {
        setShapeAppearanceModel(this.f808a.f834a.m1032x(interfaceC0210d));
    }

    /* JADX INFO: renamed from: a0 */
    public void m965a0(float f10) {
        c cVar = this.f808a;
        if (cVar.f848o != f10) {
            cVar.f848o = f10;
            m986n0();
        }
    }

    /* JADX INFO: renamed from: b0 */
    public void m966b0(ColorStateList colorStateList) {
        c cVar = this.f808a;
        if (cVar.f837d != colorStateList) {
            cVar.f837d = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: c0 */
    public void m967c0(float f10) {
        c cVar = this.f808a;
        if (cVar.f844k != f10) {
            cVar.f844k = f10;
            this.f812e = true;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: d0 */
    public void m968d0(int i10, int i11, int i12, int i13) {
        c cVar = this.f808a;
        if (cVar.f842i == null) {
            cVar.f842i = new Rect();
        }
        this.f808a.f842i.set(i10, i11, i12, i13);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f821n.setColorFilter(this.f826s);
        int alpha = this.f821n.getAlpha();
        this.f821n.setAlpha(m934V(alpha, this.f808a.f846m));
        this.f822o.setColorFilter(this.f827t);
        this.f822o.setStrokeWidth(this.f808a.f845l);
        int alpha2 = this.f822o.getAlpha();
        this.f822o.setAlpha(m934V(alpha2, this.f808a.f846m));
        if (this.f812e) {
            m976i();
            m972g(m993u(), this.f814g);
            this.f812e = false;
        }
        m960U(canvas);
        if (m954O()) {
            m987o(canvas);
        }
        if (m955P()) {
            mo990r(canvas);
        }
        this.f821n.setAlpha(alpha);
        this.f822o.setAlpha(alpha2);
    }

    /* JADX INFO: renamed from: e0 */
    public void m969e0(float f10) {
        c cVar = this.f808a;
        if (cVar.f847n != f10) {
            cVar.f847n = f10;
            m986n0();
        }
    }

    /* JADX INFO: renamed from: f */
    public final PorterDuffColorFilter m970f(Paint paint, boolean z10) {
        if (!z10) {
            return null;
        }
        int color = paint.getColor();
        int iM982l = m982l(color);
        this.f828u = iM982l;
        if (iM982l != color) {
            return new PorterDuffColorFilter(iM982l, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    public void m971f0(boolean z10) {
        this.f830w = z10;
    }

    /* JADX INFO: renamed from: g */
    public final void m972g(RectF rectF, Path path) {
        m974h(rectF, path);
        if (this.f808a.f843j != 1.0f) {
            this.f813f.reset();
            Matrix matrix = this.f813f;
            float f10 = this.f808a.f843j;
            matrix.setScale(f10, f10, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f813f);
        }
        path.computeBounds(this.f829v, true);
    }

    /* JADX INFO: renamed from: g0 */
    public void m973g0(int i10) {
        this.f823p.m99066d(i10);
        this.f808a.f854u = false;
        m957R();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f808a.f846m;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f808a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(Outline outline) {
        if (this.f808a.f850q == 2) {
            return;
        }
        if (m959T()) {
            outline.setRoundRect(getBounds(), m949J() * this.f808a.f844k);
        } else {
            m972g(m993u(), this.f814g);
            C17664d.m86217j(outline, this.f814g);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f808a.f842i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f818k.set(getBounds());
        m972g(m993u(), this.f814g);
        this.f819l.setPath(this.f814g, this.f818k);
        this.f818k.op(this.f819l, Region.Op.DIFFERENCE);
        return this.f818k;
    }

    /* JADX INFO: renamed from: h */
    public final void m974h(RectF rectF, Path path) {
        C0219m c0219m = this.f825r;
        c cVar = this.f808a;
        c0219m.m1070d(cVar.f834a, cVar.f844k, rectF, this.f824q, path);
    }

    /* JADX INFO: renamed from: h0 */
    public void m975h0(float f10, int i10) {
        m981k0(f10);
        m979j0(ColorStateList.valueOf(i10));
    }

    /* JADX INFO: renamed from: i */
    public final void m976i() {
        C0218l c0218lM1033y = m944E().m1033y(new b(-m946G()));
        this.f820m = c0218lM1033y;
        this.f825r.m1071e(c0218lM1033y, this.f808a.f844k, m994v(), this.f815h);
    }

    /* JADX INFO: renamed from: i0 */
    public void m977i0(float f10, ColorStateList colorStateList) {
        m981k0(f10);
        m979j0(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f812e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f808a.f840g;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f808a.f839f;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f808a.f838e;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.f808a.f837d;
        return colorStateList4 != null && colorStateList4.isStateful();
    }

    /* JADX INFO: renamed from: j */
    public final PorterDuffColorFilter m978j(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z10) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z10) {
            colorForState = m982l(colorForState);
        }
        this.f828u = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    /* JADX INFO: renamed from: j0 */
    public void m979j0(ColorStateList colorStateList) {
        c cVar = this.f808a;
        if (cVar.f838e != colorStateList) {
            cVar.f838e = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: k */
    public final PorterDuffColorFilter m980k(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z10) {
        return (colorStateList == null || mode == null) ? m970f(paint, z10) : m978j(colorStateList, mode, z10);
    }

    /* JADX INFO: renamed from: k0 */
    public void m981k0(float f10) {
        this.f808a.f845l = f10;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: l */
    public int m982l(int i10) {
        float fM952M = m952M() + m998z();
        C18137a c18137a = this.f808a.f835b;
        return c18137a != null ? c18137a.m88411c(i10, fM952M) : i10;
    }

    /* JADX INFO: renamed from: l0 */
    public final boolean m983l0(int[] iArr) {
        boolean z10;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f808a.f837d == null || color2 == (colorForState2 = this.f808a.f837d.getColorForState(iArr, (color2 = this.f821n.getColor())))) {
            z10 = false;
        } else {
            this.f821n.setColor(colorForState2);
            z10 = true;
        }
        if (this.f808a.f838e == null || color == (colorForState = this.f808a.f838e.getColorForState(iArr, (color = this.f822o.getColor())))) {
            return z10;
        }
        this.f822o.setColor(colorForState);
        return true;
    }

    /* JADX INFO: renamed from: m0 */
    public final boolean m984m0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f826s;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f827t;
        c cVar = this.f808a;
        this.f826s = m980k(cVar.f840g, cVar.f841h, this.f821n, true);
        c cVar2 = this.f808a;
        this.f827t = m980k(cVar2.f839f, cVar2.f841h, this.f822o, false);
        c cVar3 = this.f808a;
        if (cVar3.f854u) {
            this.f823p.m99066d(cVar3.f840g.getColorForState(getState(), 0));
        }
        return (C18589c.m89993a(porterDuffColorFilter, this.f826s) && C18589c.m89993a(porterDuffColorFilter2, this.f827t)) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f808a = new c(this.f808a);
        return this;
    }

    /* JADX INFO: renamed from: n */
    public final void m985n(Canvas canvas) {
        if (this.f811d.cardinality() > 0) {
            Log.w(f806x, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f808a.f852s != 0) {
            canvas.drawPath(this.f814g, this.f823p.m99065c());
        }
        for (int i10 = 0; i10 < 4; i10++) {
            this.f809b[i10].m1128b(this.f823p, this.f808a.f851r, canvas);
            this.f810c[i10].m1128b(this.f823p, this.f808a.f851r, canvas);
        }
        if (this.f830w) {
            int iM941B = m941B();
            int iM942C = m942C();
            canvas.translate(-iM941B, -iM942C);
            canvas.drawPath(this.f814g, f807y);
            canvas.translate(iM941B, iM942C);
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final void m986n0() {
        float fM952M = m952M();
        this.f808a.f851r = (int) Math.ceil(0.75f * fM952M);
        this.f808a.f852s = (int) Math.ceil(fM952M * 0.25f);
        m984m0();
        m957R();
    }

    /* JADX INFO: renamed from: o */
    public final void m987o(Canvas canvas) {
        m988p(canvas, this.f821n, this.f814g, this.f808a.f834a, m993u());
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f812e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z10 = m983l0(iArr) || m984m0();
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    /* JADX INFO: renamed from: p */
    public final void m988p(Canvas canvas, Paint paint, Path path, C0218l c0218l, RectF rectF) {
        if (!c0218l.m1029u(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fMo926a = c0218l.m1028t().mo926a(rectF) * this.f808a.f844k;
            canvas.drawRoundRect(rectF, fMo926a, fMo926a, paint);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m989q(Canvas canvas, Paint paint, Path path, RectF rectF) {
        m988p(canvas, paint, path, this.f808a.f834a, rectF);
    }

    /* JADX INFO: renamed from: r */
    public void mo990r(Canvas canvas) {
        m988p(canvas, this.f822o, this.f815h, this.f820m, m994v());
    }

    /* JADX INFO: renamed from: s */
    public float m991s() {
        return this.f808a.f834a.m1019j().mo926a(m993u());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        c cVar = this.f808a;
        if (cVar.f846m != i10) {
            cVar.f846m = i10;
            m957R();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f808a.f836c = colorFilter;
        m957R();
    }

    @Override // ag.InterfaceC0221o
    public void setShapeAppearanceModel(C0218l c0218l) {
        this.f808a.f834a = c0218l;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f808a.f840g = colorStateList;
        m984m0();
        m957R();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f808a;
        if (cVar.f841h != mode) {
            cVar.f841h = mode;
            m984m0();
            m957R();
        }
    }

    /* JADX INFO: renamed from: t */
    public float m992t() {
        return this.f808a.f834a.m1021l().mo926a(m993u());
    }

    /* JADX INFO: renamed from: u */
    public RectF m993u() {
        this.f816i.set(getBounds());
        return this.f816i;
    }

    /* JADX INFO: renamed from: v */
    public final RectF m994v() {
        this.f817j.set(m993u());
        float fM946G = m946G();
        this.f817j.inset(fM946G, fM946G);
        return this.f817j;
    }

    /* JADX INFO: renamed from: w */
    public float m995w() {
        return this.f808a.f848o;
    }

    /* JADX INFO: renamed from: x */
    public ColorStateList m996x() {
        return this.f808a.f837d;
    }

    /* JADX INFO: renamed from: y */
    public float m997y() {
        return this.f808a.f844k;
    }

    /* JADX INFO: renamed from: z */
    public float m998z() {
        return this.f808a.f847n;
    }

    /* JADX INFO: renamed from: ag.h$c */
    public static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        public C0218l f834a;

        /* JADX INFO: renamed from: b */
        public C18137a f835b;

        /* JADX INFO: renamed from: c */
        public ColorFilter f836c;

        /* JADX INFO: renamed from: d */
        public ColorStateList f837d;

        /* JADX INFO: renamed from: e */
        public ColorStateList f838e;

        /* JADX INFO: renamed from: f */
        public ColorStateList f839f;

        /* JADX INFO: renamed from: g */
        public ColorStateList f840g;

        /* JADX INFO: renamed from: h */
        public PorterDuff.Mode f841h;

        /* JADX INFO: renamed from: i */
        public Rect f842i;

        /* JADX INFO: renamed from: j */
        public float f843j;

        /* JADX INFO: renamed from: k */
        public float f844k;

        /* JADX INFO: renamed from: l */
        public float f845l;

        /* JADX INFO: renamed from: m */
        public int f846m;

        /* JADX INFO: renamed from: n */
        public float f847n;

        /* JADX INFO: renamed from: o */
        public float f848o;

        /* JADX INFO: renamed from: p */
        public float f849p;

        /* JADX INFO: renamed from: q */
        public int f850q;

        /* JADX INFO: renamed from: r */
        public int f851r;

        /* JADX INFO: renamed from: s */
        public int f852s;

        /* JADX INFO: renamed from: t */
        public int f853t;

        /* JADX INFO: renamed from: u */
        public boolean f854u;

        /* JADX INFO: renamed from: v */
        public Paint.Style f855v;

        public c(c cVar) {
            this.f837d = null;
            this.f838e = null;
            this.f839f = null;
            this.f840g = null;
            this.f841h = PorterDuff.Mode.SRC_IN;
            this.f842i = null;
            this.f843j = 1.0f;
            this.f844k = 1.0f;
            this.f846m = 255;
            this.f847n = LlmConfig.TEMPERATURE_MIN;
            this.f848o = LlmConfig.TEMPERATURE_MIN;
            this.f849p = LlmConfig.TEMPERATURE_MIN;
            this.f850q = 0;
            this.f851r = 0;
            this.f852s = 0;
            this.f853t = 0;
            this.f854u = false;
            this.f855v = Paint.Style.FILL_AND_STROKE;
            this.f834a = cVar.f834a;
            this.f835b = cVar.f835b;
            this.f845l = cVar.f845l;
            this.f836c = cVar.f836c;
            this.f837d = cVar.f837d;
            this.f838e = cVar.f838e;
            this.f841h = cVar.f841h;
            this.f840g = cVar.f840g;
            this.f846m = cVar.f846m;
            this.f843j = cVar.f843j;
            this.f852s = cVar.f852s;
            this.f850q = cVar.f850q;
            this.f854u = cVar.f854u;
            this.f844k = cVar.f844k;
            this.f847n = cVar.f847n;
            this.f848o = cVar.f848o;
            this.f849p = cVar.f849p;
            this.f851r = cVar.f851r;
            this.f853t = cVar.f853t;
            this.f839f = cVar.f839f;
            this.f855v = cVar.f855v;
            if (cVar.f842i != null) {
                this.f842i = new Rect(cVar.f842i);
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C0214h c0214h = new C0214h(this);
            c0214h.f812e = true;
            return c0214h;
        }

        public c(C0218l c0218l, C18137a c18137a) {
            this.f837d = null;
            this.f838e = null;
            this.f839f = null;
            this.f840g = null;
            this.f841h = PorterDuff.Mode.SRC_IN;
            this.f842i = null;
            this.f843j = 1.0f;
            this.f844k = 1.0f;
            this.f846m = 255;
            this.f847n = LlmConfig.TEMPERATURE_MIN;
            this.f848o = LlmConfig.TEMPERATURE_MIN;
            this.f849p = LlmConfig.TEMPERATURE_MIN;
            this.f850q = 0;
            this.f851r = 0;
            this.f852s = 0;
            this.f853t = 0;
            this.f854u = false;
            this.f855v = Paint.Style.FILL_AND_STROKE;
            this.f834a = c0218l;
            this.f835b = c18137a;
        }
    }

    public C0214h(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(C0218l.m1013e(context, attributeSet, i10, i11).m1053m());
    }

    public C0214h(C0218l c0218l) {
        this(new c(c0218l, null));
    }

    public C0214h() {
        this(new C0218l());
    }
}
