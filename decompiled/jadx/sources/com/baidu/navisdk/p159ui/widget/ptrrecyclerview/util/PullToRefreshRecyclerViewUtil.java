package com.baidu.navisdk.p159ui.widget.ptrrecyclerview.util;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public class PullToRefreshRecyclerViewUtil {
    public int findFirstCompletelyVisibleItemPosition(RecyclerView.AbstractC1134p abstractC1134p) {
        if (abstractC1134p == null) {
            return -1;
        }
        if (abstractC1134p instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) abstractC1134p).findFirstCompletelyVisibleItemPosition();
        }
        if (abstractC1134p instanceof GridLayoutManager) {
            return ((GridLayoutManager) abstractC1134p).findFirstCompletelyVisibleItemPosition();
        }
        return -1;
    }

    public int findFirstVisibleItemPosition(RecyclerView.AbstractC1134p abstractC1134p) {
        if (abstractC1134p == null) {
            return -1;
        }
        if (abstractC1134p instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) abstractC1134p).findFirstVisibleItemPosition();
        }
        if (abstractC1134p instanceof GridLayoutManager) {
            return ((GridLayoutManager) abstractC1134p).findFirstVisibleItemPosition();
        }
        return -1;
    }

    public int findLastVisibleItemPosition(RecyclerView.AbstractC1134p abstractC1134p) {
        if (abstractC1134p == null) {
            return -1;
        }
        if (abstractC1134p instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) abstractC1134p).findLastVisibleItemPosition();
        }
        if (abstractC1134p instanceof GridLayoutManager) {
            return ((GridLayoutManager) abstractC1134p).findLastVisibleItemPosition();
        }
        return -1;
    }
}
