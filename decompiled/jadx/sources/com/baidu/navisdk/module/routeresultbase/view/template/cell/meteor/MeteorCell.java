package com.baidu.navisdk.module.routeresultbase.view.template.cell.meteor;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.ui.widget.recyclerview.structure.view.IRecyclerViewLifeCycle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class MeteorCell extends RelativeLayout implements IRecyclerViewLifeCycle {

    /* JADX INFO: renamed from: a */
    private View f26049a;

    /* JADX INFO: renamed from: b */
    private ImageView f26050b;

    /* JADX INFO: renamed from: c */
    private TextView f26051c;

    /* JADX INFO: renamed from: d */
    private TextView f26052d;

    /* JADX INFO: renamed from: e */
    private TextView f26053e;

    /* JADX INFO: renamed from: f */
    private TextView f26054f;

    /* JADX INFO: renamed from: g */
    private View f26055g;

    /* JADX INFO: renamed from: h */
    private View f26056h;

    /* JADX INFO: renamed from: i */
    private TextView f26057i;

    /* JADX INFO: renamed from: j */
    private LinearLayout f26058j;

    public MeteorCell(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new ArrayList();
        new ArrayList();
        m25444a();
    }

    /* JADX INFO: renamed from: a */
    private void m25444a() {
        View.inflate(getContext(), C4662R.layout.nsdk_layout_route_result_card_cell_meteor, this);
        this.f26049a = findViewById(C4662R.id.extreme_weather);
        this.f26050b = (ImageView) findViewById(C4662R.id.extreme_weather_icon);
        this.f26051c = (TextView) findViewById(C4662R.id.extreme_weather_high_temp);
        this.f26052d = (TextView) findViewById(C4662R.id.extreme_weather_low_temp);
        this.f26053e = (TextView) findViewById(C4662R.id.extreme_weather_eta_time);
        this.f26054f = (TextView) findViewById(C4662R.id.extreme_weather_city_name);
        this.f26056h = findViewById(C4662R.id.dest_weather_split_line);
        this.f26057i = (TextView) findViewById(C4662R.id.dest_weather_title);
        this.f26058j = (LinearLayout) findViewById(C4662R.id.dest_daily_weathers);
        this.f26055g = findViewById(C4662R.id.extreme_weather_split_line);
    }

    public MeteorCell(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        new ArrayList();
        new ArrayList();
        m25444a();
    }
}
