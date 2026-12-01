package com.baidu.navisdk.module.routeresultbase.view.template.cell.single;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.routeresultbase.view.template.cell.row.RowButton;
import com.baidu.navisdk.ui.widget.recyclerview.structure.view.IRecyclerViewLifeCycle;

/* JADX INFO: loaded from: classes2.dex */
public class CardSingerCell extends RelativeLayout implements IRecyclerViewLifeCycle {

    /* JADX INFO: renamed from: a */
    private TextView f26096a;

    /* JADX INFO: renamed from: b */
    private RowButton f26097b;

    /* JADX INFO: renamed from: c */
    private TextView f26098c;

    /* JADX INFO: renamed from: d */
    private ImageView f26099d;

    /* JADX INFO: renamed from: e */
    private ImageView f26100e;

    /* JADX INFO: renamed from: f */
    private ImageView f26101f;

    /* JADX INFO: renamed from: g */
    private LinearLayout f26102g;

    /* JADX INFO: renamed from: h */
    private RelativeLayout f26103h;

    /* JADX INFO: renamed from: i */
    private View f26104i;

    /* JADX INFO: renamed from: j */
    private TextView f26105j;

    public CardSingerCell(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m25453a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m25453a(Context context) {
        View.inflate(getContext(), C4662R.layout.nsdk_layout_route_result_card_cell_single, this);
        this.f26104i = findViewById(C4662R.id.single_card_layout);
        this.f26105j = (TextView) findViewById(C4662R.id.operating_text);
        this.f26096a = (TextView) findViewById(C4662R.id.content_title);
        this.f26103h = (RelativeLayout) findViewById(C4662R.id.content_sub_container);
        this.f26102g = (LinearLayout) findViewById(C4662R.id.content_sub_text_items);
        this.f26097b = (RowButton) findViewById(C4662R.id.row_button);
        this.f26098c = (TextView) findViewById(C4662R.id.sub_title);
        this.f26099d = (ImageView) findViewById(C4662R.id.background);
        this.f26100e = (ImageView) findViewById(C4662R.id.left_image);
        this.f26101f = (ImageView) findViewById(C4662R.id.left_image_sub);
    }

    public CardSingerCell(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
