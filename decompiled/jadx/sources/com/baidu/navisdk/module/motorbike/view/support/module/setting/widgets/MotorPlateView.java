package com.baidu.navisdk.module.motorbike.view.support.module.setting.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.motorbike.logic.plate.C5113c;

/* JADX INFO: loaded from: classes2.dex */
public class MotorPlateView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private C5113c f24644a;

    /* JADX INFO: renamed from: b */
    private TextView f24645b;

    /* JADX INFO: renamed from: c */
    private TextView f24646c;

    /* JADX INFO: renamed from: d */
    private ImageView f24647d;

    /* JADX INFO: renamed from: e */
    private ImageView f24648e;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.motorbike.view.support.module.setting.widgets.MotorPlateView$a */
    public interface InterfaceC5115a {
    }

    public MotorPlateView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m23631a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m23631a(Context context) {
        LayoutInflater.from(context).inflate(C4662R.layout.motor_layout_setting_edit_plate, (ViewGroup) this, true);
        this.f24646c = (TextView) findViewById(C4662R.id.motor_edit_plate_title_text);
        this.f24645b = (TextView) findViewById(C4662R.id.motor_edit_plate_tips);
        this.f24647d = (ImageView) findViewById(C4662R.id.motor_edit_plate_img);
        this.f24648e = (ImageView) findViewById(C4662R.id.motor_edit_plate_edit_img);
    }

    public String getCurrentPlateNum() {
        C5113c c5113c = this.f24644a;
        if (c5113c == null) {
            return null;
        }
        return c5113c.getPlate();
    }

    public void setIsSupportDayNight(boolean z10) {
    }

    public void setPlateClickListener(InterfaceC5115a interfaceC5115a) {
    }

    public MotorPlateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MotorPlateView(Context context) {
        this(context, null);
    }
}
