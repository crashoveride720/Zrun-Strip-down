package com.baidu.navisdk.module.trucknavi.view.support.module.setting.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.trucknavi.logic.plate.C5351c;

/* JADX INFO: loaded from: classes2.dex */
public class TruckEditPlateView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private InterfaceC5357a f26178a;

    /* JADX INFO: renamed from: b */
    private TextView f26179b;

    /* JADX INFO: renamed from: c */
    private TextView f26180c;

    /* JADX INFO: renamed from: d */
    private ImageView f26181d;

    /* JADX INFO: renamed from: e */
    private ImageView f26182e;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.trucknavi.view.support.module.setting.widgets.TruckEditPlateView$a */
    public interface InterfaceC5357a {
        /* JADX INFO: renamed from: a */
        void m25685a();

        /* JADX INFO: renamed from: a */
        void m25686a(C5351c c5351c);
    }

    public TruckEditPlateView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m25682a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m25682a(Context context) {
        LayoutInflater.from(context).inflate(C4662R.layout.motor_layout_setting_edit_plate, (ViewGroup) this, true);
        this.f26180c = (TextView) findViewById(C4662R.id.motor_edit_plate_title_text);
        this.f26179b = (TextView) findViewById(C4662R.id.motor_edit_plate_tips);
        this.f26181d = (ImageView) findViewById(C4662R.id.motor_edit_plate_img);
        this.f26182e = (ImageView) findViewById(C4662R.id.motor_edit_plate_edit_img);
    }

    public void setIsSupportDayNight(boolean z10) {
    }

    public void setPlateClickListener(InterfaceC5357a interfaceC5357a) {
        this.f26178a = interfaceC5357a;
    }

    public TruckEditPlateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TruckEditPlateView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public void m25684a(C5351c c5351c) {
        InterfaceC5357a interfaceC5357a = this.f26178a;
        if (interfaceC5357a != null) {
            interfaceC5357a.m25686a(c5351c);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25683a() {
        InterfaceC5357a interfaceC5357a = this.f26178a;
        if (interfaceC5357a != null) {
            interfaceC5357a.m25685a();
        }
    }
}
