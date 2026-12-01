package p320f2;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import androidx.emoji2.text.C0918c;

/* JADX INFO: renamed from: f2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C13496k extends AbstractC13491f {

    /* JADX INFO: renamed from: g */
    public static Paint f75552g;

    /* JADX INFO: renamed from: f */
    public TextPaint f75553f;

    public C13496k(C13495j c13495j) {
        super(c13495j);
    }

    /* JADX INFO: renamed from: e */
    public static Paint m72223e() {
        if (f75552g == null) {
            TextPaint textPaint = new TextPaint();
            f75552g = textPaint;
            textPaint.setColor(C0918c.m4673c().m4678d());
            f75552g.setStyle(Paint.Style.FILL);
        }
        return f75552g;
    }

    /* JADX INFO: renamed from: c */
    public final TextPaint m72224c(CharSequence charSequence, int i10, int i11, Paint paint) {
        if (!(charSequence instanceof Spanned)) {
            if (paint instanceof TextPaint) {
                return (TextPaint) paint;
            }
            return null;
        }
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i10, i11, CharacterStyle.class);
        if (characterStyleArr.length != 0) {
            if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                TextPaint textPaint = this.f75553f;
                if (textPaint == null) {
                    textPaint = new TextPaint();
                    this.f75553f = textPaint;
                }
                textPaint.set(paint);
                for (CharacterStyle characterStyle : characterStyleArr) {
                    characterStyle.updateDrawState(textPaint);
                }
                return textPaint;
            }
        }
        if (paint instanceof TextPaint) {
            return (TextPaint) paint;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public void m72225d(Canvas canvas, TextPaint textPaint, float f10, float f11, float f12, float f13) {
        int color = textPaint.getColor();
        Paint.Style style = textPaint.getStyle();
        textPaint.setColor(textPaint.bgColor);
        textPaint.setStyle(Paint.Style.FILL);
        canvas.drawRect(f10, f12, f11, f13, textPaint);
        textPaint.setStyle(style);
        textPaint.setColor(color);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
        TextPaint textPaintM72224c = m72224c(charSequence, i10, i11, paint);
        if (textPaintM72224c != null && textPaintM72224c.bgColor != 0) {
            m72225d(canvas, textPaintM72224c, f10, f10 + m72189b(), i12, i14);
        }
        Paint paint2 = textPaintM72224c;
        if (C0918c.m4673c().m4680j()) {
            canvas.drawRect(f10, i12, f10 + m72189b(), i14, m72223e());
        }
        C13495j c13495jM72188a = m72188a();
        float f11 = i13;
        if (paint2 == null) {
            paint2 = paint;
        }
        c13495jM72188a.m72210a(canvas, f10, f11, paint2);
    }
}
