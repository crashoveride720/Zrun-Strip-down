package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class BNRoundCornerLinearLayout extends LinearLayout {
    private int mCornerR;

    public BNRoundCornerLinearLayout(Context context) {
        super(context);
        init(context);
    }

    private void init(Context context) {
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        setLayerType(1, null);
        super.draw(canvas);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setColor(-1);
        float width = getWidth();
        float height = getHeight();
        float f10 = this.mCornerR;
        canvas2.drawRoundRect(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, width, height, f10, f10, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        canvas.drawBitmap(bitmapCreateBitmap, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, paint);
    }

    public void setCornerRs(int i10) {
        this.mCornerR = i10;
        if (i10 < 0) {
            this.mCornerR = 0;
        }
        invalidate();
    }

    public BNRoundCornerLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public BNRoundCornerLinearLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        init(context);
    }
}
