package com.zijun.videocropliblib.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import fo.C13782b;
import fo.InterfaceC13781a;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16571p;
import p467lq.C15836a;
import p508o6.C16666h;
import p739xn.C20221e0;
import to.C18912h;

/* JADX INFO: loaded from: classes5.dex */
public final class TimelineSeekBar extends View {

    /* JADX INFO: renamed from: m */
    public static final C12275a f69502m = new C12275a(null);

    /* JADX INFO: renamed from: a */
    public final Paint f69503a;

    /* JADX INFO: renamed from: b */
    public final Paint f69504b;

    /* JADX INFO: renamed from: c */
    public final Paint f69505c;

    /* JADX INFO: renamed from: d */
    public final Paint f69506d;

    /* JADX INFO: renamed from: e */
    public long f69507e;

    /* JADX INFO: renamed from: f */
    public long f69508f;

    /* JADX INFO: renamed from: g */
    public long f69509g;

    /* JADX INFO: renamed from: h */
    public float f69510h;

    /* JADX INFO: renamed from: i */
    public float f69511i;

    /* JADX INFO: renamed from: j */
    public final RectF f69512j;

    /* JADX INFO: renamed from: k */
    public EnumC12276b f69513k;

    /* JADX INFO: renamed from: l */
    public InterfaceC16571p<? super Long, ? super Long, C20221e0> f69514l;

    /* JADX INFO: renamed from: com.zijun.videocropliblib.widget.TimelineSeekBar$b */
    public enum EnumC12276b {
        NONE,
        START,
        END;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC13781a f69519e = C13782b.m73170a(m66855a());
    }

    /* JADX INFO: renamed from: com.zijun.videocropliblib.widget.TimelineSeekBar$c */
    public static final /* synthetic */ class C12277c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f69520a;

        static {
            int[] iArr = new int[EnumC12276b.values().length];
            try {
                iArr[EnumC12276b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC12276b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC12276b.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f69520a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineSeekBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        Paint paint = new Paint();
        paint.setColor(-3355444);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setAntiAlias(true);
        this.f69503a = paint;
        Paint paint2 = new Paint();
        paint2.setColor(Color.parseColor("#4CAF50"));
        paint2.setStyle(style);
        paint2.setAntiAlias(true);
        this.f69504b = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(-1);
        paint3.setStyle(style);
        paint3.setAntiAlias(true);
        this.f69505c = paint3;
        Paint paint4 = new Paint();
        paint4.setColor(Color.parseColor("#4CAF50"));
        paint4.setStyle(Paint.Style.STROKE);
        paint4.setStrokeWidth(3.0f);
        paint4.setAntiAlias(true);
        this.f69506d = paint4;
        this.f69512j = new RectF();
        this.f69513k = EnumC12276b.NONE;
    }

    /* JADX INFO: renamed from: a */
    public final EnumC12276b m66850a(float f10) {
        float fAbs = Math.abs(f10 - this.f69510h);
        float fAbs2 = Math.abs(f10 - this.f69511i);
        if (fAbs > 50.0f || fAbs >= fAbs2) {
            return fAbs2 <= 50.0f ? EnumC12276b.END : EnumC12276b.NONE;
        }
        return EnumC12276b.START;
    }

    /* JADX INFO: renamed from: b */
    public final void m66851b() {
        InterfaceC16571p<? super Long, ? super Long, C20221e0> interfaceC16571p = this.f69514l;
        if (interfaceC16571p != null) {
            interfaceC16571p.invoke(Long.valueOf(this.f69508f), Long.valueOf(this.f69509g));
        }
        C15836a.f84054a.m80962q("TimelineSeekBar").mo80953a("时间范围改变: " + this.f69508f + " - " + this.f69509g + " (" + getDuration() + "ms)", new Object[0]);
    }

    /* JADX INFO: renamed from: c */
    public final void m66852c() {
        this.f69508f = 0L;
        this.f69509g = this.f69507e;
        m66854e();
        invalidate();
        m66851b();
    }

    /* JADX INFO: renamed from: d */
    public final void m66853d(float f10) {
        RectF rectF = this.f69512j;
        float fM91899k = C18912h.m91899k(f10, rectF.left, rectF.right);
        float fWidth = this.f69512j.width();
        long j10 = (long) (((fM91899k - this.f69512j.left) / fWidth) * this.f69507e);
        int i10 = C12277c.f69520a[this.f69513k.ordinal()];
        if (i10 == 1) {
            long jM91901m = C18912h.m91901m(j10, 0L, this.f69509g - 1000);
            this.f69508f = jM91901m;
            this.f69510h = this.f69512j.left + ((jM91901m / this.f69507e) * fWidth);
        } else if (i10 != 2) {
            if (i10 == 3) {
                return;
            }
            C16666h.m83504a();
        } else {
            long jM91901m2 = C18912h.m91901m(j10, this.f69508f + 1000, this.f69507e);
            this.f69509g = jM91901m2;
            this.f69511i = this.f69512j.left + ((jM91901m2 / this.f69507e) * fWidth);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m66854e() {
        if (this.f69507e == 0) {
            return;
        }
        float fWidth = this.f69512j.width();
        float f10 = this.f69512j.left;
        float f11 = this.f69508f;
        long j10 = this.f69507e;
        this.f69510h = ((f11 / j10) * fWidth) + f10;
        this.f69511i = f10 + ((this.f69509g / j10) * fWidth);
    }

    public final long getDuration() {
        return this.f69509g - this.f69508f;
    }

    public final long getEndTime() {
        return this.f69509g;
    }

    public final long getStartTime() {
        return this.f69508f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        if (this.f69507e == 0) {
            return;
        }
        float height = getHeight() / 2.0f;
        canvas.drawRoundRect(this.f69512j, 4.0f, 4.0f, this.f69503a);
        float f10 = this.f69510h;
        RectF rectF = this.f69512j;
        canvas.drawRoundRect(new RectF(f10, rectF.top, this.f69511i, rectF.bottom), 4.0f, 4.0f, this.f69504b);
        canvas.drawCircle(this.f69510h, height, 20.0f, this.f69506d);
        canvas.drawCircle(this.f69510h, height, 17.0f, this.f69505c);
        canvas.drawCircle(this.f69511i, height, 20.0f, this.f69506d);
        canvas.drawCircle(this.f69511i, height, 17.0f, this.f69505c);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        float f10 = i11 / 2.0f;
        this.f69512j.set(getPaddingLeft() + 20.0f, f10 - 4.0f, (i10 - getPaddingRight()) - 20.0f, f10 + 4.0f);
        m66854e();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    /* JADX WARN: Code duplicated, block: B:16:0x002a  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        EnumC12276b enumC12276b;
        EnumC12276b enumC12276b2;
        motionEvent.getClass();
        float x10 = motionEvent.getX();
        int action = motionEvent.getAction();
        if (action == 0) {
            EnumC12276b enumC12276bM66850a = m66850a(x10);
            this.f69513k = enumC12276bM66850a;
            return enumC12276bM66850a != EnumC12276b.NONE;
        }
        if (action == 1) {
            enumC12276b = this.f69513k;
            enumC12276b2 = EnumC12276b.NONE;
            if (enumC12276b != enumC12276b2) {
                m66851b();
                this.f69513k = enumC12276b2;
                return true;
            }
        } else if (action != 2) {
            if (action == 3) {
                enumC12276b = this.f69513k;
                enumC12276b2 = EnumC12276b.NONE;
                if (enumC12276b != enumC12276b2) {
                    m66851b();
                    this.f69513k = enumC12276b2;
                    return true;
                }
            }
        } else if (this.f69513k != EnumC12276b.NONE) {
            m66853d(x10);
            invalidate();
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setOnTimeRangeChangedListener(InterfaceC16571p<? super Long, ? super Long, C20221e0> interfaceC16571p) {
        interfaceC16571p.getClass();
        this.f69514l = interfaceC16571p;
    }

    public final void setTotalDuration(long j10) {
        this.f69507e = j10;
        this.f69508f = 0L;
        this.f69509g = j10;
        m66854e();
        invalidate();
    }

    /* JADX INFO: renamed from: com.zijun.videocropliblib.widget.TimelineSeekBar$a */
    public static final class C12275a {
        public /* synthetic */ C12275a(C15509j c15509j) {
            this();
        }

        public C12275a() {
        }
    }

    public /* synthetic */ TimelineSeekBar(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TimelineSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }
}
