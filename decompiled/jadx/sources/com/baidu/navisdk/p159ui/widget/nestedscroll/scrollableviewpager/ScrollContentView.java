package com.baidu.navisdk.p159ui.widget.nestedscroll.scrollableviewpager;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.widget.BNFrameLayout;
import com.baidu.navisdk.p159ui.widget.BNLinearLayout;
import com.baidu.navisdk.util.common.ScreenUtil;

/* JADX INFO: loaded from: classes3.dex */
public class ScrollContentView extends BNLinearLayout {
    private BNFrameLayout mContentContainer;
    private BNFrameLayout mHeadContainer;
    private int mHeight;
    private BNFrameLayout mTailContainer;

    public ScrollContentView(Context context) {
        super(context);
        init();
    }

    private void init() {
        View.inflate(getContext(), C4662R.layout.nsdk_layout_scroll_content, this);
        setOrientation(1);
        this.mHeadContainer = (BNFrameLayout) findViewById(C4662R.id.head_container);
        this.mContentContainer = (BNFrameLayout) findViewById(C4662R.id.content_container);
        this.mTailContainer = (BNFrameLayout) findViewById(C4662R.id.tail_container);
    }

    public void addContent(View view, FrameLayout.LayoutParams layoutParams) {
        if (view == null) {
            return;
        }
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, -1);
        }
        this.mContentContainer.removeAllViews();
        this.mContentContainer.addView(view, layoutParams);
    }

    public void addHead(View view, FrameLayout.LayoutParams layoutParams) {
        if (view == null) {
            return;
        }
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, -2);
        }
        this.mHeadContainer.removeAllViews();
        this.mHeadContainer.addView(view, layoutParams);
    }

    public void addTail(View view, FrameLayout.LayoutParams layoutParams) {
        if (view == null) {
            return;
        }
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, -2);
        }
        this.mTailContainer.removeAllViews();
        this.mTailContainer.addView(view, layoutParams);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int heightPixels = ScreenUtil.getInstance().getHeightPixels();
        if (heightPixels != 0) {
            heightPixels = this.mHeight;
        }
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(heightPixels, MemoryConstants.f12967GB));
    }

    public void setHeight(int i10) {
        this.mHeight = i10;
    }

    public ScrollContentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public ScrollContentView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        init();
    }
}
