package com.github.mikephil.charting.charts;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.github.mikephil.charting.data.Entry;
import com.zijun.voicelib.llm.LlmConfig;
import gb.C13929a;
import java.util.ArrayList;
import java.util.Iterator;
import lb.AbstractC15676e;
import lb.C15674c;
import p412jb.C14808c;
import p412jb.C14810e;
import p412jb.C14813h;
import p412jb.InterfaceC14809d;
import p436kb.AbstractC15278f;
import p479mb.C15942b;
import p479mb.C15943c;
import p479mb.InterfaceC15945e;
import p494nb.InterfaceC16447c;
import p513ob.InterfaceC16736d;
import p557pb.AbstractViewOnTouchListenerC17445b;
import p557pb.InterfaceC17446c;
import p557pb.InterfaceC17447d;
import p602rb.AbstractC18033d;
import p602rb.C18035f;
import sb.AbstractC18453i;
import sb.C18449e;
import sb.C18454j;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Chart<T extends AbstractC15278f<? extends InterfaceC16736d<? extends Entry>>> extends ViewGroup implements InterfaceC16447c {

    /* JADX INFO: renamed from: A */
    public boolean f41692A;

    /* JADX INFO: renamed from: B */
    public ArrayList<Runnable> f41693B;

    /* JADX INFO: renamed from: C */
    public boolean f41694C;

    /* JADX INFO: renamed from: a */
    public boolean f41695a;

    /* JADX INFO: renamed from: b */
    public T f41696b;

    /* JADX INFO: renamed from: c */
    public boolean f41697c;

    /* JADX INFO: renamed from: d */
    public boolean f41698d;

    /* JADX INFO: renamed from: e */
    public float f41699e;

    /* JADX INFO: renamed from: f */
    public C15674c f41700f;

    /* JADX INFO: renamed from: g */
    public Paint f41701g;

    /* JADX INFO: renamed from: h */
    public Paint f41702h;

    /* JADX INFO: renamed from: i */
    public C14813h f41703i;

    /* JADX INFO: renamed from: j */
    public boolean f41704j;

    /* JADX INFO: renamed from: k */
    public C14808c f41705k;

    /* JADX INFO: renamed from: l */
    public C14810e f41706l;

    /* JADX INFO: renamed from: m */
    public AbstractViewOnTouchListenerC17445b f41707m;

    /* JADX INFO: renamed from: n */
    public String f41708n;

    /* JADX INFO: renamed from: o */
    public C18035f f41709o;

    /* JADX INFO: renamed from: p */
    public AbstractC18033d f41710p;

    /* JADX INFO: renamed from: q */
    public InterfaceC15945e f41711q;

    /* JADX INFO: renamed from: r */
    public C18454j f41712r;

    /* JADX INFO: renamed from: s */
    public C13929a f41713s;

    /* JADX INFO: renamed from: t */
    public float f41714t;

    /* JADX INFO: renamed from: u */
    public float f41715u;

    /* JADX INFO: renamed from: v */
    public float f41716v;

    /* JADX INFO: renamed from: w */
    public float f41717w;

    /* JADX INFO: renamed from: x */
    public boolean f41718x;

    /* JADX INFO: renamed from: y */
    public C15943c[] f41719y;

    /* JADX INFO: renamed from: z */
    public float f41720z;

    /* JADX INFO: renamed from: com.github.mikephil.charting.charts.Chart$a */
    public class C8525a implements ValueAnimator.AnimatorUpdateListener {
        public C8525a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            Chart.this.postInvalidate();
        }
    }

    public Chart(Context context) {
        super(context);
        this.f41695a = false;
        this.f41696b = null;
        this.f41697c = true;
        this.f41698d = true;
        this.f41699e = 0.9f;
        this.f41700f = new C15674c(0);
        this.f41704j = true;
        this.f41708n = "No chart data available.";
        this.f41712r = new C18454j();
        this.f41714t = LlmConfig.TEMPERATURE_MIN;
        this.f41715u = LlmConfig.TEMPERATURE_MIN;
        this.f41716v = LlmConfig.TEMPERATURE_MIN;
        this.f41717w = LlmConfig.TEMPERATURE_MIN;
        this.f41718x = false;
        this.f41720z = LlmConfig.TEMPERATURE_MIN;
        this.f41692A = true;
        this.f41693B = new ArrayList<>();
        this.f41694C = false;
        mo45007m();
    }

    /* JADX INFO: renamed from: e */
    public void m45031e(int i10) {
        this.f41713s.m73706a(i10);
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo45024f();

    /* JADX INFO: renamed from: g */
    public void m45032g() {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    public C13929a getAnimator() {
        return this.f41713s;
    }

    public C18449e getCenter() {
        return C18449e.m89490c(getWidth() / 2.0f, getHeight() / 2.0f);
    }

    public C18449e getCenterOfView() {
        return getCenter();
    }

    public C18449e getCenterOffsets() {
        return this.f41712r.m89573n();
    }

    public Bitmap getChartBitmap() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Drawable background = getBackground();
        if (background != null) {
            background.draw(canvas);
        } else {
            canvas.drawColor(-1);
        }
        draw(canvas);
        return bitmapCreateBitmap;
    }

    public RectF getContentRect() {
        return this.f41712r.m89574o();
    }

    public T getData() {
        return this.f41696b;
    }

    public AbstractC15676e getDefaultValueFormatter() {
        return this.f41700f;
    }

    public C14808c getDescription() {
        return this.f41705k;
    }

    public float getDragDecelerationFrictionCoef() {
        return this.f41699e;
    }

    public float getExtraBottomOffset() {
        return this.f41716v;
    }

    public float getExtraLeftOffset() {
        return this.f41717w;
    }

    public float getExtraRightOffset() {
        return this.f41715u;
    }

    public float getExtraTopOffset() {
        return this.f41714t;
    }

    public C15943c[] getHighlighted() {
        return this.f41719y;
    }

    public InterfaceC15945e getHighlighter() {
        return this.f41711q;
    }

    public ArrayList<Runnable> getJobs() {
        return this.f41693B;
    }

    public C14810e getLegend() {
        return this.f41706l;
    }

    public C18035f getLegendRenderer() {
        return this.f41709o;
    }

    public InterfaceC14809d getMarker() {
        return null;
    }

    @Deprecated
    public InterfaceC14809d getMarkerView() {
        getMarker();
        return null;
    }

    @Override // p494nb.InterfaceC16447c
    public float getMaxHighlightDistance() {
        return this.f41720z;
    }

    public abstract /* synthetic */ int getMaxVisibleCount();

    public InterfaceC17446c getOnChartGestureListener() {
        return null;
    }

    public AbstractViewOnTouchListenerC17445b getOnTouchListener() {
        return this.f41707m;
    }

    public Paint getPaint(int i10) {
        if (i10 == 7) {
            return this.f41702h;
        }
        if (i10 != 11) {
            return null;
        }
        return this.f41701g;
    }

    public AbstractC18033d getRenderer() {
        return this.f41710p;
    }

    public C18454j getViewPortHandler() {
        return this.f41712r;
    }

    public C14813h getXAxis() {
        return this.f41703i;
    }

    public float getXChartMax() {
        return this.f41703i.f80591G;
    }

    public float getXChartMin() {
        return this.f41703i.f80592H;
    }

    public float getXRange() {
        return this.f41703i.f80593I;
    }

    public abstract /* synthetic */ float getYChartMax();

    public abstract /* synthetic */ float getYChartMin();

    public float getYMax() {
        return this.f41696b.m79080p();
    }

    public float getYMin() {
        return this.f41696b.m79082r();
    }

    /* JADX INFO: renamed from: h */
    public void m45033h(Canvas canvas) {
        float height;
        float width;
        C14808c c14808c = this.f41705k;
        if (c14808c == null || !c14808c.m76789f()) {
            return;
        }
        C18449e c18449eM76792i = this.f41705k.m76792i();
        this.f41701g.setTypeface(this.f41705k.m76786c());
        this.f41701g.setTextSize(this.f41705k.m76785b());
        this.f41701g.setColor(this.f41705k.m76784a());
        this.f41701g.setTextAlign(this.f41705k.m76794k());
        if (c18449eM76792i == null) {
            width = (getWidth() - this.f41712r.m89548G()) - this.f41705k.m76787d();
            height = (getHeight() - this.f41712r.m89546E()) - this.f41705k.m76788e();
        } else {
            float f10 = c18449eM76792i.f94078c;
            height = c18449eM76792i.f94079d;
            width = f10;
        }
        canvas.drawText(this.f41705k.m76793j(), width, height, this.f41701g);
    }

    /* JADX INFO: renamed from: i */
    public void m45034i(Canvas canvas) {
    }

    /* JADX INFO: renamed from: j */
    public void m45035j() {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
    }

    /* JADX INFO: renamed from: k */
    public C15943c mo45006k(float f10, float f11) {
        if (this.f41696b != null) {
            return getHighlighter().mo81436a(f10, f11);
        }
        Log.e("MPAndroidChart", "Can't select by touch. No data set.");
        return null;
    }

    /* JADX INFO: renamed from: l */
    public void m45036l(C15943c c15943c, boolean z10) {
        if (c15943c == null) {
            this.f41719y = null;
        } else {
            if (this.f41695a) {
                Log.i("MPAndroidChart", "Highlighted: " + c15943c.toString());
            }
            if (this.f41696b.mo79074j(c15943c) == null) {
                this.f41719y = null;
            } else {
                this.f41719y = new C15943c[]{c15943c};
            }
        }
        setLastHighlighted(this.f41719y);
        invalidate();
    }

    /* JADX INFO: renamed from: m */
    public void mo45007m() {
        setWillNotDraw(false);
        this.f41713s = new C13929a(new C8525a());
        AbstractC18453i.m89537v(getContext());
        this.f41720z = AbstractC18453i.m89520e(500.0f);
        this.f41705k = new C14808c();
        C14810e c14810e = new C14810e();
        this.f41706l = c14810e;
        this.f41709o = new C18035f(this.f41712r, c14810e);
        this.f41703i = new C14813h();
        this.f41701g = new Paint(1);
        Paint paint = new Paint(1);
        this.f41702h = paint;
        paint.setColor(Color.rgb(247, 189, 51));
        this.f41702h.setTextAlign(Paint.Align.CENTER);
        this.f41702h.setTextSize(AbstractC18453i.m89520e(12.0f));
        if (this.f41695a) {
            Log.i("", "Chart.init()");
        }
    }

    /* JADX INFO: renamed from: n */
    public boolean m45037n() {
        return this.f41698d;
    }

    /* JADX INFO: renamed from: o */
    public boolean m45038o() {
        return this.f41697c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f41694C) {
            m45041s(this);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f41696b == null) {
            if (TextUtils.isEmpty(this.f41708n)) {
                return;
            }
            C18449e center = getCenter();
            canvas.drawText(this.f41708n, center.f94078c, center.f94079d, this.f41702h);
            return;
        }
        if (this.f41718x) {
            return;
        }
        mo45024f();
        this.f41718x = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            getChildAt(i14).layout(i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int iM89520e = (int) AbstractC18453i.m89520e(50.0f);
        setMeasuredDimension(Math.max(getSuggestedMinimumWidth(), View.resolveSize(iM89520e, i10)), Math.max(getSuggestedMinimumHeight(), View.resolveSize(iM89520e, i11)));
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        if (this.f41695a) {
            Log.i("MPAndroidChart", "OnSizeChanged()");
        }
        if (i10 > 0 && i11 > 0 && i10 < 10000 && i11 < 10000) {
            if (this.f41695a) {
                Log.i("MPAndroidChart", "Setting chart dimens, width: " + i10 + ", height: " + i11);
            }
            this.f41712r.m89552K(i10, i11);
        } else if (this.f41695a) {
            Log.w("MPAndroidChart", "*Avoiding* setting chart dimens! width: " + i10 + ", height: " + i11);
        }
        mo45025q();
        Iterator<Runnable> it = this.f41693B.iterator();
        while (it.hasNext()) {
            post(it.next());
        }
        this.f41693B.clear();
        super.onSizeChanged(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: p */
    public boolean m45039p() {
        return this.f41695a;
    }

    /* JADX INFO: renamed from: q */
    public abstract void mo45025q();

    /* JADX INFO: renamed from: r */
    public void m45040r(float f10, float f11) {
        T t10 = this.f41696b;
        this.f41700f.m80381h(AbstractC18453i.m89524i((t10 == null || t10.m79073i() < 2) ? Math.max(Math.abs(f10), Math.abs(f11)) : Math.abs(f11 - f10)));
    }

    /* JADX INFO: renamed from: s */
    public final void m45041s(View view) {
        if (view.getBackground() != null) {
            view.getBackground().setCallback(null);
        }
        if (!(view instanceof ViewGroup)) {
            return;
        }
        int i10 = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i10 >= viewGroup.getChildCount()) {
                viewGroup.removeAllViews();
                return;
            } else {
                m45041s(viewGroup.getChildAt(i10));
                i10++;
            }
        }
    }

    public void setData(T t10) {
        this.f41696b = t10;
        this.f41718x = false;
        if (t10 == null) {
            return;
        }
        m45040r(t10.m79082r(), t10.m79080p());
        for (InterfaceC16736d interfaceC16736d : this.f41696b.m79072h()) {
            if (interfaceC16736d.mo79056j0() || interfaceC16736d.mo79058q() == this.f41700f) {
                interfaceC16736d.mo79051a(this.f41700f);
            }
        }
        mo45025q();
        if (this.f41695a) {
            Log.i("MPAndroidChart", "Data is set.");
        }
    }

    public void setDescription(C14808c c14808c) {
        this.f41705k = c14808c;
    }

    public void setDragDecelerationEnabled(boolean z10) {
        this.f41698d = z10;
    }

    public void setDragDecelerationFrictionCoef(float f10) {
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            f10 = 0.0f;
        }
        if (f10 >= 1.0f) {
            f10 = 0.999f;
        }
        this.f41699e = f10;
    }

    @Deprecated
    public void setDrawMarkerViews(boolean z10) {
        setDrawMarkers(z10);
    }

    public void setDrawMarkers(boolean z10) {
        this.f41692A = z10;
    }

    public void setExtraBottomOffset(float f10) {
        this.f41716v = AbstractC18453i.m89520e(f10);
    }

    public void setExtraLeftOffset(float f10) {
        this.f41717w = AbstractC18453i.m89520e(f10);
    }

    public void setExtraRightOffset(float f10) {
        this.f41715u = AbstractC18453i.m89520e(f10);
    }

    public void setExtraTopOffset(float f10) {
        this.f41714t = AbstractC18453i.m89520e(f10);
    }

    public void setHardwareAccelerationEnabled(boolean z10) {
        if (z10) {
            setLayerType(2, null);
        } else {
            setLayerType(1, null);
        }
    }

    public void setHighlightPerTapEnabled(boolean z10) {
        this.f41697c = z10;
    }

    public void setHighlighter(C15942b c15942b) {
        this.f41711q = c15942b;
    }

    public void setLastHighlighted(C15943c[] c15943cArr) {
        C15943c c15943c;
        if (c15943cArr == null || c15943cArr.length <= 0 || (c15943c = c15943cArr[0]) == null) {
            this.f41707m.m85324d(null);
        } else {
            this.f41707m.m85324d(c15943c);
        }
    }

    public void setLogEnabled(boolean z10) {
        this.f41695a = z10;
    }

    public void setMarker(InterfaceC14809d interfaceC14809d) {
    }

    @Deprecated
    public void setMarkerView(InterfaceC14809d interfaceC14809d) {
        setMarker(interfaceC14809d);
    }

    public void setMaxHighlightDistance(float f10) {
        this.f41720z = AbstractC18453i.m89520e(f10);
    }

    public void setNoDataText(String str) {
        this.f41708n = str;
    }

    public void setNoDataTextColor(int i10) {
        this.f41702h.setColor(i10);
    }

    public void setNoDataTextTypeface(Typeface typeface) {
        this.f41702h.setTypeface(typeface);
    }

    public void setOnChartGestureListener(InterfaceC17446c interfaceC17446c) {
    }

    public void setOnChartValueSelectedListener(InterfaceC17447d interfaceC17447d) {
    }

    public void setOnTouchListener(AbstractViewOnTouchListenerC17445b abstractViewOnTouchListenerC17445b) {
        this.f41707m = abstractViewOnTouchListenerC17445b;
    }

    public void setRenderer(AbstractC18033d abstractC18033d) {
        if (abstractC18033d != null) {
            this.f41710p = abstractC18033d;
        }
    }

    public void setTouchEnabled(boolean z10) {
        this.f41704j = z10;
    }

    public void setUnbindEnabled(boolean z10) {
        this.f41694C = z10;
    }

    /* JADX INFO: renamed from: t */
    public boolean m45042t() {
        C15943c[] c15943cArr = this.f41719y;
        return (c15943cArr == null || c15943cArr.length <= 0 || c15943cArr[0] == null) ? false : true;
    }

    public Chart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41695a = false;
        this.f41696b = null;
        this.f41697c = true;
        this.f41698d = true;
        this.f41699e = 0.9f;
        this.f41700f = new C15674c(0);
        this.f41704j = true;
        this.f41708n = "No chart data available.";
        this.f41712r = new C18454j();
        this.f41714t = LlmConfig.TEMPERATURE_MIN;
        this.f41715u = LlmConfig.TEMPERATURE_MIN;
        this.f41716v = LlmConfig.TEMPERATURE_MIN;
        this.f41717w = LlmConfig.TEMPERATURE_MIN;
        this.f41718x = false;
        this.f41720z = LlmConfig.TEMPERATURE_MIN;
        this.f41692A = true;
        this.f41693B = new ArrayList<>();
        this.f41694C = false;
        mo45007m();
    }

    public Chart(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41695a = false;
        this.f41696b = null;
        this.f41697c = true;
        this.f41698d = true;
        this.f41699e = 0.9f;
        this.f41700f = new C15674c(0);
        this.f41704j = true;
        this.f41708n = "No chart data available.";
        this.f41712r = new C18454j();
        this.f41714t = LlmConfig.TEMPERATURE_MIN;
        this.f41715u = LlmConfig.TEMPERATURE_MIN;
        this.f41716v = LlmConfig.TEMPERATURE_MIN;
        this.f41717w = LlmConfig.TEMPERATURE_MIN;
        this.f41718x = false;
        this.f41720z = LlmConfig.TEMPERATURE_MIN;
        this.f41692A = true;
        this.f41693B = new ArrayList<>();
        this.f41694C = false;
        mo45007m();
    }
}
