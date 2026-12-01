package com.baidu.navisdk.module.routeresultbase.view.template.cell.histogram;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.ui.widget.recyclerview.structure.view.IRecyclerViewLifeCycle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class CardHistogramCell extends RelativeLayout implements IRecyclerViewLifeCycle {

    /* JADX INFO: renamed from: a */
    private TextView f26041a;

    /* JADX INFO: renamed from: b */
    private ViewGroup f26042b;

    /* JADX INFO: renamed from: c */
    private RelativeLayout f26043c;

    /* JADX INFO: renamed from: d */
    private View f26044d;

    public CardHistogramCell(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        new ArrayList();
        m25440a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m25440a(Context context) {
        View.inflate(getContext(), C4662R.layout.nsdk_layout_route_result_card_cell_histogram, this);
        new C5333a(context);
        this.f26041a = (TextView) findViewById(C4662R.id.tag_name);
        this.f26042b = (ViewGroup) findViewById(C4662R.id.items_container);
        this.f26044d = findViewById(C4662R.id.mid_line);
        this.f26043c = (RelativeLayout) findViewById(C4662R.id.y_text_layout);
    }

    public CardHistogramCell(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
