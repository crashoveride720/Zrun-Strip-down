package com.baidu.navisdk.p159ui.widget.recyclerview;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes3.dex */
public class RecycleViewDivider extends RecyclerView.AbstractC1133o {
    private static final int[] ATTRS = {R.attr.listDivider};
    private ColorDrawable mDivider;
    private int mDividerHeight;
    private int mOrientation;
    private Paint mPaint;
    private int mRectHeight;

    public RecycleViewDivider(Context context, int i10) {
        this.mDividerHeight = 2;
        this.mRectHeight = 2;
        if (i10 != 1 && i10 != 0) {
            C16412h0.m82600a("请输入正确的参数！");
            throw null;
        }
        this.mOrientation = i10;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(ATTRS);
        this.mDivider = new ColorDrawable(C7080b.m37796b(C4662R.color.nsdk_transparent));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0022  */
    public void drawHorizontal(Canvas canvas, RecyclerView recyclerView) {
        Canvas canvas2;
        int paddingTop = recyclerView.getPaddingTop();
        int measuredHeight = recyclerView.getMeasuredHeight() - recyclerView.getPaddingBottom();
        int childCount = recyclerView.getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = recyclerView.getChildAt(i10);
            if (shouAddDivider(recyclerView.getChildAdapterPosition(childAt))) {
                int right = childAt.getRight() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C1135q) childAt.getLayoutParams())).rightMargin;
                int i11 = this.mRectHeight;
                int i12 = this.mDividerHeight;
                int i13 = right + ((i11 - i12) / 2);
                int i14 = i12 + i13;
                ColorDrawable colorDrawable = this.mDivider;
                if (colorDrawable != null) {
                    colorDrawable.setBounds(i13, paddingTop, i14, measuredHeight);
                    this.mDivider.draw(canvas);
                }
                Paint paint = this.mPaint;
                if (paint != null) {
                    canvas2 = canvas;
                    canvas2.drawRect(i13, paddingTop, i14, measuredHeight, paint);
                } else {
                    canvas2 = canvas;
                }
            } else {
                canvas2 = canvas;
            }
            i10++;
            canvas = canvas2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0022  */
    public void drawVertical(Canvas canvas, RecyclerView recyclerView) {
        Canvas canvas2;
        int paddingLeft = recyclerView.getPaddingLeft();
        int measuredWidth = recyclerView.getMeasuredWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = recyclerView.getChildAt(i10);
            if (shouAddDivider(recyclerView.getChildAdapterPosition(childAt))) {
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C1135q) childAt.getLayoutParams())).bottomMargin;
                int i11 = this.mRectHeight;
                int i12 = this.mDividerHeight;
                int i13 = bottom + ((i11 - i12) / 2);
                int i14 = i12 + i13;
                ColorDrawable colorDrawable = this.mDivider;
                if (colorDrawable != null) {
                    colorDrawable.setBounds(paddingLeft, i13, measuredWidth, i14);
                    this.mDivider.draw(canvas);
                }
                Paint paint = this.mPaint;
                if (paint != null) {
                    canvas2 = canvas;
                    canvas2.drawRect(paddingLeft, i13, measuredWidth, i14, paint);
                } else {
                    canvas2 = canvas;
                }
            } else {
                canvas2 = canvas;
            }
            i10++;
            canvas = canvas2;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1133o
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0) {
        super.getItemOffsets(rect, view, recyclerView, c1116a0);
        if (shouAddDivider(recyclerView.getChildAdapterPosition(view))) {
            int i10 = this.mOrientation;
            int i11 = this.mRectHeight;
            if (i10 == 1) {
                rect.set(0, 0, 0, i11);
            } else {
                rect.set(0, 0, i11, 0);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1133o
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0) {
        super.onDraw(canvas, recyclerView, c1116a0);
        if (this.mOrientation == 1) {
            drawVertical(canvas, recyclerView);
        } else {
            drawHorizontal(canvas, recyclerView);
        }
    }

    public boolean shouAddDivider(int i10) {
        return true;
    }

    public RecycleViewDivider(Context context, int i10, int i11) {
        this(context, i10);
        ColorDrawable colorDrawable = new ColorDrawable(C7080b.m37796b(C4662R.color.nsdk_transparent));
        this.mDivider = colorDrawable;
        this.mDividerHeight = colorDrawable.getIntrinsicHeight();
    }

    public RecycleViewDivider(Context context, int i10, int i11, int i12) {
        this(context, i10, i11, i12, i11);
    }

    public RecycleViewDivider(Context context, int i10, int i11, int i12, int i13) {
        this(context, i10);
        this.mDividerHeight = i11;
        this.mRectHeight = i13;
        Paint paint = new Paint(1);
        this.mPaint = paint;
        paint.setColor(i12);
        this.mPaint.setStyle(Paint.Style.FILL);
    }
}
