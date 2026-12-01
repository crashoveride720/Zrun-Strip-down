package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.C1171p;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.p055ar.C3091e0;
import com.google.android.material.R$dimen;
import com.google.android.material.R$styleable;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p333ff.C13670a;
import p439kf.AbstractC15337e;
import p439kf.AbstractC15338f;
import p439kf.C15342j;
import p439kf.InterfaceC15334b;
import p439kf.InterfaceC15339g;
import p447l1.C15608c;
import p503o1.C16638a;
import p614rp.C18248r0;
import p630t1.C18595i;

/* JADX INFO: loaded from: classes4.dex */
public class CarouselLayoutManager extends RecyclerView.AbstractC1134p implements InterfaceC15334b, RecyclerView.AbstractC1144z.b {

    /* JADX INFO: renamed from: b */
    public int f62581b;

    /* JADX INFO: renamed from: c */
    public int f62582c;

    /* JADX INFO: renamed from: d */
    public int f62583d;

    /* JADX INFO: renamed from: e */
    public boolean f62584e;

    /* JADX INFO: renamed from: f */
    public final C10324c f62585f;

    /* JADX INFO: renamed from: g */
    public AbstractC15338f f62586g;

    /* JADX INFO: renamed from: h */
    public C10328c f62587h;

    /* JADX INFO: renamed from: i */
    public C10327b f62588i;

    /* JADX INFO: renamed from: j */
    public int f62589j;

    /* JADX INFO: renamed from: k */
    public Map<Integer, C10327b> f62590k;

    /* JADX INFO: renamed from: l */
    public AbstractC15337e f62591l;

    /* JADX INFO: renamed from: m */
    public final View.OnLayoutChangeListener f62592m;

    /* JADX INFO: renamed from: n */
    public int f62593n;

    /* JADX INFO: renamed from: o */
    public int f62594o;

    /* JADX INFO: renamed from: p */
    public int f62595p;

    /* JADX INFO: renamed from: com.google.android.material.carousel.CarouselLayoutManager$a */
    public class C10322a extends C1171p {
        public C10322a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C1171p
        public int calculateDxToMakeVisible(View view, int i10) {
            if (CarouselLayoutManager.this.f62587h == null || !CarouselLayoutManager.this.mo60020d()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.m60033u(carouselLayoutManager.getPosition(view));
        }

        @Override // androidx.recyclerview.widget.C1171p
        public int calculateDyToMakeVisible(View view, int i10) {
            if (CarouselLayoutManager.this.f62587h == null || CarouselLayoutManager.this.mo60020d()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.m60033u(carouselLayoutManager.getPosition(view));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1144z
        public PointF computeScrollVectorForPosition(int i10) {
            return CarouselLayoutManager.this.computeScrollVectorForPosition(i10);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.CarouselLayoutManager$b */
    public static final class C10323b {

        /* JADX INFO: renamed from: a */
        public final View f62597a;

        /* JADX INFO: renamed from: b */
        public final float f62598b;

        /* JADX INFO: renamed from: c */
        public final float f62599c;

        /* JADX INFO: renamed from: d */
        public final C10325d f62600d;

        public C10323b(View view, float f10, float f11, C10325d c10325d) {
            this.f62597a = view;
            this.f62598b = f10;
            this.f62599c = f11;
            this.f62600d = c10325d;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.CarouselLayoutManager$c */
    public static class C10324c extends RecyclerView.AbstractC1133o {

        /* JADX INFO: renamed from: d */
        public final Paint f62601d;

        /* JADX INFO: renamed from: e */
        public List<C10327b.c> f62602e;

        public C10324c() {
            Paint paint = new Paint();
            this.f62601d = paint;
            this.f62602e = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        /* JADX INFO: renamed from: c */
        public void m60038c(List<C10327b.c> list) {
            this.f62602e = Collections.unmodifiableList(list);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1133o
        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0) {
            super.onDrawOver(canvas, recyclerView, c1116a0);
            this.f62601d.setStrokeWidth(recyclerView.getResources().getDimension(R$dimen.m3_carousel_debug_keyline_width));
            for (C10327b.c cVar : this.f62602e) {
                this.f62601d.setColor(C15608c.m80122c(-65281, -16776961, cVar.f62625c));
                if (((CarouselLayoutManager) recyclerView.getLayoutManager()).mo60020d()) {
                    canvas.drawLine(cVar.f62624b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).m59999K(), cVar.f62624b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).m59994F(), this.f62601d);
                } else {
                    canvas.drawLine(((CarouselLayoutManager) recyclerView.getLayoutManager()).m59996H(), cVar.f62624b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).m59997I(), cVar.f62624b, this.f62601d);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.CarouselLayoutManager$d */
    public static class C10325d {

        /* JADX INFO: renamed from: a */
        public final C10327b.c f62603a;

        /* JADX INFO: renamed from: b */
        public final C10327b.c f62604b;

        public C10325d(C10327b.c cVar, C10327b.c cVar2) {
            C18595i.m90001a(cVar.f62623a <= cVar2.f62623a);
            this.f62603a = cVar;
            this.f62604b = cVar2;
        }
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f62584e = false;
        this.f62585f = new C10324c();
        this.f62589j = 0;
        this.f62592m = new View.OnLayoutChangeListener() { // from class: kf.c
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                CarouselLayoutManager.m59982f(this.f82904a, view, i12, i13, i14, i15, i16, i17, i18, i19);
            }
        };
        this.f62594o = -1;
        this.f62595p = 0;
        m60017b0(new C15342j());
        m60015a0(context, attributeSet);
    }

    /* JADX INFO: renamed from: O */
    public static C10325d m59980O(List<C10327b.c> list, float f10, boolean z10) {
        float f11 = Float.MAX_VALUE;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        float f12 = -3.4028235E38f;
        float f13 = Float.MAX_VALUE;
        float f14 = Float.MAX_VALUE;
        for (int i14 = 0; i14 < list.size(); i14++) {
            C10327b.c cVar = list.get(i14);
            float f15 = z10 ? cVar.f62624b : cVar.f62623a;
            float fAbs = Math.abs(f15 - f10);
            if (f15 <= f10 && fAbs <= f11) {
                i10 = i14;
                f11 = fAbs;
            }
            if (f15 > f10 && fAbs <= f13) {
                i12 = i14;
                f13 = fAbs;
            }
            if (f15 <= f14) {
                i11 = i14;
                f14 = f15;
            }
            if (f15 > f12) {
                i13 = i14;
                f12 = f15;
            }
        }
        if (i10 == -1) {
            i10 = i11;
        }
        if (i12 == -1) {
            i12 = i13;
        }
        return new C10325d(list.get(i10), list.get(i12));
    }

    private int convertFocusDirectionToLayoutDirection(int i10) {
        int orientation = getOrientation();
        if (i10 == 1) {
            return -1;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 17) {
            if (orientation == 0) {
                return m60003P() ? 1 : -1;
            }
            return Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return orientation == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 66) {
            if (orientation == 0) {
                return m60003P() ? -1 : 1;
            }
            return Integer.MIN_VALUE;
        }
        if (i10 == 130) {
            return orientation == 1 ? 1 : Integer.MIN_VALUE;
        }
        Log.d("CarouselLayoutManager", "Unknown focus request:" + i10);
        return Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m59982f(final CarouselLayoutManager carouselLayoutManager, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        carouselLayoutManager.getClass();
        if (i10 == i14 && i11 == i15 && i12 == i16 && i13 == i17) {
            return;
        }
        view.post(new Runnable() { // from class: kf.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f82905a.m60010W();
            }
        });
    }

    private int scrollBy(int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        if (this.f62587h == null) {
            m60009V(c1141w);
        }
        int iM59988v = m59988v(i10, this.f62581b, this.f62582c, this.f62583d);
        this.f62581b += iM59988v;
        m60021d0(this.f62587h);
        float fM60060f = this.f62588i.m60060f() / 2.0f;
        float fM60031s = m60031s(getPosition(getChildAt(0)));
        Rect rect = new Rect();
        boolean zM60003P = m60003P();
        C10327b c10327b = this.f62588i;
        float f10 = zM60003P ? c10327b.m60062h().f62624b : c10327b.m60055a().f62624b;
        float f11 = Float.MAX_VALUE;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            float fAbs = Math.abs(f10 - m60008U(childAt, fM60031s, fM60060f, rect));
            if (childAt != null && fAbs < f11) {
                this.f62594o = getPosition(childAt);
                f11 = fAbs;
            }
            fM60031s = m60025m(fM60031s, this.f62588i.m60060f());
        }
        m60035x(c1141w, c1116a0);
        return iM59988v;
    }

    /* JADX INFO: renamed from: v */
    public static int m59988v(int i10, int i11, int i12, int i13) {
        int i14 = i11 + i10;
        if (i14 < i12) {
            return i12 - i11;
        }
        return i14 > i13 ? i13 - i11 : i10;
    }

    /* JADX INFO: renamed from: A */
    public final int m59989A() {
        int i10;
        int i11;
        if (getChildCount() <= 0) {
            return 0;
        }
        RecyclerView.C1135q c1135q = (RecyclerView.C1135q) getChildAt(0).getLayoutParams();
        if (this.f62591l.f82906a == 0) {
            i10 = ((ViewGroup.MarginLayoutParams) c1135q).leftMargin;
            i11 = ((ViewGroup.MarginLayoutParams) c1135q).rightMargin;
        } else {
            i10 = ((ViewGroup.MarginLayoutParams) c1135q).topMargin;
            i11 = ((ViewGroup.MarginLayoutParams) c1135q).bottomMargin;
        }
        return i10 + i11;
    }

    /* JADX INFO: renamed from: B */
    public final C10327b m59990B(int i10) {
        C10327b c10327b;
        Map<Integer, C10327b> map = this.f62590k;
        return (map == null || (c10327b = map.get(Integer.valueOf(C16638a.m83414b(i10, 0, Math.max(0, getItemCount() + (-1)))))) == null) ? this.f62587h.m60094g() : c10327b;
    }

    /* JADX INFO: renamed from: C */
    public final int m59991C() {
        if (getClipToPadding() || !this.f62586g.m79309f()) {
            return 0;
        }
        return getOrientation() == 1 ? getPaddingTop() : getPaddingLeft();
    }

    /* JADX INFO: renamed from: D */
    public final float m59992D(float f10, C10325d c10325d) {
        C10327b.c cVar = c10325d.f62603a;
        float f11 = cVar.f62626d;
        C10327b.c cVar2 = c10325d.f62604b;
        return C13670a.m72987b(f11, cVar2.f62626d, cVar.f62624b, cVar2.f62624b, f10);
    }

    /* JADX INFO: renamed from: E */
    public int m59993E(int i10, C10327b c10327b) {
        return m60001M(i10, c10327b) - this.f62581b;
    }

    /* JADX INFO: renamed from: F */
    public final int m59994F() {
        return this.f62591l.mo79293g();
    }

    /* JADX INFO: renamed from: G */
    public final int m59995G() {
        return this.f62591l.mo79294h();
    }

    /* JADX INFO: renamed from: H */
    public final int m59996H() {
        return this.f62591l.mo79295i();
    }

    /* JADX INFO: renamed from: I */
    public final int m59997I() {
        return this.f62591l.mo79296j();
    }

    /* JADX INFO: renamed from: J */
    public final int m59998J() {
        return this.f62591l.mo79297k();
    }

    /* JADX INFO: renamed from: K */
    public final int m59999K() {
        return this.f62591l.mo79298l();
    }

    /* JADX INFO: renamed from: L */
    public final int m60000L() {
        if (getClipToPadding() || !this.f62586g.m79309f()) {
            return 0;
        }
        return getOrientation() == 1 ? getPaddingBottom() : getPaddingRight();
    }

    /* JADX INFO: renamed from: M */
    public final int m60001M(int i10, C10327b c10327b) {
        return m60003P() ? (int) (((m60036y() - c10327b.m60062h().f62623a) - (i10 * c10327b.m60060f())) - (c10327b.m60060f() / 2.0f)) : (int) (((i10 * c10327b.m60060f()) - c10327b.m60055a().f62623a) + (c10327b.m60060f() / 2.0f));
    }

    /* JADX INFO: renamed from: N */
    public final int m60002N(int i10, C10327b c10327b) {
        int i11 = Integer.MAX_VALUE;
        for (C10327b.c cVar : c10327b.m60059e()) {
            float fM60060f = (i10 * c10327b.m60060f()) + (c10327b.m60060f() / 2.0f);
            int iM60036y = (m60003P() ? (int) ((m60036y() - cVar.f62623a) - fM60060f) : (int) (fM60060f - cVar.f62623a)) - this.f62581b;
            if (Math.abs(i11) > Math.abs(iM60036y)) {
                i11 = iM60036y;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: P */
    public boolean m60003P() {
        return mo60020d() && getLayoutDirection() == 1;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m60004Q(float f10, C10325d c10325d) {
        float fM60026n = m60026n(f10, m59992D(f10, c10325d) / 2.0f);
        if (m60003P()) {
            return fM60026n < LlmConfig.TEMPERATURE_MIN;
        }
        return fM60026n > ((float) m60036y());
    }

    /* JADX INFO: renamed from: R */
    public final boolean m60005R(float f10, C10325d c10325d) {
        float fM60025m = m60025m(f10, m59992D(f10, c10325d) / 2.0f);
        if (m60003P()) {
            return fM60025m > ((float) m60036y());
        }
        return fM60025m < LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: S */
    public final void m60006S() {
        if (this.f62584e && Log.isLoggable("CarouselLayoutManager", 3)) {
            Log.d("CarouselLayoutManager", "internal representation of views on the screen");
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                Log.d("CarouselLayoutManager", "item position " + getPosition(childAt) + ", center:" + m60037z(childAt) + ", child index:" + i10);
            }
            Log.d("CarouselLayoutManager", "==============");
        }
    }

    /* JADX INFO: renamed from: T */
    public final C10323b m60007T(RecyclerView.C1141w c1141w, float f10, int i10) {
        View viewM5996p = c1141w.m5996p(i10);
        measureChildWithMargins(viewM5996p, 0, 0);
        float fM60025m = m60025m(f10, this.f62588i.m60060f() / 2.0f);
        C10325d c10325dM59980O = m59980O(this.f62588i.m60061g(), fM60025m, false);
        return new C10323b(viewM5996p, fM60025m, m60030r(viewM5996p, fM60025m, c10325dM59980O), c10325dM59980O);
    }

    /* JADX INFO: renamed from: U */
    public final float m60008U(View view, float f10, float f11, Rect rect) {
        float fM60025m = m60025m(f10, f11);
        C10325d c10325dM59980O = m59980O(this.f62588i.m60061g(), fM60025m, false);
        float fM60030r = m60030r(view, fM60025m, c10325dM59980O);
        super.getDecoratedBoundsWithMargins(view, rect);
        m60019c0(view, fM60025m, c10325dM59980O);
        this.f62591l.mo79301o(view, rect, f11, fM60030r);
        return fM60030r;
    }

    /* JADX INFO: renamed from: V */
    public final void m60009V(RecyclerView.C1141w c1141w) {
        View viewM5996p = c1141w.m5996p(0);
        measureChildWithMargins(viewM5996p, 0, 0);
        C10327b c10327bMo79310g = this.f62586g.mo79310g(this, viewM5996p);
        if (m60003P()) {
            c10327bMo79310g = C10327b.m60054n(c10327bMo79310g, m60036y());
        }
        this.f62587h = C10328c.m60082f(this, c10327bMo79310g, m59989A(), m59991C(), m60000L());
    }

    /* JADX INFO: renamed from: W */
    public final void m60010W() {
        this.f62587h = null;
        requestLayout();
    }

    /* JADX INFO: renamed from: X */
    public final void m60011X(RecyclerView.C1141w c1141w) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            float fM60037z = m60037z(childAt);
            if (!m60005R(fM60037z, m59980O(this.f62588i.m60061g(), fM60037z, true))) {
                break;
            } else {
                removeAndRecycleView(childAt, c1141w);
            }
        }
        while (getChildCount() - 1 >= 0) {
            View childAt2 = getChildAt(getChildCount() - 1);
            float fM60037z2 = m60037z(childAt2);
            if (!m60004Q(fM60037z2, m59980O(this.f62588i.m60061g(), fM60037z2, true))) {
                return;
            } else {
                removeAndRecycleView(childAt2, c1141w);
            }
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m60012Y(RecyclerView recyclerView, int i10) {
        if (mo60020d()) {
            recyclerView.scrollBy(i10, 0);
        } else {
            recyclerView.scrollBy(0, i10);
        }
    }

    /* JADX INFO: renamed from: Z */
    public void m60013Z(int i10) {
        this.f62595p = i10;
        m60010W();
    }

    @Override // p439kf.InterfaceC15334b
    /* JADX INFO: renamed from: a */
    public int mo60014a() {
        return getWidth();
    }

    /* JADX INFO: renamed from: a0 */
    public final void m60015a0(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Carousel);
            m60013Z(typedArrayObtainStyledAttributes.getInt(R$styleable.Carousel_carousel_alignment, 0));
            setOrientation(typedArrayObtainStyledAttributes.getInt(R$styleable.RecyclerView_android_orientation, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // p439kf.InterfaceC15334b
    /* JADX INFO: renamed from: b */
    public int mo60016b() {
        return getHeight();
    }

    /* JADX INFO: renamed from: b0 */
    public void m60017b0(AbstractC15338f abstractC15338f) {
        this.f62586g = abstractC15338f;
        m60010W();
    }

    @Override // p439kf.InterfaceC15334b
    /* JADX INFO: renamed from: c */
    public int mo60018c() {
        return this.f62595p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c0 */
    public final void m60019c0(View view, float f10, C10325d c10325d) {
        if (view instanceof InterfaceC15339g) {
            C10327b.c cVar = c10325d.f62603a;
            float f11 = cVar.f62625c;
            C10327b.c cVar2 = c10325d.f62604b;
            float fM72987b = C13670a.m72987b(f11, cVar2.f62625c, cVar.f62623a, cVar2.f62623a, f10);
            float height = view.getHeight();
            float width = view.getWidth();
            RectF rectFMo79292f = this.f62591l.mo79292f(height, width, C13670a.m72987b(LlmConfig.TEMPERATURE_MIN, height / 2.0f, LlmConfig.TEMPERATURE_MIN, 1.0f, fM72987b), C13670a.m72987b(LlmConfig.TEMPERATURE_MIN, width / 2.0f, LlmConfig.TEMPERATURE_MIN, 1.0f, fM72987b));
            float fM60030r = m60030r(view, f10, c10325d);
            RectF rectF = new RectF(fM60030r - (rectFMo79292f.width() / 2.0f), fM60030r - (rectFMo79292f.height() / 2.0f), fM60030r + (rectFMo79292f.width() / 2.0f), (rectFMo79292f.height() / 2.0f) + fM60030r);
            RectF rectF2 = new RectF(m59996H(), m59999K(), m59997I(), m59994F());
            if (this.f62586g.m79309f()) {
                this.f62591l.mo79290a(rectFMo79292f, rectF, rectF2);
            }
            this.f62591l.mo79300n(rectFMo79292f, rectF, rectF2);
            ((InterfaceC15339g) view).setMaskRectF(rectFMo79292f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public boolean canScrollHorizontally() {
        return mo60020d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public boolean canScrollVertically() {
        return !mo60020d();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeHorizontalScrollExtent(RecyclerView.C1116a0 c1116a0) {
        if (getChildCount() == 0 || this.f62587h == null || getItemCount() <= 1) {
            return 0;
        }
        return (int) (getWidth() * (this.f62587h.m60094g().m60060f() / computeHorizontalScrollRange(c1116a0)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeHorizontalScrollOffset(RecyclerView.C1116a0 c1116a0) {
        return this.f62581b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeHorizontalScrollRange(RecyclerView.C1116a0 c1116a0) {
        return this.f62583d - this.f62582c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1144z.b
    public PointF computeScrollVectorForPosition(int i10) {
        if (this.f62587h == null) {
            return null;
        }
        int iM59993E = m59993E(i10, m59990B(i10));
        return mo60020d() ? new PointF(iM59993E, LlmConfig.TEMPERATURE_MIN) : new PointF(LlmConfig.TEMPERATURE_MIN, iM59993E);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeVerticalScrollExtent(RecyclerView.C1116a0 c1116a0) {
        if (getChildCount() == 0 || this.f62587h == null || getItemCount() <= 1) {
            return 0;
        }
        return (int) (getHeight() * (this.f62587h.m60094g().m60060f() / computeVerticalScrollRange(c1116a0)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeVerticalScrollOffset(RecyclerView.C1116a0 c1116a0) {
        return this.f62581b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeVerticalScrollRange(RecyclerView.C1116a0 c1116a0) {
        return this.f62583d - this.f62582c;
    }

    @Override // p439kf.InterfaceC15334b
    /* JADX INFO: renamed from: d */
    public boolean mo60020d() {
        return this.f62591l.f82906a == 0;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m60021d0(C10328c c10328c) {
        int i10 = this.f62583d;
        int i11 = this.f62582c;
        if (i10 <= i11) {
            this.f62588i = m60003P() ? c10328c.m60095h() : c10328c.m60099l();
        } else {
            this.f62588i = c10328c.m60097j(this.f62581b, i11, i10);
        }
        this.f62585f.m60038c(this.f62588i.m60061g());
    }

    /* JADX INFO: renamed from: e0 */
    public final void m60022e0() {
        int itemCount = getItemCount();
        int i10 = this.f62593n;
        if (itemCount == i10 || this.f62587h == null) {
            return;
        }
        if (this.f62586g.mo79311h(this, i10)) {
            m60010W();
        }
        this.f62593n = itemCount;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m60023f0() {
        if (!this.f62584e || getChildCount() < 1) {
            return;
        }
        int i10 = 0;
        while (i10 < getChildCount() - 1) {
            int position = getPosition(getChildAt(i10));
            int i11 = i10 + 1;
            int position2 = getPosition(getChildAt(i11));
            if (position > position2) {
                m60006S();
                throw new IllegalStateException("Detected invalid child order. Child at index [" + i10 + "] had adapter position [" + position + "] and child at index [" + i11 + "] had adapter position [" + position2 + "].");
            }
            i10 = i11;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public RecyclerView.C1135q generateDefaultLayoutParams() {
        return new RecyclerView.C1135q(-2, -2);
    }

    public final View getChildClosestToEnd() {
        return getChildAt(m60003P() ? 0 : getChildCount() - 1);
    }

    public final View getChildClosestToStart() {
        return getChildAt(m60003P() ? getChildCount() - 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        super.getDecoratedBoundsWithMargins(view, rect);
        float fCenterY = rect.centerY();
        if (mo60020d()) {
            fCenterY = rect.centerX();
        }
        float fM59992D = m59992D(fCenterY, m59980O(this.f62588i.m60061g(), fCenterY, true));
        boolean zMo60020d = mo60020d();
        float fHeight = LlmConfig.TEMPERATURE_MIN;
        float fWidth = zMo60020d ? (rect.width() - fM59992D) / 2.0f : 0.0f;
        if (!mo60020d()) {
            fHeight = (rect.height() - fM59992D) / 2.0f;
        }
        rect.set((int) (rect.left + fWidth), (int) (rect.top + fHeight), (int) (rect.right - fWidth), (int) (rect.bottom - fHeight));
    }

    public int getOrientation() {
        return this.f62591l.f82906a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    /* JADX INFO: renamed from: l */
    public final void m60024l(View view, int i10, C10323b c10323b) {
        float fM60060f = this.f62588i.m60060f() / 2.0f;
        addView(view, i10);
        float f10 = c10323b.f62599c;
        this.f62591l.mo79299m(view, (int) (f10 - fM60060f), (int) (f10 + fM60060f));
        m60019c0(view, c10323b.f62598b, c10323b.f62600d);
    }

    /* JADX INFO: renamed from: m */
    public final float m60025m(float f10, float f11) {
        return m60003P() ? f10 - f11 : f10 + f11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void measureChildWithMargins(View view, int i10, int i11) {
        if (!(view instanceof InterfaceC15339g)) {
            C18248r0.m88772a("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
            return;
        }
        RecyclerView.C1135q c1135q = (RecyclerView.C1135q) view.getLayoutParams();
        Rect rect = new Rect();
        calculateItemDecorationsForChild(view, rect);
        int i12 = i10 + rect.left + rect.right;
        int i13 = i11 + rect.top + rect.bottom;
        C10328c c10328c = this.f62587h;
        float fM60060f = (c10328c == null || this.f62591l.f82906a != 0) ? ((ViewGroup.MarginLayoutParams) c1135q).width : c10328c.m60094g().m60060f();
        C10328c c10328c2 = this.f62587h;
        view.measure(RecyclerView.AbstractC1134p.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) c1135q).leftMargin + ((ViewGroup.MarginLayoutParams) c1135q).rightMargin + i12, (int) fM60060f, canScrollHorizontally()), RecyclerView.AbstractC1134p.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) c1135q).topMargin + ((ViewGroup.MarginLayoutParams) c1135q).bottomMargin + i13, (int) ((c10328c2 == null || this.f62591l.f82906a != 1) ? ((ViewGroup.MarginLayoutParams) c1135q).height : c10328c2.m60094g().m60060f()), canScrollVertically()));
    }

    /* JADX INFO: renamed from: n */
    public final float m60026n(float f10, float f11) {
        return m60003P() ? f10 + f11 : f10 - f11;
    }

    /* JADX INFO: renamed from: o */
    public final void m60027o(RecyclerView.C1141w c1141w, int i10, int i11) {
        if (i10 < 0 || i10 >= getItemCount()) {
            return;
        }
        C10323b c10323bM60007T = m60007T(c1141w, m60031s(i10), i10);
        m60024l(c10323bM60007T.f62597a, i11, c10323bM60007T);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f62586g.m79308e(recyclerView.getContext());
        m60010W();
        recyclerView.addOnLayoutChangeListener(this.f62592m);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.C1141w c1141w) {
        super.onDetachedFromWindow(recyclerView, c1141w);
        recyclerView.removeOnLayoutChangeListener(this.f62592m);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public View onFocusSearchFailed(View view, int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        int iConvertFocusDirectionToLayoutDirection;
        if (getChildCount() == 0 || (iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        if (iConvertFocusDirectionToLayoutDirection == -1) {
            if (getPosition(view) == 0) {
                return null;
            }
            m60027o(c1141w, getPosition(getChildAt(0)) - 1, 0);
            return getChildClosestToStart();
        }
        if (getPosition(view) == getItemCount() - 1) {
            return null;
        }
        m60027o(c1141w, getPosition(getChildAt(getChildCount() - 1)) + 1, -1);
        return getChildClosestToEnd();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(getPosition(getChildAt(0)));
            accessibilityEvent.setToIndex(getPosition(getChildAt(getChildCount() - 1)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onItemsAdded(RecyclerView recyclerView, int i10, int i11) {
        super.onItemsAdded(recyclerView, i10, i11);
        m60022e0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onItemsRemoved(RecyclerView recyclerView, int i10, int i11) {
        super.onItemsRemoved(recyclerView, i10, i11);
        m60022e0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onLayoutChildren(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        if (c1116a0.m5868b() <= 0 || m60036y() <= LlmConfig.TEMPERATURE_MIN) {
            removeAndRecycleAllViews(c1141w);
            this.f62589j = 0;
            return;
        }
        boolean zM60003P = m60003P();
        boolean z10 = this.f62587h == null;
        if (z10) {
            m60009V(c1141w);
        }
        int iM60034w = m60034w(this.f62587h);
        int iM60032t = m60032t(c1116a0, this.f62587h);
        this.f62582c = zM60003P ? iM60032t : iM60034w;
        if (zM60003P) {
            iM60032t = iM60034w;
        }
        this.f62583d = iM60032t;
        if (z10) {
            this.f62581b = iM60034w;
            this.f62590k = this.f62587h.m60096i(getItemCount(), this.f62582c, this.f62583d, m60003P());
            int i10 = this.f62594o;
            if (i10 != -1) {
                this.f62581b = m60001M(i10, m59990B(i10));
            }
        }
        int i11 = this.f62581b;
        this.f62581b = i11 + m59988v(0, i11, this.f62582c, this.f62583d);
        this.f62589j = C16638a.m83414b(this.f62589j, 0, c1116a0.m5868b());
        m60021d0(this.f62587h);
        detachAndScrapAttachedViews(c1141w);
        m60035x(c1141w, c1116a0);
        this.f62593n = getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onLayoutCompleted(RecyclerView.C1116a0 c1116a0) {
        super.onLayoutCompleted(c1116a0);
        if (getChildCount() == 0) {
            this.f62589j = 0;
        } else {
            this.f62589j = getPosition(getChildAt(0));
        }
        m60023f0();
    }

    /* JADX INFO: renamed from: p */
    public final void m60028p(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0, int i10) {
        float fM60031s = m60031s(i10);
        while (i10 < c1116a0.m5868b()) {
            C10323b c10323bM60007T = m60007T(c1141w, fM60031s, i10);
            if (m60004Q(c10323bM60007T.f62599c, c10323bM60007T.f62600d)) {
                return;
            }
            fM60031s = m60025m(fM60031s, this.f62588i.m60060f());
            if (!m60005R(c10323bM60007T.f62599c, c10323bM60007T.f62600d)) {
                m60024l(c10323bM60007T.f62597a, -1, c10323bM60007T);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m60029q(RecyclerView.C1141w c1141w, int i10) {
        float fM60031s = m60031s(i10);
        while (i10 >= 0) {
            C10323b c10323bM60007T = m60007T(c1141w, fM60031s, i10);
            if (m60005R(c10323bM60007T.f62599c, c10323bM60007T.f62600d)) {
                return;
            }
            fM60031s = m60026n(fM60031s, this.f62588i.m60060f());
            if (!m60004Q(c10323bM60007T.f62599c, c10323bM60007T.f62600d)) {
                m60024l(c10323bM60007T.f62597a, 0, c10323bM60007T);
            }
            i10--;
        }
    }

    /* JADX INFO: renamed from: r */
    public final float m60030r(View view, float f10, C10325d c10325d) {
        C10327b.c cVar = c10325d.f62603a;
        float f11 = cVar.f62624b;
        C10327b.c cVar2 = c10325d.f62604b;
        float fM72987b = C13670a.m72987b(f11, cVar2.f62624b, cVar.f62623a, cVar2.f62623a, f10);
        if (c10325d.f62604b != this.f62588i.m60057c() && c10325d.f62603a != this.f62588i.m60064j()) {
            return fM72987b;
        }
        float fMo79291e = this.f62591l.mo79291e((RecyclerView.C1135q) view.getLayoutParams()) / this.f62588i.m60060f();
        C10327b.c cVar3 = c10325d.f62604b;
        return fM72987b + ((f10 - cVar3.f62623a) * ((1.0f - cVar3.f62625c) + fMo79291e));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
        int iM60002N;
        if (this.f62587h == null || (iM60002N = m60002N(getPosition(view), m59990B(getPosition(view)))) == 0) {
            return false;
        }
        m60012Y(recyclerView, m60002N(getPosition(view), this.f62587h.m60097j(this.f62581b + m59988v(iM60002N, this.f62581b, this.f62582c, this.f62583d), this.f62582c, this.f62583d)));
        return true;
    }

    /* JADX INFO: renamed from: s */
    public final float m60031s(int i10) {
        return m60025m(m59998J() - this.f62581b, this.f62588i.m60060f() * i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int scrollHorizontallyBy(int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        if (canScrollHorizontally()) {
            return scrollBy(i10, c1141w, c1116a0);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void scrollToPosition(int i10) {
        this.f62594o = i10;
        if (this.f62587h == null) {
            return;
        }
        this.f62581b = m60001M(i10, m59990B(i10));
        this.f62589j = C16638a.m83414b(i10, 0, Math.max(0, getItemCount() - 1));
        m60021d0(this.f62587h);
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int scrollVerticallyBy(int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        if (canScrollVertically()) {
            return scrollBy(i10, c1141w, c1116a0);
        }
        return 0;
    }

    public void setOrientation(int i10) {
        if (i10 != 0 && i10 != 1) {
            C3091e0.m13616a("invalid orientation:", i10);
            return;
        }
        assertNotInLayoutOrScroll(null);
        AbstractC15337e abstractC15337e = this.f62591l;
        if (abstractC15337e == null || i10 != abstractC15337e.f82906a) {
            this.f62591l = AbstractC15337e.m79288c(this, i10);
            m60010W();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0, int i10) {
        C10322a c10322a = new C10322a(recyclerView.getContext());
        c10322a.setTargetPosition(i10);
        startSmoothScroll(c10322a);
    }

    /* JADX INFO: renamed from: t */
    public final int m60032t(RecyclerView.C1116a0 c1116a0, C10328c c10328c) {
        boolean zM60003P = m60003P();
        C10327b c10327bM60099l = zM60003P ? c10328c.m60099l() : c10328c.m60095h();
        C10327b.c cVarM60055a = zM60003P ? c10327bM60099l.m60055a() : c10327bM60099l.m60062h();
        int iM5868b = (int) (((((c1116a0.m5868b() - 1) * c10327bM60099l.m60060f()) * (zM60003P ? -1.0f : 1.0f)) - (cVarM60055a.f62623a - m59998J())) + (m59995G() - cVarM60055a.f62623a) + (zM60003P ? -cVarM60055a.f62629g : cVarM60055a.f62630h));
        return zM60003P ? Math.min(0, iM5868b) : Math.max(0, iM5868b);
    }

    /* JADX INFO: renamed from: u */
    public int m60033u(int i10) {
        return (int) (this.f62581b - m60001M(i10, m59990B(i10)));
    }

    /* JADX INFO: renamed from: w */
    public final int m60034w(C10328c c10328c) {
        boolean zM60003P = m60003P();
        C10327b c10327bM60095h = zM60003P ? c10328c.m60095h() : c10328c.m60099l();
        return (int) (m59998J() - m60026n((zM60003P ? c10327bM60095h.m60062h() : c10327bM60095h.m60055a()).f62623a, c10327bM60095h.m60060f() / 2.0f));
    }

    /* JADX INFO: renamed from: x */
    public final void m60035x(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        m60011X(c1141w);
        if (getChildCount() == 0) {
            m60029q(c1141w, this.f62589j - 1);
            m60028p(c1141w, c1116a0, this.f62589j);
        } else {
            int position = getPosition(getChildAt(0));
            int position2 = getPosition(getChildAt(getChildCount() - 1));
            m60029q(c1141w, position - 1);
            m60028p(c1141w, c1116a0, position2 + 1);
        }
        m60023f0();
    }

    /* JADX INFO: renamed from: y */
    public final int m60036y() {
        return mo60020d() ? mo60014a() : mo60016b();
    }

    /* JADX INFO: renamed from: z */
    public final float m60037z(View view) {
        Rect rect = new Rect();
        super.getDecoratedBoundsWithMargins(view, rect);
        return mo60020d() ? rect.centerX() : rect.centerY();
    }

    public CarouselLayoutManager(AbstractC15338f abstractC15338f) {
        this(abstractC15338f, 0);
    }

    public CarouselLayoutManager(AbstractC15338f abstractC15338f, int i10) {
        this.f62584e = false;
        this.f62585f = new C10324c();
        this.f62589j = 0;
        this.f62592m = new View.OnLayoutChangeListener() { // from class: kf.c
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                CarouselLayoutManager.m59982f(this.f82904a, view, i12, i13, i14, i15, i16, i17, i18, i19);
            }
        };
        this.f62594o = -1;
        this.f62595p = 0;
        m60017b0(abstractC15338f);
        setOrientation(i10);
    }

    public CarouselLayoutManager() {
        this(new C15342j());
    }
}
