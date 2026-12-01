package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.widget.TextView;
import com.baidu.navisdk.module.cloudconfig.C5044f;

/* JADX INFO: loaded from: classes3.dex */
public class NoSpaceTextView extends TextView {
    private final boolean isEnable;
    private boolean refreshMeasure;

    public NoSpaceTextView(Context context) {
        super(context);
        this.refreshMeasure = false;
        boolean z10 = C5044f.m23195c().f24157z.f24370a;
        this.isEnable = z10;
        setIncludeFontPadding(z10);
    }

    private String[] getLinesText() {
        String[] strArr = new String[getLineCount()];
        String string = getText().toString();
        Layout layout = getLayout();
        int i10 = 0;
        int i11 = 0;
        while (i10 < getLineCount()) {
            int lineEnd = layout.getLineEnd(i10);
            strArr[i10] = string.substring(i11, lineEnd);
            i10++;
            i11 = lineEnd;
        }
        return strArr;
    }

    private void removeSpace(int i10, int i11) {
        String[] linesText = getLinesText();
        TextPaint paint = getPaint();
        Rect rect = new Rect();
        String str = linesText[0];
        paint.getTextBounds(str, 0, str.length(), rect);
        Paint.FontMetricsInt fontMetricsInt = new Paint.FontMetricsInt();
        paint.getFontMetricsInt(fontMetricsInt);
        setPadding(getLeftPaddingOffset(), (fontMetricsInt.top - rect.top) + getTopPaddingOffset(), getRightPaddingOffset(), getBottomPaddingOffset());
        String str2 = linesText[linesText.length - 1];
        paint.getTextBounds(str2, 0, str2.length(), rect);
        setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight() - (fontMetricsInt.bottom - rect.bottom));
        if (this.refreshMeasure) {
            this.refreshMeasure = false;
            measure(i10, i11);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.isEnable) {
            removeSpace(i10, i11);
        }
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        this.refreshMeasure = true;
    }

    public NoSpaceTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.refreshMeasure = false;
        boolean z10 = C5044f.m23195c().f24157z.f24370a;
        this.isEnable = z10;
        setIncludeFontPadding(z10);
    }

    public NoSpaceTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.refreshMeasure = false;
        boolean z10 = C5044f.m23195c().f24157z.f24370a;
        this.isEnable = z10;
        setIncludeFontPadding(z10);
    }
}
