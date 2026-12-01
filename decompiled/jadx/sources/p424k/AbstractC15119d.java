package p424k;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.C0535d;
import androidx.appcompat.view.menu.C0536e;
import androidx.appcompat.view.menu.C0538g;
import androidx.appcompat.view.menu.InterfaceC0540i;

/* JADX INFO: renamed from: k.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC15119d implements InterfaceC15121f, InterfaceC0540i, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a */
    public Rect f81793a;

    /* JADX INFO: renamed from: A */
    public static C0535d m78193A(ListAdapter listAdapter) {
        return listAdapter instanceof HeaderViewListAdapter ? (C0535d) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (C0535d) listAdapter;
    }

    /* JADX INFO: renamed from: q */
    public static int m78194q(ListAdapter listAdapter, ViewGroup viewGroup, Context context, int i10) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int i11 = 0;
        int i12 = 0;
        View view = null;
        for (int i13 = 0; i13 < count; i13++) {
            int itemViewType = listAdapter.getItemViewType(i13);
            if (itemViewType != i12) {
                view = null;
                i12 = itemViewType;
            }
            if (viewGroup == null) {
                viewGroup = new FrameLayout(context);
            }
            view = listAdapter.getView(i13, view, viewGroup);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i10) {
                return i10;
            }
            if (measuredWidth > i11) {
                i11 = measuredWidth;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m78195z(C0536e c0536e) {
        int size = c0536e.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = c0536e.getItem(i10);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: d */
    public boolean mo2093d(C0536e c0536e, C0538g c0538g) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    public int getId() {
        return 0;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: k */
    public boolean mo2097k(C0536e c0536e, C0538g c0538g) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0540i
    /* JADX INFO: renamed from: l */
    public void mo2098l(Context context, C0536e c0536e) {
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo2118m(C0536e c0536e);

    /* JADX INFO: renamed from: n */
    public boolean mo2119n() {
        return true;
    }

    /* JADX INFO: renamed from: o */
    public Rect m78196o() {
        return this.f81793a;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        m78193A(listAdapter).f2087a.m2157P((MenuItem) listAdapter.getItem(i10), this, mo2119n() ? 0 : 4);
    }

    /* JADX INFO: renamed from: r */
    public abstract void mo2121r(View view);

    /* JADX INFO: renamed from: s */
    public void m78197s(Rect rect) {
        this.f81793a = rect;
    }

    /* JADX INFO: renamed from: t */
    public abstract void mo2122t(boolean z10);

    /* JADX INFO: renamed from: u */
    public abstract void mo2123u(int i10);

    /* JADX INFO: renamed from: v */
    public abstract void mo2124v(int i10);

    /* JADX INFO: renamed from: w */
    public abstract void mo2125w(PopupWindow.OnDismissListener onDismissListener);

    /* JADX INFO: renamed from: x */
    public abstract void mo2126x(boolean z10);

    /* JADX INFO: renamed from: y */
    public abstract void mo2127y(int i10);
}
