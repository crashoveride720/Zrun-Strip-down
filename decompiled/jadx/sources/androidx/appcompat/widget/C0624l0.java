package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.Transition;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.C0535d;
import androidx.appcompat.view.menu.C0536e;
import androidx.appcompat.view.menu.C0538g;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: androidx.appcompat.widget.l0 */
/* JADX INFO: loaded from: classes.dex */
public class C0624l0 extends C0620j0 implements InterfaceC0622k0 {

    /* JADX INFO: renamed from: J */
    public static Method f2646J;

    /* JADX INFO: renamed from: I */
    public InterfaceC0622k0 f2647I;

    /* JADX INFO: renamed from: androidx.appcompat.widget.l0$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m2663a(PopupWindow popupWindow, Transition transition) {
            popupWindow.setEnterTransition(transition);
        }

        /* JADX INFO: renamed from: b */
        public static void m2664b(PopupWindow popupWindow, Transition transition) {
            popupWindow.setExitTransition(transition);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.l0$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static void m2665a(PopupWindow popupWindow, boolean z10) {
            popupWindow.setTouchModal(z10);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.l0$c */
    public static class c extends C0614g0 {

        /* JADX INFO: renamed from: n */
        public final int f2648n;

        /* JADX INFO: renamed from: o */
        public final int f2649o;

        /* JADX INFO: renamed from: p */
        public InterfaceC0622k0 f2650p;

        /* JADX INFO: renamed from: q */
        public MenuItem f2651q;

        public c(Context context, boolean z10) {
            super(context, z10);
            if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                this.f2648n = 21;
                this.f2649o = 22;
            } else {
                this.f2648n = 22;
                this.f2649o = 21;
            }
        }

        @Override // androidx.appcompat.widget.C0614g0
        /* JADX INFO: renamed from: d */
        public /* bridge */ /* synthetic */ int mo2551d(int i10, int i11, int i12, int i13, int i14) {
            return super.mo2551d(i10, i11, i12, i13, i14);
        }

        @Override // androidx.appcompat.widget.C0614g0
        /* JADX INFO: renamed from: e */
        public /* bridge */ /* synthetic */ boolean mo2552e(MotionEvent motionEvent, int i10) {
            return super.mo2552e(motionEvent, i10);
        }

        @Override // androidx.appcompat.widget.C0614g0, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // androidx.appcompat.widget.C0614g0, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // androidx.appcompat.widget.C0614g0, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // androidx.appcompat.widget.C0614g0, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // androidx.appcompat.widget.C0614g0, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            C0535d c0535d;
            int headersCount;
            int iPointToPosition;
            int i10;
            if (this.f2650p != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    c0535d = (C0535d) headerViewListAdapter.getWrappedAdapter();
                } else {
                    c0535d = (C0535d) adapter;
                    headersCount = 0;
                }
                C0538g item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i10 = iPointToPosition - headersCount) < 0 || i10 >= c0535d.getCount()) ? null : c0535d.getItem(i10);
                MenuItem menuItem = this.f2651q;
                if (menuItem != item) {
                    C0536e c0536eM2138b = c0535d.m2138b();
                    if (menuItem != null) {
                        this.f2650p.mo2129o(c0536eM2138b, menuItem);
                    }
                    this.f2651q = item;
                    if (item != null) {
                        this.f2650p.mo2128e(c0536eM2138b, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i10, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i10 == this.f2648n) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i10 != this.f2649o) {
                return super.onKeyDown(i10, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            (adapter instanceof HeaderViewListAdapter ? (C0535d) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (C0535d) adapter).m2138b().m2176e(false);
            return true;
        }

        @Override // androidx.appcompat.widget.C0614g0, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        public void setHoverListener(InterfaceC0622k0 interfaceC0622k0) {
            this.f2650p = interfaceC0622k0;
        }

        @Override // androidx.appcompat.widget.C0614g0, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f2646J = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public C0624l0(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }

    /* JADX INFO: renamed from: S */
    public void m2659S(Object obj) {
        a.m2663a(this.f2608F, (Transition) obj);
    }

    /* JADX INFO: renamed from: T */
    public void m2660T(Object obj) {
        a.m2664b(this.f2608F, (Transition) obj);
    }

    /* JADX INFO: renamed from: U */
    public void m2661U(InterfaceC0622k0 interfaceC0622k0) {
        this.f2647I = interfaceC0622k0;
    }

    /* JADX INFO: renamed from: V */
    public void m2662V(boolean z10) {
        if (Build.VERSION.SDK_INT > 28) {
            b.m2665a(this.f2608F, z10);
            return;
        }
        Method method = f2646J;
        if (method != null) {
            try {
                method.invoke(this.f2608F, Boolean.valueOf(z10));
            } catch (Exception unused) {
                Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
            }
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0622k0
    /* JADX INFO: renamed from: e */
    public void mo2128e(C0536e c0536e, MenuItem menuItem) {
        InterfaceC0622k0 interfaceC0622k0 = this.f2647I;
        if (interfaceC0622k0 != null) {
            interfaceC0622k0.mo2128e(c0536e, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC0622k0
    /* JADX INFO: renamed from: o */
    public void mo2129o(C0536e c0536e, MenuItem menuItem) {
        InterfaceC0622k0 interfaceC0622k0 = this.f2647I;
        if (interfaceC0622k0 != null) {
            interfaceC0622k0.mo2129o(c0536e, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.C0620j0
    /* JADX INFO: renamed from: s */
    public C0614g0 mo2638s(Context context, boolean z10) {
        c cVar = new c(context, z10);
        cVar.setHoverListener(this);
        return cVar;
    }
}
