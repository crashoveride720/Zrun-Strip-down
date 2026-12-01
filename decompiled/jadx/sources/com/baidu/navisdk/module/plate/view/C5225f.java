package com.baidu.navisdk.module.plate.view;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.ui.widget.recyclerview.util.RecyclerViewMetrics;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.module.plate.view.f */
/* JADX INFO: loaded from: classes2.dex */
public class C5225f extends RecyclerView.AbstractC1133o {

    /* JADX INFO: renamed from: a */
    private HashMap<String, Integer> f25491a;

    /* JADX INFO: renamed from: b */
    private boolean f25492b;

    public C5225f(HashMap map, boolean z10) {
        this.f25491a = map;
        this.f25492b = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1133o
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0) {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        recyclerView.getChildAdapterPosition(view);
        if (this.f25492b) {
            if (this.f25491a.get("left_space") != null) {
                rect.left = this.f25491a.get("left_space").intValue();
            }
            if (this.f25491a.get("right_space") != null) {
                rect.right = this.f25491a.get("right_space").intValue();
            }
            if (this.f25491a.get("bottom_space") != null) {
                rect.bottom = this.f25491a.get("bottom_space").intValue();
            }
            if (this.f25491a.get("top_space") != null) {
                rect.top = this.f25491a.get("top_space").intValue();
                return;
            }
            return;
        }
        if (linearLayoutManager.getOrientation() == 0) {
            if (recyclerView.getChildAdapterPosition(view) == 0) {
                rect.left = RecyclerViewMetrics.dp2px(12.0d);
                rect.right = RecyclerViewMetrics.dp2px(-3.0d);
            } else if (recyclerView.getChildAdapterPosition(view) == linearLayoutManager.getItemCount() - 1) {
                rect.right = RecyclerViewMetrics.dp2px(12.0d);
            } else {
                rect.right = RecyclerViewMetrics.dp2px(-3.0d);
            }
        }
        if (linearLayoutManager.getOrientation() == 1) {
            if (recyclerView.getChildAdapterPosition(view) == 0) {
                rect.top = 0;
            }
            if (recyclerView.getChildAdapterPosition(view) == linearLayoutManager.getItemCount() - 1) {
                rect.bottom = 0;
            }
        }
    }
}
