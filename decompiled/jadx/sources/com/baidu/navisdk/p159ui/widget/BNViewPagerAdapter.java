package com.baidu.navisdk.p159ui.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.AbstractC1259a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.ui.widget.BNViewPagerAdapter.ViewHolder;
import com.baidu.navisdk.widget.photoview.PhotoView;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BNViewPagerAdapter<T extends ViewHolder> extends AbstractC1259a {
    protected LinkedList<View> mCaches = new LinkedList<>();

    public static class ViewHolder {
        public View mItemView;
        public PhotoView mPhotoView;

        public ViewHolder(View view) {
            this.mItemView = view;
        }
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public void destroyItem(ViewGroup viewGroup, int i10, Object obj) {
        if (this.mCaches.size() > 0) {
            this.mCaches.clear();
        }
        View view = (View) obj;
        viewGroup.removeView(view);
        this.mCaches.addLast(view);
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public Object instantiateItem(ViewGroup viewGroup, int i10) {
        View viewRemoveFirst;
        ViewHolder viewHolderOnCreateViewHolder;
        if (this.mCaches.size() == 0) {
            viewHolderOnCreateViewHolder = onCreateViewHolder();
            viewRemoveFirst = viewHolderOnCreateViewHolder.mItemView;
            viewRemoveFirst.setTag(C4662R.id.nsdk_base_view_parger_convertView_tag, viewHolderOnCreateViewHolder);
        } else {
            viewRemoveFirst = this.mCaches.removeFirst();
            viewHolderOnCreateViewHolder = (ViewHolder) viewRemoveFirst.getTag(C4662R.id.nsdk_base_view_parger_convertView_tag);
        }
        onBindView(viewHolderOnCreateViewHolder, i10);
        viewGroup.addView(viewRemoveFirst);
        return viewRemoveFirst;
    }

    @Override // androidx.viewpager.widget.AbstractC1259a
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public abstract void onBindView(T t10, int i10);

    public abstract T onCreateViewHolder();
}
