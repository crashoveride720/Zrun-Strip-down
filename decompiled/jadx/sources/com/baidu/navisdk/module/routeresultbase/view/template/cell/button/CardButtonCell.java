package com.baidu.navisdk.module.routeresultbase.view.template.cell.button;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.ui.widget.recyclerview.structure.view.IRecyclerViewLifeCycle;

/* JADX INFO: loaded from: classes2.dex */
public class CardButtonCell extends RelativeLayout implements IRecyclerViewLifeCycle {

    /* JADX INFO: renamed from: a */
    private TextView f26033a;

    /* JADX INFO: renamed from: b */
    private ImageView f26034b;

    /* JADX INFO: renamed from: c */
    private ImageView f26035c;

    public CardButtonCell(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m25438a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m25438a(Context context) {
        View.inflate(context, C4662R.layout.nsdk_layout_route_result_card_cell_button, this);
        setBackgroundResource(C4662R.drawable.bnav_route_result_dynamic_card_button_bg);
        this.f26033a = (TextView) findViewById(C4662R.id.button);
        this.f26034b = (ImageView) findViewById(C4662R.id.arrow);
        this.f26035c = (ImageView) findViewById(C4662R.id.left_icon);
    }

    public CardButtonCell(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
