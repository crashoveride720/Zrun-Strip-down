package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.widget.C0646w0;

/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements C0536e.b, InterfaceC0541j, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: c */
    public static final int[] f2008c = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: a */
    public C0536e f2009a;

    /* JADX INFO: renamed from: b */
    public int f2010b;

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C0646w0 c0646w0M2775v = C0646w0.m2775v(context, attributeSet, f2008c, i10, 0);
        if (c0646w0M2775v.m2794s(0)) {
            setBackgroundDrawable(c0646w0M2775v.m2782g(0));
        }
        if (c0646w0M2775v.m2794s(1)) {
            setDivider(c0646w0M2775v.m2782g(1));
        }
        c0646w0M2775v.m2796x();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0541j
    /* JADX INFO: renamed from: a */
    public void mo2082a(C0536e c0536e) {
        this.f2009a = c0536e;
    }

    @Override // androidx.appcompat.view.menu.C0536e.b
    /* JADX INFO: renamed from: b */
    public boolean mo2083b(C0538g c0538g) {
        return this.f2009a.m2156O(c0538g, 0);
    }

    public int getWindowAnimations() {
        return this.f2010b;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        mo2083b((C0538g) getAdapter().getItem(i10));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }
}
