package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.R$id;
import androidx.appcompat.R$styleable;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public boolean f2194a;

    /* JADX INFO: renamed from: b */
    public View f2195b;

    /* JADX INFO: renamed from: c */
    public View f2196c;

    /* JADX INFO: renamed from: d */
    public View f2197d;

    /* JADX INFO: renamed from: e */
    public Drawable f2198e;

    /* JADX INFO: renamed from: f */
    public Drawable f2199f;

    /* JADX INFO: renamed from: g */
    public Drawable f2200g;

    /* JADX INFO: renamed from: h */
    public boolean f2201h;

    /* JADX INFO: renamed from: i */
    public boolean f2202i;

    /* JADX INFO: renamed from: j */
    public int f2203j;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActionBarContainer$a */
    public static class C0544a {
        /* JADX INFO: renamed from: a */
        public static void m2250a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackground(new C0599b(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ActionBar);
        this.f2198e = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ActionBar_background);
        this.f2199f = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ActionBar_backgroundStacked);
        this.f2203j = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ActionBar_height, -1);
        boolean z10 = true;
        if (getId() == R$id.split_action_bar) {
            this.f2201h = true;
            this.f2200g = typedArrayObtainStyledAttributes.getDrawable(R$styleable.ActionBar_backgroundSplit);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f2201h ? this.f2198e != null || this.f2199f != null : this.f2200g != null) {
            z10 = false;
        }
        setWillNotDraw(z10);
    }

    /* JADX INFO: renamed from: a */
    public final int m2248a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m2249b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f2198e;
        if (drawable != null && drawable.isStateful()) {
            this.f2198e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f2199f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f2199f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f2200g;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f2200g.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f2195b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f2198e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f2199f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f2200g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f2196c = findViewById(R$id.action_bar);
        this.f2197d = findViewById(R$id.action_context_bar);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f2194a || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0049 A[PHI: r1
      0x0049: PHI (r1v8 boolean) = (r1v1 boolean), (r1v1 boolean), (r1v0 boolean) binds: [B:31:0x00a6, B:33:0x00aa, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Drawable drawable;
        super.onLayout(z10, i10, i11, i12, i13);
        View view = this.f2195b;
        boolean z11 = true;
        boolean z12 = false;
        boolean z13 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i14 = layoutParams.bottomMargin;
            view.layout(i10, measuredHeight2 - i14, i12, measuredHeight - i14);
        }
        if (this.f2201h) {
            Drawable drawable2 = this.f2200g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z11 = z12;
            }
        } else {
            if (this.f2198e != null) {
                if (this.f2196c.getVisibility() == 0) {
                    this.f2198e.setBounds(this.f2196c.getLeft(), this.f2196c.getTop(), this.f2196c.getRight(), this.f2196c.getBottom());
                } else {
                    View view2 = this.f2197d;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f2198e.setBounds(0, 0, 0, 0);
                    } else {
                        this.f2198e.setBounds(this.f2197d.getLeft(), this.f2197d.getTop(), this.f2197d.getRight(), this.f2197d.getBottom());
                    }
                }
                z12 = true;
            }
            this.f2202i = z13;
            if (!z13 || (drawable = this.f2199f) == null) {
                z11 = z12;
            } else {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z11) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int iM2248a;
        int i12;
        if (this.f2196c == null && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE && (i12 = this.f2203j) >= 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(i12, View.MeasureSpec.getSize(i11)), Integer.MIN_VALUE);
        }
        super.onMeasure(i10, i11);
        if (this.f2196c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        View view = this.f2195b;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (m2249b(this.f2196c)) {
            iM2248a = !m2249b(this.f2197d) ? m2248a(this.f2197d) : 0;
        } else {
            iM2248a = m2248a(this.f2196c);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(iM2248a + m2248a(this.f2195b), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i11) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f2198e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f2198e);
        }
        this.f2198e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f2196c;
            if (view != null) {
                this.f2198e.setBounds(view.getLeft(), this.f2196c.getTop(), this.f2196c.getRight(), this.f2196c.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f2201h ? !(this.f2198e != null || this.f2199f != null) : this.f2200g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        C0544a.m2250a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f2200g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f2200g);
        }
        this.f2200g = drawable;
        boolean z10 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f2201h && (drawable2 = this.f2200g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f2201h ? !(this.f2198e != null || this.f2199f != null) : this.f2200g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        C0544a.m2250a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f2199f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f2199f);
        }
        this.f2199f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f2202i && (drawable2 = this.f2199f) != null) {
                drawable2.setBounds(this.f2195b.getLeft(), this.f2195b.getTop(), this.f2195b.getRight(), this.f2195b.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f2201h ? !(this.f2198e != null || this.f2199f != null) : this.f2200g == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        C0544a.m2250a(this);
    }

    public void setTabContainer(C0632p0 c0632p0) {
        View view = this.f2195b;
        if (view != null) {
            removeView(view);
        }
        this.f2195b = c0632p0;
        if (c0632p0 != null) {
            addView(c0632p0);
            ViewGroup.LayoutParams layoutParams = c0632p0.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            c0632p0.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z10) {
        this.f2194a = z10;
        setDescendantFocusability(z10 ? 393216 : RouteGuideParams.EnlargeMapHideType.HIDE_FRONT);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f2198e;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
        Drawable drawable2 = this.f2199f;
        if (drawable2 != null) {
            drawable2.setVisible(z10, false);
        }
        Drawable drawable3 = this.f2200g;
        if (drawable3 != null) {
            drawable3.setVisible(z10, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i10) {
        if (i10 != 0) {
            return super.startActionModeForChild(view, callback, i10);
        }
        return null;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        if (drawable == this.f2198e && !this.f2201h) {
            return true;
        }
        if (drawable == this.f2199f && this.f2202i) {
            return true;
        }
        return (drawable == this.f2200g && this.f2201h) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }
}
