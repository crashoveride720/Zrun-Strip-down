package androidx.recyclerview.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import p490n6.C16412h0;

/* JADX INFO: renamed from: androidx.recyclerview.widget.i */
/* JADX INFO: loaded from: classes.dex */
public class C1164i extends RecyclerView.AbstractC1133o {

    /* JADX INFO: renamed from: g */
    public static final int[] f5350g = {R.attr.listDivider};

    /* JADX INFO: renamed from: d */
    public Drawable f5351d;

    /* JADX INFO: renamed from: e */
    public int f5352e;

    /* JADX INFO: renamed from: f */
    public final Rect f5353f = new Rect();

    public C1164i(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f5350g);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f5351d = drawable;
        if (drawable == null) {
            Log.w("DividerItem", "@android:attr/listDivider was not set in the theme used for this DividerItemDecoration. Please set that attribute all call setDrawable()");
        }
        typedArrayObtainStyledAttributes.recycle();
        m6281c(i10);
    }

    private void drawHorizontal(Canvas canvas, RecyclerView recyclerView) {
        int height;
        int paddingTop;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingTop = recyclerView.getPaddingTop();
            height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
            canvas.clipRect(recyclerView.getPaddingLeft(), paddingTop, recyclerView.getWidth() - recyclerView.getPaddingRight(), height);
        } else {
            height = recyclerView.getHeight();
            paddingTop = 0;
        }
        int childCount = recyclerView.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            recyclerView.getLayoutManager().getDecoratedBoundsWithMargins(childAt, this.f5353f);
            int iRound = this.f5353f.right + Math.round(childAt.getTranslationX());
            this.f5351d.setBounds(iRound - this.f5351d.getIntrinsicWidth(), paddingTop, iRound, height);
            this.f5351d.draw(canvas);
        }
        canvas.restore();
    }

    private void drawVertical(Canvas canvas, RecyclerView recyclerView) {
        int width;
        int paddingLeft;
        canvas.save();
        if (recyclerView.getClipToPadding()) {
            paddingLeft = recyclerView.getPaddingLeft();
            width = recyclerView.getWidth() - recyclerView.getPaddingRight();
            canvas.clipRect(paddingLeft, recyclerView.getPaddingTop(), width, recyclerView.getHeight() - recyclerView.getPaddingBottom());
        } else {
            width = recyclerView.getWidth();
            paddingLeft = 0;
        }
        int childCount = recyclerView.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = recyclerView.getChildAt(i10);
            recyclerView.getDecoratedBoundsWithMargins(childAt, this.f5353f);
            int iRound = this.f5353f.bottom + Math.round(childAt.getTranslationY());
            this.f5351d.setBounds(paddingLeft, iRound - this.f5351d.getIntrinsicHeight(), width, iRound);
            this.f5351d.draw(canvas);
        }
        canvas.restore();
    }

    /* JADX INFO: renamed from: c */
    public void m6281c(int i10) {
        if (i10 == 0 || i10 == 1) {
            this.f5352e = i10;
        } else {
            C16412h0.m82600a("Invalid orientation. It should be either HORIZONTAL or VERTICAL");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1133o
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0) {
        Drawable drawable = this.f5351d;
        if (drawable == null) {
            rect.set(0, 0, 0, 0);
        } else if (this.f5352e == 1) {
            rect.set(0, 0, 0, drawable.getIntrinsicHeight());
        } else {
            rect.set(0, 0, drawable.getIntrinsicWidth(), 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1133o
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0) {
        if (recyclerView.getLayoutManager() == null || this.f5351d == null) {
            return;
        }
        if (this.f5352e == 1) {
            drawVertical(canvas, recyclerView);
        } else {
            drawHorizontal(canvas, recyclerView);
        }
    }
}
