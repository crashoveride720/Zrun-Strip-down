package com.baidu.navisdk.ugc.eventdetails.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public class DetailLinearLayoutManager extends LinearLayoutManager {
    public DetailLinearLayoutManager(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onLayoutChildren(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        try {
            super.onLayoutChildren(c1141w, c1116a0);
        } catch (IndexOutOfBoundsException e10) {
            e10.printStackTrace();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int scrollVerticallyBy(int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        try {
            return super.scrollVerticallyBy(i10, c1141w, c1116a0);
        } catch (Exception e10) {
            e10.printStackTrace();
            return 0;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public boolean supportsPredictiveItemAnimations() {
        return false;
    }

    public DetailLinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }
}
