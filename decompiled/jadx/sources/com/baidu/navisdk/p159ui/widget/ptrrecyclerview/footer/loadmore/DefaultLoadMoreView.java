package com.baidu.navisdk.p159ui.widget.ptrrecyclerview.footer.loadmore;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public class DefaultLoadMoreView extends BaseLoadMoreView {
    private int mCircleOffset;
    private int mCircleSize;
    private int mProgress;
    private RectF oval;
    private Paint paint;

    public DefaultLoadMoreView(Context context, RecyclerView recyclerView) {
        super(context, recyclerView);
        this.mCircleSize = 25;
        this.mProgress = 30;
        this.mCircleOffset = 70;
        this.paint = new Paint();
        this.oval = new RectF();
        setLoadmoreString("加载中...");
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.footer.loadmore.BaseLoadMoreView
    public void onDrawLoadMore(Canvas canvas, RecyclerView recyclerView) {
        super.onDrawLoadMore(canvas, recyclerView);
        int i10 = this.mProgress + 5;
        this.mProgress = i10;
        if (i10 == 100) {
            this.mProgress = 0;
        }
        int paddingLeft = recyclerView.getPaddingLeft();
        int measuredWidth = recyclerView.getMeasuredWidth() - recyclerView.getPaddingRight();
        View childAt = recyclerView.getChildAt(recyclerView.getChildCount() - 1);
        int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C1135q) childAt.getLayoutParams())).bottomMargin + (getLoadMorePadding() / 2);
        this.paint.setAntiAlias(true);
        this.paint.setFlags(1);
        this.paint.setColor(-7829368);
        this.paint.setStrokeWidth(10.0f);
        this.paint.setStyle(Paint.Style.STROKE);
        int i11 = (measuredWidth - paddingLeft) / 2;
        canvas.drawCircle(i11 - this.mCircleOffset, bottom, this.mCircleSize, this.paint);
        this.paint.setColor(-16711936);
        RectF rectF = this.oval;
        int i12 = i11 - this.mCircleOffset;
        int i13 = this.mCircleSize;
        rectF.set(i12 - i13, bottom - i13, i12 + i13, i13 + bottom);
        canvas.drawArc(this.oval, -90.0f, (this.mProgress / 100.0f) * 360.0f, false, this.paint);
        this.paint.reset();
        this.paint.setAntiAlias(true);
        this.paint.setFlags(1);
        this.paint.setStrokeWidth(3.0f);
        this.paint.setTextSize(40.0f);
        this.paint.setColor(-16777216);
        canvas.drawText(getLoadmoreString(), i11, bottom + 10, this.paint);
    }
}
