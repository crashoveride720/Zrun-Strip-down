package com.baidu.navisdk.p159ui.widget.nestedscroll.scrollableviewpager;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import com.baidu.navisdk.model.datastruct.EnumC4915u;
import com.baidu.navisdk.p159ui.widget.nestedscroll.OuterScrollView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p743y0.C20363a;

/* JADX INFO: loaded from: classes3.dex */
public class ScrollableViewPagerFrame implements IServiceManager {
    private final Context mContext;
    private InnerViewPagerAdapter mPageAdapter;
    private ViewPager.InterfaceC1254j mPageChangeListener;
    private ScrollContentView mScrollContentView;
    private final OuterScrollView mScrollView;
    private InnerViewPager mViewPager;
    private OnViewPagerListener mViewPagerListener;
    private final ArrayList<Object> mDataList = new ArrayList<>();
    private final Map<Class<?>, Object> mServices = new C20363a();

    public static abstract class OnViewPagerListener {
        public View createPage(Object obj, IServiceManager iServiceManager) {
            return null;
        }

        public void onPageScrollStateChanged(int i10) {
        }

        public void onPageScrolled(int i10, float f10, int i11) {
        }

        public void onPageSelected(int i10, Object obj) {
        }
    }

    public ScrollableViewPagerFrame(Context context, OuterScrollView outerScrollView) {
        this.mContext = context;
        this.mScrollView = outerScrollView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void init() {
        this.mScrollContentView = new ScrollContentView(this.mContext);
        this.mScrollView.getContentLayout().addView(this.mScrollContentView);
        this.mPageChangeListener = new ViewPager.InterfaceC1254j() { // from class: com.baidu.navisdk.ui.widget.nestedscroll.scrollableviewpager.ScrollableViewPagerFrame.1
            @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
            public void onPageScrollStateChanged(int i10) {
                if (ScrollableViewPagerFrame.this.mViewPagerListener != null) {
                    ScrollableViewPagerFrame.this.mViewPagerListener.onPageScrollStateChanged(i10);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
            public void onPageScrolled(int i10, float f10, int i11) {
                if (ScrollableViewPagerFrame.this.mViewPagerListener != null) {
                    ScrollableViewPagerFrame.this.mViewPagerListener.onPageScrolled(i10, f10, i11);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
            public void onPageSelected(int i10) {
                if (ScrollableViewPagerFrame.this.mViewPagerListener != null) {
                    ScrollableViewPagerFrame.this.mViewPagerListener.onPageSelected(i10, (i10 < 0 || i10 >= ScrollableViewPagerFrame.this.mDataList.size()) ? null : ScrollableViewPagerFrame.this.mDataList.get(i10));
                }
            }
        };
    }

    public void addContentView(View view, FrameLayout.LayoutParams layoutParams) {
        this.mScrollContentView.addContent(view, layoutParams);
    }

    public void addHeadView(View view, FrameLayout.LayoutParams layoutParams) {
        this.mScrollContentView.addHead(view, layoutParams);
    }

    public void addTailView(View view, FrameLayout.LayoutParams layoutParams) {
        this.mScrollContentView.addTail(view, layoutParams);
    }

    public void changeToPage(int i10, boolean z10) {
        InnerViewPager innerViewPager = this.mViewPager;
        if (innerViewPager != null) {
            innerViewPager.setCurrentItem(i10, z10);
        }
    }

    public void create() {
        register(ViewPageCallback.class, new ViewPageCallback() { // from class: com.baidu.navisdk.ui.widget.nestedscroll.scrollableviewpager.ScrollableViewPagerFrame.2
            @Override // com.baidu.navisdk.p159ui.widget.nestedscroll.scrollableviewpager.ViewPageCallback
            public View createPage(Object obj) {
                if (ScrollableViewPagerFrame.this.mViewPagerListener != null) {
                    return ScrollableViewPagerFrame.this.mViewPagerListener.createPage(obj, ScrollableViewPagerFrame.this);
                }
                return null;
            }
        });
        InnerViewPager innerViewPager = (InnerViewPager) this.mScrollContentView.findViewWithTag(InnerViewPager.TAG);
        this.mViewPager = innerViewPager;
        if (innerViewPager != null) {
            InnerViewPagerAdapter innerViewPagerAdapter = new InnerViewPagerAdapter(this.mContext, this);
            this.mPageAdapter = innerViewPagerAdapter;
            this.mViewPager.setAdapter(innerViewPagerAdapter);
            this.mViewPager.addOnPageChangeListener(this.mPageChangeListener);
        }
        this.mScrollView.setOverScrollMode(2);
    }

    public void destroy() {
        this.mServices.clear();
        InnerViewPager innerViewPager = this.mViewPager;
        if (innerViewPager != null) {
            innerViewPager.removeOnPageChangeListener(this.mPageChangeListener);
        }
    }

    public View getCurShowPage() {
        InnerViewPagerAdapter innerViewPagerAdapter = this.mPageAdapter;
        if (innerViewPagerAdapter != null) {
            return innerViewPagerAdapter.getCurPager();
        }
        return null;
    }

    @Override // com.baidu.navisdk.p159ui.widget.nestedscroll.scrollableviewpager.IServiceManager
    public <T> T getService(Class<T> cls) {
        Object obj = this.mServices.get(cls);
        if (obj == null) {
            return null;
        }
        return cls.cast(obj);
    }

    public float getSpecialStatusPercent() {
        return this.mScrollView.getSpecialStatusPercent();
    }

    @Override // com.baidu.navisdk.p159ui.widget.nestedscroll.scrollableviewpager.IServiceManager
    public <T> void register(Class<T> cls, T t10) {
        T tCast = cls.cast(t10);
        if (tCast != null) {
            this.mServices.put(cls, tCast);
        }
    }

    public void removeBlankViewClickListener() {
        this.mScrollView.removeBlankViewClickListener();
    }

    public void setBlankViewClickListener(View.OnClickListener onClickListener) {
        this.mScrollView.setBlankViewClickListener(onClickListener);
    }

    public void setBottomStatusContentHeight(int i10) {
        this.mScrollView.setBottomStatusContentHeight(i10);
    }

    public void setScrollAvailable(boolean z10) {
        this.mScrollView.setScrollAvailable(z10);
        InnerViewPager innerViewPager = this.mViewPager;
        if (innerViewPager != null) {
            innerViewPager.setScrollAvailable(z10);
        }
    }

    public void setScrollChangeListener(OuterScrollView.OnScrollChangeListener onScrollChangeListener) {
        this.mScrollView.setScrollChangeListener(onScrollChangeListener);
    }

    public void setScrollViewBackground(int i10) {
        this.mScrollView.setBackgroundColor(i10);
    }

    public void setScrollViewTouchListener(OuterScrollView.OnScrollViewTouchListener onScrollViewTouchListener) {
        this.mScrollView.setScrollViewTouchListener(onScrollViewTouchListener);
    }

    public void setSpecialStatusContentHeight(int i10) {
        this.mScrollView.setSpecialStatusContentHeight(i10);
    }

    public void setSupport3Status(boolean z10) {
        this.mScrollView.setSupport3Status(z10);
    }

    public void setTopStatusContentHeight(int i10) {
        ScrollContentView scrollContentView = this.mScrollContentView;
        if (scrollContentView != null) {
            scrollContentView.setHeight(i10);
        }
        this.mScrollView.setTopStatusContentHeight(i10);
    }

    public void setViewPagerListener(OnViewPagerListener onViewPagerListener) {
        this.mViewPagerListener = onViewPagerListener;
    }

    public void updateStatus(EnumC4915u enumC4915u, boolean z10) {
        this.mScrollView.updateStatus(enumC4915u, z10);
    }

    public void updateViewPager(List<?> list) {
        InnerViewPagerAdapter innerViewPagerAdapter = this.mPageAdapter;
        if (innerViewPagerAdapter != null) {
            innerViewPagerAdapter.setDataList(list);
        }
    }

    public static final class Builder {
        private boolean isSupport3Status;
        private int mBottomStatusContentHeight;
        private View mContentView;
        private FrameLayout.LayoutParams mContentViewLp;
        private final Context mContext;
        private View mHeadView;
        private FrameLayout.LayoutParams mHeadViewLp;
        private OuterScrollView.OnScrollChangeListener mScrollChangeListener;
        private final OuterScrollView mScrollView;
        private OuterScrollView.OnScrollViewTouchListener mScrollViewTouchListener;
        private int mSpecialStatusContentHeight;
        private View mTailView;
        private FrameLayout.LayoutParams mTailViewLp;
        private int mTopStatusContentHeight;
        private OnViewPagerListener mViewPagerListener;
        private boolean scrollAvailable;

        public Builder(Context context, OuterScrollView outerScrollView) {
            this.mContext = context;
            this.mScrollView = outerScrollView;
        }

        public Builder addContentView(View view, FrameLayout.LayoutParams layoutParams) {
            this.mContentView = view;
            this.mContentViewLp = layoutParams;
            return this;
        }

        public Builder addHeadView(View view, FrameLayout.LayoutParams layoutParams) {
            this.mHeadView = view;
            this.mHeadViewLp = layoutParams;
            return this;
        }

        public Builder addTailView(View view, FrameLayout.LayoutParams layoutParams) {
            this.mTailView = view;
            this.mTailViewLp = layoutParams;
            return this;
        }

        public ScrollableViewPagerFrame build() {
            ScrollableViewPagerFrame scrollableViewPagerFrame = new ScrollableViewPagerFrame(this.mContext, this.mScrollView);
            scrollableViewPagerFrame.init();
            return scrollableViewPagerFrame;
        }

        public ScrollableViewPagerFrame create() {
            ScrollableViewPagerFrame scrollableViewPagerFrameBuild = build();
            scrollableViewPagerFrameBuild.setScrollAvailable(this.scrollAvailable);
            scrollableViewPagerFrameBuild.setSupport3Status(this.isSupport3Status);
            scrollableViewPagerFrameBuild.setBottomStatusContentHeight(this.mBottomStatusContentHeight);
            scrollableViewPagerFrameBuild.setSpecialStatusContentHeight(this.mSpecialStatusContentHeight);
            scrollableViewPagerFrameBuild.setTopStatusContentHeight(this.mTopStatusContentHeight);
            scrollableViewPagerFrameBuild.setScrollChangeListener(this.mScrollChangeListener);
            scrollableViewPagerFrameBuild.setScrollViewTouchListener(this.mScrollViewTouchListener);
            scrollableViewPagerFrameBuild.setViewPagerListener(this.mViewPagerListener);
            scrollableViewPagerFrameBuild.addHeadView(this.mHeadView, this.mHeadViewLp);
            scrollableViewPagerFrameBuild.addContentView(this.mContentView, this.mContentViewLp);
            scrollableViewPagerFrameBuild.addTailView(this.mTailView, this.mTailViewLp);
            scrollableViewPagerFrameBuild.create();
            return scrollableViewPagerFrameBuild;
        }

        public Builder setBottomStatusContentHeight(int i10) {
            this.mBottomStatusContentHeight = i10;
            return this;
        }

        public Builder setScrollAvailable(boolean z10) {
            this.scrollAvailable = z10;
            return this;
        }

        public Builder setScrollChangeListener(OuterScrollView.OnScrollChangeListener onScrollChangeListener) {
            this.mScrollChangeListener = onScrollChangeListener;
            return this;
        }

        public Builder setScrollViewTouchListener(OuterScrollView.OnScrollViewTouchListener onScrollViewTouchListener) {
            this.mScrollViewTouchListener = onScrollViewTouchListener;
            return this;
        }

        public Builder setSpecialStatusContentHeight(int i10) {
            this.mSpecialStatusContentHeight = i10;
            return this;
        }

        public Builder setSupport3Status(boolean z10) {
            this.isSupport3Status = z10;
            return this;
        }

        public Builder setTopStatusContentHeight(int i10) {
            this.mTopStatusContentHeight = i10;
            return this;
        }

        public Builder setViewPagerListener(OnViewPagerListener onViewPagerListener) {
            this.mViewPagerListener = onViewPagerListener;
            return this;
        }

        public Builder addContentView(View view) {
            this.mContentView = view;
            return this;
        }

        public Builder addHeadView(View view) {
            this.mHeadView = view;
            return this;
        }

        public Builder addTailView(View view) {
            this.mTailView = view;
            return this;
        }
    }
}
