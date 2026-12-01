package com.zijun.zrun.p266ui.device.monitor;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.appcompat.widget.Toolbar;
import bm.AbstractC1697e2;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.monitor.MonitorSettingActivity;
import java.util.ArrayList;
import java.util.Iterator;
import p585ql.C17762r;
import p765yn.AbstractC20787i0;
import p765yn.C20804s;
import p789zl.C21275b0;
import to.C18908d;
import to.C18910f;
import to.C18912h;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"SetTextI18n"})
public final class MonitorSettingActivity extends AbstractActivityC12349a<AbstractC1697e2> {

    /* JADX INFO: renamed from: h */
    public boolean f70887h;

    /* JADX INFO: renamed from: i */
    public int f70888i = 60;

    /* JADX INFO: renamed from: j */
    public int f70889j;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.monitor.MonitorSettingActivity$a */
    public static final class C12573a extends OnBindView<CustomDialog> {
        public C12573a(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m68120a(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        /* JADX INFO: renamed from: b */
        public static void m68121b(MonitorSettingActivity monitorSettingActivity, WheelView wheelView, CustomDialog customDialog, View view) {
            Object currentItem = wheelView.getCurrentItem();
            currentItem.getClass();
            monitorSettingActivity.m68119S(Integer.parseInt((String) currentItem));
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            final WheelView wheelView = (WheelView) view.findViewById(R.id.wheel_view);
            C18908d c18908dM91903o = C18912h.m91903o(new C18910f(10, 240), 10);
            ArrayList arrayList = new ArrayList(C20804s.m97735v(c18908dM91903o, 10));
            Iterator<Integer> it = c18908dM91903o.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((AbstractC20787i0) it).nextInt()));
            }
            wheelView.setData(arrayList);
            wheelView.setTextColor(MonitorSettingActivity.this.getColor(R.color.theme_color));
            wheelView.setSelectedTextColor(MonitorSettingActivity.this.getColor(R.color.theme_color));
            wheelView.setCurvedEnabled(true);
            wheelView.setCurtainEnabled(true);
            wheelView.setSelectedTextBold(true);
            wheelView.setTextSize(60.0f);
            wheelView.setSelectedTextSize(60.0f);
            wheelView.setCurtainCorner(1);
            wheelView.setCurtainRadius(40.0f);
            Button button = (Button) view.findViewById(R.id.ok_bt);
            final MonitorSettingActivity monitorSettingActivity = MonitorSettingActivity.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: qm.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MonitorSettingActivity.C12573a.m68121b(monitorSettingActivity, wheelView, customDialog, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: qm.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MonitorSettingActivity.C12573a.m68120a(customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m68112K(MonitorSettingActivity monitorSettingActivity, View view) {
        monitorSettingActivity.m68117Q();
    }

    /* JADX INFO: renamed from: M */
    public static void m68113M(MonitorSettingActivity monitorSettingActivity, View view) {
        monitorSettingActivity.m68116P();
        monitorSettingActivity.finish();
    }

    /* JADX INFO: renamed from: N */
    public static void m68114N(MonitorSettingActivity monitorSettingActivity, CompoundButton compoundButton, boolean z10) {
        compoundButton.getClass();
        monitorSettingActivity.f70887h = z10;
    }

    /* JADX INFO: renamed from: P */
    public final void m68116P() {
        int i10 = this.f70889j;
        if (i10 == HealthMonitorActivity.EnumC12571b.HEART.ordinal()) {
            C21275b0 c21275b0 = C21275b0.f103086a;
            c21275b0.m99175p("heart_monitor_time", Integer.valueOf(this.f70888i));
            c21275b0.m99175p("heart_monitor_switch", Boolean.valueOf(this.f70887h));
            C17762r.f90892k1.m86958a().m86830T3(this.f70887h, this.f70888i);
            return;
        }
        if (i10 == HealthMonitorActivity.EnumC12571b.TEMPERATURE.ordinal()) {
            C21275b0 c21275b1 = C21275b0.f103086a;
            c21275b1.m99175p("temp_monitor_switch", Boolean.valueOf(this.f70887h));
            c21275b1.m99175p("temp_monitor_time", Integer.valueOf(this.f70888i));
            C17762r.f90892k1.m86958a().m86878f4(this.f70887h, this.f70888i);
            return;
        }
        if (i10 == HealthMonitorActivity.EnumC12571b.BLOOD_PRESSURE.ordinal()) {
            C21275b0 c21275b2 = C21275b0.f103086a;
            c21275b2.m99175p("blood_pressure_monitor_switch", Boolean.valueOf(this.f70887h));
            c21275b2.m99175p("blood_pressure_monitor_time", Integer.valueOf(this.f70888i));
            C17762r.f90892k1.m86958a().m86810N3(this.f70887h, this.f70888i);
            return;
        }
        if (i10 == HealthMonitorActivity.EnumC12571b.BLOOD_OXYGEN.ordinal()) {
            C21275b0 c21275b3 = C21275b0.f103086a;
            c21275b3.m99175p("blood_oxygen_monitor_switch", Boolean.valueOf(this.f70887h));
            c21275b3.m99175p("blood_oxygen_monitor_time", Integer.valueOf(this.f70888i));
            C17762r.f90892k1.m86958a().m86807M3(this.f70887h, this.f70888i);
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m68117Q() {
        CustomDialog.show(new C12573a(R.layout.single_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: R */
    public final void m68118R(int i10) {
        this.f70889j = i10;
    }

    /* JADX INFO: renamed from: S */
    public final void m68119S(int i10) {
        this.f70888i = i10;
        getMBind().f7726B.setText(i10 + "min");
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_monitor_setting;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        int i10 = this.f70889j;
        if (i10 == HealthMonitorActivity.EnumC12571b.HEART.ordinal()) {
            String string = getString(R.string.health_monitor_heart_rate);
            string.getClass();
            Toolbar toolbar = getMBind().f7727C.f8961D;
            toolbar.getClass();
            m66921J(string, toolbar);
            C21275b0 c21275b0 = C21275b0.f103086a;
            this.f70887h = c21275b0.m99167a("heart_monitor_switch", false);
            this.f70888i = c21275b0.m99171i("heart_monitor_time", 60);
        } else if (i10 == HealthMonitorActivity.EnumC12571b.TEMPERATURE.ordinal()) {
            String string2 = getString(R.string.health_monitor_body_temperature);
            string2.getClass();
            Toolbar toolbar2 = getMBind().f7727C.f8961D;
            toolbar2.getClass();
            m66921J(string2, toolbar2);
            C21275b0 c21275b1 = C21275b0.f103086a;
            this.f70887h = c21275b1.m99167a("temp_monitor_switch", false);
            this.f70888i = c21275b1.m99171i("temp_monitor_time", 60);
        } else if (i10 == HealthMonitorActivity.EnumC12571b.BLOOD_PRESSURE.ordinal()) {
            String string3 = getString(R.string.health_monitor_blood_pressure);
            string3.getClass();
            Toolbar toolbar3 = getMBind().f7727C.f8961D;
            toolbar3.getClass();
            m66921J(string3, toolbar3);
            C21275b0 c21275b2 = C21275b0.f103086a;
            this.f70887h = c21275b2.m99167a("blood_pressure_monitor_switch", false);
            this.f70888i = c21275b2.m99171i("blood_pressure_monitor_time", 60);
        } else if (i10 == HealthMonitorActivity.EnumC12571b.BLOOD_OXYGEN.ordinal()) {
            String string4 = getString(R.string.health_monitor_blood_oxygen);
            string4.getClass();
            Toolbar toolbar4 = getMBind().f7727C.f8961D;
            toolbar4.getClass();
            m66921J(string4, toolbar4);
            C21275b0 c21275b3 = C21275b0.f103086a;
            this.f70887h = c21275b3.m99167a("blood_oxygen_monitor_switch", false);
            this.f70888i = c21275b3.m99171i("blood_oxygen_monitor_time", 60);
        }
        getMBind().f7727C.f8958A.setVisibility(0);
        getMBind().f7727C.f8958A.setImageResource(R.mipmap.sure_icon);
        getMBind().f7727C.f8958A.setOnClickListener(new View.OnClickListener() { // from class: qm.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MonitorSettingActivity.m68113M(this.f91553a, view);
            }
        });
        getMBind().f7725A.setChecked(this.f70887h);
        getMBind().f7725A.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: qm.f
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                MonitorSettingActivity.m68114N(this.f91554a, compoundButton, z10);
            }
        });
        if (this.f70888i == 0) {
            this.f70888i = 30;
        }
        getMBind().f7726B.setText(this.f70888i + "min");
        getMBind().f7726B.setOnClickListener(new View.OnClickListener() { // from class: qm.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MonitorSettingActivity.m68112K(this.f91555a, view);
            }
        });
    }
}
