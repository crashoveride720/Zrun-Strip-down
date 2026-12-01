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
public class CardRowRightCell2 extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private View f26081a;

    /* JADX INFO: renamed from: b */
    private TextView f26082b;

    /* JADX INFO: renamed from: c */
    private TextView f26083c;

    /* JADX INFO: renamed from: d */
    private ImageView f26084d;

    /* JADX INFO: renamed from: e */
    private ImageView f26085e;

    /* JADX INFO: renamed from: f */
    private RowButton f26086f;

    /* JADX INFO: renamed from: g */
    private LinearLayout f26087g;

    public CardRowRightCell2(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m25451a();
    }

    /* JADX INFO: renamed from: a */
    private void m25451a() {
        View.inflate(getContext(), C4662R.layout.nsdk_layout_route_result_card_cell_row_right2, this);
        this.f26081a = findViewById(C4662R.id.right_area_style2_container);
        this.f26084d = (ImageView) findViewById(C4662R.id.left_image);
        this.f26085e = (ImageView) findViewById(C4662R.id.left_image_sub);
        this.f26082b = (TextView) findViewById(C4662R.id.content_title);
        this.f26087g = (LinearLayout) findViewById(C4662R.id.content_sub_text_items);
        this.f26086f = (RowButton) findViewById(C4662R.id.row_button);
        this.f26083c = (TextView) findViewById(C4662R.id.sub_title);
    }

    public void setResourceColor(BaseCell baseCell) {
        InterfaceC5300a interfaceC5300a = (InterfaceC5300a) baseCell.serviceManager.getService(InterfaceC5300a.class);
        if (interfaceC5300a == null || interfaceC5300a.m25256a() != 1) {
            getContext().getResources().getColor(C4662R.color.nsdk_route_result_idss_blue);
        } else {
            getContext().getResources().getColor(C4662R.color.nsdk_route_result_idss_green);
        }
    }

    public CardRowRightCell2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public CardRowRightCell2(Context context) {
        this(context, null);
    }
}
