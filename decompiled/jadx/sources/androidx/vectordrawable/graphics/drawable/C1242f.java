package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.AttributeSet;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p426k1.C15178d;
import p426k1.C15182h;
import p426k1.C15185k;
import p447l1.C15615j;
import p470m1.C15846a;
import p614rp.C18248r0;
import p743y0.C20363a;

/* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.f */
/* JADX INFO: loaded from: classes.dex */
public class C1242f extends AbstractC1241e {

    /* JADX INFO: renamed from: j */
    public static final PorterDuff.Mode f5825j = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b */
    public h f5826b;

    /* JADX INFO: renamed from: c */
    public PorterDuffColorFilter f5827c;

    /* JADX INFO: renamed from: d */
    public ColorFilter f5828d;

    /* JADX INFO: renamed from: e */
    public boolean f5829e;

    /* JADX INFO: renamed from: f */
    public boolean f5830f;

    /* JADX INFO: renamed from: g */
    public final float[] f5831g;

    /* JADX INFO: renamed from: h */
    public final Matrix f5832h;

    /* JADX INFO: renamed from: i */
    public final Rect f5833i;

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.f$e */
    public static abstract class e {
        public e() {
        }

        /* JADX INFO: renamed from: a */
        public boolean mo6685a() {
            return false;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo6686b(int[] iArr) {
            return false;
        }
    }

    public C1242f(h hVar) {
        this.f5830f = true;
        this.f5831g = new float[9];
        this.f5832h = new Matrix();
        this.f5833i = new Rect();
        this.f5826b = hVar;
        this.f5827c = m6681i(this.f5827c, hVar.f5882c, hVar.f5883d);
    }

    /* JADX INFO: renamed from: a */
    public static int m6673a(int i10, float f10) {
        return (i10 & 16777215) | (((int) (Color.alpha(i10) * f10)) << 24);
    }

    /* JADX INFO: renamed from: b */
    public static C1242f m6674b(Resources resources, int i10, Resources.Theme theme) {
        C1242f c1242f = new C1242f();
        c1242f.f5824a = C15182h.m78401f(resources, i10, theme);
        return c1242f;
    }

    /* JADX INFO: renamed from: f */
    public static PorterDuff.Mode m6675f(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
    }

    /* JADX INFO: renamed from: c */
    public Object m6676c(String str) {
        return this.f5826b.f5881b.f5879p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f5824a;
        if (drawable == null) {
            return false;
        }
        C15846a.m81046b(drawable);
        return false;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    /* JADX INFO: renamed from: d */
    public final void m6677d(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        h hVar = this.f5826b;
        g gVar = hVar.f5881b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(gVar.f5871h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z10 = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar = (d) arrayDeque.peek();
                if (dVar != null) {
                    if ("path".equals(name)) {
                        c cVar = new c();
                        cVar.m6689g(resources, attributeSet, theme, xmlPullParser);
                        dVar.f5847b.add(cVar);
                        if (cVar.getPathName() != null) {
                            gVar.f5879p.put(cVar.getPathName(), cVar);
                        }
                        hVar.f5880a = cVar.f5862d | hVar.f5880a;
                        z10 = false;
                    } else if ("clip-path".equals(name)) {
                        b bVar = new b();
                        bVar.m6684e(resources, attributeSet, theme, xmlPullParser);
                        dVar.f5847b.add(bVar);
                        if (bVar.getPathName() != null) {
                            gVar.f5879p.put(bVar.getPathName(), bVar);
                        }
                        hVar.f5880a = bVar.f5862d | hVar.f5880a;
                    } else if ("group".equals(name)) {
                        d dVar2 = new d();
                        dVar2.m6691c(resources, attributeSet, theme, xmlPullParser);
                        dVar.f5847b.add(dVar2);
                        arrayDeque.push(dVar2);
                        if (dVar2.getGroupName() != null) {
                            gVar.f5879p.put(dVar2.getGroupName(), dVar2);
                        }
                        hVar.f5880a = dVar2.f5856k | hVar.f5880a;
                    }
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z10) {
            throw new XmlPullParserException("no path defined");
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f5833i);
        if (this.f5833i.width() <= 0 || this.f5833i.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f5828d;
        if (colorFilter == null) {
            colorFilter = this.f5827c;
        }
        canvas.getMatrix(this.f5832h);
        this.f5832h.getValues(this.f5831g);
        float fAbs = Math.abs(this.f5831g[0]);
        float fAbs2 = Math.abs(this.f5831g[4]);
        float fAbs3 = Math.abs(this.f5831g[1]);
        float fAbs4 = Math.abs(this.f5831g[3]);
        if (fAbs3 != LlmConfig.TEMPERATURE_MIN || fAbs4 != LlmConfig.TEMPERATURE_MIN) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (this.f5833i.width() * fAbs);
        int iHeight = (int) (this.f5833i.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.f5833i;
        canvas.translate(rect.left, rect.top);
        if (m6678e()) {
            canvas.translate(this.f5833i.width(), LlmConfig.TEMPERATURE_MIN);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f5833i.offsetTo(0, 0);
        this.f5826b.m6704c(iMin, iMin2);
        boolean z10 = this.f5830f;
        h hVar = this.f5826b;
        if (!z10) {
            hVar.m6711j(iMin, iMin2);
        } else if (!hVar.m6703b()) {
            this.f5826b.m6711j(iMin, iMin2);
            this.f5826b.m6710i();
        }
        this.f5826b.m6705d(canvas, colorFilter, this.f5833i);
        canvas.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m6678e() {
        return isAutoMirrored() && C15846a.m81050f(this) == 1;
    }

    /* JADX INFO: renamed from: g */
    public void m6679g(boolean z10) {
        this.f5830f = z10;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f5824a;
        return drawable != null ? C15846a.m81048d(drawable) : this.f5826b.f5881b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f5824a;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f5826b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f5824a;
        return drawable != null ? C15846a.m81049e(drawable) : this.f5828d;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f5824a != null) {
            return new i(this.f5824a.getConstantState());
        }
        this.f5826b.f5880a = getChangingConfigurations();
        return this.f5826b;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f5824a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f5826b.f5881b.f5873j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f5824a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f5826b.f5881b.f5872i;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    /* JADX INFO: renamed from: h */
    public final void m6680h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException {
        h hVar = this.f5826b;
        g gVar = hVar.f5881b;
        hVar.f5883d = m6675f(C15185k.m78429g(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff.Mode.SRC_IN);
        ColorStateList colorStateListM78425c = C15185k.m78425c(typedArray, xmlPullParser, theme, "tint", 1);
        if (colorStateListM78425c != null) {
            hVar.f5882c = colorStateListM78425c;
        }
        hVar.f5884e = C15185k.m78423a(typedArray, xmlPullParser, "autoMirrored", 5, hVar.f5884e);
        gVar.f5874k = C15185k.m78428f(typedArray, xmlPullParser, "viewportWidth", 7, gVar.f5874k);
        float fM78428f = C15185k.m78428f(typedArray, xmlPullParser, "viewportHeight", 8, gVar.f5875l);
        gVar.f5875l = fM78428f;
        if (gVar.f5874k <= LlmConfig.TEMPERATURE_MIN) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (fM78428f <= LlmConfig.TEMPERATURE_MIN) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        gVar.f5872i = typedArray.getDimension(3, gVar.f5872i);
        float dimension = typedArray.getDimension(2, gVar.f5873j);
        gVar.f5873j = dimension;
        if (gVar.f5872i <= LlmConfig.TEMPERATURE_MIN) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= LlmConfig.TEMPERATURE_MIN) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        gVar.setAlpha(C15185k.m78428f(typedArray, xmlPullParser, "alpha", 4, gVar.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            gVar.f5877n = string;
            gVar.f5879p.put(string, gVar);
        }
    }

    /* JADX INFO: renamed from: i */
    public PorterDuffColorFilter m6681i(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            C15846a.m81051g(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.f5826b;
        hVar.f5881b = new g();
        TypedArray typedArrayM78431i = C15185k.m78431i(resources, theme, attributeSet, C1237a.f5796a);
        m6680h(typedArrayM78431i, xmlPullParser, theme);
        typedArrayM78431i.recycle();
        hVar.f5880a = getChangingConfigurations();
        hVar.f5890k = true;
        m6677d(resources, xmlPullParser, attributeSet, theme);
        this.f5827c = m6681i(this.f5827c, hVar.f5882c, hVar.f5883d);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f5824a;
        return drawable != null ? C15846a.m81052h(drawable) : this.f5826b.f5884e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        h hVar = this.f5826b;
        if (hVar == null) {
            return false;
        }
        if (hVar.m6708g()) {
            return true;
        }
        ColorStateList colorStateList = this.f5826b.f5882c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f5829e && super.mutate() == this) {
            this.f5826b = new h(this.f5826b);
            this.f5829e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        h hVar = this.f5826b;
        ColorStateList colorStateList = hVar.f5882c;
        if (colorStateList == null || (mode = hVar.f5883d) == null) {
            z10 = false;
        } else {
            this.f5827c = m6681i(this.f5827c, colorStateList, mode);
            invalidateSelf();
            z10 = true;
        }
        if (!hVar.m6708g() || !hVar.m6709h(iArr)) {
            return z10;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j10) {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j10);
        } else {
            super.scheduleSelf(runnable, j10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            drawable.setAlpha(i10);
        } else if (this.f5826b.f5881b.getRootAlpha() != i10) {
            this.f5826b.f5881b.setRootAlpha(i10);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            C15846a.m81054j(drawable, z10);
        } else {
            this.f5826b.f5884e = z10;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i10) {
        super.setChangingConfigurations(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f5828d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z10) {
        super.setFilterBitmap(z10);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f10, float f11) {
        super.setHotspot(f10, f11);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i10, int i11, int i12, int i13) {
        super.setHotspotBounds(i10, i11, i12, i13);
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            C15846a.m81058n(drawable, i10);
        } else {
            setTintList(ColorStateList.valueOf(i10));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            C15846a.m81059o(drawable, colorStateList);
            return;
        }
        h hVar = this.f5826b;
        if (hVar.f5882c != colorStateList) {
            hVar.f5882c = colorStateList;
            this.f5827c = m6681i(this.f5827c, colorStateList, hVar.f5883d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            C15846a.m81060p(drawable, mode);
            return;
        }
        h hVar = this.f5826b;
        if (hVar.f5883d != mode) {
            hVar.f5883d = mode;
            this.f5827c = m6681i(this.f5827c, hVar.f5882c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = this.f5824a;
        return drawable != null ? drawable.setVisible(z10, z11) : super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.f$b */
    public static class b extends f {
        public b() {
        }

        /* JADX INFO: renamed from: f */
        private void m6682f(TypedArray typedArray, XmlPullParser xmlPullParser) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.f5860b = string;
            }
            String string2 = typedArray.getString(1);
            if (string2 != null) {
                this.f5859a = C15615j.m80148d(string2);
            }
            this.f5861c = C15185k.m78429g(typedArray, xmlPullParser, "fillType", 2, 0);
        }

        @Override // androidx.vectordrawable.graphics.drawable.C1242f.f
        /* JADX INFO: renamed from: c */
        public boolean mo6683c() {
            return true;
        }

        /* JADX INFO: renamed from: e */
        public void m6684e(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            if (C15185k.m78430h(xmlPullParser, "pathData")) {
                TypedArray typedArrayM78431i = C15185k.m78431i(resources, theme, attributeSet, C1237a.f5799d);
                m6682f(typedArrayM78431i, xmlPullParser);
                typedArrayM78431i.recycle();
            }
        }

        public b(b bVar) {
            super(bVar);
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.f$h */
    public static class h extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        public int f5880a;

        /* JADX INFO: renamed from: b */
        public g f5881b;

        /* JADX INFO: renamed from: c */
        public ColorStateList f5882c;

        /* JADX INFO: renamed from: d */
        public PorterDuff.Mode f5883d;

        /* JADX INFO: renamed from: e */
        public boolean f5884e;

        /* JADX INFO: renamed from: f */
        public Bitmap f5885f;

        /* JADX INFO: renamed from: g */
        public ColorStateList f5886g;

        /* JADX INFO: renamed from: h */
        public PorterDuff.Mode f5887h;

        /* JADX INFO: renamed from: i */
        public int f5888i;

        /* JADX INFO: renamed from: j */
        public boolean f5889j;

        /* JADX INFO: renamed from: k */
        public boolean f5890k;

        /* JADX INFO: renamed from: l */
        public Paint f5891l;

        public h(h hVar) {
            this.f5882c = null;
            this.f5883d = C1242f.f5825j;
            if (hVar != null) {
                this.f5880a = hVar.f5880a;
                g gVar = new g(hVar.f5881b);
                this.f5881b = gVar;
                if (hVar.f5881b.f5868e != null) {
                    gVar.f5868e = new Paint(hVar.f5881b.f5868e);
                }
                if (hVar.f5881b.f5867d != null) {
                    this.f5881b.f5867d = new Paint(hVar.f5881b.f5867d);
                }
                this.f5882c = hVar.f5882c;
                this.f5883d = hVar.f5883d;
                this.f5884e = hVar.f5884e;
            }
        }

        /* JADX INFO: renamed from: a */
        public boolean m6702a(int i10, int i11) {
            return i10 == this.f5885f.getWidth() && i11 == this.f5885f.getHeight();
        }

        /* JADX INFO: renamed from: b */
        public boolean m6703b() {
            return !this.f5890k && this.f5886g == this.f5882c && this.f5887h == this.f5883d && this.f5889j == this.f5884e && this.f5888i == this.f5881b.getRootAlpha();
        }

        /* JADX INFO: renamed from: c */
        public void m6704c(int i10, int i11) {
            if (this.f5885f == null || !m6702a(i10, i11)) {
                this.f5885f = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
                this.f5890k = true;
            }
        }

        /* JADX INFO: renamed from: d */
        public void m6705d(Canvas canvas, ColorFilter colorFilter, Rect rect) {
            canvas.drawBitmap(this.f5885f, (Rect) null, rect, m6706e(colorFilter));
        }

        /* JADX INFO: renamed from: e */
        public Paint m6706e(ColorFilter colorFilter) {
            if (!m6707f() && colorFilter == null) {
                return null;
            }
            if (this.f5891l == null) {
                Paint paint = new Paint();
                this.f5891l = paint;
                paint.setFilterBitmap(true);
            }
            this.f5891l.setAlpha(this.f5881b.getRootAlpha());
            this.f5891l.setColorFilter(colorFilter);
            return this.f5891l;
        }

        /* JADX INFO: renamed from: f */
        public boolean m6707f() {
            return this.f5881b.getRootAlpha() < 255;
        }

        /* JADX INFO: renamed from: g */
        public boolean m6708g() {
            return this.f5881b.m6700f();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f5880a;
        }

        /* JADX INFO: renamed from: h */
        public boolean m6709h(int[] iArr) {
            boolean zM6701g = this.f5881b.m6701g(iArr);
            this.f5890k |= zM6701g;
            return zM6701g;
        }

        /* JADX INFO: renamed from: i */
        public void m6710i() {
            this.f5886g = this.f5882c;
            this.f5887h = this.f5883d;
            this.f5888i = this.f5881b.getRootAlpha();
            this.f5889j = this.f5884e;
            this.f5890k = false;
        }

        /* JADX INFO: renamed from: j */
        public void m6711j(int i10, int i11) {
            this.f5885f.eraseColor(0);
            this.f5881b.m6696b(new Canvas(this.f5885f), i10, i11, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C1242f(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new C1242f(this);
        }

        public h() {
            this.f5882c = null;
            this.f5883d = C1242f.f5825j;
            this.f5881b = new g();
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.AbstractC1241e, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i10, PorterDuff.Mode mode) {
        super.setColorFilter(i10, mode);
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.f$i */
    public static class i extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        public final Drawable.ConstantState f5892a;

        public i(Drawable.ConstantState constantState) {
            this.f5892a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f5892a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f5892a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C1242f c1242f = new C1242f();
            c1242f.f5824a = (VectorDrawable) this.f5892a.newDrawable();
            return c1242f;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            C1242f c1242f = new C1242f();
            c1242f.f5824a = (VectorDrawable) this.f5892a.newDrawable(resources);
            return c1242f;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            C1242f c1242f = new C1242f();
            c1242f.f5824a = (VectorDrawable) this.f5892a.newDrawable(resources, theme);
            return c1242f;
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.f$f */
    public static abstract class f extends e {

        /* JADX INFO: renamed from: a */
        public C15615j.b[] f5859a;

        /* JADX INFO: renamed from: b */
        public String f5860b;

        /* JADX INFO: renamed from: c */
        public int f5861c;

        /* JADX INFO: renamed from: d */
        public int f5862d;

        public f(f fVar) {
            super();
            this.f5859a = null;
            this.f5861c = 0;
            this.f5860b = fVar.f5860b;
            this.f5862d = fVar.f5862d;
            this.f5859a = C15615j.m80150f(fVar.f5859a);
        }

        /* JADX INFO: renamed from: c */
        public boolean mo6683c() {
            return false;
        }

        /* JADX INFO: renamed from: d */
        public void m6694d(Path path) {
            path.reset();
            C15615j.b[] bVarArr = this.f5859a;
            if (bVarArr != null) {
                C15615j.m80154j(bVarArr, path);
            }
        }

        public C15615j.b[] getPathData() {
            return this.f5859a;
        }

        public String getPathName() {
            return this.f5860b;
        }

        public void setPathData(C15615j.b[] bVarArr) {
            if (C15615j.m80146b(this.f5859a, bVarArr)) {
                C15615j.m80155k(this.f5859a, bVarArr);
            } else {
                this.f5859a = C15615j.m80150f(bVarArr);
            }
        }

        public f() {
            super();
            this.f5859a = null;
            this.f5861c = 0;
        }
    }

    public C1242f() {
        this.f5830f = true;
        this.f5831g = new float[9];
        this.f5832h = new Matrix();
        this.f5833i = new Rect();
        this.f5826b = new h();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f5824a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.f$c */
    public static class c extends f {

        /* JADX INFO: renamed from: e */
        public int[] f5834e;

        /* JADX INFO: renamed from: f */
        public C15178d f5835f;

        /* JADX INFO: renamed from: g */
        public float f5836g;

        /* JADX INFO: renamed from: h */
        public C15178d f5837h;

        /* JADX INFO: renamed from: i */
        public float f5838i;

        /* JADX INFO: renamed from: j */
        public float f5839j;

        /* JADX INFO: renamed from: k */
        public float f5840k;

        /* JADX INFO: renamed from: l */
        public float f5841l;

        /* JADX INFO: renamed from: m */
        public float f5842m;

        /* JADX INFO: renamed from: n */
        public Paint.Cap f5843n;

        /* JADX INFO: renamed from: o */
        public Paint.Join f5844o;

        /* JADX INFO: renamed from: p */
        public float f5845p;

        public c(c cVar) {
            super(cVar);
            this.f5836g = LlmConfig.TEMPERATURE_MIN;
            this.f5838i = 1.0f;
            this.f5839j = 1.0f;
            this.f5840k = LlmConfig.TEMPERATURE_MIN;
            this.f5841l = 1.0f;
            this.f5842m = LlmConfig.TEMPERATURE_MIN;
            this.f5843n = Paint.Cap.BUTT;
            this.f5844o = Paint.Join.MITER;
            this.f5845p = 4.0f;
            this.f5834e = cVar.f5834e;
            this.f5835f = cVar.f5835f;
            this.f5836g = cVar.f5836g;
            this.f5838i = cVar.f5838i;
            this.f5837h = cVar.f5837h;
            this.f5861c = cVar.f5861c;
            this.f5839j = cVar.f5839j;
            this.f5840k = cVar.f5840k;
            this.f5841l = cVar.f5841l;
            this.f5842m = cVar.f5842m;
            this.f5843n = cVar.f5843n;
            this.f5844o = cVar.f5844o;
            this.f5845p = cVar.f5845p;
        }

        @Override // androidx.vectordrawable.graphics.drawable.C1242f.e
        /* JADX INFO: renamed from: a */
        public boolean mo6685a() {
            return this.f5837h.m78364i() || this.f5835f.m78364i();
        }

        @Override // androidx.vectordrawable.graphics.drawable.C1242f.e
        /* JADX INFO: renamed from: b */
        public boolean mo6686b(int[] iArr) {
            return this.f5835f.m78365j(iArr) | this.f5837h.m78365j(iArr);
        }

        /* JADX INFO: renamed from: e */
        public final Paint.Cap m6687e(int i10, Paint.Cap cap) {
            if (i10 == 0) {
                return Paint.Cap.BUTT;
            }
            if (i10 != 1) {
                return i10 != 2 ? cap : Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }

        /* JADX INFO: renamed from: f */
        public final Paint.Join m6688f(int i10, Paint.Join join) {
            if (i10 == 0) {
                return Paint.Join.MITER;
            }
            if (i10 != 1) {
                return i10 != 2 ? join : Paint.Join.BEVEL;
            }
            return Paint.Join.ROUND;
        }

        /* JADX INFO: renamed from: g */
        public void m6689g(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayM78431i = C15185k.m78431i(resources, theme, attributeSet, C1237a.f5798c);
            m6690h(typedArrayM78431i, xmlPullParser, theme);
            typedArrayM78431i.recycle();
        }

        public float getFillAlpha() {
            return this.f5839j;
        }

        public int getFillColor() {
            return this.f5837h.m78361e();
        }

        public float getStrokeAlpha() {
            return this.f5838i;
        }

        public int getStrokeColor() {
            return this.f5835f.m78361e();
        }

        public float getStrokeWidth() {
            return this.f5836g;
        }

        public float getTrimPathEnd() {
            return this.f5841l;
        }

        public float getTrimPathOffset() {
            return this.f5842m;
        }

        public float getTrimPathStart() {
            return this.f5840k;
        }

        /* JADX INFO: renamed from: h */
        public final void m6690h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
            this.f5834e = null;
            if (C15185k.m78430h(xmlPullParser, "pathData")) {
                String string = typedArray.getString(0);
                if (string != null) {
                    this.f5860b = string;
                }
                String string2 = typedArray.getString(2);
                if (string2 != null) {
                    this.f5859a = C15615j.m80148d(string2);
                }
                this.f5837h = C15185k.m78427e(typedArray, xmlPullParser, theme, "fillColor", 1, 0);
                this.f5839j = C15185k.m78428f(typedArray, xmlPullParser, "fillAlpha", 12, this.f5839j);
                this.f5843n = m6687e(C15185k.m78429g(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.f5843n);
                this.f5844o = m6688f(C15185k.m78429g(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.f5844o);
                this.f5845p = C15185k.m78428f(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.f5845p);
                this.f5835f = C15185k.m78427e(typedArray, xmlPullParser, theme, "strokeColor", 3, 0);
                this.f5838i = C15185k.m78428f(typedArray, xmlPullParser, "strokeAlpha", 11, this.f5838i);
                this.f5836g = C15185k.m78428f(typedArray, xmlPullParser, "strokeWidth", 4, this.f5836g);
                this.f5841l = C15185k.m78428f(typedArray, xmlPullParser, "trimPathEnd", 6, this.f5841l);
                this.f5842m = C15185k.m78428f(typedArray, xmlPullParser, "trimPathOffset", 7, this.f5842m);
                this.f5840k = C15185k.m78428f(typedArray, xmlPullParser, "trimPathStart", 5, this.f5840k);
                this.f5861c = C15185k.m78429g(typedArray, xmlPullParser, "fillType", 13, this.f5861c);
            }
        }

        public void setFillAlpha(float f10) {
            this.f5839j = f10;
        }

        public void setFillColor(int i10) {
            this.f5837h.m78366k(i10);
        }

        public void setStrokeAlpha(float f10) {
            this.f5838i = f10;
        }

        public void setStrokeColor(int i10) {
            this.f5835f.m78366k(i10);
        }

        public void setStrokeWidth(float f10) {
            this.f5836g = f10;
        }

        public void setTrimPathEnd(float f10) {
            this.f5841l = f10;
        }

        public void setTrimPathOffset(float f10) {
            this.f5842m = f10;
        }

        public void setTrimPathStart(float f10) {
            this.f5840k = f10;
        }

        public c() {
            this.f5836g = LlmConfig.TEMPERATURE_MIN;
            this.f5838i = 1.0f;
            this.f5839j = 1.0f;
            this.f5840k = LlmConfig.TEMPERATURE_MIN;
            this.f5841l = 1.0f;
            this.f5842m = LlmConfig.TEMPERATURE_MIN;
            this.f5843n = Paint.Cap.BUTT;
            this.f5844o = Paint.Join.MITER;
            this.f5845p = 4.0f;
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.f$g */
    public static class g {

        /* JADX INFO: renamed from: q */
        public static final Matrix f5863q = new Matrix();

        /* JADX INFO: renamed from: a */
        public final Path f5864a;

        /* JADX INFO: renamed from: b */
        public final Path f5865b;

        /* JADX INFO: renamed from: c */
        public final Matrix f5866c;

        /* JADX INFO: renamed from: d */
        public Paint f5867d;

        /* JADX INFO: renamed from: e */
        public Paint f5868e;

        /* JADX INFO: renamed from: f */
        public PathMeasure f5869f;

        /* JADX INFO: renamed from: g */
        public int f5870g;

        /* JADX INFO: renamed from: h */
        public final d f5871h;

        /* JADX INFO: renamed from: i */
        public float f5872i;

        /* JADX INFO: renamed from: j */
        public float f5873j;

        /* JADX INFO: renamed from: k */
        public float f5874k;

        /* JADX INFO: renamed from: l */
        public float f5875l;

        /* JADX INFO: renamed from: m */
        public int f5876m;

        /* JADX INFO: renamed from: n */
        public String f5877n;

        /* JADX INFO: renamed from: o */
        public Boolean f5878o;

        /* JADX INFO: renamed from: p */
        public final C20363a<String, Object> f5879p;

        public g(g gVar) {
            this.f5866c = new Matrix();
            this.f5872i = LlmConfig.TEMPERATURE_MIN;
            this.f5873j = LlmConfig.TEMPERATURE_MIN;
            this.f5874k = LlmConfig.TEMPERATURE_MIN;
            this.f5875l = LlmConfig.TEMPERATURE_MIN;
            this.f5876m = 255;
            this.f5877n = null;
            this.f5878o = null;
            C20363a<String, Object> c20363a = new C20363a<>();
            this.f5879p = c20363a;
            this.f5871h = new d(gVar.f5871h, c20363a);
            this.f5864a = new Path(gVar.f5864a);
            this.f5865b = new Path(gVar.f5865b);
            this.f5872i = gVar.f5872i;
            this.f5873j = gVar.f5873j;
            this.f5874k = gVar.f5874k;
            this.f5875l = gVar.f5875l;
            this.f5870g = gVar.f5870g;
            this.f5876m = gVar.f5876m;
            this.f5877n = gVar.f5877n;
            String str = gVar.f5877n;
            if (str != null) {
                c20363a.put(str, this);
            }
            this.f5878o = gVar.f5878o;
        }

        /* JADX INFO: renamed from: a */
        public static float m6695a(float f10, float f11, float f12, float f13) {
            return (f10 * f13) - (f11 * f12);
        }

        /* JADX INFO: renamed from: b */
        public void m6696b(Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            m6697c(this.f5871h, f5863q, canvas, i10, i11, colorFilter);
        }

        /* JADX INFO: renamed from: c */
        public final void m6697c(d dVar, Matrix matrix, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            d dVar2 = dVar;
            dVar2.f5846a.set(matrix);
            dVar2.f5846a.preConcat(dVar2.f5855j);
            canvas.save();
            int i12 = 0;
            while (i12 < dVar2.f5847b.size()) {
                e eVar = dVar2.f5847b.get(i12);
                if (eVar instanceof d) {
                    m6697c((d) eVar, dVar2.f5846a, canvas, i10, i11, colorFilter);
                } else if (eVar instanceof f) {
                    m6698d(dVar2, (f) eVar, canvas, i10, i11, colorFilter);
                }
                i12++;
                dVar2 = dVar;
            }
            canvas.restore();
        }

        /* JADX INFO: renamed from: d */
        public final void m6698d(d dVar, f fVar, Canvas canvas, int i10, int i11, ColorFilter colorFilter) {
            float f10 = i10 / this.f5874k;
            float f11 = i11 / this.f5875l;
            float fMin = Math.min(f10, f11);
            Matrix matrix = dVar.f5846a;
            this.f5866c.set(matrix);
            this.f5866c.postScale(f10, f11);
            float fM6699e = m6699e(matrix);
            if (fM6699e == LlmConfig.TEMPERATURE_MIN) {
                return;
            }
            fVar.m6694d(this.f5864a);
            Path path = this.f5864a;
            this.f5865b.reset();
            if (fVar.mo6683c()) {
                this.f5865b.setFillType(fVar.f5861c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                this.f5865b.addPath(path, this.f5866c);
                canvas.clipPath(this.f5865b);
                return;
            }
            c cVar = (c) fVar;
            float f12 = cVar.f5840k;
            if (f12 != LlmConfig.TEMPERATURE_MIN || cVar.f5841l != 1.0f) {
                float f13 = cVar.f5842m;
                float f14 = (f12 + f13) % 1.0f;
                float f15 = (cVar.f5841l + f13) % 1.0f;
                if (this.f5869f == null) {
                    this.f5869f = new PathMeasure();
                }
                this.f5869f.setPath(this.f5864a, false);
                float length = this.f5869f.getLength();
                float f16 = f14 * length;
                float f17 = f15 * length;
                path.reset();
                PathMeasure pathMeasure = this.f5869f;
                if (f16 > f17) {
                    pathMeasure.getSegment(f16, length, path, true);
                    this.f5869f.getSegment(LlmConfig.TEMPERATURE_MIN, f17, path, true);
                } else {
                    pathMeasure.getSegment(f16, f17, path, true);
                }
                path.rLineTo(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
            }
            this.f5865b.addPath(path, this.f5866c);
            if (cVar.f5837h.m78367l()) {
                C15178d c15178d = cVar.f5837h;
                if (this.f5868e == null) {
                    Paint paint = new Paint(1);
                    this.f5868e = paint;
                    paint.setStyle(Paint.Style.FILL);
                }
                Paint paint2 = this.f5868e;
                if (c15178d.m78363h()) {
                    Shader shaderM78362f = c15178d.m78362f();
                    shaderM78362f.setLocalMatrix(this.f5866c);
                    paint2.setShader(shaderM78362f);
                    paint2.setAlpha(Math.round(cVar.f5839j * 255.0f));
                } else {
                    paint2.setShader(null);
                    paint2.setAlpha(255);
                    paint2.setColor(C1242f.m6673a(c15178d.m78361e(), cVar.f5839j));
                }
                paint2.setColorFilter(colorFilter);
                this.f5865b.setFillType(cVar.f5861c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                canvas.drawPath(this.f5865b, paint2);
            }
            if (cVar.f5835f.m78367l()) {
                C15178d c15178d2 = cVar.f5835f;
                if (this.f5867d == null) {
                    Paint paint3 = new Paint(1);
                    this.f5867d = paint3;
                    paint3.setStyle(Paint.Style.STROKE);
                }
                Paint paint4 = this.f5867d;
                Paint.Join join = cVar.f5844o;
                if (join != null) {
                    paint4.setStrokeJoin(join);
                }
                Paint.Cap cap = cVar.f5843n;
                if (cap != null) {
                    paint4.setStrokeCap(cap);
                }
                paint4.setStrokeMiter(cVar.f5845p);
                if (c15178d2.m78363h()) {
                    Shader shaderM78362f2 = c15178d2.m78362f();
                    shaderM78362f2.setLocalMatrix(this.f5866c);
                    paint4.setShader(shaderM78362f2);
                    paint4.setAlpha(Math.round(cVar.f5838i * 255.0f));
                } else {
                    paint4.setShader(null);
                    paint4.setAlpha(255);
                    paint4.setColor(C1242f.m6673a(c15178d2.m78361e(), cVar.f5838i));
                }
                paint4.setColorFilter(colorFilter);
                paint4.setStrokeWidth(cVar.f5836g * fMin * fM6699e);
                canvas.drawPath(this.f5865b, paint4);
            }
        }

        /* JADX INFO: renamed from: e */
        public final float m6699e(Matrix matrix) {
            float[] fArr = {LlmConfig.TEMPERATURE_MIN, 1.0f, 1.0f, LlmConfig.TEMPERATURE_MIN};
            matrix.mapVectors(fArr);
            float fHypot = (float) Math.hypot(fArr[0], fArr[1]);
            float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
            float fM6695a = m6695a(fArr[0], fArr[1], fArr[2], fArr[3]);
            float fMax = Math.max(fHypot, fHypot2);
            return fMax > LlmConfig.TEMPERATURE_MIN ? Math.abs(fM6695a) / fMax : LlmConfig.TEMPERATURE_MIN;
        }

        /* JADX INFO: renamed from: f */
        public boolean m6700f() {
            if (this.f5878o == null) {
                this.f5878o = Boolean.valueOf(this.f5871h.mo6685a());
            }
            return this.f5878o.booleanValue();
        }

        /* JADX INFO: renamed from: g */
        public boolean m6701g(int[] iArr) {
            return this.f5871h.mo6686b(iArr);
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f5876m;
        }

        public void setAlpha(float f10) {
            setRootAlpha((int) (f10 * 255.0f));
        }

        public void setRootAlpha(int i10) {
            this.f5876m = i10;
        }

        public g() {
            this.f5866c = new Matrix();
            this.f5872i = LlmConfig.TEMPERATURE_MIN;
            this.f5873j = LlmConfig.TEMPERATURE_MIN;
            this.f5874k = LlmConfig.TEMPERATURE_MIN;
            this.f5875l = LlmConfig.TEMPERATURE_MIN;
            this.f5876m = 255;
            this.f5877n = null;
            this.f5878o = null;
            this.f5879p = new C20363a<>();
            this.f5871h = new d();
            this.f5864a = new Path();
            this.f5865b = new Path();
        }
    }

    /* JADX INFO: renamed from: androidx.vectordrawable.graphics.drawable.f$d */
    public static class d extends e {

        /* JADX INFO: renamed from: a */
        public final Matrix f5846a;

        /* JADX INFO: renamed from: b */
        public final ArrayList<e> f5847b;

        /* JADX INFO: renamed from: c */
        public float f5848c;

        /* JADX INFO: renamed from: d */
        public float f5849d;

        /* JADX INFO: renamed from: e */
        public float f5850e;

        /* JADX INFO: renamed from: f */
        public float f5851f;

        /* JADX INFO: renamed from: g */
        public float f5852g;

        /* JADX INFO: renamed from: h */
        public float f5853h;

        /* JADX INFO: renamed from: i */
        public float f5854i;

        /* JADX INFO: renamed from: j */
        public final Matrix f5855j;

        /* JADX INFO: renamed from: k */
        public int f5856k;

        /* JADX INFO: renamed from: l */
        public int[] f5857l;

        /* JADX INFO: renamed from: m */
        public String f5858m;

        public d(d dVar, C20363a<String, Object> c20363a) {
            f bVar;
            super();
            this.f5846a = new Matrix();
            this.f5847b = new ArrayList<>();
            this.f5848c = LlmConfig.TEMPERATURE_MIN;
            this.f5849d = LlmConfig.TEMPERATURE_MIN;
            this.f5850e = LlmConfig.TEMPERATURE_MIN;
            this.f5851f = 1.0f;
            this.f5852g = 1.0f;
            this.f5853h = LlmConfig.TEMPERATURE_MIN;
            this.f5854i = LlmConfig.TEMPERATURE_MIN;
            Matrix matrix = new Matrix();
            this.f5855j = matrix;
            this.f5858m = null;
            this.f5848c = dVar.f5848c;
            this.f5849d = dVar.f5849d;
            this.f5850e = dVar.f5850e;
            this.f5851f = dVar.f5851f;
            this.f5852g = dVar.f5852g;
            this.f5853h = dVar.f5853h;
            this.f5854i = dVar.f5854i;
            this.f5857l = dVar.f5857l;
            String str = dVar.f5858m;
            this.f5858m = str;
            this.f5856k = dVar.f5856k;
            if (str != null) {
                c20363a.put(str, this);
            }
            matrix.set(dVar.f5855j);
            ArrayList<e> arrayList = dVar.f5847b;
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                e eVar = arrayList.get(i10);
                if (eVar instanceof d) {
                    this.f5847b.add(new d((d) eVar, c20363a));
                } else {
                    if (eVar instanceof c) {
                        bVar = new c((c) eVar);
                    } else {
                        if (!(eVar instanceof b)) {
                            C18248r0.m88772a("Unknown object in the tree!");
                            throw null;
                        }
                        bVar = new b((b) eVar);
                    }
                    this.f5847b.add(bVar);
                    String str2 = bVar.f5860b;
                    if (str2 != null) {
                        c20363a.put(str2, bVar);
                    }
                }
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.C1242f.e
        /* JADX INFO: renamed from: a */
        public boolean mo6685a() {
            for (int i10 = 0; i10 < this.f5847b.size(); i10++) {
                if (this.f5847b.get(i10).mo6685a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.vectordrawable.graphics.drawable.C1242f.e
        /* JADX INFO: renamed from: b */
        public boolean mo6686b(int[] iArr) {
            boolean zMo6686b = false;
            for (int i10 = 0; i10 < this.f5847b.size(); i10++) {
                zMo6686b |= this.f5847b.get(i10).mo6686b(iArr);
            }
            return zMo6686b;
        }

        /* JADX INFO: renamed from: c */
        public void m6691c(Resources resources, AttributeSet attributeSet, Resources.Theme theme, XmlPullParser xmlPullParser) {
            TypedArray typedArrayM78431i = C15185k.m78431i(resources, theme, attributeSet, C1237a.f5797b);
            m6693e(typedArrayM78431i, xmlPullParser);
            typedArrayM78431i.recycle();
        }

        /* JADX INFO: renamed from: d */
        public final void m6692d() {
            this.f5855j.reset();
            this.f5855j.postTranslate(-this.f5849d, -this.f5850e);
            this.f5855j.postScale(this.f5851f, this.f5852g);
            this.f5855j.postRotate(this.f5848c, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
            this.f5855j.postTranslate(this.f5853h + this.f5849d, this.f5854i + this.f5850e);
        }

        /* JADX INFO: renamed from: e */
        public final void m6693e(TypedArray typedArray, XmlPullParser xmlPullParser) {
            this.f5857l = null;
            this.f5848c = C15185k.m78428f(typedArray, xmlPullParser, MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION, 5, this.f5848c);
            this.f5849d = typedArray.getFloat(1, this.f5849d);
            this.f5850e = typedArray.getFloat(2, this.f5850e);
            this.f5851f = C15185k.m78428f(typedArray, xmlPullParser, "scaleX", 3, this.f5851f);
            this.f5852g = C15185k.m78428f(typedArray, xmlPullParser, "scaleY", 4, this.f5852g);
            this.f5853h = C15185k.m78428f(typedArray, xmlPullParser, "translateX", 6, this.f5853h);
            this.f5854i = C15185k.m78428f(typedArray, xmlPullParser, "translateY", 7, this.f5854i);
            String string = typedArray.getString(0);
            if (string != null) {
                this.f5858m = string;
            }
            m6692d();
        }

        public String getGroupName() {
            return this.f5858m;
        }

        public Matrix getLocalMatrix() {
            return this.f5855j;
        }

        public float getPivotX() {
            return this.f5849d;
        }

        public float getPivotY() {
            return this.f5850e;
        }

        public float getRotation() {
            return this.f5848c;
        }

        public float getScaleX() {
            return this.f5851f;
        }

        public float getScaleY() {
            return this.f5852g;
        }

        public float getTranslateX() {
            return this.f5853h;
        }

        public float getTranslateY() {
            return this.f5854i;
        }

        public void setPivotX(float f10) {
            if (f10 != this.f5849d) {
                this.f5849d = f10;
                m6692d();
            }
        }

        public void setPivotY(float f10) {
            if (f10 != this.f5850e) {
                this.f5850e = f10;
                m6692d();
            }
        }

        public void setRotation(float f10) {
            if (f10 != this.f5848c) {
                this.f5848c = f10;
                m6692d();
            }
        }

        public void setScaleX(float f10) {
            if (f10 != this.f5851f) {
                this.f5851f = f10;
                m6692d();
            }
        }

        public void setScaleY(float f10) {
            if (f10 != this.f5852g) {
                this.f5852g = f10;
                m6692d();
            }
        }

        public void setTranslateX(float f10) {
            if (f10 != this.f5853h) {
                this.f5853h = f10;
                m6692d();
            }
        }

        public void setTranslateY(float f10) {
            if (f10 != this.f5854i) {
                this.f5854i = f10;
                m6692d();
            }
        }

        public d() {
            super();
            this.f5846a = new Matrix();
            this.f5847b = new ArrayList<>();
            this.f5848c = LlmConfig.TEMPERATURE_MIN;
            this.f5849d = LlmConfig.TEMPERATURE_MIN;
            this.f5850e = LlmConfig.TEMPERATURE_MIN;
            this.f5851f = 1.0f;
            this.f5852g = 1.0f;
            this.f5853h = LlmConfig.TEMPERATURE_MIN;
            this.f5854i = LlmConfig.TEMPERATURE_MIN;
            this.f5855j = new Matrix();
            this.f5858m = null;
        }
    }
}
