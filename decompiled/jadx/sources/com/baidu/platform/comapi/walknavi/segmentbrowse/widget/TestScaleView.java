package com.baidu.platform.comapi.walknavi.segmentbrowse.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.baidu.platform.comapi.walknavi.p197i.C7756c;

/* JADX INFO: loaded from: classes3.dex */
public class TestScaleView extends View {

    /* JADX INFO: renamed from: a */
    private double f37788a;

    /* JADX INFO: renamed from: b */
    private double f37789b;

    public TestScaleView(Context context) {
        super(context);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        Rect rect = new Rect();
        rect.left = 0;
        rect.top = 0;
        rect.bottom = 25;
        rect.right = (int) ((this.f37788a / this.f37789b) * ((double) C7756c.f37547b));
        paint.setColor(Color.rgb(61, 139, 255));
        canvas.drawRect(rect, paint);
        Rect rect2 = new Rect();
        double d10 = this.f37788a / this.f37789b;
        int i10 = C7756c.f37547b;
        rect2.left = (int) (d10 * ((double) i10));
        rect2.top = 0;
        rect2.bottom = 25;
        rect2.right = i10;
        paint.setColor(Color.rgb(234, 234, 234));
        canvas.drawRect(rect2, paint);
    }

    public void refresh() {
        invalidate();
    }

    public void setPassLengthAndTotalLength(int i10, int i11) {
        this.f37788a = i10;
        this.f37789b = i11;
        invalidate();
    }

    public TestScaleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
