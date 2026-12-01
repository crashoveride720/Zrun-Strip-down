package com.baidu.navisdk.module.routeresultbase.view.support.module.routedetail;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.ui.widget.recyclerview.structure.view.IRecyclerViewLifeCycle;

/* JADX INFO: loaded from: classes2.dex */
public class TestView extends FrameLayout implements IRecyclerViewLifeCycle {

    /* JADX INFO: renamed from: a */
    private TextView f25999a;

    public TestView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m25403a();
    }

    /* JADX INFO: renamed from: a */
    private void m25403a() {
        View.inflate(getContext(), C4662R.layout.nsdk_layout_rr_recycler_view_item_test, this);
        this.f25999a = (TextView) findViewById(C4662R.id.title);
    }

    public TestView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m25403a();
    }
}
