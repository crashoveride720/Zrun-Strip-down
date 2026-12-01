package com.baidu.navisdk.p159ui.widget.ptrrecyclerview.footer.loadmore;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.p159ui.widget.ptrrecyclerview.util.PullToRefreshRecyclerViewUtil;

/* JADX INFO: loaded from: classes3.dex */
public class BaseLoadMoreView extends RecyclerView.AbstractC1133o {
    protected static final int MSG_INVILIDATE = 1;
    protected String mLoadMoreString;
    protected OnDrawListener mOnDrawListener;
    protected RecyclerView mRecyclerView;
    protected long mUpdateTime = 150;
    protected int mLoadMorePadding = 100;
    protected Handler mInvalidateHanlder = new Handler() { // from class: com.baidu.navisdk.ui.widget.ptrrecyclerview.footer.loadmore.BaseLoadMoreView.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            RecyclerView recyclerView = BaseLoadMoreView.this.mRecyclerView;
            if (recyclerView == null || recyclerView.getAdapter() == null) {
                return;
            }
            int itemCount = BaseLoadMoreView.this.mRecyclerView.getAdapter().getItemCount() - 1;
            BaseLoadMoreView baseLoadMoreView = BaseLoadMoreView.this;
            if (baseLoadMoreView.mPtrrvUtil.findLastVisibleItemPosition(baseLoadMoreView.mRecyclerView.getLayoutManager()) == itemCount) {
                BaseLoadMoreView.this.mRecyclerView.invalidate();
            }
        }
    };
    protected PullToRefreshRecyclerViewUtil mPtrrvUtil = new PullToRefreshRecyclerViewUtil();

    public interface OnDrawListener {
        boolean onDrawLoadMore(Canvas canvas, RecyclerView recyclerView);
    }

    public BaseLoadMoreView(Context context, RecyclerView recyclerView) {
        this.mRecyclerView = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1133o
    public void getItemOffsets(Rect rect, int i10, RecyclerView recyclerView) {
        if (i10 == recyclerView.getAdapter().getItemCount() - 1) {
            rect.set(0, 0, 0, getLoadMorePadding());
        }
    }

    public int getLoadMorePadding() {
        return this.mLoadMorePadding;
    }

    public String getLoadmoreString() {
        return this.mLoadMoreString;
    }

    public void onDrawLoadMore(Canvas canvas, RecyclerView recyclerView) {
        OnDrawListener onDrawListener = this.mOnDrawListener;
        if (onDrawListener != null) {
            onDrawListener.onDrawLoadMore(canvas, recyclerView);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1133o
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0) {
        super.onDrawOver(canvas, recyclerView, c1116a0);
        this.mInvalidateHanlder.removeMessages(1);
        onDrawLoadMore(canvas, recyclerView);
        this.mInvalidateHanlder.sendEmptyMessageDelayed(1, this.mUpdateTime);
    }

    public void release() {
        this.mRecyclerView = null;
    }

    public void setLoadMorePadding(int i10) {
        this.mLoadMorePadding = i10;
    }

    public void setLoadmoreString(String str) {
        this.mLoadMoreString = str;
    }

    public void setOnDrawListener(OnDrawListener onDrawListener) {
        this.mOnDrawListener = onDrawListener;
    }
}
