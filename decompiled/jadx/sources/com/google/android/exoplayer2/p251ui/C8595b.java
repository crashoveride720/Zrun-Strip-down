package com.google.android.exoplayer2.p251ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.exoplayer2.p251ui.C8595b;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import p456ld.C15678a;
import p456ld.C15703m0;

/* JADX INFO: renamed from: com.google.android.exoplayer2.ui.b */
/* JADX INFO: loaded from: classes3.dex */
public class C8595b extends View implements InterfaceC8598e {

    /* JADX INFO: renamed from: A */
    public int f41999A;

    /* JADX INFO: renamed from: B */
    public long f42000B;

    /* JADX INFO: renamed from: C */
    public int f42001C;

    /* JADX INFO: renamed from: D */
    public Rect f42002D;

    /* JADX INFO: renamed from: E */
    public ValueAnimator f42003E;

    /* JADX INFO: renamed from: F */
    public float f42004F;

    /* JADX INFO: renamed from: G */
    public boolean f42005G;

    /* JADX INFO: renamed from: H */
    public boolean f42006H;

    /* JADX INFO: renamed from: I */
    public long f42007I;

    /* JADX INFO: renamed from: J */
    public long f42008J;

    /* JADX INFO: renamed from: K */
    public long f42009K;

    /* JADX INFO: renamed from: L */
    public long f42010L;

    /* JADX INFO: renamed from: M */
    public int f42011M;

    /* JADX INFO: renamed from: N */
    public long[] f42012N;

    /* JADX INFO: renamed from: O */
    public boolean[] f42013O;

    /* JADX INFO: renamed from: a */
    public final Rect f42014a;

    /* JADX INFO: renamed from: b */
    public final Rect f42015b;

    /* JADX INFO: renamed from: c */
    public final Rect f42016c;

    /* JADX INFO: renamed from: d */
    public final Rect f42017d;

    /* JADX INFO: renamed from: e */
    public final Paint f42018e;

    /* JADX INFO: renamed from: f */
    public final Paint f42019f;

    /* JADX INFO: renamed from: g */
    public final Paint f42020g;

    /* JADX INFO: renamed from: h */
    public final Paint f42021h;

    /* JADX INFO: renamed from: i */
    public final Paint f42022i;

    /* JADX INFO: renamed from: j */
    public final Paint f42023j;

    /* JADX INFO: renamed from: k */
    public final Drawable f42024k;

    /* JADX INFO: renamed from: l */
    public final int f42025l;

    /* JADX INFO: renamed from: m */
    public final int f42026m;

    /* JADX INFO: renamed from: n */
    public final int f42027n;

    /* JADX INFO: renamed from: o */
    public final int f42028o;

    /* JADX INFO: renamed from: p */
    public final int f42029p;

    /* JADX INFO: renamed from: q */
    public final int f42030q;

    /* JADX INFO: renamed from: r */
    public final int f42031r;

    /* JADX INFO: renamed from: s */
    public final int f42032s;

    /* JADX INFO: renamed from: t */
    public final int f42033t;

    /* JADX INFO: renamed from: u */
    public final StringBuilder f42034u;

    /* JADX INFO: renamed from: v */
    public final Formatter f42035v;

    /* JADX INFO: renamed from: w */
    public final Runnable f42036w;

    /* JADX INFO: renamed from: x */
    public final CopyOnWriteArraySet<InterfaceC8598e.a> f42037x;

    /* JADX INFO: renamed from: y */
    public final Point f42038y;

    /* JADX INFO: renamed from: z */
    public final float f42039z;

    public C8595b(Context context, AttributeSet attributeSet, int i10, AttributeSet attributeSet2, int i11) {
        super(context, attributeSet, i10);
        this.f42014a = new Rect();
        this.f42015b = new Rect();
        this.f42016c = new Rect();
        this.f42017d = new Rect();
        Paint paint = new Paint();
        this.f42018e = paint;
        Paint paint2 = new Paint();
        this.f42019f = paint2;
        Paint paint3 = new Paint();
        this.f42020g = paint3;
        Paint paint4 = new Paint();
        this.f42021h = paint4;
        Paint paint5 = new Paint();
        this.f42022i = paint5;
        Paint paint6 = new Paint();
        this.f42023j = paint6;
        paint6.setAntiAlias(true);
        this.f42037x = new CopyOnWriteArraySet<>();
        this.f42038y = new Point();
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f42039z = f10;
        this.f42033t = m45382e(f10, -50);
        int iM45382e = m45382e(f10, 4);
        int iM45382e2 = m45382e(f10, 26);
        int iM45382e3 = m45382e(f10, 4);
        int iM45382e4 = m45382e(f10, 12);
        int iM45382e5 = m45382e(f10, 0);
        int iM45382e6 = m45382e(f10, 16);
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, R$styleable.DefaultTimeBar, i10, i11);
            try {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.DefaultTimeBar_scrubber_drawable);
                this.f42024k = drawable;
                if (drawable != null) {
                    m45395o(drawable);
                    iM45382e2 = Math.max(drawable.getMinimumHeight(), iM45382e2);
                }
                this.f42025l = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_bar_height, iM45382e);
                this.f42026m = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_touch_target_height, iM45382e2);
                this.f42027n = typedArrayObtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_bar_gravity, 0);
                this.f42028o = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_ad_marker_width, iM45382e3);
                this.f42029p = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_scrubber_enabled_size, iM45382e4);
                this.f42030q = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_scrubber_disabled_size, iM45382e5);
                this.f42031r = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.DefaultTimeBar_scrubber_dragged_size, iM45382e6);
                int i12 = typedArrayObtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_played_color, -1);
                int i13 = typedArrayObtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_scrubber_color, -1);
                int i14 = typedArrayObtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_buffered_color, -855638017);
                int i15 = typedArrayObtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_unplayed_color, 872415231);
                int i16 = typedArrayObtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_ad_marker_color, -1291845888);
                int i17 = typedArrayObtainStyledAttributes.getInt(R$styleable.DefaultTimeBar_played_ad_marker_color, 872414976);
                paint.setColor(i12);
                paint6.setColor(i13);
                paint2.setColor(i14);
                paint3.setColor(i15);
                paint4.setColor(i16);
                paint5.setColor(i17);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        } else {
            this.f42025l = iM45382e;
            this.f42026m = iM45382e2;
            this.f42027n = 0;
            this.f42028o = iM45382e3;
            this.f42029p = iM45382e4;
            this.f42030q = iM45382e5;
            this.f42031r = iM45382e6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.f42024k = null;
        }
        StringBuilder sb2 = new StringBuilder();
        this.f42034u = sb2;
        this.f42035v = new Formatter(sb2, Locale.getDefault());
        this.f42036w = new Runnable() { // from class: jd.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f80904a.m45400u(false);
            }
        };
        Drawable drawable2 = this.f42024k;
        if (drawable2 != null) {
            this.f42032s = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.f42032s = (Math.max(this.f42030q, Math.max(this.f42029p, this.f42031r)) + 1) / 2;
        }
        this.f42004F = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f42003E = valueAnimator;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: jd.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                C8595b.m45380c(this.f80906a, valueAnimator2);
            }
        });
        this.f42008J = -9223372036854775807L;
        this.f42000B = -9223372036854775807L;
        this.f41999A = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m45380c(C8595b c8595b, ValueAnimator valueAnimator) {
        c8595b.getClass();
        c8595b.f42004F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c8595b.invalidate(c8595b.f42014a);
    }

    /* JADX INFO: renamed from: e */
    public static int m45382e(float f10, int i10) {
        return (int) ((i10 * f10) + 0.5f);
    }

    private long getPositionIncrement() {
        long j10 = this.f42000B;
        if (j10 != -9223372036854775807L) {
            return j10;
        }
        long j11 = this.f42008J;
        if (j11 == -9223372036854775807L) {
            return 0L;
        }
        return j11 / ((long) this.f41999A);
    }

    private String getProgressText() {
        return C15703m0.m80619b0(this.f42034u, this.f42035v, this.f42009K);
    }

    private long getScrubberPosition() {
        if (this.f42015b.width() <= 0 || this.f42008J == -9223372036854775807L) {
            return 0L;
        }
        return (((long) this.f42017d.width()) * this.f42008J) / ((long) this.f42015b.width());
    }

    /* JADX INFO: renamed from: l */
    public static int m45383l(float f10, int i10) {
        return (int) (i10 / f10);
    }

    /* JADX INFO: renamed from: p */
    public static boolean m45384p(Drawable drawable, int i10) {
        return C15703m0.f83822a >= 23 && drawable.setLayoutDirection(i10);
    }

    @Override // com.google.android.exoplayer2.p251ui.InterfaceC8598e
    /* JADX INFO: renamed from: a */
    public void mo45385a(InterfaceC8598e.a aVar) {
        C15678a.m80393e(aVar);
        this.f42037x.add(aVar);
    }

    @Override // com.google.android.exoplayer2.p251ui.InterfaceC8598e
    /* JADX INFO: renamed from: b */
    public void mo45386b(long[] jArr, boolean[] zArr, int i10) {
        C15678a.m80389a(i10 == 0 || !(jArr == null || zArr == null));
        this.f42011M = i10;
        this.f42012N = jArr;
        this.f42013O = zArr;
        m45401v();
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        m45402w();
    }

    /* JADX INFO: renamed from: f */
    public final void m45387f(Canvas canvas) {
        int i10;
        if (this.f42008J <= 0) {
            return;
        }
        Rect rect = this.f42017d;
        int iM80646p = C15703m0.m80646p(rect.right, rect.left, this.f42015b.right);
        int iCenterY = this.f42017d.centerY();
        Drawable drawable = this.f42024k;
        if (drawable == null) {
            if (this.f42006H || isFocused()) {
                i10 = this.f42031r;
            } else {
                i10 = isEnabled() ? this.f42029p : this.f42030q;
            }
            canvas.drawCircle(iM80646p, iCenterY, (int) ((i10 * this.f42004F) / 2.0f), this.f42023j);
            return;
        }
        int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.f42004F)) / 2;
        int intrinsicHeight = ((int) (this.f42024k.getIntrinsicHeight() * this.f42004F)) / 2;
        this.f42024k.setBounds(iM80646p - intrinsicWidth, iCenterY - intrinsicHeight, iM80646p + intrinsicWidth, iCenterY + intrinsicHeight);
        this.f42024k.draw(canvas);
    }

    /* JADX INFO: renamed from: g */
    public final void m45388g(Canvas canvas) {
        int iHeight = this.f42015b.height();
        int iCenterY = this.f42015b.centerY() - (iHeight / 2);
        int i10 = iHeight + iCenterY;
        if (this.f42008J <= 0) {
            Rect rect = this.f42015b;
            canvas.drawRect(rect.left, iCenterY, rect.right, i10, this.f42020g);
            return;
        }
        Rect rect2 = this.f42016c;
        int i11 = rect2.left;
        int i12 = rect2.right;
        int iMax = Math.max(Math.max(this.f42015b.left, i12), this.f42017d.right);
        int i13 = this.f42015b.right;
        if (iMax < i13) {
            canvas.drawRect(iMax, iCenterY, i13, i10, this.f42020g);
        }
        int iMax2 = Math.max(i11, this.f42017d.right);
        if (i12 > iMax2) {
            canvas.drawRect(iMax2, iCenterY, i12, i10, this.f42019f);
        }
        if (this.f42017d.width() > 0) {
            Rect rect3 = this.f42017d;
            canvas.drawRect(rect3.left, iCenterY, rect3.right, i10, this.f42018e);
        }
        if (this.f42011M == 0) {
            return;
        }
        long[] jArr = (long[]) C15678a.m80393e(this.f42012N);
        boolean[] zArr = (boolean[]) C15678a.m80393e(this.f42013O);
        int i14 = this.f42028o / 2;
        for (int i15 = 0; i15 < this.f42011M; i15++) {
            int iWidth = ((int) ((((long) this.f42015b.width()) * C15703m0.m80648q(jArr[i15], 0L, this.f42008J)) / this.f42008J)) - i14;
            Rect rect4 = this.f42015b;
            int iMin = rect4.left + Math.min(rect4.width() - this.f42028o, Math.max(0, iWidth));
            canvas.drawRect(iMin, iCenterY, iMin + this.f42028o, i10, zArr[i15] ? this.f42022i : this.f42021h);
        }
    }

    @Override // com.google.android.exoplayer2.p251ui.InterfaceC8598e
    public long getPreferredUpdateDelay() {
        int iM45383l = m45383l(this.f42039z, this.f42015b.width());
        if (iM45383l == 0) {
            return Long.MAX_VALUE;
        }
        long j10 = this.f42008J;
        if (j10 == 0 || j10 == -9223372036854775807L) {
            return Long.MAX_VALUE;
        }
        return j10 / ((long) iM45383l);
    }

    /* JADX INFO: renamed from: h */
    public void m45389h(long j10) {
        if (this.f42003E.isStarted()) {
            this.f42003E.cancel();
        }
        this.f42003E.setFloatValues(this.f42004F, LlmConfig.TEMPERATURE_MIN);
        this.f42003E.setDuration(j10);
        this.f42003E.start();
    }

    /* JADX INFO: renamed from: i */
    public void m45390i(boolean z10) {
        if (this.f42003E.isStarted()) {
            this.f42003E.cancel();
        }
        this.f42005G = z10;
        this.f42004F = LlmConfig.TEMPERATURE_MIN;
        invalidate(this.f42014a);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m45391j(float f10, float f11) {
        return this.f42014a.contains((int) f10, (int) f11);
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f42024k;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m45392k(float f10) {
        Rect rect = this.f42017d;
        Rect rect2 = this.f42015b;
        rect.right = C15703m0.m80646p((int) f10, rect2.left, rect2.right);
    }

    /* JADX INFO: renamed from: m */
    public final Point m45393m(MotionEvent motionEvent) {
        this.f42038y.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return this.f42038y;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m45394n(long j10) {
        long j11 = this.f42008J;
        if (j11 <= 0) {
            return false;
        }
        long j12 = this.f42006H ? this.f42007I : this.f42009K;
        long jM80648q = C15703m0.m80648q(j12 + j10, 0L, j11);
        if (jM80648q == j12) {
            return false;
        }
        if (this.f42006H) {
            m45403x(jM80648q);
        } else {
            m45399t(jM80648q);
        }
        m45401v();
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m45395o(Drawable drawable) {
        return C15703m0.f83822a >= 23 && m45384p(drawable, getLayoutDirection());
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        m45388g(canvas);
        m45387f(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (!this.f42006H || z10) {
            return;
        }
        m45400u(false);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.f42008J <= 0) {
            return;
        }
        if (C15703m0.f83822a >= 21) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        } else {
            accessibilityNodeInfo.addAction(4096);
            accessibilityNodeInfo.addAction(8192);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x002b  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (isEnabled()) {
            long positionIncrement = getPositionIncrement();
            if (i10 != 66) {
                switch (i10) {
                    case 21:
                        positionIncrement = -positionIncrement;
                        if (m45394n(positionIncrement)) {
                            removeCallbacks(this.f42036w);
                            postDelayed(this.f42036w, 1000L);
                            return true;
                        }
                        break;
                    case 22:
                        if (m45394n(positionIncrement)) {
                            removeCallbacks(this.f42036w);
                            postDelayed(this.f42036w, 1000L);
                            return true;
                        }
                        break;
                    case 23:
                        if (this.f42006H) {
                            m45400u(false);
                            return true;
                        }
                        break;
                }
            } else if (this.f42006H) {
                m45400u(false);
                return true;
            }
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int paddingBottom;
        int iMax;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i14 - getPaddingRight();
        int i16 = this.f42005G ? 0 : this.f42032s;
        if (this.f42027n == 1) {
            paddingBottom = (i15 - getPaddingBottom()) - this.f42026m;
            int paddingBottom2 = i15 - getPaddingBottom();
            int i17 = this.f42025l;
            iMax = (paddingBottom2 - i17) - Math.max(i16 - (i17 / 2), 0);
        } else {
            paddingBottom = (i15 - this.f42026m) / 2;
            iMax = (i15 - this.f42025l) / 2;
        }
        this.f42014a.set(paddingLeft, paddingBottom, paddingRight, this.f42026m + paddingBottom);
        Rect rect = this.f42015b;
        Rect rect2 = this.f42014a;
        rect.set(rect2.left + i16, iMax, rect2.right - i16, this.f42025l + iMax);
        if (C15703m0.f83822a >= 29) {
            m45396q(i14, i15);
        }
        m45401v();
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        if (mode == 0) {
            size = this.f42026m;
        } else if (mode != 1073741824) {
            size = Math.min(this.f42026m, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i10), size);
        m45402w();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        Drawable drawable = this.f42024k;
        if (drawable == null || !m45384p(drawable, i10)) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.f42008J > 0) {
            Point pointM45393m = m45393m(motionEvent);
            int i10 = pointM45393m.x;
            int i11 = pointM45393m.y;
            int action = motionEvent.getAction();
            if (action == 0) {
                float f10 = i10;
                if (m45391j(f10, i11)) {
                    m45392k(f10);
                    m45399t(getScrubberPosition());
                    m45401v();
                    invalidate();
                    return true;
                }
            } else if (action == 1) {
                if (this.f42006H) {
                    m45400u(motionEvent.getAction() == 3);
                    return true;
                }
            } else if (action != 2) {
                if (action == 3) {
                    if (this.f42006H) {
                        m45400u(motionEvent.getAction() == 3);
                        return true;
                    }
                }
            } else if (this.f42006H) {
                if (i11 < this.f42033t) {
                    int i12 = this.f42001C;
                    m45392k(i12 + ((i10 - i12) / 3));
                } else {
                    this.f42001C = i10;
                    m45392k(i10);
                }
                m45403x(getScrubberPosition());
                m45401v();
                invalidate();
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i10, Bundle bundle) {
        if (super.performAccessibilityAction(i10, bundle)) {
            return true;
        }
        if (this.f42008J <= 0) {
            return false;
        }
        if (i10 == 8192) {
            if (m45394n(-getPositionIncrement())) {
                m45400u(false);
            }
        } else {
            if (i10 != 4096) {
                return false;
            }
            if (m45394n(getPositionIncrement())) {
                m45400u(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    /* JADX INFO: renamed from: q */
    public final void m45396q(int i10, int i11) {
        Rect rect = this.f42002D;
        if (rect != null && rect.width() == i10 && this.f42002D.height() == i11) {
            return;
        }
        Rect rect2 = new Rect(0, 0, i10, i11);
        this.f42002D = rect2;
        setSystemGestureExclusionRects(Collections.singletonList(rect2));
    }

    /* JADX INFO: renamed from: r */
    public void m45397r() {
        if (this.f42003E.isStarted()) {
            this.f42003E.cancel();
        }
        this.f42005G = false;
        this.f42004F = 1.0f;
        invalidate(this.f42014a);
    }

    /* JADX INFO: renamed from: s */
    public void m45398s(long j10) {
        if (this.f42003E.isStarted()) {
            this.f42003E.cancel();
        }
        this.f42005G = false;
        this.f42003E.setFloatValues(this.f42004F, 1.0f);
        this.f42003E.setDuration(j10);
        this.f42003E.start();
    }

    public void setAdMarkerColor(int i10) {
        this.f42021h.setColor(i10);
        invalidate(this.f42014a);
    }

    public void setBufferedColor(int i10) {
        this.f42019f.setColor(i10);
        invalidate(this.f42014a);
    }

    @Override // com.google.android.exoplayer2.p251ui.InterfaceC8598e
    public void setBufferedPosition(long j10) {
        if (this.f42010L == j10) {
            return;
        }
        this.f42010L = j10;
        m45401v();
    }

    @Override // com.google.android.exoplayer2.p251ui.InterfaceC8598e
    public void setDuration(long j10) {
        if (this.f42008J == j10) {
            return;
        }
        this.f42008J = j10;
        if (this.f42006H && j10 == -9223372036854775807L) {
            m45400u(true);
        }
        m45401v();
    }

    @Override // android.view.View, com.google.android.exoplayer2.p251ui.InterfaceC8598e
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (!this.f42006H || z10) {
            return;
        }
        m45400u(true);
    }

    public void setKeyCountIncrement(int i10) {
        C15678a.m80389a(i10 > 0);
        this.f41999A = i10;
        this.f42000B = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j10) {
        C15678a.m80389a(j10 > 0);
        this.f41999A = -1;
        this.f42000B = j10;
    }

    public void setPlayedAdMarkerColor(int i10) {
        this.f42022i.setColor(i10);
        invalidate(this.f42014a);
    }

    public void setPlayedColor(int i10) {
        this.f42018e.setColor(i10);
        invalidate(this.f42014a);
    }

    @Override // com.google.android.exoplayer2.p251ui.InterfaceC8598e
    public void setPosition(long j10) {
        if (this.f42009K == j10) {
            return;
        }
        this.f42009K = j10;
        setContentDescription(getProgressText());
        m45401v();
    }

    public void setScrubberColor(int i10) {
        this.f42023j.setColor(i10);
        invalidate(this.f42014a);
    }

    public void setUnplayedColor(int i10) {
        this.f42020g.setColor(i10);
        invalidate(this.f42014a);
    }

    /* JADX INFO: renamed from: t */
    public final void m45399t(long j10) {
        this.f42007I = j10;
        this.f42006H = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<InterfaceC8598e.a> it = this.f42037x.iterator();
        while (it.hasNext()) {
            it.next().mo45509r(this, j10);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m45400u(boolean z10) {
        removeCallbacks(this.f42036w);
        this.f42006H = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<InterfaceC8598e.a> it = this.f42037x.iterator();
        while (it.hasNext()) {
            it.next().mo45508q(this, this.f42007I, z10);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m45401v() {
        this.f42016c.set(this.f42015b);
        this.f42017d.set(this.f42015b);
        long j10 = this.f42006H ? this.f42007I : this.f42009K;
        if (this.f42008J > 0) {
            int iWidth = (int) ((((long) this.f42015b.width()) * this.f42010L) / this.f42008J);
            Rect rect = this.f42016c;
            Rect rect2 = this.f42015b;
            rect.right = Math.min(rect2.left + iWidth, rect2.right);
            int iWidth2 = (int) ((((long) this.f42015b.width()) * j10) / this.f42008J);
            Rect rect3 = this.f42017d;
            Rect rect4 = this.f42015b;
            rect3.right = Math.min(rect4.left + iWidth2, rect4.right);
        } else {
            Rect rect5 = this.f42016c;
            int i10 = this.f42015b.left;
            rect5.right = i10;
            this.f42017d.right = i10;
        }
        invalidate(this.f42014a);
    }

    /* JADX INFO: renamed from: w */
    public final void m45402w() {
        Drawable drawable = this.f42024k;
        if (drawable != null && drawable.isStateful() && this.f42024k.setState(getDrawableState())) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m45403x(long j10) {
        if (this.f42007I == j10) {
            return;
        }
        this.f42007I = j10;
        Iterator<InterfaceC8598e.a> it = this.f42037x.iterator();
        while (it.hasNext()) {
            it.next().mo45507p(this, j10);
        }
    }
}
