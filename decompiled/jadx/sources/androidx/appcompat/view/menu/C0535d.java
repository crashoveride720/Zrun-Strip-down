package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.d */
/* JADX INFO: loaded from: classes.dex */
public class C0535d extends BaseAdapter {

    /* JADX INFO: renamed from: a */
    public C0536e f2087a;

    /* JADX INFO: renamed from: b */
    public int f2088b = -1;

    /* JADX INFO: renamed from: c */
    public boolean f2089c;

    /* JADX INFO: renamed from: d */
    public final boolean f2090d;

    /* JADX INFO: renamed from: e */
    public final LayoutInflater f2091e;

    /* JADX INFO: renamed from: f */
    public final int f2092f;

    public C0535d(C0536e c0536e, LayoutInflater layoutInflater, boolean z10, int i10) {
        this.f2090d = z10;
        this.f2091e = layoutInflater;
        this.f2087a = c0536e;
        this.f2092f = i10;
        m2137a();
    }

    /* JADX INFO: renamed from: a */
    public void m2137a() {
        C0538g c0538gM2199x = this.f2087a.m2199x();
        if (c0538gM2199x != null) {
            ArrayList<C0538g> arrayListM2144B = this.f2087a.m2144B();
            int size = arrayListM2144B.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (arrayListM2144B.get(i10) == c0538gM2199x) {
                    this.f2088b = i10;
                    return;
                }
            }
        }
        this.f2088b = -1;
    }

    /* JADX INFO: renamed from: b */
    public C0536e m2138b() {
        return this.f2087a;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C0538g getItem(int i10) {
        boolean z10 = this.f2090d;
        C0536e c0536e = this.f2087a;
        ArrayList<C0538g> arrayListM2144B = z10 ? c0536e.m2144B() : c0536e.m2148G();
        int i11 = this.f2088b;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return arrayListM2144B.get(i10);
    }

    /* JADX INFO: renamed from: d */
    public void m2140d(boolean z10) {
        this.f2089c = z10;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        boolean z10 = this.f2090d;
        C0536e c0536e = this.f2087a;
        ArrayList<C0538g> arrayListM2144B = z10 ? c0536e.m2144B() : c0536e.m2148G();
        return this.f2088b < 0 ? arrayListM2144B.size() : arrayListM2144B.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f2091e.inflate(this.f2092f, viewGroup, false);
        }
        int groupId = getItem(i10).getGroupId();
        int i11 = i10 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f2087a.mo2150I() && groupId != (i11 >= 0 ? getItem(i11).getGroupId() : groupId));
        InterfaceC0541j.a aVar = (InterfaceC0541j.a) view;
        if (this.f2089c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.mo2075d(getItem(i10), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        m2137a();
        super.notifyDataSetChanged();
    }
}
