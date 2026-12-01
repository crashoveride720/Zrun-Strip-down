package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.R$attr;
import androidx.core.view.C0792j1;
import androidx.core.widget.C0869f;
import com.artillery.ctc.uitls.MemoryConstants;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p380i.C14427a;
import p470m1.C15846a;

/* JADX INFO: renamed from: androidx.appcompat.widget.g0 */
/* JADX INFO: loaded from: classes.dex */
public class C0614g0 extends ListView {

    /* JADX INFO: renamed from: a */
    public final Rect f2548a;

    /* JADX INFO: renamed from: b */
    public int f2549b;

    /* JADX INFO: renamed from: c */
    public int f2550c;

    /* JADX INFO: renamed from: d */
    public int f2551d;

    /* JADX INFO: renamed from: e */
    public int f2552e;

    /* JADX INFO: renamed from: f */
    public int f2553f;

    /* JADX INFO: renamed from: g */
    public d f2554g;

    /* JADX INFO: renamed from: h */
    public boolean f2555h;

    /* JADX INFO: renamed from: i */
    public boolean f2556i;

    /* JADX INFO: renamed from: j */
    public boolean f2557j;

    /* JADX INFO: renamed from: k */
    public C0792j1 f2558k;

    /* JADX INFO: renamed from: l */
    public C0869f f2559l;

    /* JADX INFO: renamed from: m */
    public f f2560m;

    /* JADX INFO: renamed from: androidx.appcompat.widget.g0$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m2561a(View view, float f10, float f11) {
            view.drawableHotspotChanged(f10, f11);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.g0$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static Method f2561a;

        /* JADX INFO: renamed from: b */
        public static Method f2562b;

        /* JADX INFO: renamed from: c */
        public static Method f2563c;

        /* JADX INFO: renamed from: d */
        public static boolean f2564d;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Boolean.TYPE;
                Class cls3 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
                f2561a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                f2562b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                f2563c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                f2564d = true;
            } catch (NoSuchMethodException e10) {
                e10.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: a */
        public static boolean m2562a() {
            return f2564d;
        }

        @SuppressLint({"BanUncheckedReflection"})
        /* JADX INFO: renamed from: b */
        public static void m2563b(C0614g0 c0614g0, int i10, View view) {
            try {
                f2561a.invoke(c0614g0, Integer.valueOf(i10), view, Boolean.FALSE, -1, -1);
                f2562b.invoke(c0614g0, Integer.valueOf(i10));
                f2563c.invoke(c0614g0, Integer.valueOf(i10));
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
            } catch (InvocationTargetException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.g0$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static boolean m2564a(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        /* JADX INFO: renamed from: b */
        public static void m2565b(AbsListView absListView, boolean z10) {
            absListView.setSelectedChildViewEnabled(z10);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.g0$d */
    public static class d extends C14427a {

        /* JADX INFO: renamed from: b */
        public boolean f2565b;

        public d(Drawable drawable) {
            super(drawable);
            this.f2565b = true;
        }

        /* JADX INFO: renamed from: b */
        public void m2566b(boolean z10) {
            this.f2565b = z10;
        }

        @Override // p380i.C14427a, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f2565b) {
                super.draw(canvas);
            }
        }

        @Override // p380i.C14427a, android.graphics.drawable.Drawable
        public void setHotspot(float f10, float f11) {
            if (this.f2565b) {
                super.setHotspot(f10, f11);
            }
        }

        @Override // p380i.C14427a, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i10, int i11, int i12, int i13) {
            if (this.f2565b) {
                super.setHotspotBounds(i10, i11, i12, i13);
            }
        }

        @Override // p380i.C14427a, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f2565b) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // p380i.C14427a, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z10, boolean z11) {
            if (this.f2565b) {
                return super.setVisible(z10, z11);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.g0$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public static final Field f2566a;

        static {
            Field declaredField = null;
            try {
                declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                e10.printStackTrace();
            }
            f2566a = declaredField;
        }

        /* JADX INFO: renamed from: a */
        public static boolean m2567a(AbsListView absListView) {
            Field field = f2566a;
            if (field == null) {
                return false;
            }
            try {
                return field.getBoolean(absListView);
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
                return false;
            }
        }

        /* JADX INFO: renamed from: b */
        public static void m2568b(AbsListView absListView, boolean z10) {
            Field field = f2566a;
            if (field != null) {
                try {
                    field.set(absListView, Boolean.valueOf(z10));
                } catch (IllegalAccessException e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.g0$f */
    public class f implements Runnable {
        public f() {
        }

        /* JADX INFO: renamed from: a */
        public void m2569a() {
            C0614g0.this.post(this);
        }

        public void cancel() {
            C0614g0 c0614g0 = C0614g0.this;
            c0614g0.f2560m = null;
            c0614g0.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            C0614g0 c0614g0 = C0614g0.this;
            c0614g0.f2560m = null;
            c0614g0.drawableStateChanged();
        }
    }

    public C0614g0(Context context, boolean z10) {
        super(context, null, R$attr.dropDownListViewStyle);
        this.f2548a = new Rect();
        this.f2549b = 0;
        this.f2550c = 0;
        this.f2551d = 0;
        this.f2552e = 0;
        this.f2556i = z10;
        setCacheColorHint(0);
    }

    private void setSelectorEnabled(boolean z10) {
        d dVar = this.f2554g;
        if (dVar != null) {
            dVar.m2566b(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m2548a() {
        this.f2557j = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f2553f - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        C0792j1 c0792j1 = this.f2558k;
        if (c0792j1 != null) {
            c0792j1.m4201c();
            this.f2558k = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2549b(View view, int i10) {
        performItemClick(view, i10, getItemIdAtPosition(i10));
    }

    /* JADX INFO: renamed from: c */
    public final void m2550c(Canvas canvas) {
        Drawable selector;
        if (this.f2548a.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f2548a);
        selector.draw(canvas);
    }

    /* JADX INFO: renamed from: d */
    public int mo2551d(int i10, int i11, int i12, int i13, int i14) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        View view = null;
        while (i15 < count) {
            int itemViewType = adapter.getItemViewType(i15);
            if (itemViewType != i16) {
                view = null;
                i16 = itemViewType;
            }
            view = adapter.getView(i15, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i18 = layoutParams.height;
            view.measure(i10, i18 > 0 ? View.MeasureSpec.makeMeasureSpec(i18, MemoryConstants.f12967GB) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i15 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i13) {
                return (i14 < 0 || i15 <= i14 || i17 <= 0 || measuredHeight == i13) ? i13 : i17;
            }
            if (i14 >= 0 && i15 >= i14) {
                i17 = measuredHeight;
            }
            i15++;
        }
        return measuredHeight;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        m2550c(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        if (this.f2560m != null) {
            return;
        }
        super.drawableStateChanged();
        setSelectorEnabled(true);
        m2560m();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0065 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    /* JADX INFO: renamed from: e */
    public boolean mo2552e(MotionEvent motionEvent, int i10) {
        boolean z10;
        boolean z11;
        C0869f c0869f;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            z10 = false;
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    z10 = true;
                    z11 = false;
                } else {
                    z11 = false;
                    z10 = false;
                }
                if (z10 || z11) {
                    m2548a();
                }
                c0869f = this.f2559l;
                if (z10) {
                    if (c0869f != null) {
                        c0869f.m4353m(false);
                    }
                    return z10;
                }
                if (c0869f == null) {
                    this.f2559l = new C0869f(this);
                }
                this.f2559l.m4353m(true);
                this.f2559l.onTouch(this, motionEvent);
                return z10;
            }
            z10 = true;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i10);
        if (iFindPointerIndex < 0) {
            z11 = false;
            z10 = false;
        } else {
            int x10 = (int) motionEvent.getX(iFindPointerIndex);
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x10, y10);
            if (iPointToPosition == -1) {
                z11 = true;
            } else {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                m2556i(childAt, iPointToPosition, x10, y10);
                if (actionMasked == 1) {
                    m2549b(childAt, iPointToPosition);
                }
                z10 = true;
                z11 = false;
            }
        }
        if (z10) {
            m2548a();
        } else {
            m2548a();
        }
        c0869f = this.f2559l;
        if (z10) {
            if (c0869f != null) {
                c0869f.m4353m(false);
            }
            return z10;
        }
        if (c0869f == null) {
            this.f2559l = new C0869f(this);
        }
        this.f2559l.m4353m(true);
        this.f2559l.onTouch(this, motionEvent);
        return z10;
    }

    /* JADX INFO: renamed from: f */
    public final void m2553f(int i10, View view) {
        Rect rect = this.f2548a;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f2549b;
        rect.top -= this.f2550c;
        rect.right += this.f2551d;
        rect.bottom += this.f2552e;
        boolean zM2557j = m2557j();
        if (view.isEnabled() != zM2557j) {
            m2558k(!zM2557j);
            if (i10 != -1) {
                refreshDrawableState();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m2554g(int i10, View view) {
        Drawable selector = getSelector();
        boolean z10 = (selector == null || i10 == -1) ? false : true;
        if (z10) {
            selector.setVisible(false, false);
        }
        m2553f(i10, view);
        if (z10) {
            Rect rect = this.f2548a;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            C15846a.m81055k(selector, fExactCenterX, fExactCenterY);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m2555h(int i10, View view, float f10, float f11) {
        m2554g(i10, view);
        Drawable selector = getSelector();
        if (selector == null || i10 == -1) {
            return;
        }
        C15846a.m81055k(selector, f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f2556i || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f2556i || super.hasWindowFocus();
    }

    /* JADX INFO: renamed from: i */
    public final void m2556i(View view, int i10, float f10, float f11) {
        View childAt;
        this.f2557j = true;
        a.m2561a(this, f10, f11);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i11 = this.f2553f;
        if (i11 != -1 && (childAt = getChildAt(i11 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f2553f = i10;
        a.m2561a(view, f10 - view.getLeft(), f11 - view.getTop());
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        m2555h(i10, view, f10, f11);
        setSelectorEnabled(false);
        refreshDrawableState();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f2556i || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f2556i && this.f2555h) || super.isInTouchMode();
    }

    /* JADX INFO: renamed from: j */
    public final boolean m2557j() {
        return Build.VERSION.SDK_INT >= 33 ? c.m2564a(this) : e.m2567a(this);
    }

    /* JADX INFO: renamed from: k */
    public final void m2558k(boolean z10) {
        if (Build.VERSION.SDK_INT >= 33) {
            c.m2565b(this, z10);
        } else {
            e.m2568b(this, z10);
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m2559l() {
        return this.f2557j;
    }

    /* JADX INFO: renamed from: m */
    public final void m2560m() {
        Drawable selector = getSelector();
        if (selector != null && m2559l() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.f2560m = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f2560m == null) {
            f fVar = new f();
            this.f2560m = fVar;
            fVar.m2569a();
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (Build.VERSION.SDK_INT < 30 || !b.m2562a()) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                } else {
                    b.m2563b(this, iPointToPosition, childAt);
                }
            }
            m2560m();
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f2553f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        f fVar = this.f2560m;
        if (fVar != null) {
            fVar.cancel();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z10) {
        this.f2555h = z10;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        d dVar = drawable != null ? new d(drawable) : null;
        this.f2554g = dVar;
        super.setSelector(dVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f2549b = rect.left;
        this.f2550c = rect.top;
        this.f2551d = rect.right;
        this.f2552e = rect.bottom;
    }
}
