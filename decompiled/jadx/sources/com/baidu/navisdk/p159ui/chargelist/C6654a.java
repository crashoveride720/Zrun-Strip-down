package com.baidu.navisdk.p159ui.chargelist;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.baidumaps.common.util.ScreenUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6654a extends RecyclerView.AbstractC1133o {
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1133o
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0) {
        if (((LinearLayoutManager) recyclerView.getLayoutManager()).getOrientation() == 0) {
            rect.set(ScreenUtils.dip2px(4), 0, 0, 0);
        } else {
            super.getItemOffsets(rect, view, recyclerView, c1116a0);
        }
    }
}
