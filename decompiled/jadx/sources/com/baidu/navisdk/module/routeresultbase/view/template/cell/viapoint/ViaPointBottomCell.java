package com.baidu.navisdk.module.routeresultbase.view.template.cell.viapoint;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.ui.widget.recyclerview.structure.view.IRecyclerViewLifeCycle;

/* JADX INFO: loaded from: classes2.dex */
public class ViaPointBottomCell extends RelativeLayout implements IRecyclerViewLifeCycle {

    /* JADX INFO: renamed from: a */
    private TextView f26106a;

    /* JADX INFO: renamed from: b */
    private TextView f26107b;

    /* JADX INFO: renamed from: c */
    private TextView f26108c;

    /* JADX INFO: renamed from: d */
    private View f26109d;

    public ViaPointBottomCell(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m25454a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m25454a(Context context) {
        View.inflate(context, C4662R.layout.nsdk_layout_route_result_card_cell_via_point_bottom, this);
        this.f26106a = (TextView) findViewById(C4662R.id.left_button);
        this.f26107b = (TextView) findViewById(C4662R.id.count_text);
        this.f26109d = findViewById(C4662R.id.right_button);
        this.f26108c = (TextView) findViewById(C4662R.id.right_button_text);
    }

    public ViaPointBottomCell(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m25454a(context);
    }
}
