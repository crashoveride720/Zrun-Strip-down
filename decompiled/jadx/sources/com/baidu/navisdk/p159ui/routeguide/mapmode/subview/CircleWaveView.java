package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.ScreenUtil;

/* JADX INFO: loaded from: classes3.dex */
public class CircleWaveView extends View {

    /* JADX INFO: renamed from: a */
    private int f32616a;

    /* JADX INFO: renamed from: b */
    private Paint f32617b;

    public CircleWaveView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f32616a = 0;
        Paint paint = new Paint();
        this.f32617b = paint;
        paint.setAntiAlias(true);
        this.f32617b.setColor(C7080b.m37796b(C4662R.color.nsdk_cl_asr_voice_wave));
        this.f32617b.setStyle(Paint.Style.FILL);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, this.f32616a, this.f32617b);
    }

    public void setCircleRadius(int i10) {
        int i11 = i10 + 10;
        if (i11 > 80) {
            this.f32616a = (int) (ScreenUtil.getInstance().getDensity() * 80.0f);
        } else {
            this.f32616a = (int) (i11 * ScreenUtil.getInstance().getDensity());
        }
        invalidate();
    }

    public CircleWaveView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
