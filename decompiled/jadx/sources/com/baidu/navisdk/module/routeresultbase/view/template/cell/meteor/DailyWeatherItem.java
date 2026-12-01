package com.baidu.navisdk.module.routeresultbase.view.template.cell.meteor;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;

/* JADX INFO: loaded from: classes2.dex */
public class DailyWeatherItem extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private TextView f26045a;

    /* JADX INFO: renamed from: b */
    private TextView f26046b;

    /* JADX INFO: renamed from: c */
    private ImageView f26047c;

    /* JADX INFO: renamed from: d */
    private TextView f26048d;

    public DailyWeatherItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m25443a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m25442a() {
        this.f26045a = (TextView) findViewById(C4662R.id.weather_day_of_the_week);
        this.f26046b = (TextView) findViewById(C4662R.id.weather_date);
        this.f26047c = (ImageView) findViewById(C4662R.id.weather_icon);
        this.f26048d = (TextView) findViewById(C4662R.id.weather_temperature);
    }

    public DailyWeatherItem(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m25443a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m25443a(Context context) {
        View.inflate(context, C4662R.layout.nsdk_layout_route_result_card_cell_future_weather_item, this);
        setOrientation(1);
        m25442a();
    }
}
