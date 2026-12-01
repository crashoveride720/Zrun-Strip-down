package com.zijun.zrun.p266ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import nl.C16523v;
import p739xn.C20221e0;
import p765yn.C20803r;
import p789zl.C21307o;

/* JADX INFO: loaded from: classes5.dex */
public final class SleepDayChart extends View {

    /* JADX INFO: renamed from: a */
    public final int f72829a;

    /* JADX INFO: renamed from: b */
    public final int f72830b;

    /* JADX INFO: renamed from: c */
    public final int f72831c;

    /* JADX INFO: renamed from: d */
    public final List<String> f72832d;

    /* JADX INFO: renamed from: e */
    public final Paint f72833e;

    /* JADX INFO: renamed from: f */
    public final Paint f72834f;

    /* JADX INFO: renamed from: g */
    public final Paint f72835g;

    /* JADX INFO: renamed from: h */
    public Paint f72836h;

    /* JADX INFO: renamed from: i */
    public List<C16523v> f72837i;

    /* JADX INFO: renamed from: j */
    public final float f72838j;

    /* JADX INFO: renamed from: k */
    public float f72839k;

    /* JADX INFO: renamed from: l */
    public float f72840l;

    /* JADX INFO: renamed from: m */
    public float f72841m;

    /* JADX INFO: renamed from: n */
    public float f72842n;

    /* JADX INFO: renamed from: o */
    public float f72843o;

    /* JADX INFO: renamed from: p */
    public float f72844p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepDayChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f72830b = 1;
        this.f72831c = 2;
        this.f72832d = C20803r.m97728o(getResources().getString(R.string.sleep_type_awake), getResources().getString(R.string.sleep_type_light), getResources().getString(R.string.sleep_type_deep));
        this.f72833e = new Paint(1);
        Paint paint = new Paint(1);
        this.f72834f = paint;
        Paint paint2 = new Paint(1);
        this.f72835g = paint2;
        this.f72837i = new ArrayList();
        paint.setColor(context.getColor(R.color.font_color_2));
        paint.setTextSize(C21307o.m99312c(12.0f));
        paint.setFakeBoldText(true);
        paint2.setColor(context.getColor(R.color.gray_3));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(2.0f);
        paint2.setPathEffect(new DashPathEffect(new float[]{10.0f, 5.0f}, LlmConfig.TEMPERATURE_MIN));
        Paint paint3 = new Paint();
        this.f72836h = paint3;
        paint3.setStyle(Paint.Style.FILL);
        Paint paint4 = this.f72836h;
        if (paint4 == null) {
            C15526s.m79949m("paintPillar");
            paint4 = null;
        }
        paint4.setAntiAlias(true);
        this.f72838j = C21307o.m99311b(20.0f);
    }

    /* JADX INFO: renamed from: a */
    public final long m69638a(long j10, long j11) {
        return Math.abs(j10 - j11) / ((long) 60);
    }

    /* JADX INFO: renamed from: b */
    public final void m69639b(Canvas canvas) {
        Object next;
        Object next2;
        Iterator it;
        Iterator<T> it2 = this.f72837i.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                long jM83080d = ((C16523v) next).m83080d();
                do {
                    Object next3 = it2.next();
                    long jM83080d2 = ((C16523v) next3).m83080d();
                    if (jM83080d < jM83080d2) {
                        next = next3;
                        jM83080d = jM83080d2;
                    }
                } while (it2.hasNext());
            }
        } else {
            next = null;
        }
        C16523v c16523v = (C16523v) next;
        Iterator<T> it3 = this.f72837i.iterator();
        if (it3.hasNext()) {
            next2 = it3.next();
            if (it3.hasNext()) {
                long jM83080d3 = ((C16523v) next2).m83080d();
                do {
                    Object next4 = it3.next();
                    long jM83080d4 = ((C16523v) next4).m83080d();
                    if (jM83080d3 > jM83080d4) {
                        next2 = next4;
                        jM83080d3 = jM83080d4;
                    }
                } while (it3.hasNext());
            }
        } else {
            next2 = null;
        }
        C16523v c16523v2 = (C16523v) next2;
        if (c16523v == null || c16523v2 == null) {
            return;
        }
        long jM83080d5 = c16523v.m83080d();
        int iM83077a = c16523v.m83077a();
        int i10 = 60;
        long jM69638a = m69638a(jM83080d5 + ((long) (iM83077a * 60)), c16523v2.m83080d());
        if (((int) jM69638a) == 0) {
            return;
        }
        float fM99311b = this.f72841m + C21307o.m99311b(10.0f);
        this.f72844p = (this.f72842n - fM99311b) / jM69638a;
        Iterator it4 = this.f72837i.iterator();
        while (it4.hasNext()) {
            C16523v c16523v3 = (C16523v) it4.next();
            long jM83080d6 = (c16523v3.m83080d() - c16523v2.m83080d()) / ((long) i10);
            int iM83081e = c16523v3.m83081e();
            if (iM83081e == this.f72829a) {
                Paint paint = this.f72836h;
                if (paint == null) {
                    C15526s.m79949m("paintPillar");
                    paint = null;
                }
                paint.setColor(getContext().getColor(R.color.sleep_orange));
                it = it4;
                RectF rectF = new RectF((this.f72844p * jM83080d6) + fM99311b, this.f72843o - C21307o.m99311b(5.0f), (this.f72844p * (jM83080d6 + ((long) c16523v3.m83077a()))) + fM99311b, this.f72843o + C21307o.m99311b(5.0f));
                float fM99311b2 = C21307o.m99311b(5.0f);
                float fM99311b3 = C21307o.m99311b(5.0f);
                Paint paint2 = this.f72836h;
                if (paint2 == null) {
                    C15526s.m79949m("paintPillar");
                    paint2 = null;
                }
                canvas.drawRoundRect(rectF, fM99311b2, fM99311b3, paint2);
            } else {
                it = it4;
                if (iM83081e == this.f72830b) {
                    Paint paint3 = this.f72836h;
                    if (paint3 == null) {
                        C15526s.m79949m("paintPillar");
                        paint3 = null;
                    }
                    paint3.setColor(getContext().getColor(R.color.sleep_blue));
                    float f10 = 2;
                    RectF rectF2 = new RectF((this.f72844p * jM83080d6) + fM99311b, (this.f72843o * f10) - C21307o.m99311b(5.0f), (this.f72844p * (jM83080d6 + ((long) c16523v3.m83077a()))) + fM99311b, (this.f72843o * f10) + C21307o.m99311b(5.0f));
                    float fM99311b4 = C21307o.m99311b(5.0f);
                    float fM99311b5 = C21307o.m99311b(5.0f);
                    Paint paint4 = this.f72836h;
                    if (paint4 == null) {
                        C15526s.m79949m("paintPillar");
                        paint4 = null;
                    }
                    canvas.drawRoundRect(rectF2, fM99311b4, fM99311b5, paint4);
                } else if (iM83081e == this.f72831c) {
                    Paint paint5 = this.f72836h;
                    if (paint5 == null) {
                        C15526s.m79949m("paintPillar");
                        paint5 = null;
                    }
                    paint5.setColor(getContext().getColor(R.color.sleep_purple));
                    float f11 = 3;
                    RectF rectF3 = new RectF((this.f72844p * jM83080d6) + fM99311b, (this.f72843o * f11) - C21307o.m99311b(5.0f), (this.f72844p * (jM83080d6 + ((long) c16523v3.m83077a()))) + fM99311b, (this.f72843o * f11) + C21307o.m99311b(5.0f));
                    float fM99311b6 = C21307o.m99311b(5.0f);
                    float fM99311b7 = C21307o.m99311b(5.0f);
                    Paint paint6 = this.f72836h;
                    if (paint6 == null) {
                        C15526s.m79949m("paintPillar");
                        paint6 = null;
                    }
                    canvas.drawRoundRect(rectF3, fM99311b6, fM99311b7, paint6);
                }
            }
            it4 = it;
            i10 = 60;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m69640c(Canvas canvas) {
        for (int i10 = 1; i10 < 4; i10++) {
            float fM99311b = this.f72841m + C21307o.m99311b(10.0f);
            float f10 = this.f72843o;
            float f11 = i10;
            canvas.drawLine(fM99311b, f10 * f11, this.f72842n, f10 * f11, this.f72835g);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m69641d(Canvas canvas) {
        this.f72834f.setTextAlign(Paint.Align.RIGHT);
        this.f72834f.setColor(getContext().getColor(R.color.font_color_2));
        Rect rect = new Rect();
        int i10 = 0;
        this.f72833e.getTextBounds(this.f72832d.get(0), 0, this.f72832d.get(0).length(), rect);
        int iHeight = rect.height();
        for (Object obj : this.f72832d) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            canvas.drawText(this.f72832d.get(i10), this.f72841m - C21307o.m99311b(10.0f), (this.f72843o * i11) + (iHeight / 2.0f), this.f72834f);
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m69642e(Canvas canvas) {
        Object next;
        String str;
        String strM69645h;
        String str2;
        String strM69645h2;
        String string = getContext().getString(R.string.sleep_detail_go_to_sleep);
        string.getClass();
        String string2 = getContext().getString(R.string.sleep_detail_wake_up);
        string2.getClass();
        String str3 = string + " 00:00";
        String str4 = string2 + " 00:00";
        Iterator<T> it = this.f72837i.iterator();
        Object next2 = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long jM83080d = ((C16523v) next).m83080d();
                do {
                    Object next3 = it.next();
                    long jM83080d2 = ((C16523v) next3).m83080d();
                    if (jM83080d < jM83080d2) {
                        next = next3;
                        jM83080d = jM83080d2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        C16523v c16523v = (C16523v) next;
        Iterator<T> it2 = this.f72837i.iterator();
        if (it2.hasNext()) {
            next2 = it2.next();
            if (it2.hasNext()) {
                long jM83080d3 = ((C16523v) next2).m83080d();
                do {
                    Object next4 = it2.next();
                    long jM83080d4 = ((C16523v) next4).m83080d();
                    if (jM83080d3 > jM83080d4) {
                        next2 = next4;
                        jM83080d3 = jM83080d4;
                    }
                } while (it2.hasNext());
            }
        }
        C16523v c16523v2 = (C16523v) next2;
        if (c16523v == null || c16523v2 == null) {
            str = str3;
            strM69645h = "00-00";
            str2 = str4;
            strM69645h2 = strM69645h;
        } else {
            strM69645h = m69645h(c16523v2.m83080d());
            strM69645h2 = m69645h(c16523v.m83080d());
            str = string + " " + m69644g(c16523v2.m83080d());
            str2 = string2 + " " + m69644g(c16523v.m83080d() + ((long) (c16523v.m83077a() * 60)));
        }
        float fM99311b = this.f72841m - C21307o.m99311b(20.0f);
        float f10 = 4;
        float f11 = this.f72843o * f10;
        Paint paint = this.f72834f;
        Paint.Align align = Paint.Align.CENTER;
        paint.setTextAlign(align);
        paint.setColor(getContext().getColor(R.color.gray_4));
        C20221e0 c20221e0 = C20221e0.f100007a;
        canvas.drawText(strM69645h, fM99311b, f11, paint);
        float fM99311b2 = this.f72841m - C21307o.m99311b(20.0f);
        float fM99311b3 = (this.f72843o * f10) + C21307o.m99311b(15.0f);
        Paint paint2 = this.f72834f;
        paint2.setTextAlign(align);
        paint2.setColor(getContext().getColor(R.color.gray_4));
        canvas.drawText(str, fM99311b2, fM99311b3, paint2);
        float fM99311b4 = this.f72842n - C21307o.m99311b(30.0f);
        float f12 = this.f72843o * f10;
        Paint paint3 = this.f72834f;
        paint3.setTextAlign(align);
        paint3.setColor(getContext().getColor(R.color.gray_4));
        canvas.drawText(strM69645h2, fM99311b4, f12, paint3);
        float fM99311b5 = this.f72842n - C21307o.m99311b(30.0f);
        float fM99311b6 = (this.f72843o * f10) + C21307o.m99311b(15.0f);
        Paint paint4 = this.f72834f;
        paint4.setTextAlign(align);
        paint4.setColor(getContext().getColor(R.color.gray_4));
        canvas.drawText(str2, fM99311b5, fM99311b6, paint4);
    }

    /* JADX INFO: renamed from: f */
    public final float m69643f() {
        Object obj;
        Iterator<T> it = this.f72832d.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int length = ((String) next).length();
                do {
                    Object next2 = it.next();
                    int length2 = ((String) next2).length();
                    if (length < length2) {
                        next = next2;
                        length = length2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        String str = (String) obj;
        if (str == null) {
            str = this.f72832d.get(0);
        }
        return this.f72834f.measureText(str);
    }

    /* JADX INFO: renamed from: g */
    public final String m69644g(long j10) {
        String str = DateTimeFormatter.ofPattern("HH:mm").withZone(ZoneId.systemDefault()).format(Instant.ofEpochSecond(j10));
        str.getClass();
        return str;
    }

    /* JADX INFO: renamed from: h */
    public final String m69645h(long j10) {
        String str = DateTimeFormatter.ofPattern("MM-dd").withZone(ZoneId.systemDefault()).format(Instant.ofEpochSecond(j10));
        str.getClass();
        return str;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        m69641d(canvas);
        m69640c(canvas);
        m69642e(canvas);
        m69639b(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f72839k = getWidth();
        this.f72840l = getHeight();
        this.f72841m = this.f72838j + m69643f() + C21307o.m99311b(20.0f);
        this.f72842n = this.f72839k - this.f72838j;
        this.f72843o = this.f72840l / 5;
    }

    public final void setValue(List<C16523v> list) {
        list.getClass();
        this.f72837i.clear();
        this.f72837i.addAll(list);
        invalidate();
    }
}
