package androidx.fragment.app;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.core.view.C0758b2;
import androidx.core.view.C0762c1;
import androidx.fragment.R$styleable;
import androidx.lifecycle.C1061w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import p571q6.C17605g;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentContainerView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final List<View> f4141a;

    /* JADX INFO: renamed from: b */
    public final List<View> f4142b;

    /* JADX INFO: renamed from: c */
    public View.OnApplyWindowInsetsListener f4143c;

    /* JADX INFO: renamed from: d */
    public boolean f4144d;

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentContainerView$a */
    public static final class C0939a {

        /* JADX INFO: renamed from: a */
        public static final C0939a f4145a = new C0939a();

        /* JADX INFO: renamed from: a */
        public final WindowInsets m4774a(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener, View view, WindowInsets windowInsets) {
            onApplyWindowInsetsListener.getClass();
            view.getClass();
            windowInsets.getClass();
            WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            windowInsetsOnApplyWindowInsets.getClass();
            return windowInsetsOnApplyWindowInsets;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet, FragmentManager fragmentManager) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        fragmentManager.getClass();
        this.f4141a = new ArrayList();
        this.f4142b = new ArrayList();
        this.f4144d = true;
        String classAttribute = attributeSet.getClassAttribute();
        int[] iArr = R$styleable.FragmentContainerView;
        iArr.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(R$styleable.FragmentContainerView_android_name) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.FragmentContainerView_android_tag);
        typedArrayObtainStyledAttributes.recycle();
        int id2 = getId();
        Fragment fragmentM4859j0 = fragmentManager.m4859j0(id2);
        if (classAttribute != null && fragmentM4859j0 == null) {
            if (id2 == -1) {
                C1061w.m5370a("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : "");
                throw null;
            }
            Fragment fragmentMo4914a = fragmentManager.m4895w0().mo4914a(context.getClassLoader(), classAttribute);
            fragmentMo4914a.getClass();
            fragmentMo4914a.mFragmentId = id2;
            fragmentMo4914a.mContainerId = id2;
            fragmentMo4914a.mTag = string;
            fragmentMo4914a.mFragmentManager = fragmentManager;
            fragmentMo4914a.mHost = fragmentManager.m4901y0();
            fragmentMo4914a.onInflate(context, attributeSet, (Bundle) null);
            fragmentManager.m4873p().m5123u(true).m5115d(this, fragmentMo4914a, string).mo4966k();
        }
        fragmentManager.m4837Y0(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m4773a(View view) {
        if (this.f4142b.contains(view)) {
            this.f4141a.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        if (FragmentManager.m4775F0(view) != null) {
            super.addView(view, i10, layoutParams);
        } else {
            C17605g.m86006a("Views added to a FragmentContainerView must be associated with a Fragment. View ", view, " is not associated with a Fragment.");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        C0758b2 c0758b2M3991a0;
        windowInsets.getClass();
        C0758b2 c0758b2M3859x = C0758b2.m3859x(windowInsets);
        c0758b2M3859x.getClass();
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f4143c;
        if (onApplyWindowInsetsListener != null) {
            C0939a c0939a = C0939a.f4145a;
            onApplyWindowInsetsListener.getClass();
            c0758b2M3991a0 = C0758b2.m3859x(c0939a.m4774a(onApplyWindowInsetsListener, this, windowInsets));
        } else {
            c0758b2M3991a0 = C0762c1.m3991a0(this, c0758b2M3859x);
        }
        c0758b2M3991a0.getClass();
        if (!c0758b2M3991a0.m3875p()) {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                C0762c1.m4004h(getChildAt(i10), c0758b2M3991a0);
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        if (this.f4144d) {
            Iterator<T> it = this.f4141a.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        canvas.getClass();
        view.getClass();
        if (this.f4144d && !this.f4141a.isEmpty() && this.f4141a.contains(view)) {
            return false;
        }
        return super.drawChild(canvas, view, j10);
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(View view) {
        view.getClass();
        this.f4142b.remove(view);
        if (this.f4141a.remove(view)) {
            this.f4144d = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends Fragment> F getFragment() {
        return (F) FragmentManager.m4786m0(this).m4859j0(getId());
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        windowInsets.getClass();
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                childAt.getClass();
                m4773a(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        view.getClass();
        m4773a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i10) {
        View childAt = getChildAt(i10);
        childAt.getClass();
        m4773a(childAt);
        super.removeViewAt(i10);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        view.getClass();
        m4773a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i10, int i11) {
        int i12 = i10 + i11;
        for (int i13 = i10; i13 < i12; i13++) {
            View childAt = getChildAt(i13);
            childAt.getClass();
            m4773a(childAt);
        }
        super.removeViews(i10, i11);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i10, int i11) {
        int i12 = i10 + i11;
        for (int i13 = i10; i13 < i12; i13++) {
            View childAt = getChildAt(i13);
            childAt.getClass();
            m4773a(childAt);
        }
        super.removeViewsInLayout(i10, i11);
    }

    public final void setDrawDisappearingViewsLast(boolean z10) {
        this.f4144d = z10;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        onApplyWindowInsetsListener.getClass();
        this.f4143c = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public void startViewTransition(View view) {
        view.getClass();
        if (view.getParent() == this) {
            this.f4142b.add(view);
        }
        super.startViewTransition(view);
    }

    public /* synthetic */ FragmentContainerView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet, int i10) {
        String str;
        super(context, attributeSet, i10);
        context.getClass();
        this.f4141a = new ArrayList();
        this.f4142b = new ArrayList();
        this.f4144d = true;
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            int[] iArr = R$styleable.FragmentContainerView;
            iArr.getClass();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
            if (classAttribute == null) {
                classAttribute = typedArrayObtainStyledAttributes.getString(R$styleable.FragmentContainerView_android_name);
                str = "android:name";
            } else {
                str = "class";
            }
            typedArrayObtainStyledAttributes.recycle();
            if (classAttribute == null || isInEditMode()) {
                return;
            }
            throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + str + "=\"" + classAttribute + '\"');
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }
}
