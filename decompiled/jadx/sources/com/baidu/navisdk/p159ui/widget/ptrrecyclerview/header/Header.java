package com.baidu.navisdk.p159ui.widget.ptrrecyclerview.header;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public class Header extends BaseHeader {
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1133o
    public void getItemOffsets(Rect rect, int i10, RecyclerView recyclerView) {
        if (i10 == 0) {
            rect.set(0, this.mHeaderHeight, 0, 0);
        }
    }
}
