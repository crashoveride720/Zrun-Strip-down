package com.baidu.navisdk.p159ui.widget.listener;

import android.graphics.Canvas;
import androidx.recyclerview.widget.C1167l;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public class ItemTouchCallback extends C1167l.e {
    private final ItemTouchAdapter itemTouchAdapter;
    private OnDragListener onDragListener;

    public interface ItemTouchAdapter {
        boolean isItemForbidMove(RecyclerView.AbstractC1122d0 abstractC1122d0);

        boolean isItemForbidSwipe(RecyclerView.AbstractC1122d0 abstractC1122d0);

        void onFinishDrag(RecyclerView.AbstractC1122d0 abstractC1122d0);

        void onMove(RecyclerView.AbstractC1122d0 abstractC1122d0, RecyclerView.AbstractC1122d0 abstractC1122d1);

        void onStartDrag(RecyclerView.AbstractC1122d0 abstractC1122d0);

        void onSwiped(RecyclerView.AbstractC1122d0 abstractC1122d0);
    }

    public interface OnDragListener {
        void onFinishDrag(RecyclerView.AbstractC1122d0 abstractC1122d0);

        void onStartDrag(RecyclerView.AbstractC1122d0 abstractC1122d0);
    }

    public ItemTouchCallback(ItemTouchAdapter itemTouchAdapter) {
        this.itemTouchAdapter = itemTouchAdapter;
    }

    @Override // androidx.recyclerview.widget.C1167l.e
    public void clearView(RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0) {
        super.clearView(recyclerView, abstractC1122d0);
        ItemTouchAdapter itemTouchAdapter = this.itemTouchAdapter;
        if (itemTouchAdapter != null) {
            itemTouchAdapter.onFinishDrag(abstractC1122d0);
        }
        OnDragListener onDragListener = this.onDragListener;
        if (onDragListener != null) {
            onDragListener.onFinishDrag(abstractC1122d0);
        }
    }

    @Override // androidx.recyclerview.widget.C1167l.e
    public int getMovementFlags(RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0) {
        int i10 = recyclerView.getLayoutManager() instanceof GridLayoutManager ? 15 : 3;
        if (this.itemTouchAdapter.isItemForbidMove(abstractC1122d0)) {
            i10 = 0;
        }
        this.itemTouchAdapter.isItemForbidSwipe(abstractC1122d0);
        return C1167l.e.makeMovementFlags(i10, 0);
    }

    @Override // androidx.recyclerview.widget.C1167l.e
    public boolean isItemViewSwipeEnabled() {
        return super.isItemViewSwipeEnabled();
    }

    @Override // androidx.recyclerview.widget.C1167l.e
    public boolean isLongPressDragEnabled() {
        return super.isLongPressDragEnabled();
    }

    @Override // androidx.recyclerview.widget.C1167l.e
    public void onChildDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0, float f10, float f11, int i10, boolean z10) {
        if (i10 != 1) {
            super.onChildDraw(canvas, recyclerView, abstractC1122d0, f10, f11, i10, z10);
            return;
        }
        abstractC1122d0.itemView.setAlpha(1.0f - (Math.abs(f10) / abstractC1122d0.itemView.getWidth()));
        abstractC1122d0.itemView.setTranslationX(f10);
    }

    @Override // androidx.recyclerview.widget.C1167l.e
    public boolean onMove(RecyclerView recyclerView, RecyclerView.AbstractC1122d0 abstractC1122d0, RecyclerView.AbstractC1122d0 abstractC1122d1) {
        this.itemTouchAdapter.onMove(abstractC1122d0, abstractC1122d1);
        return true;
    }

    @Override // androidx.recyclerview.widget.C1167l.e
    public void onSelectedChanged(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10) {
        if (i10 != 0) {
            ItemTouchAdapter itemTouchAdapter = this.itemTouchAdapter;
            if (itemTouchAdapter != null) {
                itemTouchAdapter.onStartDrag(abstractC1122d0);
            }
            OnDragListener onDragListener = this.onDragListener;
            if (onDragListener != null) {
                onDragListener.onStartDrag(abstractC1122d0);
            }
        }
        super.onSelectedChanged(abstractC1122d0, i10);
    }

    @Override // androidx.recyclerview.widget.C1167l.e
    public void onSwiped(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10) {
        this.itemTouchAdapter.onSwiped(abstractC1122d0);
    }

    public ItemTouchCallback setOnDragListener(OnDragListener onDragListener) {
        this.onDragListener = onDragListener;
        return this;
    }
}
