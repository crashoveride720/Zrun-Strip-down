package com.baidu.navisdk.p159ui.widget.ptrrecyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.widget.TwoStateScrollView;
import com.baidu.navisdk.p159ui.widget.ptrrecyclerview.footer.loadmore.BaseLoadMoreView;
import com.baidu.navisdk.p159ui.widget.ptrrecyclerview.footer.loadmore.DefaultLoadMoreView;
import com.baidu.navisdk.p159ui.widget.ptrrecyclerview.header.Header;
import com.baidu.navisdk.p159ui.widget.ptrrecyclerview.impl.PrvInterface;
import com.baidu.navisdk.p159ui.widget.ptrrecyclerview.util.PullToRefreshRecyclerViewUtil;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes3.dex */
public class PullToRefreshRecyclerView extends TwoStateScrollView implements PrvInterface {
    private static final int FINGER_SIZE = 5;
    private static final int INNER_VIEW_TOUCH_SIZE = 20;
    private static final String TAG = "PullToRefreshRecyclerView";
    private int downY;
    private boolean hasMoreItems;
    private boolean interceptHasActionDown;
    private int interceptLastY;
    private boolean isLoading;
    private AdapterObserver mAdapterObserver;
    private int mCurScroll;
    private View mEmptyView;
    private View mHeader;
    private InterOnScrollListener mInterOnScrollListener;
    private boolean mIsSwipeEnable;
    private int mLoadMoreCount;
    private BaseLoadMoreView mLoadMoreFooter;
    private OnScrollListener mOnScrollLinstener;
    private PagingableListener mPagingableListener;
    private PullToRefreshRecyclerViewUtil mPtrrvUtil;
    private RecyclerView mRecyclerView;
    private Header mRootHeader;
    private RelativeLayout mRootRelativeLayout;

    public class AdapterObserver extends RecyclerView.AbstractC1128j {
        private AdapterObserver() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onChanged() {
            RecyclerView.AbstractC1126h adapter;
            super.onChanged();
            if (PullToRefreshRecyclerView.this.mRecyclerView == null || (adapter = PullToRefreshRecyclerView.this.mRecyclerView.getAdapter()) == null || PullToRefreshRecyclerView.this.mEmptyView == null) {
                return;
            }
            int itemCount = adapter.getItemCount();
            PullToRefreshRecyclerView pullToRefreshRecyclerView = PullToRefreshRecyclerView.this;
            if (itemCount != 0) {
                if (pullToRefreshRecyclerView.mIsSwipeEnable) {
                    PullToRefreshRecyclerView.this.setEnabled(true);
                }
                PullToRefreshRecyclerView.this.mEmptyView.setVisibility(8);
                PullToRefreshRecyclerView.this.mRecyclerView.setVisibility(0);
                return;
            }
            if (pullToRefreshRecyclerView.mIsSwipeEnable) {
                PullToRefreshRecyclerView.this.setEnabled(false);
            }
            if (PullToRefreshRecyclerView.this.mEmptyView.getParent() != PullToRefreshRecyclerView.this.mRootRelativeLayout) {
                PullToRefreshRecyclerView.this.mRootRelativeLayout.addView(PullToRefreshRecyclerView.this.mEmptyView);
            }
            PullToRefreshRecyclerView.this.mEmptyView.setVisibility(0);
            PullToRefreshRecyclerView.this.mRecyclerView.setVisibility(8);
        }
    }

    public class InterOnScrollListener extends RecyclerView.AbstractC1139u {
        private InterOnScrollListener() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1139u
        public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            super.onScrollStateChanged(recyclerView, i10);
            if (PullToRefreshRecyclerView.this.mOnScrollLinstener != null) {
                PullToRefreshRecyclerView.this.mOnScrollLinstener.onScrollStateChanged(recyclerView, i10);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1139u
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            super.onScrolled(recyclerView, i10, i11);
            if (PullToRefreshRecyclerView.this.getLayoutManager() == null) {
                return;
            }
            PullToRefreshRecyclerView.this.mCurScroll += i11;
            if (PullToRefreshRecyclerView.this.mHeader != null) {
                PullToRefreshRecyclerView.this.mHeader.setTranslationY(-PullToRefreshRecyclerView.this.mCurScroll);
            }
            int childCount = PullToRefreshRecyclerView.this.getLayoutManager().getChildCount();
            int itemCount = PullToRefreshRecyclerView.this.getLayoutManager().getItemCount();
            int iFindFirstVisibleItemPosition = PullToRefreshRecyclerView.this.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = PullToRefreshRecyclerView.this.findLastVisibleItemPosition();
            if (PullToRefreshRecyclerView.this.mIsSwipeEnable) {
                int iFindFirstCompletelyVisibleItemPosition = PullToRefreshRecyclerView.this.findFirstCompletelyVisibleItemPosition();
                PullToRefreshRecyclerView pullToRefreshRecyclerView = PullToRefreshRecyclerView.this;
                if (iFindFirstCompletelyVisibleItemPosition != 0) {
                    pullToRefreshRecyclerView.setEnabled(false);
                } else {
                    pullToRefreshRecyclerView.setEnabled(true);
                }
            }
            int i12 = PullToRefreshRecyclerView.this.mLoadMoreCount;
            PullToRefreshRecyclerView pullToRefreshRecyclerView2 = PullToRefreshRecyclerView.this;
            if (itemCount < i12) {
                pullToRefreshRecyclerView2.setHasMoreItems(false);
                PullToRefreshRecyclerView.this.isLoading = false;
            } else if (!pullToRefreshRecyclerView2.isLoading && PullToRefreshRecyclerView.this.hasMoreItems && iFindLastVisibleItemPosition + 1 == itemCount && PullToRefreshRecyclerView.this.mPagingableListener != null) {
                PullToRefreshRecyclerView.this.isLoading = true;
                PullToRefreshRecyclerView.this.mPagingableListener.onLoadMoreItems();
            }
            if (PullToRefreshRecyclerView.this.mOnScrollLinstener != null) {
                PullToRefreshRecyclerView.this.mOnScrollLinstener.onScrolled(recyclerView, i10, i11);
                PullToRefreshRecyclerView.this.mOnScrollLinstener.onScroll(recyclerView, iFindFirstVisibleItemPosition, childCount, itemCount);
            }
        }
    }

    public interface OnScrollListener {
        void onScroll(RecyclerView recyclerView, int i10, int i11, int i12);

        void onScrollStateChanged(RecyclerView recyclerView, int i10);

        void onScrolled(RecyclerView recyclerView, int i10, int i11);
    }

    public interface PagingableListener {
        void onLoadMoreItems();
    }

    public PullToRefreshRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mLoadMoreCount = 10;
        this.mIsSwipeEnable = false;
        this.isLoading = false;
        this.hasMoreItems = false;
        this.interceptHasActionDown = false;
        this.interceptLastY = -1;
        this.downY = -1;
        setup(context);
    }

    private void initView(Context context) {
        RelativeLayout relativeLayout = (RelativeLayout) JarUtils.inflate(context, C4662R.layout.ptrrv_root_view, null);
        this.mRootRelativeLayout = relativeLayout;
        addView(relativeLayout);
        RecyclerView recyclerView = (RecyclerView) this.mRootRelativeLayout.findViewById(C4662R.id.recycler_view);
        this.mRecyclerView = recyclerView;
        recyclerView.setHasFixedSize(true);
        if (this.mIsSwipeEnable) {
            return;
        }
        setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHasMoreItems(boolean z10) {
        this.hasMoreItems = z10;
        if (this.mLoadMoreFooter == null) {
            this.mLoadMoreFooter = new DefaultLoadMoreView(getContext(), getRecyclerView());
        }
        if (this.mRecyclerView.isComputingLayout()) {
            this.mRecyclerView.stopScroll();
        }
        try {
            boolean z11 = this.hasMoreItems;
            RecyclerView recyclerView = this.mRecyclerView;
            if (!z11) {
                recyclerView.removeItemDecoration(this.mLoadMoreFooter);
            } else {
                recyclerView.removeItemDecoration(this.mLoadMoreFooter);
                this.mRecyclerView.addItemDecoration(this.mLoadMoreFooter);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private void setLinster() {
        InterOnScrollListener interOnScrollListener = new InterOnScrollListener();
        this.mInterOnScrollListener = interOnScrollListener;
        this.mRecyclerView.setOnScrollListener(interOnScrollListener);
    }

    private void setup(Context context) {
        this.mScroller = new Scroller(context);
        setupExtra();
        initView(context);
        setLinster();
    }

    private void setupExtra() {
        this.isLoading = false;
        this.hasMoreItems = false;
        this.mPtrrvUtil = new PullToRefreshRecyclerViewUtil();
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.impl.PrvInterface
    public void addHeaderView(View view) {
        View view2 = this.mHeader;
        if (view2 != null) {
            this.mRootRelativeLayout.removeView(view2);
        }
        this.mHeader = view;
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.baidu.navisdk.ui.widget.ptrrecyclerview.PullToRefreshRecyclerView.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                PullToRefreshRecyclerView.this.mHeader.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                if (PullToRefreshRecyclerView.this.getRecyclerView() == null || PullToRefreshRecyclerView.this.mHeader == null) {
                    return;
                }
                if (PullToRefreshRecyclerView.this.mRootHeader == null) {
                    PullToRefreshRecyclerView.this.mRootHeader = new Header();
                }
                PullToRefreshRecyclerView.this.mRootHeader.setHeight(PullToRefreshRecyclerView.this.mHeader.getMeasuredHeight());
                PullToRefreshRecyclerView.this.getRecyclerView().removeItemDecoration(PullToRefreshRecyclerView.this.mRootHeader);
                PullToRefreshRecyclerView.this.getRecyclerView().addItemDecoration(PullToRefreshRecyclerView.this.mRootHeader);
                PullToRefreshRecyclerView.this.getRecyclerView().getAdapter().notifyDataSetChanged();
            }
        });
        this.mRootRelativeLayout.addView(this.mHeader);
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.impl.PrvInterface
    public void addOnScrollListener(OnScrollListener onScrollListener) {
        this.mOnScrollLinstener = onScrollListener;
    }

    public int findFirstCompletelyVisibleItemPosition() {
        return this.mPtrrvUtil.findFirstCompletelyVisibleItemPosition(getLayoutManager());
    }

    public int findFirstVisibleItemPosition() {
        return this.mPtrrvUtil.findFirstVisibleItemPosition(getLayoutManager());
    }

    public int findLastVisibleItemPosition() {
        return this.mPtrrvUtil.findLastVisibleItemPosition(getLayoutManager());
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.impl.PrvInterface
    public RecyclerView.AbstractC1134p getLayoutManager() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView.getLayoutManager();
        }
        return null;
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.impl.PrvInterface
    public BaseLoadMoreView getLoadMoreFooter() {
        return this.mLoadMoreFooter;
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.impl.PrvInterface
    public RecyclerView getRecyclerView() {
        return this.mRecyclerView;
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.impl.PrvInterface
    public boolean isSwipeEnable() {
        return this.mIsSwipeEnable;
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.impl.PrvInterface
    public void onFinishLoading(boolean z10, boolean z11) {
        BaseLoadMoreView baseLoadMoreView;
        if (getLayoutManager() == null) {
            return;
        }
        if (!z10 && (baseLoadMoreView = this.mLoadMoreFooter) != null) {
            this.mCurScroll -= baseLoadMoreView.getLoadMorePadding();
        }
        if (getLayoutManager().getItemCount() < this.mLoadMoreCount) {
            z10 = false;
        }
        setHasMoreItems(z10);
        this.isLoading = false;
        if (z11) {
            this.mRecyclerView.scrollToPosition(findFirstVisibleItemPosition() - 1);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (!this.needScroll) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        String str = TAG;
        LogUtil.m37974e(str, "onInterceptTouchEvent : isScrolling --> " + this.isScrolling + ", action: " + action);
        if (this.isScrolling && action != 0) {
            return false;
        }
        int y10 = (int) motionEvent.getY();
        obtainVelocity(motionEvent);
        boolean z11 = true;
        if (action == 0) {
            if (!this.mScroller.isFinished()) {
                this.mScroller.abortAnimation();
                this.isScrolling = false;
            }
            this.mScrollStart = getScrollY();
            LogUtil.m37974e(str, "onInterceptTouchEvent (ACTION_DOWN): mScrollStart --> " + this.mScrollStart);
            if (getLayoutManager() != null && getLayoutManager().getChildAt(0) != null) {
                int top = getLayoutManager().getChildAt(0).getTop();
                LogUtil.m37974e(str, "onInterceptTouchEvent: firstItemTop --> " + top);
                if (top == -1) {
                    getLayoutManager().getChildAt(0).setTop(0);
                }
            }
            int iFindFirstCompletelyVisibleItemPosition = findFirstCompletelyVisibleItemPosition();
            LogUtil.m37974e(str, "onInterceptTouchEvent (ACTION_DOWN): firstCompletelyVisibleItem --> " + iFindFirstCompletelyVisibleItemPosition);
            int i10 = this.mScrollStart;
            int i11 = this.foldableHeight;
            if (i10 < (-i11) / 2) {
                this.status = TwoStateScrollView.DragState.BOTTOM;
            } else {
                this.status = TwoStateScrollView.DragState.TOP;
            }
            TwoStateScrollView.DragState dragState = this.status;
            if (dragState == TwoStateScrollView.DragState.TOP && i10 == 0 && iFindFirstCompletelyVisibleItemPosition <= 0) {
                this.interceptHasActionDown = true;
            } else if (dragState == TwoStateScrollView.DragState.BOTTOM && i10 == (-i11)) {
                this.interceptHasActionDown = true;
            }
            this.interceptLastY = y10;
            this.downY = y10;
            LogUtil.m37974e(str, "onInterceptTouchEvent (ACTION_DOWN): status --> " + this.status);
            TwoStateScrollView.DragState dragState2 = this.status;
            TwoStateScrollView.DragState dragState3 = TwoStateScrollView.DragState.BOTTOM;
            boolean z12 = this.isScrolling;
            if (dragState2 == dragState3) {
                if (!z12 && y10 < this.blankSpaceHeight) {
                    this.interceptHasActionDown = false;
                    LogUtil.m37974e(str, "onInterceptTouchEvent (ACTION_DOWN): --> blank space clicked: " + y10);
                    if (this.isNotInterruptBlankTouchEvent) {
                        return super.onTouchEvent(motionEvent);
                    }
                    return false;
                }
            } else if (!z12 && y10 < (getMeasuredHeight() - this.persistantHeight) - this.foldableHeight) {
                this.interceptHasActionDown = false;
                LogUtil.m37974e(str, "onInterceptTouchEvent (ACTION_DOWN): --> beyond view range: " + y10);
                return false;
            }
            this.hasActionDown = true;
            this.mLastY = y10;
        } else if (action == 1) {
            LogUtil.m37974e(str, "onInterceptTouchEvent (ACTION_UP): interceptHasActionDown --> " + this.interceptHasActionDown);
            this.interceptHasActionDown = false;
            this.interceptLastY = y10;
        } else if (action == 2) {
            LogUtil.m37974e(str, "onInterceptTouchEvent (ACTION_MOVE): interceptHasActionDown --> " + this.interceptHasActionDown);
            if (!this.interceptHasActionDown) {
                return false;
            }
            this.interceptHasActionDown = false;
            if (!this.mScroller.isFinished()) {
                this.mScroller.abortAnimation();
            }
            int i12 = y10 - this.interceptLastY;
            int i13 = y10 - this.downY;
            LogUtil.m37974e(str, "onInterceptTouchEvent (ACTION_MOVE): --> status: " + this.status + ", dy: " + i12);
            if (this.status != TwoStateScrollView.DragState.TOP) {
                if (i13 < -20) {
                    LogUtil.m37974e(str, "onInterceptTouchEvent (ACTION_MOVE)(BOTTOM): --> case 7: - outer view event");
                    z10 = true;
                } else {
                    LogUtil.m37974e(str, "onInterceptTouchEvent (ACTION_MOVE)(BOTTOM): --> case 8: - inner view event");
                    this.interceptHasActionDown = true;
                    z10 = false;
                }
                if (i12 >= 0) {
                    if (i12 > 5) {
                        LogUtil.m37974e(str, "onInterceptTouchEvent (ACTION_MOVE)(BOTTOM): --> case 5: - scroll down");
                    } else {
                        LogUtil.m37974e(str, "onInterceptTouchEvent (ACTION_MOVE)(BOTTOM): --> case 6: - touch equivalent");
                        this.interceptHasActionDown = true;
                    }
                    this.mLastY = y10;
                    this.interceptLastY = y10;
                    LogUtil.m37974e(str, "onInterceptTouchEvent: containerEvent --> " + z11 + ", dyToDown: " + i13);
                    return z11;
                }
                LogUtil.m37974e(str, "onInterceptTouchEvent (ACTION_MOVE)(BOTTOM): --> case 4: - scroll up");
                scrollBy(0, -i12);
                z11 = z10;
                this.mLastY = y10;
                this.interceptLastY = y10;
                LogUtil.m37974e(str, "onInterceptTouchEvent: containerEvent --> " + z11 + ", dyToDown: " + i13);
                return z11;
            }
            if (i12 > 5) {
                LogUtil.m37974e(str, "onInterceptTouchEvent (ACTION_MOVE)(TOP): --> case 1: - scroll down");
                scrollBy(0, -i12);
                this.interceptLastY = y10;
                this.mLastY = y10;
                return true;
            }
            if (i12 >= -5) {
                if (i12 > 0) {
                    return true;
                }
                LogUtil.m37974e(str, "onInterceptTouchEvent (ACTION_MOVE)(TOP): --> case 3: - touch equivalent");
                this.interceptLastY = y10;
                this.mLastY = y10;
                this.interceptHasActionDown = true;
                return false;
            }
            LogUtil.m37974e(str, "onInterceptTouchEvent (ACTION_MOVE)(TOP): --> case 2: - scroll up");
            this.interceptLastY = y10;
            this.mLastY = y10;
        }
        return false;
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.impl.PrvInterface
    public void release() {
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.impl.PrvInterface
    public void removeHeader() {
        if (this.mRootHeader != null) {
            getRecyclerView().removeItemDecoration(this.mRootHeader);
            this.mRootHeader = null;
        }
        View view = this.mHeader;
        if (view != null) {
            this.mRootRelativeLayout.removeView(view);
            this.mHeader = null;
        }
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.impl.PrvInterface
    public void scrollToPosition(int i10) {
        this.mRecyclerView.scrollToPosition(i10);
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.impl.PrvInterface
    public void setAdapter(RecyclerView.AbstractC1126h abstractC1126h) {
        this.mRecyclerView.setAdapter(abstractC1126h);
        if (this.mAdapterObserver == null) {
            this.mAdapterObserver = new AdapterObserver();
        }
        if (abstractC1126h != null) {
            abstractC1126h.registerAdapterDataObserver(this.mAdapterObserver);
            this.mAdapterObserver.onChanged();
        }
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.impl.PrvInterface
    public void setEmptyView(View view) {
        View view2 = this.mEmptyView;
        if (view2 != null) {
            this.mRootRelativeLayout.removeView(view2);
        }
        this.mEmptyView = view;
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.impl.PrvInterface
    public void setFooter(View view) {
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.impl.PrvInterface
    public void setLayoutManager(RecyclerView.AbstractC1134p abstractC1134p) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(abstractC1134p);
        }
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.impl.PrvInterface
    public void setLoadMoreCount(int i10) {
        this.mLoadMoreCount = i10;
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.impl.PrvInterface
    public void setLoadMoreFooter(BaseLoadMoreView baseLoadMoreView) {
        this.mLoadMoreFooter = baseLoadMoreView;
    }

    public void setLoadmoreString(String str) {
        BaseLoadMoreView baseLoadMoreView = this.mLoadMoreFooter;
        if (baseLoadMoreView != null) {
            baseLoadMoreView.setLoadmoreString(str);
        }
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.impl.PrvInterface
    public void setOnLoadMoreComplete() {
        setHasMoreItems(false);
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.impl.PrvInterface
    public void setOnRefreshComplete() {
        setRefreshing(false);
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.impl.PrvInterface
    public void setPagingableListener(PagingableListener pagingableListener) {
        this.mPagingableListener = pagingableListener;
    }

    public void setRefreshing(boolean z10) {
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.impl.PrvInterface
    public void setSwipeEnable(boolean z10) {
        this.mIsSwipeEnable = z10;
        setEnabled(z10);
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.impl.PrvInterface
    public void smoothScrollToPosition(int i10) {
        this.mRecyclerView.smoothScrollToPosition(i10);
    }

    public PullToRefreshRecyclerView(Context context) {
        this(context, null);
    }
}
