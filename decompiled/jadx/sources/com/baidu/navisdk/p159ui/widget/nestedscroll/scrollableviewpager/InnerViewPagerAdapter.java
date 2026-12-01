package com.baidu.navisdk.p159ui.widget.nestedscroll.scrollableviewpager;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.AbstractC1259a;
import androidx.viewpager.widget.ViewPager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class InnerViewPagerAdapter extends AbstractC1259a {
    private final ViewPageCallback mCallback;
    private final Context mContext;
    private View mCurPager;
    private final IServiceManager mServiceManager;
    private final ArrayList<Object> mDataList = new ArrayList<>();
    private final HashMap<Object, View> mCacheViews = new HashMap<>();

    public InnerViewPagerAdapter(Context context, IServiceManager iServiceManager) {
        this.mContext = context;
        this.mServiceManager = iServiceManager;
        this.mCallback = (ViewPageCallback) iServiceManager.getService(ViewPageCallback.class);
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
        ArrayList arrayList = new ArrayList(this.mDataList);
        Object obj2 = (i10 < 0 || i10 > arrayList.size() + (-1)) ? null : arrayList.get(i10);
        if (obj instanceof IPageView) {
            ((IPageView) obj).postUnBindView(obj2, this.mServiceManager);
        }
        if (obj instanceof View) {
            View view = (View) obj;
            viewGroup.removeView(view);
            if (obj2 != null) {
                this.mCacheViews.put(obj2, view);
            }
        }
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public int getCount() {
        return this.mDataList.size();
    }

    public View getCurPager() {
        return this.mCurPager;
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public int getItemPosition(Object obj) {
        return -2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r4v2 */
    @Override // androidx.viewpager.widget.AbstractC1259a
    public Object instantiateItem(ViewGroup viewGroup, int i10) {
        Object obj = this.mDataList.get(i10);
        View view = this.mCacheViews.get(obj);
        ?? r10 = view;
        if (view == null) {
            KeyEvent.Callback callbackCreatePage = this.mCallback.createPage(obj);
            boolean z10 = callbackCreatePage instanceof IPageView;
            r10 = callbackCreatePage;
            if (z10) {
                ((IPageView) callbackCreatePage).pageInit(obj, this.mServiceManager);
                r10 = callbackCreatePage;
            }
        }
        viewGroup.addView(r10, new ViewPager.C1251g());
        if (r10 instanceof IPageView) {
            ((IPageView) r10).postBindView(obj, this.mServiceManager);
        }
        return r10;
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public void setDataList(List<?> list) {
        this.mDataList.clear();
        this.mCacheViews.clear();
        this.mDataList.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public void setPrimaryItem(ViewGroup viewGroup, int i10, Object obj) {
        super.setPrimaryItem(viewGroup, i10, obj);
        this.mCurPager = (View) obj;
    }
}
