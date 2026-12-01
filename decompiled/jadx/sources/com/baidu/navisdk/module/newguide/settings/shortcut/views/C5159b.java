package com.baidu.navisdk.module.newguide.settings.shortcut.views;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.newguide.settings.drag.C5139a;
import com.baidu.navisdk.module.newguide.settings.shortcut.beans.C5155a;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.shortcut.views.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5159b extends RecyclerView.AbstractC1126h<a> implements C5139a.a {

    /* JADX INFO: renamed from: a */
    private ArrayList<C5155a> f24938a;

    /* JADX INFO: renamed from: b */
    private boolean f24939b;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.shortcut.views.b$a */
    public static class a extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: a */
        private RGShortcutFunImgTipCell f24940a;

        public a(RGShortcutFunImgTipCell rGShortcutFunImgTipCell) {
            super(rGShortcutFunImgTipCell);
            this.f24940a = rGShortcutFunImgTipCell;
        }

        /* JADX INFO: renamed from: a */
        public void m24081a(C5155a c5155a, boolean z10) {
            RGShortcutFunImgTipCell rGShortcutFunImgTipCell = this.f24940a;
            if (c5155a == null) {
                rGShortcutFunImgTipCell.setTextContent("待添加");
                this.f24940a.m24067a(C4662R.drawable.nsdk_ic_shortcut_placehold);
                this.f24940a.setTag(0);
                z10 = false;
            } else {
                rGShortcutFunImgTipCell.setTextContent(c5155a.f24890b);
                this.f24940a.m24067a(c5155a.f24891c);
                this.itemView.setTag(Integer.valueOf(c5155a.f24889a));
            }
            RGShortcutFunImgTipCell rGShortcutFunImgTipCell2 = this.f24940a;
            if (z10) {
                rGShortcutFunImgTipCell2.setTipVisibility(0);
                this.f24940a.setTipView(C4662R.drawable.nsdk_ic_shortcut_del);
            } else {
                rGShortcutFunImgTipCell2.setTipVisibility(4);
                this.f24940a.setTipView(0);
            }
        }
    }

    public C5159b(ArrayList<C5155a> arrayList, boolean z10) {
        this.f24938a = arrayList;
        this.f24939b = z10;
    }

    /* JADX INFO: renamed from: d */
    private C5155a m24077d(int i10) {
        ArrayList<C5155a> arrayList = this.f24938a;
        if (arrayList == null || arrayList.isEmpty() || i10 >= this.f24938a.size()) {
            return null;
        }
        return this.f24938a.get(i10);
    }

    @Override // com.baidu.navisdk.module.newguide.settings.drag.C5139a.a
    /* JADX INFO: renamed from: a */
    public void mo23940a(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGShortcutCustomAdapter", "onMove fromPosition:" + i10 + ", toPosition:" + i11);
        }
        ArrayList<C5155a> arrayList = this.f24938a;
        int size = arrayList != null ? arrayList.size() : 0;
        if (i10 < 0 || i10 >= size || i11 < 0 || i11 >= size) {
            return;
        }
        if (i10 < i11) {
            int i12 = i10;
            while (i12 < i11) {
                int i13 = i12 + 1;
                Collections.swap(this.f24938a, i12, i13);
                i12 = i13;
            }
        } else {
            for (int i14 = i10; i14 > i11; i14--) {
                Collections.swap(this.f24938a, i14, i14 - 1);
            }
        }
        notifyItemMoved(i10, i11);
    }

    @Override // com.baidu.navisdk.module.newguide.settings.drag.C5139a.a
    /* JADX INFO: renamed from: b */
    public void mo23942b(int i10) {
    }

    @Override // com.baidu.navisdk.module.newguide.settings.drag.C5139a.a
    /* JADX INFO: renamed from: c */
    public boolean mo23943c(int i10) {
        ArrayList<C5155a> arrayList = this.f24938a;
        return i10 >= (arrayList != null ? arrayList.size() : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        return 11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemViewType(int i10) {
        ArrayList<C5155a> arrayList = this.f24938a;
        return i10 >= (arrayList != null ? arrayList.size() : 0) ? 2 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public a onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new a((RGShortcutFunImgTipCell) LayoutInflater.from(viewGroup.getContext()).inflate(C4662R.layout.nsdk_layout_rg_shortcut_func_imgtip_cell, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i10) {
        aVar.m24081a(m24077d(i10), this.f24939b);
    }

    @Override // com.baidu.navisdk.module.newguide.settings.drag.C5139a.a
    /* JADX INFO: renamed from: a */
    public boolean mo23941a(int i10) {
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m24079a(ArrayList<C5155a> arrayList) {
        this.f24938a = arrayList;
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: a */
    public void m24080a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGShortcutCustomAdapter", "changeEditState new:" + z10 + ", old:" + this.f24939b);
        }
        if (z10 == this.f24939b) {
            return;
        }
        this.f24939b = z10;
        notifyDataSetChanged();
    }
}
