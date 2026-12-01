package com.baidu.navisdk.pronavi.p154ui.multiRoute;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.data.C5442d;
import com.baidu.navisdk.pronavi.util.C6378a;
import java.util.ArrayList;
import java.util.Iterator;
import no.InterfaceC16571p;
import p739xn.C20221e0;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.multiRoute.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6230b extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private ArrayList<C6229a> f28989a;

    /* JADX INFO: renamed from: b */
    private ArrayList<View> f28990b;

    /* JADX INFO: renamed from: c */
    private InterfaceC16571p<? super Integer, ? super C5442d, C20221e0> f28991c;

    /* JADX INFO: renamed from: d */
    private boolean f28992d;

    /* JADX INFO: renamed from: e */
    private int f28993e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6230b(Context context) {
        super(context);
        context.getClass();
        this.f28989a = new ArrayList<>();
        this.f28990b = new ArrayList<>();
        setOrientation(0);
    }

    /* JADX INFO: renamed from: a */
    private final void m30448a(final int i10, final C5442d c5442d, int i11, boolean z10) {
        C6229a c6229a;
        if (this.f28989a.size() > i10) {
            c6229a = this.f28989a.get(i10);
        } else {
            Context context = getContext();
            context.getClass();
            c6229a = new C6229a(context);
            this.f28989a.add(c6229a);
        }
        c6229a.getClass();
        ViewGroup.LayoutParams layoutParams = c6229a.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            layoutParams2 = new LinearLayout.LayoutParams(0, -1);
            layoutParams2.weight = 1.0f;
        }
        layoutParams2.leftMargin = i11;
        layoutParams2.rightMargin = C7080b.m37804d(C4662R.dimen.navi_dimens_5dp);
        c6229a.m30445a(c5442d, this.f28992d);
        c6229a.setSelected(z10);
        c6229a.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.multiRoute.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C6230b.m30449a(this.f29000a, i10, c5442d, view);
            }
        });
        addView(c6229a, layoutParams2);
    }

    /* JADX INFO: renamed from: b */
    private final void m30452b(ArrayList<C5442d> arrayList, int i10) {
        int i11;
        removeAllViews();
        if (arrayList != null) {
            int size = arrayList.size();
            int i12 = this.f28993e;
            if (size >= 3) {
                i11 = (i12 == 2 && C6378a.f29433a.m31110k()) ? C4662R.dimen.nsdk_rg_icar_multi_route_tab_item_margin_left : C4662R.dimen.navi_dimens_15dp;
            } else {
                i11 = (i12 == 2 && C6378a.f29433a.m31110k()) ? C4662R.dimen.nsdk_rg_icar_multi_route_tab_item_margin_left : C4662R.dimen.navi_dimens_15dp;
            }
            int iM37804d = C7080b.m37804d(i11);
            Iterator<C5442d> it = arrayList.iterator();
            int i13 = 0;
            while (it.hasNext()) {
                int i14 = i13 + 1;
                m30448a(i13, it.next(), iM37804d, i10 == i13);
                if (i13 < arrayList.size() - 1) {
                    m30450b(i13);
                }
                i13 = i14;
            }
        }
    }

    private final void setDivideColor(View view) {
        C7080b.m37787a(view, C4662R.color.bnav_multi_route_3tab_item_divide_color);
    }

    public final int getMCurOrientation() {
        return this.f28993e;
    }

    public final void setMCurOrientation(int i10) {
        this.f28993e = i10;
    }

    public final void setTabItemSelectChangeListener(InterfaceC16571p<? super Integer, ? super C5442d, C20221e0> interfaceC16571p) {
        interfaceC16571p.getClass();
        this.f28991c = interfaceC16571p;
    }

    /* JADX INFO: renamed from: a */
    public final void m30455a(ArrayList<C5442d> arrayList, int i10) {
        this.f28992d = (arrayList != null ? arrayList.size() : 0) > 1;
        m30452b(arrayList, i10);
    }

    /* JADX INFO: renamed from: b */
    private final void m30450b(int i10) {
        View view;
        if (i10 < this.f28990b.size()) {
            view = this.f28990b.get(i10);
        } else {
            view = new View(getContext());
            this.f28990b.add(view);
        }
        view.getClass();
        setDivideColor(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            layoutParams2 = new LinearLayout.LayoutParams(1, -1);
            int iM37805e = C7080b.m37805e(C4662R.dimen.navi_dimens_12dp);
            layoutParams2.topMargin = iM37805e;
            layoutParams2.bottomMargin = iM37805e;
        }
        addView(view, layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30449a(C6230b c6230b, int i10, C5442d c5442d, View view) {
        c6230b.getClass();
        c5442d.getClass();
        InterfaceC16571p<? super Integer, ? super C5442d, C20221e0> interfaceC16571p = c6230b.f28991c;
        if (interfaceC16571p != null) {
            interfaceC16571p.invoke(Integer.valueOf(i10), c5442d);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30456a(boolean z10) {
        Iterator<T> it = this.f28989a.iterator();
        while (it.hasNext()) {
            ((C6229a) it.next()).m30446a(z10);
        }
        Iterator<T> it2 = this.f28990b.iterator();
        while (it2.hasNext()) {
            setDivideColor((View) it2.next());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30454a(int i10) {
        this.f28993e = i10;
        Iterator<T> it = this.f28989a.iterator();
        while (it.hasNext()) {
            ((C6229a) it.next()).m30444a(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30453a() {
        ArrayList<C6229a> arrayList = this.f28989a;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList<View> arrayList2 = this.f28990b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
    }
}
