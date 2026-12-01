package com.baidu.navisdk.module.newguide.settings.shortcut.views;

import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.newguide.settings.shortcut.beans.C5155a;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.shortcut.views.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5158a extends RecyclerView.AbstractC1126h<a> {

    /* JADX INFO: renamed from: a */
    private SparseArray<C5155a> f24935a;

    /* JADX INFO: renamed from: b */
    private boolean f24936b;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.shortcut.views.a$a */
    public static class a extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: a */
        private RGShortcutFunCellView f24937a;

        public a(RGShortcutFunCellView rGShortcutFunCellView) {
            super(rGShortcutFunCellView);
            this.f24937a = rGShortcutFunCellView;
        }

        /* JADX INFO: renamed from: a */
        public void m24076a(C5155a c5155a, boolean z10) {
            if (c5155a == null) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38116c("RGAllShortcutAdapter", "update data == null");
                    return;
                }
                return;
            }
            this.f24937a.setTextContent(c5155a.f24890b);
            this.f24937a.m24067a(c5155a.f24891c);
            this.itemView.setTag(Integer.valueOf(c5155a.f24889a));
            RGShortcutFunCellView rGShortcutFunCellView = this.f24937a;
            if (!z10) {
                rGShortcutFunCellView.setTipVisibility(4);
                return;
            }
            rGShortcutFunCellView.setTipVisibility(0);
            boolean z11 = c5155a.f24895g;
            RGShortcutFunCellView rGShortcutFunCellView2 = this.f24937a;
            if (z11) {
                rGShortcutFunCellView2.setTipView(C4662R.drawable.nsdk_ic_shortcut_added);
            } else {
                rGShortcutFunCellView2.setTipView(C4662R.drawable.nsdk_ic_shortcut_add);
            }
        }
    }

    public C5158a(SparseArray<C5155a> sparseArray, boolean z10) {
        this.f24935a = sparseArray;
        this.f24936b = z10;
    }

    /* JADX INFO: renamed from: b */
    private C5155a m24071b(int i10) {
        SparseArray<C5155a> sparseArray = this.f24935a;
        if (sparseArray == null || sparseArray.size() == 0 || i10 >= this.f24935a.size()) {
            return null;
        }
        return this.f24935a.valueAt(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m24073a(C5155a c5155a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGAllShortcutAdapter", "changeShortcut: " + c5155a);
        }
        if (c5155a == null) {
            return;
        }
        int iM24070a = m24070a(c5155a.f24889a);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGAllShortcutAdapter", "changeShortcut position: " + iM24070a);
        }
        if (iM24070a >= 0) {
            notifyItemChanged(iM24070a);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        SparseArray<C5155a> sparseArray = this.f24935a;
        if (sparseArray != null) {
            return sparseArray.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public a onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new a((RGShortcutFunCellView) LayoutInflater.from(viewGroup.getContext()).inflate(C4662R.layout.nsdk_layout_rg_shortcut_all_func_cell, viewGroup, false));
    }

    /* JADX INFO: renamed from: a */
    private int m24070a(int i10) {
        SparseArray<C5155a> sparseArray = this.f24935a;
        if (sparseArray == null || sparseArray.size() == 0) {
            return -1;
        }
        return this.f24935a.indexOfKey(i10);
    }

    /* JADX INFO: renamed from: a */
    public void m24072a(SparseArray<C5155a> sparseArray, boolean z10) {
        this.f24936b = z10;
        this.f24935a = sparseArray;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i10) {
        aVar.m24076a(m24071b(i10), this.f24936b);
    }

    /* JADX INFO: renamed from: a */
    public void m24075a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGAllShortcutAdapter", "changeEditState new:" + z10 + ", old:" + this.f24936b);
        }
        if (z10 == this.f24936b) {
            return;
        }
        this.f24936b = z10;
        notifyDataSetChanged();
    }
}
