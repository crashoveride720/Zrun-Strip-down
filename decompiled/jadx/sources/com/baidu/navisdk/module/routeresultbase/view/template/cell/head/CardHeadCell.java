package com.baidu.navisdk.module.routeresultbase.view.template.cell.head;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.ui.widget.recyclerview.structure.view.IRecyclerViewLifeCycle;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes2.dex */
public class CardHeadCell extends RelativeLayout implements IRecyclerViewLifeCycle {

    /* JADX INFO: renamed from: a */
    public ImageView f26036a;

    /* JADX INFO: renamed from: b */
    public TextView f26037b;

    /* JADX INFO: renamed from: c */
    public TextView f26038c;

    /* JADX INFO: renamed from: d */
    public TextView f26039d;

    /* JADX INFO: renamed from: e */
    private CheckBox f26040e;

    static {
        ScreenUtil.getInstance().dip2px(19);
        ScreenUtil.getInstance().dip2px(14);
    }

    public CardHeadCell(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m25439a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m25439a(Context context) {
        View.inflate(getContext(), C4662R.layout.nsdk_layout_route_result_card_cell_title, this);
        this.f26036a = (ImageView) findViewById(C4662R.id.f22269iv);
        this.f26037b = (TextView) findViewById(C4662R.id.f22272tv);
        this.f26038c = (TextView) findViewById(C4662R.id.sub_tv);
        this.f26039d = (TextView) findViewById(C4662R.id.jump_btn);
        this.f26040e = (CheckBox) findViewById(C4662R.id.check_box);
        TextView textView = this.f26037b;
        if (textView != null) {
            textView.getPaint().setFakeBoldText(true);
            this.f26037b.setPivotX(LlmConfig.TEMPERATURE_MIN);
            this.f26037b.setPivotY(ScreenUtil.getInstance().dip2px(13));
        }
    }

    public CardHeadCell(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
