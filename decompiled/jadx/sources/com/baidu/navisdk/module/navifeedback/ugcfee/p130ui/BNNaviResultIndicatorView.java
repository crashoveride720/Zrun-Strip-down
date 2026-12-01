package com.baidu.navisdk.module.navifeedback.ugcfee.p130ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes2.dex */
public class BNNaviResultIndicatorView extends View {

    /* JADX INFO: renamed from: a */
    private final Paint f24649a;

    /* JADX INFO: renamed from: b */
    private final RectF f24650b;

    /* JADX INFO: renamed from: c */
    private final int f24651c;

    /* JADX INFO: renamed from: d */
    private final int f24652d;

    /* JADX INFO: renamed from: e */
    private final int f24653e;

    /* JADX INFO: renamed from: f */
    private final int f24654f;

    /* JADX INFO: renamed from: g */
    private final int f24655g;

    /* JADX INFO: renamed from: h */
    private int f24656h;

    /* JADX INFO: renamed from: i */
    private int f24657i;

    public BNNaviResultIndicatorView(Context context) {
        super(context);
        Paint paint = new Paint();
        this.f24649a = paint;
        this.f24650b = new RectF();
        this.f24651c = ScreenUtil.getInstance().dip2px(8);
        this.f24652d = ScreenUtil.getInstance().dip2px(3);
        this.f24653e = ScreenUtil.getInstance().dip2px(3);
        this.f24654f = ScreenUtil.getInstance().dip2px(1.5f);
        this.f24655g = ScreenUtil.getInstance().dip2px(5);
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setStyle(Paint.Style.FILL);
    }

    /* JADX INFO: renamed from: a */
    private boolean m23633a(int i10, int i11) {
        return i11 >= 0 && i11 < i10;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (m23633a(this.f24656h, this.f24657i)) {
            int width = getWidth();
            int i10 = this.f24656h - 1;
            int i11 = (((width - (this.f24652d * i10)) - this.f24651c) - (i10 * this.f24655g)) / 2;
            int i12 = 0;
            while (i12 < this.f24656h) {
                boolean z10 = this.f24657i == i12;
                this.f24649a.setColor(-13938793);
                int i13 = z10 ? this.f24651c : this.f24652d;
                this.f24650b.set(i11, LlmConfig.TEMPERATURE_MIN, i11 + i13, this.f24653e);
                RectF rectF = this.f24650b;
                float f10 = this.f24654f;
                canvas.drawRoundRect(rectF, f10, f10, this.f24649a);
                i11 += i13 + this.f24655g;
                i12++;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i10), MemoryConstants.f12967GB), View.MeasureSpec.makeMeasureSpec(m23633a(this.f24656h, this.f24657i) ? this.f24653e : 0, MemoryConstants.f12967GB));
    }

    public BNNaviResultIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f24649a = paint;
        this.f24650b = new RectF();
        this.f24651c = ScreenUtil.getInstance().dip2px(8);
        this.f24652d = ScreenUtil.getInstance().dip2px(3);
        this.f24653e = ScreenUtil.getInstance().dip2px(3);
        this.f24654f = ScreenUtil.getInstance().dip2px(1.5f);
        this.f24655g = ScreenUtil.getInstance().dip2px(5);
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setStyle(Paint.Style.FILL);
    }

    public BNNaviResultIndicatorView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Paint paint = new Paint();
        this.f24649a = paint;
        this.f24650b = new RectF();
        this.f24651c = ScreenUtil.getInstance().dip2px(8);
        this.f24652d = ScreenUtil.getInstance().dip2px(3);
        this.f24653e = ScreenUtil.getInstance().dip2px(3);
        this.f24654f = ScreenUtil.getInstance().dip2px(1.5f);
        this.f24655g = ScreenUtil.getInstance().dip2px(5);
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setStyle(Paint.Style.FILL);
    }

    public BNNaviResultIndicatorView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        Paint paint = new Paint();
        this.f24649a = paint;
        this.f24650b = new RectF();
        this.f24651c = ScreenUtil.getInstance().dip2px(8);
        this.f24652d = ScreenUtil.getInstance().dip2px(3);
        this.f24653e = ScreenUtil.getInstance().dip2px(3);
        this.f24654f = ScreenUtil.getInstance().dip2px(1.5f);
        this.f24655g = ScreenUtil.getInstance().dip2px(5);
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setStyle(Paint.Style.FILL);
    }
}
