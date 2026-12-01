package com.baidu.navisdk.module.routeresultbase.view.template.cell.split;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.widget.BNRelativeLayout;
import com.baidu.navisdk.ui.widget.recyclerview.structure.view.IRecyclerViewLifeCycle;

/* JADX INFO: loaded from: classes2.dex */
public class SplitCell extends BNRelativeLayout implements IRecyclerViewLifeCycle {
    public SplitCell(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        init(context);
    }

    private void init(Context context) {
        View.inflate(getContext(), C4662R.layout.nsdk_layout_route_result_card_cell_split, this);
    }

    public SplitCell(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
