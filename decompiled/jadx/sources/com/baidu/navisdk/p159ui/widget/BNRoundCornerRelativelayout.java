package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.baidu.navisdk.embed.C4662R;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class BNRoundCornerRelativelayout extends RelativeLayout {
    public static final int CORNER_ALL = 15;
    public static final int CORNER_BOTTOM_LEFT = 4;
    public static final int CORNER_BOTTOM_RIGHT = 8;
    public static final int CORNER_TOP_LEFT = 1;
    public static final int CORNER_TOP_RIGHT = 2;
    public static final String TAG = "CornerView";
    private final Paint maskPaint;
    private int partCorners;
    private float rectRadius;
    private final RectF roundRect;
    private final Paint zonePaint;

    public BNRoundCornerRelativelayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.roundRect = new RectF();
        this.rectRadius = 7.0f;
        this.maskPaint = new Paint();
        this.zonePaint = new Paint();
        this.partCorners = 15;
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (context == null) {
            return;
        }
        setWillNotDraw(false);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4662R.styleable.BNRoundCornerRelativelayout);
            this.rectRadius = typedArrayObtainStyledAttributes.getDimension(C4662R.styleable.BNRoundCornerRelativelayout_radius, 10.0f);
            this.partCorners = 15;
            if (!typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.BNRoundCornerRelativelayout_TopLeft, true)) {
                this.partCorners ^= 1;
            }
            if (!typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.BNRoundCornerRelativelayout_TopRight, true)) {
                this.partCorners ^= 2;
            }
            if (!typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.BNRoundCornerRelativelayout_BottomLeft, true)) {
                this.partCorners ^= 4;
            }
            if (!typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.BNRoundCornerRelativelayout_BottomRight, true)) {
                this.partCorners ^= 8;
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.maskPaint.setAntiAlias(true);
        this.maskPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.zonePaint.setAntiAlias(true);
        this.zonePaint.setColor(-1);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.saveLayer(this.roundRect, this.zonePaint, 31);
        RectF rectF = this.roundRect;
        float f10 = this.rectRadius;
        canvas.drawRoundRect(rectF, f10, f10, this.zonePaint);
        int i10 = this.partCorners ^ 15;
        if ((i10 & 1) != 0) {
            float f11 = this.rectRadius;
            canvas.drawRect(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, f11, f11, this.zonePaint);
        }
        if ((i10 & 2) != 0) {
            canvas.drawRect(canvas.getWidth() - this.rectRadius, LlmConfig.TEMPERATURE_MIN, canvas.getWidth(), this.rectRadius, this.zonePaint);
        }
        if ((i10 & 4) != 0) {
            float height = canvas.getHeight();
            float f12 = this.rectRadius;
            canvas.drawRect(LlmConfig.TEMPERATURE_MIN, height - f12, f12, canvas.getHeight(), this.zonePaint);
        }
        if ((i10 & 8) != 0) {
            canvas.drawRect(canvas.getWidth() - this.rectRadius, canvas.getHeight() - this.rectRadius, canvas.getWidth(), canvas.getHeight(), this.zonePaint);
        }
        canvas.saveLayer(this.roundRect, this.maskPaint, 31);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.roundRect.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, getWidth(), getHeight());
    }

    public void setCorner(float f10) {
        this.rectRadius = f10;
        invalidate();
    }

    public BNRoundCornerRelativelayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BNRoundCornerRelativelayout(Context context) {
        this(context, null);
    }
}
