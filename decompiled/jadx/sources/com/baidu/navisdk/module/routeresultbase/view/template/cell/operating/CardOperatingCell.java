package com.baidu.navisdk.module.routeresultbase.view.template.cell.operating;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.ui.widget.recyclerview.structure.view.IRecyclerViewLifeCycle;

/* JADX INFO: loaded from: classes2.dex */
public class CardOperatingCell extends FrameLayout implements IRecyclerViewLifeCycle {

    /* JADX INFO: renamed from: a */
    private ImageView f26059a;

    public CardOperatingCell(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m25445a();
    }

    /* JADX INFO: renamed from: a */
    private void m25445a() {
        View.inflate(getContext(), C4662R.layout.nsdk_layout_route_result_card_cell_operating, this);
        this.f26059a = (ImageView) findViewById(C4662R.id.background);
    }

    public CardOperatingCell(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m25445a();
    }
}
