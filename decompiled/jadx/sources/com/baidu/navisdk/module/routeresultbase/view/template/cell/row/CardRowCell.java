package com.baidu.navisdk.module.routeresultbase.view.template.cell.row;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.ui.widget.recyclerview.structure.view.IRecyclerViewLifeCycle;

/* JADX INFO: loaded from: classes2.dex */
public class CardRowCell extends LinearLayout implements IRecyclerViewLifeCycle {

    /* JADX INFO: renamed from: a */
    private TextView f26067a;

    /* JADX INFO: renamed from: b */
    private TextView f26068b;

    /* JADX INFO: renamed from: c */
    private View f26069c;

    /* JADX INFO: renamed from: d */
    private ImageView f26070d;

    /* JADX INFO: renamed from: e */
    private CardRowRightCell f26071e;

    /* JADX INFO: renamed from: f */
    private CardRowRightCell2 f26072f;

    public CardRowCell(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m25448a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m25448a(Context context) {
        View.inflate(getContext(), C4662R.layout.nsdk_layout_route_result_card_cell_row, this);
        setOrientation(0);
        this.f26069c = findViewById(C4662R.id.left_area);
        this.f26067a = (TextView) findViewById(C4662R.id.head_title);
        this.f26070d = (ImageView) findViewById(C4662R.id.head_image);
        this.f26068b = (TextView) findViewById(C4662R.id.head_sub_title);
        this.f26071e = (CardRowRightCell) findViewById(C4662R.id.right_area);
        this.f26072f = (CardRowRightCell2) findViewById(C4662R.id.right_area_style2);
    }

    public CardRowCell(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
