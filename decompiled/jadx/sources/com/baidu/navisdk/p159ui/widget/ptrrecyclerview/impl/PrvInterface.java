package com.baidu.navisdk.p159ui.widget.ptrrecyclerview.impl;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.p159ui.widget.ptrrecyclerview.PullToRefreshRecyclerView;
import com.baidu.navisdk.p159ui.widget.ptrrecyclerview.footer.loadmore.BaseLoadMoreView;

/* JADX INFO: loaded from: classes3.dex */
public interface PrvInterface {
    void addHeaderView(View view);

    void addOnScrollListener(PullToRefreshRecyclerView.OnScrollListener onScrollListener);

    RecyclerView.AbstractC1134p getLayoutManager();

    BaseLoadMoreView getLoadMoreFooter();

    RecyclerView getRecyclerView();

    boolean isSwipeEnable();

    void onFinishLoading(boolean z10, boolean z11);

    void release();

    void removeHeader();

    void scrollToPosition(int i10);

    void setAdapter(RecyclerView.AbstractC1126h abstractC1126h);

    void setEmptyView(View view);

    void setFooter(View view);

    void setLayoutManager(RecyclerView.AbstractC1134p abstractC1134p);

    void setLoadMoreCount(int i10);

    void setLoadMoreFooter(BaseLoadMoreView baseLoadMoreView);

    void setOnLoadMoreComplete();

    void setOnRefreshComplete();

    void setPagingableListener(PullToRefreshRecyclerView.PagingableListener pagingableListener);

    void setSwipeEnable(boolean z10);

    void smoothScrollToPosition(int i10);
}
