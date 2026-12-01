package com.baidu.navisdk.module.routeresultbase.view.support.module.routedetail;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.ui.widget.recyclerview.structure.view.IRecyclerViewLifeCycle;

/* JADX INFO: loaded from: classes2.dex */
public class RouteDetailTitleView extends RelativeLayout implements IRecyclerViewLifeCycle {
    public RouteDetailTitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m25402a();
    }

    /* JADX INFO: renamed from: a */
    private void m25402a() {
        View.inflate(getContext(), C4662R.layout.nsdk_layout_route_result_detail_item_head, this);
    }

    public RouteDetailTitleView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m25402a();
    }
}
