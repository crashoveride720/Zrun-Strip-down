package com.zijun.zrun.p266ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import p765yn.C20803r;

/* JADX INFO: loaded from: classes5.dex */
public final class SleepPieChartView extends View {

    /* JADX INFO: renamed from: a */
    public final Paint f72886a;

    /* JADX INFO: renamed from: b */
    public final RectF f72887b;

    /* JADX INFO: renamed from: c */
    public List<C12873a> f72888c;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.view.SleepPieChartView$a */
    public static final class C12873a {

        /* JADX INFO: renamed from: a */
        public final float f72889a;

        /* JADX INFO: renamed from: b */
        public final int f72890b;

        public C12873a(float f10, int i10) {
            this.f72889a = f10;
            this.f72890b = i10;
        }

        /* JADX INFO: renamed from: a */
        public final int m69656a() {
            return this.f72890b;
        }

        /* JADX INFO: renamed from: b */
        public final float m69657b() {
            return this.f72889a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C12873a)) {
                return false;
            }
            C12873a c12873a = (C12873a) obj;
            return Float.compare(this.f72889a, c12873a.f72889a) == 0 && this.f72890b == c12873a.f72890b;
        }

        public int hashCode() {
            return (Float.hashCode(this.f72889a) * 31) + Integer.hashCode(this.f72890b);
        }

        public String toString() {
            return "SleepSegment(percentage=" + this.f72889a + ", color=" + this.f72890b + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepPieChartView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        this.f72886a = new Paint(1);
        this.f72887b = new RectF();
        this.f72888c = C20803r.m97725l();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        this.f72886a.setColor(Color.parseColor("#F5F5F5"));
        this.f72886a.setStyle(Paint.Style.STROKE);
        this.f72886a.setStrokeWidth(this.f72887b.width() * 0.15f);
        this.f72886a.setStrokeCap(Paint.Cap.ROUND);
        canvas.drawArc(this.f72887b, LlmConfig.TEMPERATURE_MIN, 360.0f, false, this.f72886a);
        float f10 = 0.0f;
        for (C12873a c12873a : this.f72888c) {
            this.f72886a.setColor(c12873a.m69656a());
            float fM69657b = (c12873a.m69657b() * 360.0f) / 100.0f;
            canvas.drawArc(this.f72887b, f10, fM69657b, false, this.f72886a);
            f10 += fM69657b;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        int iMin = Math.min(i10, i11);
        int i14 = iMin / 10;
        float f10 = i14;
        float f11 = iMin - i14;
        this.f72887b.set(f10, f10, f11, f11);
    }

    public final void setData(List<C12873a> list) {
        list.getClass();
        this.f72888c = list;
        invalidate();
    }

    public /* synthetic */ SleepPieChartView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SleepPieChartView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }
}
