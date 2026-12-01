package com.baidu.navisdk.p159ui.swap;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.Scroller;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.navisdk.embed.C4662R;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes3.dex */
public class BNSwipeMenuLayout extends ViewGroup {

    /* JADX INFO: renamed from: a */
    private final ArrayList<View> f34512a;

    /* JADX INFO: renamed from: b */
    private int f34513b;

    /* JADX INFO: renamed from: c */
    private int f34514c;

    /* JADX INFO: renamed from: d */
    private int f34515d;

    /* JADX INFO: renamed from: e */
    private View f34516e;

    /* JADX INFO: renamed from: f */
    private View f34517f;

    /* JADX INFO: renamed from: g */
    private View f34518g;

    /* JADX INFO: renamed from: h */
    private ViewGroup.MarginLayoutParams f34519h;

    /* JADX INFO: renamed from: i */
    private boolean f34520i;

    /* JADX INFO: renamed from: j */
    private PointF f34521j;

    /* JADX INFO: renamed from: k */
    private PointF f34522k;

    /* JADX INFO: renamed from: l */
    private float f34523l;

    /* JADX INFO: renamed from: m */
    private boolean f34524m;

    /* JADX INFO: renamed from: n */
    private boolean f34525n;

    /* JADX INFO: renamed from: o */
    private int f34526o;

    /* JADX INFO: renamed from: p */
    private Scroller f34527p;

    /* JADX INFO: renamed from: q */
    private BNSwipeMenuLayout f34528q;

    /* JADX INFO: renamed from: r */
    private EnumC7076a f34529r;

    /* JADX INFO: renamed from: s */
    private InterfaceC7075a f34530s;

    /* JADX INFO: renamed from: t */
    private float f34531t;

    /* JADX INFO: renamed from: u */
    EnumC7076a f34532u;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.swap.BNSwipeMenuLayout$a */
    public interface InterfaceC7075a {
        /* JADX INFO: renamed from: a */
        void m37777a(EnumC7076a enumC7076a, EnumC7076a enumC7076a2);
    }

    public BNSwipeMenuLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f34512a = new ArrayList<>(1);
        this.f34523l = 0.3f;
        this.f34524m = true;
        this.f34525n = true;
        this.f34529r = EnumC7076a.CLOSE;
        m37775a(context, attributeSet, i10);
    }

    /* JADX INFO: renamed from: a */
    private EnumC7076a m37774a(int i10) {
        View view;
        View view2;
        if (this.f34526o >= Math.abs(this.f34531t)) {
            return this.f34529r;
        }
        float f10 = this.f34531t;
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            if (getScrollX() < 0 && (view2 = this.f34516e) != null && Math.abs(view2.getWidth() * this.f34523l) < Math.abs(getScrollX())) {
                return EnumC7076a.LEFT_OPEN;
            }
            if (getScrollX() > 0 && this.f34517f != null) {
                return EnumC7076a.CLOSE;
            }
        } else if (f10 > LlmConfig.TEMPERATURE_MIN) {
            if (getScrollX() > 0 && (view = this.f34517f) != null && Math.abs(view.getWidth() * this.f34523l) < Math.abs(getScrollX())) {
                return EnumC7076a.RIGHT_OPEN;
            }
            if (getScrollX() < 0 && this.f34516e != null) {
                return EnumC7076a.CLOSE;
            }
        }
        return EnumC7076a.CLOSE;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.f34527p.computeScrollOffset()) {
            scrollTo(this.f34527p.getCurrX(), this.f34527p.getCurrY());
            invalidate();
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0  */
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float rawX;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f34520i = false;
            if (this.f34521j == null) {
                this.f34521j = new PointF();
            }
            this.f34521j.set(motionEvent.getRawX(), motionEvent.getRawY());
            if (this.f34522k == null) {
                this.f34522k = new PointF();
            }
            this.f34522k.set(motionEvent.getRawX(), motionEvent.getRawY());
        } else if (action == 1) {
            rawX = this.f34522k.x - motionEvent.getRawX();
            this.f34531t = rawX;
            if (Math.abs(rawX) > this.f34526o) {
                this.f34520i = true;
            }
            EnumC7076a enumC7076aM37774a = m37774a(getScrollX());
            this.f34532u = enumC7076aM37774a;
            m37776a(enumC7076aM37774a);
        } else if (action == 2) {
            float rawX2 = this.f34521j.x - motionEvent.getRawX();
            float rawY = this.f34521j.y - motionEvent.getRawY();
            if (Math.abs(rawY) <= this.f34526o || Math.abs(rawY) <= Math.abs(rawX2)) {
                scrollBy((int) rawX2, 0);
                if (getScrollX() < 0) {
                    if (!this.f34525n || this.f34516e == null) {
                        scrollTo(0, 0);
                    } else if (getScrollX() < this.f34516e.getLeft()) {
                        scrollTo(this.f34516e.getLeft(), 0);
                    }
                } else if (getScrollX() > 0) {
                    if (!this.f34524m || this.f34517f == null) {
                        scrollTo(0, 0);
                    } else if (getScrollX() > (this.f34517f.getRight() - this.f34518g.getRight()) - this.f34519h.rightMargin) {
                        scrollTo((this.f34517f.getRight() - this.f34518g.getRight()) - this.f34519h.rightMargin, 0);
                    }
                }
                if (Math.abs(rawX2) > this.f34526o) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.f34521j.set(motionEvent.getRawX(), motionEvent.getRawY());
            }
        } else if (action == 3) {
            rawX = this.f34522k.x - motionEvent.getRawX();
            this.f34531t = rawX;
            if (Math.abs(rawX) > this.f34526o) {
                this.f34520i = true;
            }
            EnumC7076a enumC7076aM37774a2 = m37774a(getScrollX());
            this.f34532u = enumC7076aM37774a2;
            m37776a(enumC7076aM37774a2);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public float getFraction() {
        return this.f34523l;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m37776a(this.f34529r);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m37776a(EnumC7076a.CLOSE);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1) {
            if (this.f34520i) {
                this.f34520i = false;
                this.f34531t = LlmConfig.TEMPERATURE_MIN;
                return true;
            }
        } else if (action != 2) {
            if (action == 3) {
                if (this.f34520i) {
                    this.f34520i = false;
                    this.f34531t = LlmConfig.TEMPERATURE_MIN;
                    return true;
                }
            }
        } else if (Math.abs(this.f34531t) > this.f34526o) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (this.f34516e == null && childAt.getId() == this.f34513b) {
                this.f34516e = childAt;
                childAt.setClickable(true);
            } else if (this.f34517f == null && childAt.getId() == this.f34514c) {
                this.f34517f = childAt;
                childAt.setClickable(true);
            } else if (this.f34518g == null && childAt.getId() == this.f34515d) {
                this.f34518g = childAt;
                childAt.setClickable(true);
            }
        }
        View view = this.f34518g;
        if (view == null) {
            C18248r0.m88772a("未配置内容区域");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.f34519h = marginLayoutParams;
        int i15 = marginLayoutParams.topMargin + paddingTop;
        int i16 = paddingLeft + marginLayoutParams.leftMargin;
        this.f34518g.layout(i16, i15, this.f34518g.getMeasuredWidth() + i16, this.f34518g.getMeasuredHeight() + i15);
        View view2 = this.f34516e;
        if (view2 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
            int i17 = marginLayoutParams2.topMargin + paddingTop;
            int measuredWidth = (0 - this.f34516e.getMeasuredWidth()) + marginLayoutParams2.leftMargin;
            int i18 = marginLayoutParams2.rightMargin;
            this.f34516e.layout(measuredWidth + i18, i17, 0 - i18, this.f34516e.getMeasuredHeight() + i17);
        }
        View view3 = this.f34517f;
        if (view3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            int i19 = paddingTop + marginLayoutParams3.topMargin;
            int right = this.f34518g.getRight() + this.f34519h.rightMargin + marginLayoutParams3.leftMargin;
            this.f34517f.layout(right, i19, this.f34517f.getMeasuredWidth() + right, this.f34517f.getMeasuredHeight() + i19);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        setClickable(true);
        int childCount = getChildCount();
        boolean z10 = (View.MeasureSpec.getMode(i10) == 1073741824 && View.MeasureSpec.getMode(i11) == 1073741824) ? false : true;
        this.f34512a.clear();
        int iMax = 0;
        int iCombineMeasuredStates = 0;
        int iMax2 = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i10, 0, i11, 0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                iMax2 = Math.max(iMax2, childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
                iMax = Math.max(iMax, childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                if (z10 && (marginLayoutParams.width == -1 || marginLayoutParams.height == -1)) {
                    this.f34512a.add(childAt);
                }
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax2, getSuggestedMinimumWidth()), i10, iCombineMeasuredStates), View.resolveSizeAndState(Math.max(iMax, getSuggestedMinimumHeight()), i11, iCombineMeasuredStates << 16));
        int size = this.f34512a.size();
        if (size > 1) {
            for (int i13 = 0; i13 < size; i13++) {
                View view = this.f34512a.get(i13);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int i14 = marginLayoutParams2.width;
                int iMakeMeasureSpec = i14 == -1 ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (getMeasuredWidth() - marginLayoutParams2.leftMargin) - marginLayoutParams2.rightMargin), MemoryConstants.f12967GB) : ViewGroup.getChildMeasureSpec(i10, marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, i14);
                int i15 = marginLayoutParams2.height;
                view.measure(iMakeMeasureSpec, i15 == -1 ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (getMeasuredHeight() - marginLayoutParams2.topMargin) - marginLayoutParams2.bottomMargin), MemoryConstants.f12967GB) : ViewGroup.getChildMeasureSpec(i11, marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin, i15));
            }
        }
    }

    public void setCanLeftSwipe(boolean z10) {
        this.f34524m = z10;
    }

    public void setCanRightSwipe(boolean z10) {
        this.f34525n = z10;
    }

    public void setFraction(float f10) {
        this.f34523l = f10;
    }

    public void setOnStateChangeListener(InterfaceC7075a interfaceC7075a) {
        this.f34530s = interfaceC7075a;
    }

    public BNSwipeMenuLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: a */
    private void m37776a(EnumC7076a enumC7076a) {
        EnumC7076a enumC7076a2 = this.f34529r;
        if (enumC7076a == EnumC7076a.LEFT_OPEN) {
            this.f34527p.startScroll(getScrollX(), 0, this.f34516e.getLeft() - getScrollX(), 0);
            this.f34528q = this;
            this.f34529r = enumC7076a;
        } else if (enumC7076a == EnumC7076a.RIGHT_OPEN) {
            this.f34528q = this;
            this.f34527p.startScroll(getScrollX(), 0, ((this.f34517f.getRight() - this.f34518g.getRight()) - this.f34519h.rightMargin) - getScrollX(), 0);
            this.f34529r = enumC7076a;
        } else {
            this.f34527p.startScroll(getScrollX(), 0, -getScrollX(), 0);
            this.f34529r = EnumC7076a.CLOSE;
        }
        EnumC7076a enumC7076a3 = this.f34529r;
        InterfaceC7075a interfaceC7075a = this.f34530s;
        if (interfaceC7075a != null && enumC7076a3 != enumC7076a2) {
            interfaceC7075a.m37777a(enumC7076a2, enumC7076a3);
        }
        invalidate();
    }

    /* JADX INFO: renamed from: a */
    private void m37775a(Context context, AttributeSet attributeSet, int i10) {
        this.f34526o = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f34527p = new Scroller(context);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, C4662R.styleable.BNSwipeMenuLayout, i10, 0);
        try {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                int i12 = C4662R.styleable.BNSwipeMenuLayout_leftMenuView;
                if (index == i12) {
                    this.f34513b = typedArrayObtainStyledAttributes.getResourceId(i12, -1);
                } else {
                    int i13 = C4662R.styleable.BNSwipeMenuLayout_rightMenuView;
                    if (index == i13) {
                        this.f34514c = typedArrayObtainStyledAttributes.getResourceId(i13, -1);
                    } else {
                        int i14 = C4662R.styleable.BNSwipeMenuLayout_contentView;
                        if (index == i14) {
                            this.f34515d = typedArrayObtainStyledAttributes.getResourceId(i14, -1);
                        } else {
                            int i15 = C4662R.styleable.BNSwipeMenuLayout_canLeftSwipe;
                            if (index == i15) {
                                this.f34524m = typedArrayObtainStyledAttributes.getBoolean(i15, true);
                            } else {
                                int i16 = C4662R.styleable.BNSwipeMenuLayout_canRightSwipe;
                                if (index == i16) {
                                    this.f34525n = typedArrayObtainStyledAttributes.getBoolean(i16, true);
                                } else {
                                    int i17 = C4662R.styleable.BNSwipeMenuLayout_fraction;
                                    if (index == i17) {
                                        this.f34523l = typedArrayObtainStyledAttributes.getFloat(i17, 0.5f);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
