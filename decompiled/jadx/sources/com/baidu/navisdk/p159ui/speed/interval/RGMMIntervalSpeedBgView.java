package com.baidu.navisdk.p159ui.speed.interval;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes3.dex */
public class RGMMIntervalSpeedBgView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    protected int f34482a;

    /* JADX INFO: renamed from: b */
    protected int f34483b;

    /* JADX INFO: renamed from: c */
    private int f34484c;

    /* JADX INFO: renamed from: d */
    private int f34485d;

    /* JADX INFO: renamed from: e */
    private Drawable f34486e;

    /* JADX INFO: renamed from: f */
    private Drawable f34487f;

    /* JADX INFO: renamed from: g */
    private int f34488g;

    /* JADX INFO: renamed from: h */
    private int f34489h;

    /* JADX INFO: renamed from: i */
    private boolean f34490i;

    public RGMMIntervalSpeedBgView(Context context) {
        super(context);
        this.f34482a = 0;
        this.f34483b = 0;
        this.f34490i = false;
        m37763a(context, (AttributeSet) null);
    }

    /* JADX INFO: renamed from: a */
    private void m37763a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.LayoutDirectionView);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C4662R.styleable.RGMMIntervalSpeedBgView);
        this.f34485d = typedArrayObtainStyledAttributes.getInt(C4662R.styleable.LayoutDirectionView_nsdk_LayoutDirection, 1);
        this.f34482a = typedArrayObtainStyledAttributes2.getDimensionPixelSize(C4662R.styleable.RGMMIntervalSpeedBgView_nsdk_maxSize, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_142dp));
        this.f34483b = typedArrayObtainStyledAttributes2.getDimensionPixelSize(C4662R.styleable.RGMMIntervalSpeedBgView_nsdk_minSize, JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_76dp));
        this.f34490i = typedArrayObtainStyledAttributes2.getBoolean(C4662R.styleable.RGMMIntervalSpeedBgView_nsdk_support_night_mode, false);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGMMIntervalSpeedBgView", "mMaxSize:" + this.f34482a + ",mMinSize:" + this.f34483b);
        }
        m37766c(C4662R.drawable.bnav_interval_camera_bg);
        m37765b(C4662R.drawable.bnav_interval_camera_bg);
        typedArrayObtainStyledAttributes.recycle();
        typedArrayObtainStyledAttributes2.recycle();
    }

    /* JADX INFO: renamed from: b */
    private void m37765b(int i10) {
        this.f34488g = i10;
        this.f34486e = m37762a(i10);
    }

    /* JADX INFO: renamed from: c */
    private void m37767c(int i10, int i11) {
        m37766c(i10);
        m37765b(i11);
        invalidate();
        setBackgroundColor(0);
    }

    public int getOffset() {
        return this.f34484c;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m37764a(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f34485d == 2) {
            setMeasuredDimension(this.f34482a, this.f34483b);
        } else {
            setMeasuredDimension(this.f34483b, this.f34482a);
        }
    }

    public void setIsSupportNightMode(boolean z10) {
        if (this.f34490i != z10) {
            this.f34490i = z10;
            m37769a(C7080b.m37800b());
        }
    }

    public void setOffset(int i10) {
        this.f34484c = i10;
        invalidate();
        setBackgroundColor(0);
    }

    /* JADX INFO: renamed from: b */
    public void m37770b(int i10, int i11) {
        m37767c(i10, i11);
    }

    /* JADX INFO: renamed from: c */
    private void m37766c(int i10) {
        this.f34489h = i10;
        this.f34487f = m37762a(i10);
    }

    public RGMMIntervalSpeedBgView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f34482a = 0;
        this.f34483b = 0;
        this.f34490i = false;
        m37763a(context, attributeSet);
    }

    public RGMMIntervalSpeedBgView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f34482a = 0;
        this.f34483b = 0;
        this.f34490i = false;
        m37763a(context, attributeSet);
    }

    /* JADX INFO: renamed from: a */
    public void m37768a(int i10, int i11) {
        this.f34485d = i11;
        this.f34484c = i10;
        invalidate();
    }

    /* JADX INFO: renamed from: a */
    private void m37764a(Canvas canvas) {
        Drawable drawable;
        boolean z10 = this.f34485d == 2;
        if (z10) {
            if (this.f34486e == null) {
                m37765b(C4662R.drawable.bnav_interval_camera_bg);
            }
        } else if (this.f34487f == null) {
            m37766c(C4662R.drawable.bnav_interval_camera_bg);
        }
        if (z10) {
            drawable = this.f34486e;
            drawable.setBounds(0, 0, this.f34484c, this.f34483b);
        } else {
            drawable = this.f34487f;
            drawable.setBounds(0, 0, this.f34483b, this.f34484c);
        }
        drawable.draw(canvas);
    }

    /* JADX INFO: renamed from: a */
    private Drawable m37762a(int i10) {
        if (this.f34490i) {
            return C7080b.m37806f(i10);
        }
        return getResources().getDrawable(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m37769a(boolean z10) {
        if (this.f34490i) {
            m37767c(this.f34489h, this.f34488g);
        }
    }
}
