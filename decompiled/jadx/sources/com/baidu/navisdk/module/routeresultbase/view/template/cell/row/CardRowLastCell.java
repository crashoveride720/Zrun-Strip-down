package com.baidu.navisdk.module.routeresultbase.view.template.cell.row;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.ui.widget.recyclerview.structure.view.IRecyclerViewLifeCycle;

/* JADX INFO: loaded from: classes2.dex */
public class CardRowLastCell extends LinearLayout implements IRecyclerViewLifeCycle {

    /* JADX INFO: renamed from: a */
    private TextView f26073a;

    public CardRowLastCell(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m25449a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m25449a(Context context) {
        View.inflate(getContext(), C4662R.layout.nsdk_layout_route_result_card_cell_row_last, this);
        setOrientation(1);
        this.f26073a = (TextView) findViewById(C4662R.id.text);
    }

    public CardRowLastCell(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m25449a(context);
    }
}
