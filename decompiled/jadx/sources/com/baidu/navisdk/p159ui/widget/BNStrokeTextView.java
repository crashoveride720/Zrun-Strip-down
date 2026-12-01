package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes3.dex */
public class BNStrokeTextView extends TextView {
    private static final String TAG = "BNStrokeTextView";
    private boolean isDrawing;
    private boolean isSupportStroke;
    private TextPaint paint;
    private int strokeColor;
    private float strokeWidth;
    private ColorStateList textColor;

    public BNStrokeTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.isSupportStroke = false;
        this.isDrawing = false;
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.isSupportStroke = false;
        if (context == null || attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.BNStrokeTextView);
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNStrokeTextView_bn_stroke_color)) {
            this.strokeColor = typedArrayObtainStyledAttributes.getColor(C4662R.styleable.BNStrokeTextView_bn_stroke_color, getCurrentTextColor());
            this.paint = getPaint();
            this.isSupportStroke = true;
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNStrokeTextView_bn_stroke_width)) {
            this.strokeWidth = typedArrayObtainStyledAttributes.getDimension(C4662R.styleable.BNStrokeTextView_bn_stroke_width, 0.5f);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public void invalidate() {
        if (this.isDrawing) {
            return;
        }
        super.invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        if (!this.isSupportStroke || this.paint == null) {
            super.onDraw(canvas);
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "onDraw: ");
        }
        this.isDrawing = true;
        this.textColor = getTextColors();
        this.paint.setStyle(Paint.Style.STROKE);
        this.paint.setStrokeJoin(Paint.Join.ROUND);
        setTextColor(this.strokeColor);
        this.paint.setStrokeWidth(this.strokeWidth);
        super.onDraw(canvas);
        this.paint.setStyle(Paint.Style.FILL);
        setTextColor(this.textColor);
        super.onDraw(canvas);
        this.isDrawing = false;
    }

    public void setStrokeColor(int i10) {
        this.strokeColor = i10;
    }

    public BNStrokeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BNStrokeTextView(Context context) {
        this(context, null);
    }

    public BNStrokeTextView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.isSupportStroke = false;
        this.isDrawing = false;
        init(context, attributeSet);
    }
}
