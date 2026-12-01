package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.database.Observable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.baidu.navisdk.ui.widget.BNFixedItemLayout.ViewHolder;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class BNFixedItemLayout<VH extends ViewHolder> extends FrameLayout {
    private static final String TAG = "BNFixedItemLayout";
    private boolean isNeedUpdate;
    private Adapter<VH> mAdapter;
    private int mItemHeight;
    private ArrayList<VH> mItemViewList;
    private int mItemWidth;
    private LayoutManager mLayoutManager;
    private OnItemClickListener mOnItemClickListener;
    private int mRemainderPadding;
    private final AdapterDataObserver observer;

    public static abstract class Adapter<VH extends ViewHolder> {
        private AdapterDataObservable observable = new AdapterDataObservable();

        public abstract int getItemCount();

        public abstract void onBindViewHolder(VH vh2, int i10);

        public abstract VH onCreateViewHolder(ViewGroup viewGroup);

        public void registerAdapterDataObserver(AdapterDataObserver adapterDataObserver) {
            this.observable.registerObserver(adapterDataObserver);
        }

        public void updateAllView() {
            this.observable.updateAllView();
        }

        public void updateLayout() {
            this.observable.updateLayout();
        }

        public void updateView(int i10) {
            this.observable.updateView(i10);
        }
    }

    public static class AdapterDataObservable extends Observable<AdapterDataObserver> {
        public void updateAllView() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).updateAllView();
            }
        }

        public void updateLayout() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).updateLayout();
            }
        }

        public void updateView(int i10) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).updateView(i10);
            }
        }
    }

    public interface AdapterDataObserver {
        void updateAllView();

        void updateLayout();

        void updateView(int i10);
    }

    public static abstract class LayoutManager {
        public abstract int getColMargin();

        public abstract int getColTotal();

        public abstract int getItemHeight();

        public abstract int getItemWidth();

        public abstract int getRowMargin();
    }

    public interface OnItemClickListener {
        void onClickItem(int i10, View view);
    }

    public static abstract class ViewHolder {
        public final View itemView;

        public ViewHolder(View view) {
            this.itemView = view;
        }
    }

    public BNFixedItemLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.isNeedUpdate = false;
        this.observer = new AdapterDataObserver() { // from class: com.baidu.navisdk.ui.widget.BNFixedItemLayout.1
            @Override // com.baidu.navisdk.ui.widget.BNFixedItemLayout.AdapterDataObserver
            public void updateAllView() {
                BNFixedItemLayout.this.updateAllView();
            }

            @Override // com.baidu.navisdk.ui.widget.BNFixedItemLayout.AdapterDataObserver
            public void updateLayout() {
                BNFixedItemLayout.this.onOrientationChange();
            }

            @Override // com.baidu.navisdk.ui.widget.BNFixedItemLayout.AdapterDataObserver
            public void updateView(int i11) {
                BNFixedItemLayout.this.updateView(i11);
            }
        };
        this.mRemainderPadding = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onOrientationChange() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "onOrientationChange: ");
        }
        LayoutManager layoutManager = this.mLayoutManager;
        if (layoutManager == null) {
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c(TAG, "onOrientationChange mLayoutManager == null ");
                return;
            }
            return;
        }
        this.mItemHeight = layoutManager.getItemHeight();
        this.mItemWidth = this.mLayoutManager.getItemWidth();
        int width = getWidth();
        if (this.mItemWidth <= 0 && width <= 0) {
            getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.baidu.navisdk.ui.widget.BNFixedItemLayout.4
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                    if (enumC7268i2.m38120d()) {
                        enumC7268i2.m38122e(BNFixedItemLayout.TAG, "onOrientationChange onGlobalLayout: ");
                    }
                    BNFixedItemLayout.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    BNFixedItemLayout.this.updateWidthHeight();
                    BNFixedItemLayout.this.updateLayout();
                }
            });
        } else {
            updateWidthHeight();
            updateLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAllView() {
        View view;
        VH vhOnCreateViewHolder;
        if (this.mItemHeight <= 0 || this.mItemWidth <= 0) {
            this.isNeedUpdate = true;
            return;
        }
        int i10 = 0;
        this.isNeedUpdate = false;
        Adapter<VH> adapter = this.mAdapter;
        if (adapter == null || adapter.getItemCount() <= 0) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "updateAllView mAdapter == null || 0");
                return;
            }
            return;
        }
        if (this.mItemViewList == null) {
            this.mItemViewList = new ArrayList<>(this.mAdapter.getItemCount());
        }
        int itemCount = this.mAdapter.getItemCount();
        while (i10 < itemCount) {
            if (i10 < this.mItemViewList.size()) {
                vhOnCreateViewHolder = this.mItemViewList.get(i10);
            } else {
                vhOnCreateViewHolder = this.mAdapter.onCreateViewHolder(this);
                addView(vhOnCreateViewHolder.itemView);
                this.mItemViewList.add((VH) vhOnCreateViewHolder);
            }
            int colTotal = i10 / this.mLayoutManager.getColTotal();
            int colTotal2 = i10 % this.mLayoutManager.getColTotal();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vhOnCreateViewHolder.itemView.getLayoutParams();
            layoutParams.width = this.mItemWidth;
            layoutParams.height = this.mItemHeight;
            layoutParams.topMargin = (this.mLayoutManager.getRowMargin() + this.mItemHeight) * colTotal;
            int colTotal3 = this.mLayoutManager.getColTotal() - 1;
            LayoutManager layoutManager = this.mLayoutManager;
            if (colTotal2 == colTotal3) {
                layoutParams.setMarginStart(((layoutManager.getColMargin() + this.mItemWidth) * colTotal2) + this.mRemainderPadding);
            } else {
                layoutParams.setMarginStart((layoutManager.getColMargin() + this.mItemWidth) * colTotal2);
            }
            vhOnCreateViewHolder.itemView.requestLayout();
            this.mAdapter.onBindViewHolder(vhOnCreateViewHolder, i10);
            vhOnCreateViewHolder.itemView.setTag(Integer.valueOf(i10));
            vhOnCreateViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.BNFixedItemLayout.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (BNFixedItemLayout.this.mOnItemClickListener != null) {
                        BNFixedItemLayout.this.mOnItemClickListener.onClickItem(((Integer) view2.getTag()).intValue(), view2);
                    }
                }
            });
            i10++;
        }
        while (i10 < this.mItemViewList.size()) {
            VH vhRemove = this.mItemViewList.remove(i10);
            if (vhRemove != null && (view = vhRemove.itemView) != null) {
                removeView(view);
            }
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateLayout() {
        for (int i10 = 0; i10 < this.mItemViewList.size(); i10++) {
            VH vh2 = this.mItemViewList.get(i10);
            int colTotal = i10 / this.mLayoutManager.getColTotal();
            int colTotal2 = i10 % this.mLayoutManager.getColTotal();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) vh2.itemView.getLayoutParams();
            layoutParams.width = this.mItemWidth;
            layoutParams.height = this.mItemHeight;
            layoutParams.topMargin = (this.mLayoutManager.getRowMargin() + this.mItemHeight) * colTotal;
            int colTotal3 = this.mLayoutManager.getColTotal() - 1;
            LayoutManager layoutManager = this.mLayoutManager;
            if (colTotal2 == colTotal3) {
                layoutParams.setMarginStart(((layoutManager.getColMargin() + this.mItemWidth) * colTotal2) + this.mRemainderPadding);
            } else {
                layoutParams.setMarginStart((layoutManager.getColMargin() + this.mItemWidth) * colTotal2);
            }
            vh2.itemView.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateWidthHeight() {
        int colTotal = this.mLayoutManager.getColTotal();
        if (this.mItemWidth == -1) {
            int width = ((getWidth() - getPaddingEnd()) - getPaddingStart()) - ((colTotal - 1) * this.mLayoutManager.getColMargin());
            int i10 = width / colTotal;
            this.mItemWidth = i10;
            int i11 = width - (i10 * colTotal);
            this.mRemainderPadding = i11;
            if (i11 > 0) {
                EnumC7268i enumC7268i = EnumC7268i.COMMON;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(TAG, "mRemainderPadding:" + this.mRemainderPadding);
                }
            }
        }
        if (this.mItemHeight == -1) {
            this.mItemHeight = this.mItemWidth;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e(TAG, "setLayoutManager: " + this.mItemWidth + ", " + this.mItemHeight);
        }
        if (this.isNeedUpdate) {
            updateAllView();
        }
    }

    public VH getViewHolder(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "getViewHolder: " + i10);
        }
        ArrayList<VH> arrayList = this.mItemViewList;
        if (arrayList == null || arrayList.size() == 0 || i10 >= this.mItemViewList.size()) {
            return null;
        }
        return this.mItemViewList.get(i10);
    }

    public void setAdapter(Adapter<VH> adapter) {
        this.mAdapter = adapter;
        adapter.registerAdapterDataObserver(this.observer);
    }

    public void setLayoutManager(LayoutManager layoutManager) {
        this.mLayoutManager = layoutManager;
        this.mItemHeight = layoutManager.getItemHeight();
        this.mItemWidth = this.mLayoutManager.getItemWidth();
        int width = getWidth();
        if (this.mItemWidth > 0 || width > 0) {
            updateWidthHeight();
        } else {
            getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.baidu.navisdk.ui.widget.BNFixedItemLayout.2
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(BNFixedItemLayout.TAG, "setLayoutManager onGlobalLayout: ");
                    }
                    BNFixedItemLayout.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    BNFixedItemLayout.this.updateWidthHeight();
                }
            });
        }
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.mOnItemClickListener = onItemClickListener;
    }

    public void updateView(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "updateView: " + i10);
        }
        ArrayList<VH> arrayList = this.mItemViewList;
        if (arrayList == null || arrayList.size() == 0 || i10 >= this.mItemViewList.size()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "updateView mItemViewList == null ");
            }
        } else {
            VH vh2 = this.mItemViewList.get(i10);
            Adapter<VH> adapter = this.mAdapter;
            if (adapter != null) {
                adapter.onBindViewHolder(vh2, i10);
            }
        }
    }

    public BNFixedItemLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BNFixedItemLayout(Context context) {
        this(context, null);
    }

    public BNFixedItemLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.isNeedUpdate = false;
        this.observer = new AdapterDataObserver() { // from class: com.baidu.navisdk.ui.widget.BNFixedItemLayout.1
            @Override // com.baidu.navisdk.ui.widget.BNFixedItemLayout.AdapterDataObserver
            public void updateAllView() {
                BNFixedItemLayout.this.updateAllView();
            }

            @Override // com.baidu.navisdk.ui.widget.BNFixedItemLayout.AdapterDataObserver
            public void updateLayout() {
                BNFixedItemLayout.this.onOrientationChange();
            }

            @Override // com.baidu.navisdk.ui.widget.BNFixedItemLayout.AdapterDataObserver
            public void updateView(int i12) {
                BNFixedItemLayout.this.updateView(i12);
            }
        };
        this.mRemainderPadding = 0;
    }
}
