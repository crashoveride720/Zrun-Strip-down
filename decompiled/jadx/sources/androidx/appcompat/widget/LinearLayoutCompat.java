package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.appcompat.R$styleable;
import androidx.core.view.C0762c1;
import androidx.core.view.C0830t;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.p051a.C2896l;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutCompat extends ViewGroup {

    /* JADX INFO: renamed from: a */
    public boolean f2352a;

    /* JADX INFO: renamed from: b */
    public int f2353b;

    /* JADX INFO: renamed from: c */
    public int f2354c;

    /* JADX INFO: renamed from: d */
    public int f2355d;

    /* JADX INFO: renamed from: e */
    public int f2356e;

    /* JADX INFO: renamed from: f */
    public int f2357f;

    /* JADX INFO: renamed from: g */
    public float f2358g;

    /* JADX INFO: renamed from: h */
    public boolean f2359h;

    /* JADX INFO: renamed from: i */
    public int[] f2360i;

    /* JADX INFO: renamed from: j */
    public int[] f2361j;

    /* JADX INFO: renamed from: k */
    public Drawable f2362k;

    /* JADX INFO: renamed from: l */
    public int f2363l;

    /* JADX INFO: renamed from: m */
    public int f2364m;

    /* JADX INFO: renamed from: n */
    public int f2365n;

    /* JADX INFO: renamed from: o */
    public int f2366o;

    public LinearLayoutCompat(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f2352a = true;
        this.f2353b = -1;
        this.f2354c = 0;
        this.f2356e = 8388659;
        C0646w0 c0646w0M2775v = C0646w0.m2775v(context, attributeSet, R$styleable.LinearLayoutCompat, i10, 0);
        C0762c1.m4015m0(this, context, R$styleable.LinearLayoutCompat, attributeSet, c0646w0M2775v.m2793r(), i10, 0);
        int iM2786k = c0646w0M2775v.m2786k(R$styleable.LinearLayoutCompat_android_orientation, -1);
        if (iM2786k >= 0) {
            setOrientation(iM2786k);
        }
        int iM2786k2 = c0646w0M2775v.m2786k(R$styleable.LinearLayoutCompat_android_gravity, -1);
        if (iM2786k2 >= 0) {
            setGravity(iM2786k2);
        }
        boolean zM2776a = c0646w0M2775v.m2776a(R$styleable.LinearLayoutCompat_android_baselineAligned, true);
        if (!zM2776a) {
            setBaselineAligned(zM2776a);
        }
        this.f2358g = c0646w0M2775v.m2784i(R$styleable.LinearLayoutCompat_android_weightSum, -1.0f);
        this.f2353b = c0646w0M2775v.m2786k(R$styleable.LinearLayoutCompat_android_baselineAlignedChildIndex, -1);
        this.f2359h = c0646w0M2775v.m2776a(R$styleable.LinearLayoutCompat_measureWithLargestChild, false);
        setDividerDrawable(c0646w0M2775v.m2782g(R$styleable.LinearLayoutCompat_divider));
        this.f2365n = c0646w0M2775v.m2786k(R$styleable.LinearLayoutCompat_showDividers, 0);
        this.f2366o = c0646w0M2775v.m2781f(R$styleable.LinearLayoutCompat_dividerPadding, 0);
        c0646w0M2775v.m2796x();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    /* JADX INFO: renamed from: j */
    private void m2363j(int i10, int i11) {
        int i12;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), MemoryConstants.f12967GB);
        int i13 = 0;
        while (i13 < i10) {
            View viewM2373q = m2373q(i13);
            if (viewM2373q.getVisibility() != 8) {
                C0577a c0577a = (C0577a) viewM2373q.getLayoutParams();
                if (((LinearLayout.LayoutParams) c0577a).width == -1) {
                    int i14 = ((LinearLayout.LayoutParams) c0577a).height;
                    ((LinearLayout.LayoutParams) c0577a).height = viewM2373q.getMeasuredHeight();
                    i12 = i11;
                    measureChildWithMargins(viewM2373q, iMakeMeasureSpec, 0, i12, 0);
                    ((LinearLayout.LayoutParams) c0577a).height = i14;
                } else {
                    i12 = i11;
                }
            } else {
                i12 = i11;
            }
            i13++;
            i11 = i12;
        }
    }

    /* JADX INFO: renamed from: y */
    private void m2364y(View view, int i10, int i11, int i12, int i13) {
        view.layout(i10, i11, i12 + i10, i13 + i11);
    }

    /* JADX INFO: renamed from: c */
    public void m2365c(Canvas canvas) {
        int right;
        int left;
        int i10;
        int virtualChildCount = getVirtualChildCount();
        boolean zM2533b = C0607d1.m2533b(this);
        for (int i11 = 0; i11 < virtualChildCount; i11++) {
            View viewM2373q = m2373q(i11);
            if (viewM2373q != null && viewM2373q.getVisibility() != 8 && m2374r(i11)) {
                C0577a c0577a = (C0577a) viewM2373q.getLayoutParams();
                m2368h(canvas, zM2533b ? viewM2373q.getRight() + ((LinearLayout.LayoutParams) c0577a).rightMargin : (viewM2373q.getLeft() - ((LinearLayout.LayoutParams) c0577a).leftMargin) - this.f2363l);
            }
        }
        if (m2374r(virtualChildCount)) {
            View viewM2373q2 = m2373q(virtualChildCount - 1);
            if (viewM2373q2 != null) {
                C0577a c0577a2 = (C0577a) viewM2373q2.getLayoutParams();
                if (zM2533b) {
                    left = viewM2373q2.getLeft() - ((LinearLayout.LayoutParams) c0577a2).leftMargin;
                    i10 = this.f2363l;
                    right = left - i10;
                } else {
                    right = viewM2373q2.getRight() + ((LinearLayout.LayoutParams) c0577a2).rightMargin;
                }
            } else if (zM2533b) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i10 = this.f2363l;
                right = left - i10;
            }
            m2368h(canvas, right);
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0577a;
    }

    /* JADX INFO: renamed from: f */
    public void m2366f(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i10 = 0; i10 < virtualChildCount; i10++) {
            View viewM2373q = m2373q(i10);
            if (viewM2373q != null && viewM2373q.getVisibility() != 8 && m2374r(i10)) {
                m2367g(canvas, (viewM2373q.getTop() - ((LinearLayout.LayoutParams) ((C0577a) viewM2373q.getLayoutParams())).topMargin) - this.f2364m);
            }
        }
        if (m2374r(virtualChildCount)) {
            View viewM2373q2 = m2373q(virtualChildCount - 1);
            m2367g(canvas, viewM2373q2 == null ? (getHeight() - getPaddingBottom()) - this.f2364m : viewM2373q2.getBottom() + ((LinearLayout.LayoutParams) ((C0577a) viewM2373q2.getLayoutParams())).bottomMargin);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m2367g(Canvas canvas, int i10) {
        this.f2362k.setBounds(getPaddingLeft() + this.f2366o, i10, (getWidth() - getPaddingRight()) - this.f2366o, this.f2364m + i10);
        this.f2362k.draw(canvas);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i10;
        if (this.f2353b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i11 = this.f2353b;
        if (childCount <= i11) {
            C3552j.m15396a("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
            return 0;
        }
        View childAt = getChildAt(i11);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f2353b == 0) {
                return -1;
            }
            C3552j.m15396a("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
            return 0;
        }
        int bottom = this.f2354c;
        if (this.f2355d == 1 && (i10 = this.f2356e & 112) != 48) {
            if (i10 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f2357f) / 2;
            } else if (i10 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f2357f;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((C0577a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f2353b;
    }

    public Drawable getDividerDrawable() {
        return this.f2362k;
    }

    public int getDividerPadding() {
        return this.f2366o;
    }

    public int getDividerWidth() {
        return this.f2363l;
    }

    public int getGravity() {
        return this.f2356e;
    }

    public int getOrientation() {
        return this.f2355d;
    }

    public int getShowDividers() {
        return this.f2365n;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f2358g;
    }

    /* JADX INFO: renamed from: h */
    public void m2368h(Canvas canvas, int i10) {
        this.f2362k.setBounds(i10, getPaddingTop() + this.f2366o, this.f2363l + i10, (getHeight() - getPaddingBottom()) - this.f2366o);
        this.f2362k.draw(canvas);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    /* JADX INFO: renamed from: i */
    public final void m2369i(int i10, int i11) {
        int i12;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), MemoryConstants.f12967GB);
        int i13 = 0;
        while (i13 < i10) {
            View viewM2373q = m2373q(i13);
            if (viewM2373q.getVisibility() != 8) {
                C0577a c0577a = (C0577a) viewM2373q.getLayoutParams();
                if (((LinearLayout.LayoutParams) c0577a).height == -1) {
                    int i14 = ((LinearLayout.LayoutParams) c0577a).width;
                    ((LinearLayout.LayoutParams) c0577a).width = viewM2373q.getMeasuredWidth();
                    i12 = i11;
                    measureChildWithMargins(viewM2373q, i12, 0, iMakeMeasureSpec, 0);
                    ((LinearLayout.LayoutParams) c0577a).width = i14;
                } else {
                    i12 = i11;
                }
            } else {
                i12 = i11;
            }
            i13++;
            i11 = i12;
        }
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public C0577a generateDefaultLayoutParams() {
        int i10 = this.f2355d;
        if (i10 == 0) {
            return new C0577a(-2, -2);
        }
        if (i10 == 1) {
            return new C0577a(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public C0577a generateLayoutParams(AttributeSet attributeSet) {
        return new C0577a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public C0577a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C0577a) {
            return new C0577a((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0577a((ViewGroup.MarginLayoutParams) layoutParams) : new C0577a(layoutParams);
    }

    /* JADX INFO: renamed from: n */
    public int m2370n(View view, int i10) {
        return 0;
    }

    /* JADX INFO: renamed from: o */
    public int m2371o(View view) {
        return 0;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f2362k == null) {
            return;
        }
        if (this.f2355d == 1) {
            m2366f(canvas);
        } else {
            m2365c(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (this.f2355d == 1) {
            m2376t(i10, i11, i12, i13);
        } else {
            m2375s(i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        if (this.f2355d == 1) {
            m2380x(i10, i11);
        } else {
            m2378v(i10, i11);
        }
    }

    /* JADX INFO: renamed from: p */
    public int m2372p(View view) {
        return 0;
    }

    /* JADX INFO: renamed from: q */
    public View m2373q(int i10) {
        return getChildAt(i10);
    }

    /* JADX INFO: renamed from: r */
    public boolean m2374r(int i10) {
        if (i10 == 0) {
            return (this.f2365n & 1) != 0;
        }
        int childCount = getChildCount();
        int i11 = this.f2365n;
        if (i10 == childCount) {
            return (i11 & 4) != 0;
        }
        if ((i11 & 2) != 0) {
            for (int i12 = i10 - 1; i12 >= 0; i12--) {
                if (getChildAt(i12).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00df  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:47:0x0100  */
    /* JADX WARN: Code duplicated, block: B:48:0x0105  */
    /* JADX INFO: renamed from: s */
    public void m2375s(int i10, int i11, int i12, int i13) {
        int paddingLeft;
        int i14;
        int i15;
        char c10;
        char c11;
        int i16;
        int iM2370n;
        int i17;
        int baseline;
        int i18;
        int i19;
        int i20;
        int measuredHeight;
        int i21;
        boolean zM2533b = C0607d1.m2533b(this);
        int paddingTop = getPaddingTop();
        int i22 = i13 - i11;
        int paddingBottom = i22 - getPaddingBottom();
        int paddingBottom2 = (i22 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        int i23 = this.f2356e;
        int i24 = i23 & 112;
        boolean z10 = this.f2352a;
        int[] iArr = this.f2360i;
        int[] iArr2 = this.f2361j;
        int iM4300b = C0830t.m4300b(8388615 & i23, getLayoutDirection());
        char c12 = 2;
        char c13 = 1;
        if (iM4300b != 1) {
            paddingLeft = iM4300b != 5 ? getPaddingLeft() : ((getPaddingLeft() + i12) - i10) - this.f2357f;
        } else {
            paddingLeft = getPaddingLeft() + (((i12 - i10) - this.f2357f) / 2);
        }
        if (zM2533b) {
            i14 = virtualChildCount - 1;
            i15 = -1;
        } else {
            i14 = 0;
            i15 = 1;
        }
        int i25 = 0;
        while (i25 < virtualChildCount) {
            int i26 = i14 + (i15 * i25);
            int i27 = i25;
            View viewM2373q = m2373q(i26);
            if (viewM2373q == null) {
                paddingLeft += m2379w(i26);
                iM2370n = i27;
                i16 = paddingTop;
                c10 = c12;
                c11 = c13;
            } else {
                c10 = c12;
                c11 = c13;
                if (viewM2373q.getVisibility() != 8) {
                    int measuredWidth = viewM2373q.getMeasuredWidth();
                    int measuredHeight2 = viewM2373q.getMeasuredHeight();
                    C0577a c0577a = (C0577a) viewM2373q.getLayoutParams();
                    int i28 = paddingLeft;
                    if (z10) {
                        i17 = measuredHeight2;
                        baseline = ((LinearLayout.LayoutParams) c0577a).height != -1 ? viewM2373q.getBaseline() : -1;
                        i18 = ((LinearLayout.LayoutParams) c0577a).gravity;
                        if (i18 < 0) {
                            i18 = i24;
                        }
                        i19 = i18 & 112;
                        i16 = paddingTop;
                        if (i19 != 16) {
                            if (i19 != 48) {
                                i20 = i16 + ((LinearLayout.LayoutParams) c0577a).topMargin;
                                if (baseline != -1) {
                                    i20 += iArr[c11] - baseline;
                                }
                            } else if (i19 != 80) {
                                i20 = i16;
                            } else {
                                i20 = (paddingBottom - i17) - ((LinearLayout.LayoutParams) c0577a).bottomMargin;
                                if (baseline != -1) {
                                    measuredHeight = iArr2[c10] - (viewM2373q.getMeasuredHeight() - baseline);
                                }
                            }
                            if (m2374r(i26)) {
                                i21 = i28 + this.f2363l;
                            } else {
                                i21 = i28;
                            }
                            int i29 = ((LinearLayout.LayoutParams) c0577a).leftMargin + i21;
                            m2364y(viewM2373q, m2371o(viewM2373q) + i29, i20, measuredWidth, i17);
                            int iM2372p = i29 + ((LinearLayout.LayoutParams) c0577a).rightMargin + measuredWidth + m2372p(viewM2373q);
                            iM2370n = m2370n(viewM2373q, i26) + i27;
                            paddingLeft = iM2372p;
                        } else {
                            i20 = i16 + ((paddingBottom2 - i17) / 2) + ((LinearLayout.LayoutParams) c0577a).topMargin;
                            measuredHeight = ((LinearLayout.LayoutParams) c0577a).bottomMargin;
                        }
                        i20 -= measuredHeight;
                        if (m2374r(i26)) {
                            i21 = i28 + this.f2363l;
                        } else {
                            i21 = i28;
                        }
                        int i210 = ((LinearLayout.LayoutParams) c0577a).leftMargin + i21;
                        m2364y(viewM2373q, m2371o(viewM2373q) + i210, i20, measuredWidth, i17);
                        int iM2372p2 = i210 + ((LinearLayout.LayoutParams) c0577a).rightMargin + measuredWidth + m2372p(viewM2373q);
                        iM2370n = m2370n(viewM2373q, i26) + i27;
                        paddingLeft = iM2372p2;
                    } else {
                        i17 = measuredHeight2;
                    }
                    i18 = ((LinearLayout.LayoutParams) c0577a).gravity;
                    if (i18 < 0) {
                        i18 = i24;
                    }
                    i19 = i18 & 112;
                    i16 = paddingTop;
                    if (i19 != 16) {
                        if (i19 != 48) {
                            i20 = i16 + ((LinearLayout.LayoutParams) c0577a).topMargin;
                            if (baseline != -1) {
                                i20 += iArr[c11] - baseline;
                            }
                        } else if (i19 != 80) {
                            i20 = i16;
                        } else {
                            i20 = (paddingBottom - i17) - ((LinearLayout.LayoutParams) c0577a).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight = iArr2[c10] - (viewM2373q.getMeasuredHeight() - baseline);
                            }
                        }
                        if (m2374r(i26)) {
                            i21 = i28 + this.f2363l;
                        } else {
                            i21 = i28;
                        }
                        int i211 = ((LinearLayout.LayoutParams) c0577a).leftMargin + i21;
                        m2364y(viewM2373q, m2371o(viewM2373q) + i211, i20, measuredWidth, i17);
                        int iM2372p3 = i211 + ((LinearLayout.LayoutParams) c0577a).rightMargin + measuredWidth + m2372p(viewM2373q);
                        iM2370n = m2370n(viewM2373q, i26) + i27;
                        paddingLeft = iM2372p3;
                    } else {
                        i20 = i16 + ((paddingBottom2 - i17) / 2) + ((LinearLayout.LayoutParams) c0577a).topMargin;
                        measuredHeight = ((LinearLayout.LayoutParams) c0577a).bottomMargin;
                    }
                    i20 -= measuredHeight;
                    if (m2374r(i26)) {
                        i21 = i28 + this.f2363l;
                    } else {
                        i21 = i28;
                    }
                    int i212 = ((LinearLayout.LayoutParams) c0577a).leftMargin + i21;
                    m2364y(viewM2373q, m2371o(viewM2373q) + i212, i20, measuredWidth, i17);
                    int iM2372p4 = i212 + ((LinearLayout.LayoutParams) c0577a).rightMargin + measuredWidth + m2372p(viewM2373q);
                    iM2370n = m2370n(viewM2373q, i26) + i27;
                    paddingLeft = iM2372p4;
                } else {
                    i16 = paddingTop;
                    iM2370n = i27;
                }
            }
            i25 = iM2370n + 1;
            c12 = c10;
            c13 = c11;
            paddingTop = i16;
        }
    }

    public void setBaselineAligned(boolean z10) {
        this.f2352a = z10;
    }

    public void setBaselineAlignedChildIndex(int i10) {
        if (i10 < 0 || i10 >= getChildCount()) {
            C2896l.m12728a("base aligned child index out of range (0, ", getChildCount(), ")");
        } else {
            this.f2353b = i10;
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f2362k) {
            return;
        }
        this.f2362k = drawable;
        if (drawable != null) {
            this.f2363l = drawable.getIntrinsicWidth();
            this.f2364m = drawable.getIntrinsicHeight();
        } else {
            this.f2363l = 0;
            this.f2364m = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i10) {
        this.f2366o = i10;
    }

    public void setGravity(int i10) {
        if (this.f2356e != i10) {
            if ((8388615 & i10) == 0) {
                i10 |= 8388611;
            }
            if ((i10 & 112) == 0) {
                i10 |= 48;
            }
            this.f2356e = i10;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i10) {
        int i11 = i10 & 8388615;
        int i12 = this.f2356e;
        if ((8388615 & i12) != i11) {
            this.f2356e = i11 | ((-8388616) & i12);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z10) {
        this.f2359h = z10;
    }

    public void setOrientation(int i10) {
        if (this.f2355d != i10) {
            this.f2355d = i10;
            requestLayout();
        }
    }

    public void setShowDividers(int i10) {
        if (i10 != this.f2365n) {
            requestLayout();
        }
        this.f2365n = i10;
    }

    public void setVerticalGravity(int i10) {
        int i11 = i10 & 112;
        int i12 = this.f2356e;
        if ((i12 & 112) != i11) {
            this.f2356e = i11 | (i12 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f10) {
        this.f2358g = Math.max(LlmConfig.TEMPERATURE_MIN, f10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    /* JADX INFO: renamed from: t */
    public void m2376t(int i10, int i11, int i12, int i13) {
        int paddingTop;
        int i14;
        int i15;
        int i16;
        int paddingLeft = getPaddingLeft();
        int i17 = i12 - i10;
        int paddingRight = i17 - getPaddingRight();
        int paddingRight2 = (i17 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i18 = this.f2356e;
        int i19 = i18 & 112;
        int i20 = i18 & 8388615;
        if (i19 != 16) {
            paddingTop = i19 != 80 ? getPaddingTop() : ((getPaddingTop() + i13) - i11) - this.f2357f;
        } else {
            paddingTop = getPaddingTop() + (((i13 - i11) - this.f2357f) / 2);
        }
        int iM2370n = 0;
        while (iM2370n < virtualChildCount) {
            View viewM2373q = m2373q(iM2370n);
            if (viewM2373q == null) {
                paddingTop += m2379w(iM2370n);
            } else {
                if (viewM2373q.getVisibility() != 8) {
                    int measuredWidth = viewM2373q.getMeasuredWidth();
                    int measuredHeight = viewM2373q.getMeasuredHeight();
                    C0577a c0577a = (C0577a) viewM2373q.getLayoutParams();
                    int i21 = ((LinearLayout.LayoutParams) c0577a).gravity;
                    if (i21 < 0) {
                        i21 = i20;
                    }
                    int iM4300b = C0830t.m4300b(i21, getLayoutDirection()) & 7;
                    if (iM4300b != 1) {
                        if (iM4300b != 5) {
                            i16 = ((LinearLayout.LayoutParams) c0577a).leftMargin + paddingLeft;
                        } else {
                            i14 = paddingRight - measuredWidth;
                            i15 = ((LinearLayout.LayoutParams) c0577a).rightMargin;
                        }
                        int i22 = i16;
                        if (m2374r(iM2370n)) {
                            paddingTop += this.f2364m;
                        }
                        int i23 = paddingTop + ((LinearLayout.LayoutParams) c0577a).topMargin;
                        m2364y(viewM2373q, i22, i23 + m2371o(viewM2373q), measuredWidth, measuredHeight);
                        paddingTop = i23 + measuredHeight + ((LinearLayout.LayoutParams) c0577a).bottomMargin + m2372p(viewM2373q);
                        iM2370n += m2370n(viewM2373q, iM2370n);
                    } else {
                        i14 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) c0577a).leftMargin;
                        i15 = ((LinearLayout.LayoutParams) c0577a).rightMargin;
                    }
                    i16 = i14 - i15;
                    int i24 = i16;
                    if (m2374r(iM2370n)) {
                        paddingTop += this.f2364m;
                    }
                    int i25 = paddingTop + ((LinearLayout.LayoutParams) c0577a).topMargin;
                    m2364y(viewM2373q, i24, i25 + m2371o(viewM2373q), measuredWidth, measuredHeight);
                    paddingTop = i25 + measuredHeight + ((LinearLayout.LayoutParams) c0577a).bottomMargin + m2372p(viewM2373q);
                    iM2370n += m2370n(viewM2373q, iM2370n);
                }
                iM2370n++;
            }
            iM2370n++;
        }
    }

    /* JADX INFO: renamed from: u */
    public void m2377u(View view, int i10, int i11, int i12, int i13, int i14) {
        measureChildWithMargins(view, i11, i12, i13, i14);
    }

    /* JADX WARN: Code duplicated, block: B:204:0x0451  */
    /* JADX INFO: renamed from: v */
    public void m2378v(int i10, int i11) {
        int i12;
        int i13;
        float f10;
        int i14;
        int i15;
        int i16;
        int iMax;
        int i17;
        int baseline;
        int i18;
        int i19;
        byte b10;
        int i20;
        int i21;
        int i22;
        boolean z10;
        View view;
        boolean z11;
        int baseline2;
        this.f2357f = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        if (this.f2360i == null || this.f2361j == null) {
            this.f2360i = new int[4];
            this.f2361j = new int[4];
        }
        int[] iArr = this.f2360i;
        int[] iArr2 = this.f2361j;
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        boolean z12 = this.f2352a;
        boolean z13 = this.f2359h;
        int i23 = MemoryConstants.f12967GB;
        boolean z14 = mode == 1073741824;
        boolean z15 = z13;
        int iM2370n = 0;
        int i24 = 0;
        int iMax2 = 0;
        boolean z16 = false;
        int iCombineMeasuredStates = 0;
        boolean z17 = false;
        boolean z18 = true;
        float f11 = 0.0f;
        int iMax3 = 0;
        int iMax4 = 0;
        while (true) {
            i12 = i24;
            if (iM2370n >= virtualChildCount) {
                break;
            }
            boolean z19 = z12;
            View viewM2373q = m2373q(iM2370n);
            if (viewM2373q == null) {
                this.f2357f += m2379w(iM2370n);
            } else {
                if (viewM2373q.getVisibility() == 8) {
                    iM2370n += m2370n(viewM2373q, iM2370n);
                } else {
                    if (m2374r(iM2370n)) {
                        this.f2357f += this.f2363l;
                    }
                    C0577a c0577a = (C0577a) viewM2373q.getLayoutParams();
                    float f12 = ((LinearLayout.LayoutParams) c0577a).weight;
                    float f13 = f11 + f12;
                    if (mode == i23 && ((LinearLayout.LayoutParams) c0577a).width == 0 && f12 > LlmConfig.TEMPERATURE_MIN) {
                        int i25 = this.f2357f;
                        if (z14) {
                            this.f2357f = i25 + ((LinearLayout.LayoutParams) c0577a).leftMargin + ((LinearLayout.LayoutParams) c0577a).rightMargin;
                        } else {
                            this.f2357f = Math.max(i25, ((LinearLayout.LayoutParams) c0577a).leftMargin + i25 + ((LinearLayout.LayoutParams) c0577a).rightMargin);
                        }
                        if (z19) {
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                            viewM2373q.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        } else {
                            z16 = true;
                        }
                        i21 = i12;
                        i22 = MemoryConstants.f12967GB;
                        z10 = z15;
                        view = viewM2373q;
                    } else {
                        if (((LinearLayout.LayoutParams) c0577a).width != 0 || f12 <= LlmConfig.TEMPERATURE_MIN) {
                            b10 = -2;
                            i20 = Integer.MIN_VALUE;
                        } else {
                            b10 = -2;
                            ((LinearLayout.LayoutParams) c0577a).width = -2;
                            i20 = 0;
                        }
                        int i26 = f13 == LlmConfig.TEMPERATURE_MIN ? this.f2357f : 0;
                        virtualChildCount = virtualChildCount;
                        mode = mode;
                        iArr = iArr;
                        i21 = i12;
                        i22 = MemoryConstants.f12967GB;
                        z10 = z15;
                        iArr2 = iArr2;
                        int i27 = i20;
                        m2377u(viewM2373q, iM2370n, i10, i26, i11, 0);
                        view = viewM2373q;
                        if (i27 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) c0577a).width = i27;
                        }
                        int measuredWidth = view.getMeasuredWidth();
                        int i28 = this.f2357f;
                        if (z14) {
                            this.f2357f = i28 + ((LinearLayout.LayoutParams) c0577a).leftMargin + measuredWidth + ((LinearLayout.LayoutParams) c0577a).rightMargin + m2372p(view);
                        } else {
                            this.f2357f = Math.max(i28, i28 + measuredWidth + ((LinearLayout.LayoutParams) c0577a).leftMargin + ((LinearLayout.LayoutParams) c0577a).rightMargin + m2372p(view));
                        }
                        if (z10) {
                            iMax2 = Math.max(measuredWidth, iMax2);
                        }
                    }
                    if (mode2 == i22 || ((LinearLayout.LayoutParams) c0577a).height != -1) {
                        z11 = false;
                    } else {
                        z11 = true;
                        z17 = true;
                    }
                    int i29 = ((LinearLayout.LayoutParams) c0577a).topMargin + ((LinearLayout.LayoutParams) c0577a).bottomMargin;
                    int measuredHeight = view.getMeasuredHeight() + i29;
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    if (z19 && (baseline2 = view.getBaseline()) != -1) {
                        int i30 = ((LinearLayout.LayoutParams) c0577a).gravity;
                        if (i30 < 0) {
                            i30 = this.f2356e;
                        }
                        int i31 = (((i30 & 112) >> 4) & (-2)) >> 1;
                        iArr[i31] = Math.max(iArr[i31], baseline2);
                        iArr2[i31] = Math.max(iArr2[i31], measuredHeight - baseline2);
                    }
                    int iMax5 = Math.max(i21, measuredHeight);
                    z18 = z18 && ((LinearLayout.LayoutParams) c0577a).height == -1;
                    if (((LinearLayout.LayoutParams) c0577a).weight > LlmConfig.TEMPERATURE_MIN) {
                        if (!z11) {
                            i29 = measuredHeight;
                        }
                        iMax4 = Math.max(iMax4, i29);
                    } else {
                        if (z11 == 0) {
                            i29 = measuredHeight;
                        }
                        iMax3 = Math.max(iMax3, i29);
                    }
                    iM2370n += m2370n(view, iM2370n);
                    i24 = iMax5;
                    f11 = f13;
                }
                iM2370n++;
                z15 = z10;
                iArr2 = iArr2;
                z12 = z19;
                mode = mode;
                iArr = iArr;
                virtualChildCount = virtualChildCount;
                i23 = MemoryConstants.f12967GB;
            }
            virtualChildCount = virtualChildCount;
            mode = mode;
            iArr = iArr;
            iArr2 = iArr2;
            i24 = i12;
            z10 = z15;
            iM2370n++;
            z15 = z10;
            iArr2 = iArr2;
            z12 = z19;
            mode = mode;
            iArr = iArr;
            virtualChildCount = virtualChildCount;
            i23 = MemoryConstants.f12967GB;
        }
        boolean z20 = z12;
        int i32 = virtualChildCount;
        int i33 = mode;
        int[] iArr3 = iArr;
        int[] iArr4 = iArr2;
        int iCombineMeasuredStates2 = iCombineMeasuredStates;
        boolean z21 = z15;
        if (this.f2357f > 0) {
            i13 = i32;
            if (m2374r(i13)) {
                this.f2357f += this.f2363l;
            }
        } else {
            i13 = i32;
        }
        int i34 = iArr3[1];
        int iMax6 = (i34 == -1 && iArr3[0] == -1 && iArr3[2] == -1 && iArr3[3] == -1) ? i12 : Math.max(i12, Math.max(iArr3[3], Math.max(iArr3[0], Math.max(i34, iArr3[2]))) + Math.max(iArr4[3], Math.max(iArr4[0], Math.max(iArr4[1], iArr4[2]))));
        if (z21) {
            i14 = i33;
            if (i14 == Integer.MIN_VALUE || i14 == 0) {
                this.f2357f = 0;
                int iM2370n2 = 0;
                while (iM2370n2 < i13) {
                    View viewM2373q2 = m2373q(iM2370n2);
                    if (viewM2373q2 == null) {
                        this.f2357f += m2379w(iM2370n2);
                    } else {
                        if (viewM2373q2.getVisibility() == 8) {
                            iM2370n2 += m2370n(viewM2373q2, iM2370n2);
                        } else {
                            C0577a c0577a2 = (C0577a) viewM2373q2.getLayoutParams();
                            int i35 = this.f2357f;
                            if (z14) {
                                this.f2357f = i35 + ((LinearLayout.LayoutParams) c0577a2).leftMargin + iMax2 + ((LinearLayout.LayoutParams) c0577a2).rightMargin + m2372p(viewM2373q2);
                            } else {
                                this.f2357f = Math.max(i35, i35 + iMax2 + ((LinearLayout.LayoutParams) c0577a2).leftMargin + ((LinearLayout.LayoutParams) c0577a2).rightMargin + m2372p(viewM2373q2));
                            }
                        }
                        iM2370n2++;
                        f11 = f11;
                    }
                    iM2370n2++;
                    f11 = f11;
                }
            }
            f10 = f11;
        } else {
            f10 = f11;
            i14 = i33;
        }
        int paddingLeft = this.f2357f + getPaddingLeft() + getPaddingRight();
        this.f2357f = paddingLeft;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i10, 0);
        int i36 = (16777215 & iResolveSizeAndState) - this.f2357f;
        if (z16 || (i36 != 0 && f10 > LlmConfig.TEMPERATURE_MIN)) {
            float f14 = this.f2358g;
            if (f14 > LlmConfig.TEMPERATURE_MIN) {
                f10 = f14;
            }
            iArr3[3] = -1;
            iArr3[2] = -1;
            iArr3[1] = -1;
            iArr3[0] = -1;
            iArr4[3] = -1;
            iArr4[2] = -1;
            iArr4[1] = -1;
            iArr4[0] = -1;
            this.f2357f = 0;
            iMax6 = -1;
            int i37 = 0;
            while (i37 < i13) {
                View viewM2373q3 = m2373q(i37);
                if (viewM2373q3 == null || viewM2373q3.getVisibility() == 8) {
                    iResolveSizeAndState = iResolveSizeAndState;
                } else {
                    C0577a c0577a3 = (C0577a) viewM2373q3.getLayoutParams();
                    float f15 = ((LinearLayout.LayoutParams) c0577a3).weight;
                    if (f15 > LlmConfig.TEMPERATURE_MIN) {
                        int i38 = (int) ((i36 * f15) / f10);
                        f10 -= f15;
                        i36 -= i38;
                        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, getPaddingTop() + getPaddingBottom() + ((LinearLayout.LayoutParams) c0577a3).topMargin + ((LinearLayout.LayoutParams) c0577a3).bottomMargin, ((LinearLayout.LayoutParams) c0577a3).height);
                        if (((LinearLayout.LayoutParams) c0577a3).width == 0) {
                            i19 = MemoryConstants.f12967GB;
                            if (i14 == 1073741824) {
                                if (i38 <= 0) {
                                    i38 = 0;
                                }
                                viewM2373q3.measure(View.MeasureSpec.makeMeasureSpec(i38, MemoryConstants.f12967GB), childMeasureSpec);
                            }
                            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, viewM2373q3.getMeasuredState() & (-16777216));
                        } else {
                            i19 = MemoryConstants.f12967GB;
                        }
                        int measuredWidth2 = viewM2373q3.getMeasuredWidth() + i38;
                        if (measuredWidth2 < 0) {
                            measuredWidth2 = 0;
                        }
                        viewM2373q3.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, i19), childMeasureSpec);
                        iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, viewM2373q3.getMeasuredState() & (-16777216));
                    }
                    int i39 = this.f2357f;
                    if (z14) {
                        this.f2357f = i39 + viewM2373q3.getMeasuredWidth() + ((LinearLayout.LayoutParams) c0577a3).leftMargin + ((LinearLayout.LayoutParams) c0577a3).rightMargin + m2372p(viewM2373q3);
                    } else {
                        this.f2357f = Math.max(i39, viewM2373q3.getMeasuredWidth() + i39 + ((LinearLayout.LayoutParams) c0577a3).leftMargin + ((LinearLayout.LayoutParams) c0577a3).rightMargin + m2372p(viewM2373q3));
                    }
                    boolean z22 = mode2 != 1073741824 && ((LinearLayout.LayoutParams) c0577a3).height == -1;
                    int i40 = ((LinearLayout.LayoutParams) c0577a3).topMargin + ((LinearLayout.LayoutParams) c0577a3).bottomMargin;
                    int measuredHeight2 = viewM2373q3.getMeasuredHeight() + i40;
                    iMax6 = Math.max(iMax6, measuredHeight2);
                    if (!z22) {
                        i40 = measuredHeight2;
                    }
                    int iMax7 = Math.max(iMax3, i40);
                    if (z18) {
                        i17 = -1;
                        boolean z23 = ((LinearLayout.LayoutParams) c0577a3).height == -1;
                        if (z20 && (baseline = viewM2373q3.getBaseline()) != i17) {
                            i18 = ((LinearLayout.LayoutParams) c0577a3).gravity;
                            if (i18 < 0) {
                                i18 = this.f2356e;
                            }
                            int i41 = (((i18 & 112) >> 4) & (-2)) >> 1;
                            iArr3[i41] = Math.max(iArr3[i41], baseline);
                            iArr4[i41] = Math.max(iArr4[i41], measuredHeight2 - baseline);
                        }
                        iMax3 = iMax7;
                        z18 = z23;
                    } else {
                        i17 = -1;
                    }
                    if (z20) {
                        i18 = ((LinearLayout.LayoutParams) c0577a3).gravity;
                        if (i18 < 0) {
                            i18 = this.f2356e;
                        }
                        int i42 = (((i18 & 112) >> 4) & (-2)) >> 1;
                        iArr3[i42] = Math.max(iArr3[i42], baseline);
                        iArr4[i42] = Math.max(iArr4[i42], measuredHeight2 - baseline);
                    }
                    iMax3 = iMax7;
                    z18 = z23;
                }
                i37++;
                iResolveSizeAndState = iResolveSizeAndState;
            }
            i15 = iResolveSizeAndState;
            i16 = -16777216;
            this.f2357f += getPaddingLeft() + getPaddingRight();
            int i43 = iArr3[1];
            if (i43 != -1 || iArr3[0] != -1 || iArr3[2] != -1 || iArr3[3] != -1) {
                iMax6 = Math.max(iMax6, Math.max(iArr3[3], Math.max(iArr3[0], Math.max(i43, iArr3[2]))) + Math.max(iArr4[3], Math.max(iArr4[0], Math.max(iArr4[1], iArr4[2]))));
            }
            iMax = iMax3;
        } else {
            iMax = Math.max(iMax3, iMax4);
            if (z21 && i14 != 1073741824) {
                for (int i44 = 0; i44 < i13; i44++) {
                    View viewM2373q4 = m2373q(i44);
                    if (viewM2373q4 != null && viewM2373q4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((C0577a) viewM2373q4.getLayoutParams())).weight > LlmConfig.TEMPERATURE_MIN) {
                        viewM2373q4.measure(View.MeasureSpec.makeMeasureSpec(iMax2, MemoryConstants.f12967GB), View.MeasureSpec.makeMeasureSpec(viewM2373q4.getMeasuredHeight(), MemoryConstants.f12967GB));
                    }
                }
            }
            i15 = iResolveSizeAndState;
            i16 = -16777216;
        }
        int i45 = iCombineMeasuredStates2;
        if (!z18 && mode2 != 1073741824) {
            iMax6 = iMax;
        }
        setMeasuredDimension(i15 | (i45 & i16), View.resolveSizeAndState(Math.max(iMax6 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, i45 << 16));
        if (z17) {
            m2369i(i13, i10);
        }
    }

    /* JADX INFO: renamed from: w */
    public int m2379w(int i10) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0154 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0157  */
    /* JADX WARN: Code duplicated, block: B:68:0x015e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0161  */
    /* JADX INFO: renamed from: x */
    public void m2380x(int i10, int i11) {
        int i12;
        int iMax;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        View view;
        boolean z10;
        int iMax2;
        boolean z11;
        int iMax3;
        int i22;
        this.f2357f = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int i23 = this.f2353b;
        boolean z12 = this.f2359h;
        int iM2370n = 0;
        int i24 = 0;
        int iMax4 = 0;
        int i25 = 0;
        int i26 = 0;
        int iMax5 = 0;
        boolean z13 = false;
        boolean z14 = false;
        float f10 = LlmConfig.TEMPERATURE_MIN;
        boolean z15 = true;
        while (true) {
            int i27 = 8;
            if (iM2370n >= virtualChildCount) {
                float f11 = f10;
                int i28 = i24;
                int i29 = virtualChildCount;
                int i30 = mode2;
                boolean z16 = z12;
                int i31 = iMax4;
                int iMax6 = i25;
                int iCombineMeasuredStates = i26;
                if (this.f2357f > 0) {
                    i12 = i29;
                    if (m2374r(i12)) {
                        this.f2357f += this.f2364m;
                    }
                } else {
                    i12 = i29;
                }
                int i32 = i30;
                if (z16 && (i32 == Integer.MIN_VALUE || i32 == 0)) {
                    this.f2357f = 0;
                    int iM2370n2 = 0;
                    while (iM2370n2 < i12) {
                        View viewM2373q = m2373q(iM2370n2);
                        if (viewM2373q == null) {
                            this.f2357f += m2379w(iM2370n2);
                        } else if (viewM2373q.getVisibility() == i27) {
                            iM2370n2 += m2370n(viewM2373q, iM2370n2);
                        } else {
                            C0577a c0577a = (C0577a) viewM2373q.getLayoutParams();
                            int i33 = this.f2357f;
                            this.f2357f = Math.max(i33, i33 + i31 + ((LinearLayout.LayoutParams) c0577a).topMargin + ((LinearLayout.LayoutParams) c0577a).bottomMargin + m2372p(viewM2373q));
                        }
                        iM2370n2++;
                        i27 = 8;
                    }
                }
                int paddingTop = this.f2357f + getPaddingTop() + getPaddingBottom();
                this.f2357f = paddingTop;
                int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i11, 0);
                int i34 = (16777215 & iResolveSizeAndState) - this.f2357f;
                if (z13 || (i34 != 0 && f11 > LlmConfig.TEMPERATURE_MIN)) {
                    float f12 = this.f2358g;
                    if (f12 <= LlmConfig.TEMPERATURE_MIN) {
                        f12 = f11;
                    }
                    this.f2357f = 0;
                    float f13 = f12;
                    int i35 = i34;
                    int i36 = 0;
                    while (i36 < i12) {
                        View viewM2373q2 = m2373q(i36);
                        if (viewM2373q2.getVisibility() == 8) {
                            i32 = i32;
                            i36 = i36;
                        } else {
                            C0577a c0577a2 = (C0577a) viewM2373q2.getLayoutParams();
                            float f14 = ((LinearLayout.LayoutParams) c0577a2).weight;
                            if (f14 > LlmConfig.TEMPERATURE_MIN) {
                                int i37 = (int) ((i35 * f14) / f13);
                                f13 -= f14;
                                i35 -= i37;
                                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + ((LinearLayout.LayoutParams) c0577a2).leftMargin + ((LinearLayout.LayoutParams) c0577a2).rightMargin, ((LinearLayout.LayoutParams) c0577a2).width);
                                if (((LinearLayout.LayoutParams) c0577a2).height == 0) {
                                    i14 = MemoryConstants.f12967GB;
                                    if (i32 == 1073741824) {
                                        viewM2373q2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i37 > 0 ? i37 : 0, MemoryConstants.f12967GB));
                                    }
                                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewM2373q2.getMeasuredState() & (-256));
                                } else {
                                    i14 = MemoryConstants.f12967GB;
                                }
                                int measuredHeight = viewM2373q2.getMeasuredHeight() + i37;
                                if (measuredHeight < 0) {
                                    measuredHeight = 0;
                                }
                                viewM2373q2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, i14));
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewM2373q2.getMeasuredState() & (-256));
                            } else {
                                i32 = i32;
                            }
                            int i38 = ((LinearLayout.LayoutParams) c0577a2).leftMargin + ((LinearLayout.LayoutParams) c0577a2).rightMargin;
                            int measuredWidth = viewM2373q2.getMeasuredWidth() + i38;
                            iMax6 = Math.max(iMax6, measuredWidth);
                            if (mode != 1073741824) {
                                i13 = -1;
                                if (((LinearLayout.LayoutParams) c0577a2).width == -1) {
                                    measuredWidth = i38;
                                }
                            } else {
                                i13 = -1;
                            }
                            int iMax7 = Math.max(iMax5, measuredWidth);
                            boolean z17 = z15 && ((LinearLayout.LayoutParams) c0577a2).width == i13;
                            int i39 = this.f2357f;
                            this.f2357f = Math.max(i39, i39 + viewM2373q2.getMeasuredHeight() + ((LinearLayout.LayoutParams) c0577a2).topMargin + ((LinearLayout.LayoutParams) c0577a2).bottomMargin + m2372p(viewM2373q2));
                            iMax5 = iMax7;
                            z15 = z17;
                        }
                        i36++;
                        i32 = i32;
                    }
                    this.f2357f += getPaddingTop() + getPaddingBottom();
                    iMax = iMax5;
                } else {
                    iMax = Math.max(iMax5, i28);
                    if (z16 && i32 != 1073741824) {
                        for (int i40 = 0; i40 < i12; i40++) {
                            View viewM2373q3 = m2373q(i40);
                            if (viewM2373q3 != null && viewM2373q3.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((C0577a) viewM2373q3.getLayoutParams())).weight > LlmConfig.TEMPERATURE_MIN) {
                                viewM2373q3.measure(View.MeasureSpec.makeMeasureSpec(viewM2373q3.getMeasuredWidth(), MemoryConstants.f12967GB), View.MeasureSpec.makeMeasureSpec(i31, MemoryConstants.f12967GB));
                            }
                        }
                    }
                }
                if (!z15 && mode != 1073741824) {
                    iMax6 = iMax;
                }
                setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax6 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, iCombineMeasuredStates), iResolveSizeAndState);
                if (z14) {
                    m2363j(i12, i11);
                    return;
                }
                return;
            }
            float f15 = f10;
            View viewM2373q4 = m2373q(iM2370n);
            if (viewM2373q4 == null) {
                this.f2357f += m2379w(iM2370n);
            } else {
                if (viewM2373q4.getVisibility() == 8) {
                    iM2370n += m2370n(viewM2373q4, iM2370n);
                } else {
                    if (m2374r(iM2370n)) {
                        this.f2357f += this.f2364m;
                    }
                    C0577a c0577a3 = (C0577a) viewM2373q4.getLayoutParams();
                    float f16 = ((LinearLayout.LayoutParams) c0577a3).weight;
                    float f17 = f15 + f16;
                    if (mode2 == 1073741824 && ((LinearLayout.LayoutParams) c0577a3).height == 0 && f16 > LlmConfig.TEMPERATURE_MIN) {
                        int i41 = this.f2357f;
                        this.f2357f = Math.max(i41, ((LinearLayout.LayoutParams) c0577a3).topMargin + i41 + ((LinearLayout.LayoutParams) c0577a3).bottomMargin);
                        iMax2 = i24;
                        i18 = virtualChildCount;
                        i19 = mode2;
                        z13 = true;
                        view = viewM2373q4;
                        i21 = i25;
                        i20 = i26;
                        z10 = z12;
                    } else {
                        if (((LinearLayout.LayoutParams) c0577a3).height != 0 || f16 <= LlmConfig.TEMPERATURE_MIN) {
                            i15 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) c0577a3).height = -2;
                            i15 = 0;
                        }
                        if (f17 == LlmConfig.TEMPERATURE_MIN) {
                            int i42 = i26;
                            i17 = this.f2357f;
                            i16 = i42;
                        } else {
                            i16 = i26;
                            i17 = 0;
                        }
                        int i43 = iMax4;
                        i18 = virtualChildCount;
                        i19 = mode2;
                        i20 = i16;
                        i21 = i25;
                        view = viewM2373q4;
                        z10 = z12;
                        iMax2 = i24;
                        m2377u(view, iM2370n, i10, 0, i11, i17);
                        if (i15 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) c0577a3).height = i15;
                        }
                        int measuredHeight2 = view.getMeasuredHeight();
                        int i44 = this.f2357f;
                        this.f2357f = Math.max(i44, i44 + measuredHeight2 + ((LinearLayout.LayoutParams) c0577a3).topMargin + ((LinearLayout.LayoutParams) c0577a3).bottomMargin + m2372p(view));
                        iMax4 = z10 ? Math.max(measuredHeight2, i43) : i43;
                    }
                    if (i23 >= 0 && i23 == iM2370n + 1) {
                        this.f2354c = this.f2357f;
                    }
                    if (iM2370n < i23 && ((LinearLayout.LayoutParams) c0577a3).weight > LlmConfig.TEMPERATURE_MIN) {
                        C3552j.m15396a("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                        return;
                    }
                    if (mode == 1073741824 || ((LinearLayout.LayoutParams) c0577a3).width != -1) {
                        z11 = false;
                    } else {
                        z11 = true;
                        z14 = true;
                    }
                    int i45 = ((LinearLayout.LayoutParams) c0577a3).leftMargin + ((LinearLayout.LayoutParams) c0577a3).rightMargin;
                    int measuredWidth2 = view.getMeasuredWidth() + i45;
                    iMax3 = Math.max(i21, measuredWidth2);
                    int i46 = iMax4;
                    int iCombineMeasuredStates2 = View.combineMeasuredStates(i20, view.getMeasuredState());
                    if (z15) {
                        i22 = iCombineMeasuredStates2;
                        z15 = ((LinearLayout.LayoutParams) c0577a3).width == -1;
                        if (((LinearLayout.LayoutParams) c0577a3).weight > LlmConfig.TEMPERATURE_MIN) {
                            if (!z11) {
                                i45 = measuredWidth2;
                            }
                            iMax2 = Math.max(iMax2, i45);
                        } else {
                            if (!z11) {
                                i45 = measuredWidth2;
                            }
                            iMax5 = Math.max(iMax5, i45);
                        }
                        iM2370n += m2370n(view, iM2370n);
                        f10 = f17;
                        iMax4 = i46;
                        i26 = i22;
                    } else {
                        i22 = iCombineMeasuredStates2;
                    }
                    if (((LinearLayout.LayoutParams) c0577a3).weight > LlmConfig.TEMPERATURE_MIN) {
                        if (!z11) {
                            i45 = measuredWidth2;
                        }
                        iMax2 = Math.max(iMax2, i45);
                    } else {
                        if (!z11) {
                            i45 = measuredWidth2;
                        }
                        iMax5 = Math.max(iMax5, i45);
                    }
                    iM2370n += m2370n(view, iM2370n);
                    f10 = f17;
                    iMax4 = i46;
                    i26 = i22;
                }
                iM2370n++;
                i25 = iMax3;
                i24 = iMax2;
                z12 = z10;
                mode2 = i19;
                virtualChildCount = i18;
            }
            iMax2 = i24;
            i18 = virtualChildCount;
            i19 = mode2;
            z10 = z12;
            f10 = f15;
            iMax3 = i25;
            iM2370n++;
            i25 = iMax3;
            i24 = iMax2;
            z12 = z10;
            mode2 = i19;
            virtualChildCount = i18;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.LinearLayoutCompat$a */
    public static class C0577a extends LinearLayout.LayoutParams {
        public C0577a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0577a(int i10, int i11) {
            super(i10, i11);
        }

        public C0577a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C0577a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
