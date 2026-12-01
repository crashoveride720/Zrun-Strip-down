package com.baidu.navisdk.module.routeresultbase.view.template.cell.row;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.routeresultbase.view.panel.bottom.InterfaceC5300a;
import com.baidu.navisdk.ui.widget.recyclerview.structure.BaseCell;

/* JADX INFO: loaded from: classes2.dex */
public class CardRowRightCell extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private View f26074a;

    /* JADX INFO: renamed from: b */
    private View f26075b;

    /* JADX INFO: renamed from: c */
    private TextView f26076c;

    /* JADX INFO: renamed from: d */
    private TextView f26077d;

    /* JADX INFO: renamed from: e */
    private ImageView f26078e;

    /* JADX INFO: renamed from: f */
    private RowButton f26079f;

    /* JADX INFO: renamed from: g */
    private LinearLayout f26080g;

    public CardRowRightCell(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m25450a();
    }

    /* JADX INFO: renamed from: a */
    private void m25450a() {
        View viewInflate = View.inflate(getContext(), C4662R.layout.nsdk_layout_route_result_card_cell_row_right, this);
        this.f26074a = viewInflate;
        this.f26075b = viewInflate.findViewById(C4662R.id.right_area_container);
        this.f26078e = (ImageView) findViewById(C4662R.id.left_image);
        this.f26076c = (TextView) findViewById(C4662R.id.content_title);
        this.f26080g = (LinearLayout) findViewById(C4662R.id.content_sub_text_items);
        this.f26079f = (RowButton) findViewById(C4662R.id.row_button);
        this.f26077d = (TextView) findViewById(C4662R.id.sub_title);
    }

    public void setResourceColor(BaseCell baseCell) {
        InterfaceC5300a interfaceC5300a = (InterfaceC5300a) baseCell.serviceManager.getService(InterfaceC5300a.class);
        if (interfaceC5300a == null || interfaceC5300a.m25256a() != 1) {
            getContext().getResources().getColor(C4662R.color.nsdk_route_result_idss_blue);
        } else {
            getContext().getResources().getColor(C4662R.color.nsdk_route_result_idss_green);
        }
    }

    public CardRowRightCell(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public CardRowRightCell(Context context) {
        this(context, null);
    }
}
