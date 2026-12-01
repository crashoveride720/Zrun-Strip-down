package com.baidu.navisdk.p159ui.widget;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class DivideGridItemDecoration extends RecyclerView.AbstractC1133o {
    private int childCount;
    private final Drawable mDivideDrawable;
    private final DivideParams mDivideParams;
    int spanCount;

    public static final class SpecialDivideResult {
        boolean isSpecialDivide;
        DivideParams.SpecialDivideParams mSpecialDivideParams;

        private SpecialDivideResult() {
        }
    }

    public DivideGridItemDecoration(DivideParams divideParams, Drawable drawable) {
        this.mDivideParams = divideParams;
        this.mDivideDrawable = drawable;
    }

    private void drawDivide(Canvas canvas, RecyclerView recyclerView) {
        for (int i10 = 0; i10 < this.childCount; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            SpecialDivideResult specialDivideResultIsSpecialDivide = isSpecialDivide(i10);
            drawHorizontalDivide(canvas, childAt, specialDivideResultIsSpecialDivide);
            drawVerticalDivide(canvas, childAt, specialDivideResultIsSpecialDivide);
        }
    }

    private void drawHorizontalDivide(Canvas canvas, View view, SpecialDivideResult specialDivideResult) {
        int i10;
        int i11;
        DivideParams.SpecialDivideParams specialDivideParams;
        if (specialDivideResult == null || !specialDivideResult.isSpecialDivide || (specialDivideParams = specialDivideResult.mSpecialDivideParams) == null) {
            DivideParams divideParams = this.mDivideParams;
            i10 = divideParams.dividePaddingItemLeft;
            i11 = divideParams.dividePaddingItemRight;
        } else {
            i10 = specialDivideParams.dividePaddingItemLeft;
            i11 = specialDivideParams.dividePaddingItemRight;
        }
        RecyclerView.C1135q c1135q = (RecyclerView.C1135q) view.getLayoutParams();
        int left = (view.getLeft() - ((ViewGroup.MarginLayoutParams) c1135q).leftMargin) + i10;
        int right = ((view.getRight() + ((ViewGroup.MarginLayoutParams) c1135q).rightMargin) + this.mDivideDrawable.getIntrinsicWidth()) - i11;
        int bottom = view.getBottom() + ((ViewGroup.MarginLayoutParams) c1135q).bottomMargin;
        int intrinsicHeight = this.mDivideDrawable.getIntrinsicHeight() + bottom;
        if (left >= right || !this.mDivideParams.isShowHorizontalDivide) {
            this.mDivideParams.isShowHorizontalDivide = false;
        } else {
            this.mDivideDrawable.setBounds(left, bottom, right, intrinsicHeight);
            this.mDivideDrawable.draw(canvas);
        }
    }

    private void drawVerticalDivide(Canvas canvas, View view, SpecialDivideResult specialDivideResult) {
        int i10;
        int i11;
        DivideParams.SpecialDivideParams specialDivideParams;
        if (specialDivideResult == null || !specialDivideResult.isSpecialDivide || (specialDivideParams = specialDivideResult.mSpecialDivideParams) == null) {
            DivideParams divideParams = this.mDivideParams;
            i10 = divideParams.dividePaddingItemTop;
            i11 = divideParams.dividePaddingItemBottom;
        } else {
            i10 = specialDivideParams.dividePaddingItemTop;
            i11 = specialDivideParams.dividePaddingItemBottom;
        }
        RecyclerView.C1135q c1135q = (RecyclerView.C1135q) view.getLayoutParams();
        int top = (view.getTop() - ((ViewGroup.MarginLayoutParams) c1135q).topMargin) + i10;
        int bottom = (view.getBottom() + ((ViewGroup.MarginLayoutParams) c1135q).bottomMargin) - i11;
        int right = view.getRight() + ((ViewGroup.MarginLayoutParams) c1135q).rightMargin;
        int intrinsicWidth = this.mDivideDrawable.getIntrinsicWidth() + right;
        if (top >= bottom || !this.mDivideParams.isShowVerticalDivide) {
            this.mDivideParams.isShowVerticalDivide = false;
        } else {
            this.mDivideDrawable.setBounds(right, top, intrinsicWidth, bottom);
            this.mDivideDrawable.draw(canvas);
        }
    }

    private int getSpanCount(RecyclerView recyclerView) {
        RecyclerView.AbstractC1134p layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return ((GridLayoutManager) layoutManager).m5837o();
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            return ((StaggeredGridLayoutManager) layoutManager).m6019E();
        }
        return -1;
    }

    private boolean isFirstRaw(RecyclerView recyclerView, int i10, int i11, int i12) {
        RecyclerView.AbstractC1134p layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return i10 < i11;
        }
        return (layoutManager instanceof StaggeredGridLayoutManager) && i10 < i11;
    }

    private boolean isLastColum(RecyclerView recyclerView, int i10, int i11, int i12) {
        RecyclerView.AbstractC1134p layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return (i10 + 1) % i11 == 0;
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            if (((StaggeredGridLayoutManager) layoutManager).getOrientation() == 1) {
                return (i10 + 1) % i11 == 0;
            }
            if (i10 >= i12 - (i12 % i11)) {
                return true;
            }
        }
        return false;
    }

    private boolean isLastRaw(RecyclerView recyclerView, int i10, int i11, int i12) {
        RecyclerView.AbstractC1134p layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            int i13 = i12 - 1;
            return i10 >= i13 - (i13 % i11);
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            if (((StaggeredGridLayoutManager) layoutManager).getOrientation() == 1) {
                int i14 = i12 - 1;
                return i10 >= i14 - (i14 % i11);
            }
            if ((i10 + 1) % i11 == 0) {
                return true;
            }
        }
        return false;
    }

    private SpecialDivideResult isSpecialDivide(int i10) {
        DivideParams divideParams;
        ArrayList<DivideParams.SpecialDivideParams> arrayList;
        int i11;
        int i12;
        SpecialDivideResult specialDivideResult = new SpecialDivideResult();
        specialDivideResult.isSpecialDivide = false;
        if (this.childCount > 0 && (divideParams = this.mDivideParams) != null && (arrayList = divideParams.mSpecialDivideParams) != null && !arrayList.isEmpty()) {
            for (DivideParams.SpecialDivideParams specialDivideParams : this.mDivideParams.mSpecialDivideParams) {
                int i13 = specialDivideParams.rowNum;
                if (i13 < 0 && (i12 = specialDivideParams.columNum) >= 0) {
                    if (i10 % this.spanCount == i12) {
                        specialDivideResult.isSpecialDivide = true;
                        specialDivideResult.mSpecialDivideParams = specialDivideParams;
                        return specialDivideResult;
                    }
                } else if (i13 >= 0 && specialDivideParams.columNum < 0) {
                    int i14 = this.spanCount;
                    if (i10 >= i14 * i13 && i10 < i14 * (i13 + 1)) {
                        specialDivideResult.isSpecialDivide = true;
                        specialDivideResult.mSpecialDivideParams = specialDivideParams;
                        return specialDivideResult;
                    }
                } else {
                    if (i13 < 0 || (i11 = specialDivideParams.columNum) < 0) {
                        specialDivideResult.isSpecialDivide = true;
                        specialDivideResult.mSpecialDivideParams = specialDivideParams;
                        break;
                    }
                    if (i10 == (this.spanCount * i13) + i11) {
                        specialDivideResult.isSpecialDivide = true;
                        specialDivideResult.mSpecialDivideParams = specialDivideParams;
                        return specialDivideResult;
                    }
                }
            }
        }
        return specialDivideResult;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1133o
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0) {
        if (this.mDivideParams == null || this.mDivideDrawable == null) {
            return;
        }
        this.spanCount = getSpanCount(recyclerView);
        int itemCount = recyclerView.getAdapter().getItemCount();
        int iM5948c = ((RecyclerView.C1135q) view.getLayoutParams()).m5948c();
        if (isLastRaw(recyclerView, iM5948c, this.spanCount, itemCount) && !this.mDivideParams.isShowBottomDivideInLastRow) {
            rect.set(0, 0, this.mDivideDrawable.getIntrinsicWidth(), 0);
            return;
        }
        if (isLastColum(recyclerView, iM5948c, this.spanCount, itemCount) && !this.mDivideParams.isShowRightDivideInLastColumn) {
            rect.set(0, 0, 0, this.mDivideDrawable.getIntrinsicHeight());
            return;
        }
        if (isFirstRaw(recyclerView, iM5948c, this.spanCount, itemCount)) {
            DivideParams divideParams = this.mDivideParams;
            if (divideParams.isShowTopDivideInFirstColumn) {
                rect.set(0, divideParams.isShowVerticalDivide ? this.mDivideDrawable.getIntrinsicHeight() : 0, this.mDivideParams.isShowHorizontalDivide ? this.mDivideDrawable.getIntrinsicWidth() : 0, this.mDivideParams.isShowVerticalDivide ? this.mDivideDrawable.getIntrinsicHeight() : 0);
                return;
            }
        }
        rect.set(0, 0, this.mDivideParams.isShowHorizontalDivide ? this.mDivideDrawable.getIntrinsicWidth() : 0, this.mDivideParams.isShowVerticalDivide ? this.mDivideDrawable.getIntrinsicHeight() : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1133o
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0) {
        if (this.mDivideParams == null || this.mDivideDrawable == null) {
            return;
        }
        this.childCount = recyclerView.getChildCount();
        this.spanCount = getSpanCount(recyclerView);
        drawDivide(canvas, recyclerView);
    }

    public static final class DivideParams {
        int dividePaddingItemBottom;
        int dividePaddingItemLeft;
        int dividePaddingItemRight;
        int dividePaddingItemTop;
        public ArrayList<SpecialDivideParams> mSpecialDivideParams;
        public boolean isShowHorizontalDivide = true;
        public boolean isShowVerticalDivide = true;
        public boolean isShowBottomDivideInLastRow = false;
        public boolean isShowRightDivideInLastColumn = false;
        public boolean isShowTopDivideInFirstColumn = false;

        public static final class SpecialDivideParams {
            public int columNum;
            public int dividePaddingItemBottom;
            public int dividePaddingItemLeft;
            public int dividePaddingItemRight;
            public int dividePaddingItemTop;
            public int rowNum;
        }

        public DivideParams(int i10, int i11) {
            this.dividePaddingItemLeft = i10 < 0 ? 0 : i10;
            this.dividePaddingItemRight = i10 < 0 ? 0 : i10;
            this.dividePaddingItemTop = i11 < 0 ? 0 : i11;
            this.dividePaddingItemBottom = i11 < 0 ? 0 : i11;
        }

        public DivideParams(int i10, int i11, int i12, int i13) {
            this.dividePaddingItemLeft = i10 < 0 ? 0 : i10;
            this.dividePaddingItemRight = i11 < 0 ? 0 : i11;
            this.dividePaddingItemTop = i12 < 0 ? 0 : i12;
            this.dividePaddingItemBottom = i13 < 0 ? 0 : i13;
        }
    }
}
