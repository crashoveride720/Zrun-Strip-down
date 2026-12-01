package com.baidu.navisdk.module.routeresultbase.view.template.cell.routedetail;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.routeresultbase.view.support.module.routedetail.C5322a;
import com.baidu.navisdk.ui.widget.recyclerview.structure.view.IRecyclerViewLifeCycle;

/* JADX INFO: loaded from: classes2.dex */
public class RouteDetailContentCell extends RelativeLayout implements IRecyclerViewLifeCycle {

    /* JADX INFO: renamed from: a */
    private TextView f26060a;

    /* JADX INFO: renamed from: b */
    private TextView f26061b;

    /* JADX INFO: renamed from: c */
    private View f26062c;

    /* JADX INFO: renamed from: d */
    private View f26063d;

    /* JADX INFO: renamed from: e */
    private ImageView f26064e;

    /* JADX INFO: renamed from: f */
    private View f26065f;

    /* JADX INFO: renamed from: g */
    private View f26066g;

    public RouteDetailContentCell(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m25446a();
    }

    /* JADX INFO: renamed from: a */
    private void m25446a() {
        View.inflate(getContext(), C4662R.layout.nsdk_layout_route_result_detail_item_content_cell, this);
        m25447b();
    }

    /* JADX INFO: renamed from: b */
    private void m25447b() {
        this.f26060a = (TextView) findViewById(C4662R.id.tv_road_info);
        this.f26061b = (TextView) findViewById(C4662R.id.tv_action);
        this.f26064e = (ImageView) findViewById(C4662R.id.icon);
        this.f26062c = findViewById(C4662R.id.connect_line_up);
        this.f26063d = findViewById(C4662R.id.connect_line_down);
        this.f26065f = findViewById(C4662R.id.bottom_divider);
        this.f26066g = findViewById(C4662R.id.route_result_content_view);
    }

    private void setData(C5322a c5322a) {
        c5322a.m25404a();
        throw null;
    }

    public RouteDetailContentCell(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m25446a();
    }
}
