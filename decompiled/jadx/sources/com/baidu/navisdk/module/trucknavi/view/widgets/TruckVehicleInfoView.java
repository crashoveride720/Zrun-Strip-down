package com.baidu.navisdk.module.trucknavi.view.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.trucknavi.logic.plate.C5351c;
import com.baidu.navisdk.module.trucknavi.view.support.module.setting.widgets.TruckEditPlateView;
import com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingExplainSelectItem;
import com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingExplainSwitchItem;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes2.dex */
public class TruckVehicleInfoView extends LinearLayout implements BNSettingExplainSwitchItem.InterfaceC5373c, View.OnClickListener {

    /* JADX INFO: renamed from: a */
    private C5351c f26189a;

    /* JADX INFO: renamed from: b */
    private View f26190b;

    /* JADX INFO: renamed from: c */
    private View f26191c;

    /* JADX INFO: renamed from: d */
    private TextView f26192d;

    /* JADX INFO: renamed from: e */
    private TextView f26193e;

    /* JADX INFO: renamed from: f */
    private BNSettingExplainSelectItem f26194f;

    /* JADX INFO: renamed from: g */
    private BNSettingExplainSwitchItem f26195g;

    /* JADX INFO: renamed from: h */
    private BNSettingExplainSwitchItem f26196h;

    /* JADX INFO: renamed from: i */
    private View.OnClickListener f26197i;

    /* JADX INFO: renamed from: j */
    private BNSettingExplainSwitchItem.InterfaceC5373c f26198j;

    /* JADX INFO: renamed from: k */
    private BNSettingExplainSwitchItem.InterfaceC5373c f26199k;

    /* JADX INFO: renamed from: l */
    private TruckEditPlateView f26200l;

    /* JADX INFO: renamed from: m */
    private ImageView f26201m;

    /* JADX INFO: renamed from: n */
    private boolean f26202n;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.trucknavi.view.widgets.TruckVehicleInfoView$a */
    public class ViewOnClickListenerC5358a implements View.OnClickListener {
        public ViewOnClickListenerC5358a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id2 = view.getId();
            if (id2 == C4662R.id.truck_plate_bg || id2 == C4662R.id.truck_edit_plate_edit_img) {
                if (TruckVehicleInfoView.this.f26200l != null) {
                    TruckVehicleInfoView.this.f26200l.m25684a(TruckVehicleInfoView.this.f26189a);
                }
            } else {
                if (id2 != C4662R.id.truck_edit_plate_view || TruckVehicleInfoView.this.f26200l == null) {
                    return;
                }
                TruckVehicleInfoView.this.f26200l.m25683a();
            }
        }
    }

    public TruckVehicleInfoView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        new ViewOnClickListenerC5358a();
        m25688a(context, attributeSet);
    }

    /* JADX INFO: renamed from: a */
    private void m25688a(Context context, AttributeSet attributeSet) {
        m25690b(context, attributeSet);
        int i10 = C4662R.layout.bnav_layout_truck_setting_vehicle_info;
        if (this.f26202n) {
            C7080b.m37782a(context, i10, this);
        } else {
            JarUtils.inflate(context, i10, this);
        }
        this.f26190b = findViewById(C4662R.id.truck_info_header);
        this.f26200l = (TruckEditPlateView) findViewById(C4662R.id.truck_edit_plate_view);
        this.f26191c = findViewById(C4662R.id.truck_plate_bg);
        this.f26192d = (TextView) findViewById(C4662R.id.truck_plate_title_text);
        this.f26193e = (TextView) findViewById(C4662R.id.truck_detail);
        this.f26201m = (ImageView) findViewById(C4662R.id.truck_edit_plate_edit_img);
        this.f26194f = (BNSettingExplainSelectItem) findViewById(C4662R.id.truck_rr_navi_passport_item);
        this.f26195g = (BNSettingExplainSwitchItem) findViewById(C4662R.id.truck_nav_plate_limit_item);
        this.f26196h = (BNSettingExplainSwitchItem) findViewById(C4662R.id.truck_nav_weight_limit_item);
        this.f26194f.setOnClickListener(this);
        this.f26195g.setOnCheckedListener(this);
        this.f26196h.setOnCheckedListener(this);
        if (this.f26202n) {
            C7080b.m37787a(this, C4662R.color.nsdk_cl_bg_c);
            C7080b.m37787a(this.f26190b, C4662R.color.nsdk_cl_bg_d);
        } else {
            setBackgroundColor(JarUtils.getResources().getColor(C4662R.color.nsdk_cl_bg_c));
            this.f26190b.setBackgroundColor(JarUtils.getResources().getColor(C4662R.color.nsdk_cl_bg_d));
        }
    }

    /* JADX INFO: renamed from: b */
    private void m25690b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        if (attributeSet == null || (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.TruckVehicleInfoView)) == null) {
            return;
        }
        this.f26202n = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.f22284x5825a795, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void setLimitDescribe(boolean z10) {
        BNSettingExplainSwitchItem bNSettingExplainSwitchItem = this.f26195g;
        if (bNSettingExplainSwitchItem != null) {
            bNSettingExplainSwitchItem.setSubText(z10 ? "已为您避开限行路线和限行区域" : "开启后可避开限行路线和限行区域");
        }
    }

    private void setWeightLimitDescribe(boolean z10) {
        BNSettingExplainSwitchItem bNSettingExplainSwitchItem = this.f26196h;
        if (bNSettingExplainSwitchItem != null) {
            bNSettingExplainSwitchItem.setSubText(z10 ? "已为您避开道路限重区域" : "开启后可避开道路限重区域");
        }
    }

    public String getCurrentPlateNum() {
        C5351c c5351c = this.f26189a;
        return c5351c == null ? "" : c5351c.getPlate();
    }

    @Override // com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingExplainSwitchItem.InterfaceC5373c
    public boolean onChecked(int i10, boolean z10) {
        if (i10 == C4662R.id.truck_nav_plate_limit_item) {
            BNSettingExplainSwitchItem.InterfaceC5373c interfaceC5373c = this.f26198j;
            if (interfaceC5373c != null) {
                interfaceC5373c.onChecked(i10, z10);
            }
            setLimitDescribe(z10);
            return true;
        }
        if (i10 != C4662R.id.truck_nav_weight_limit_item) {
            return true;
        }
        BNSettingExplainSwitchItem.InterfaceC5373c interfaceC5373c2 = this.f26199k;
        if (interfaceC5373c2 != null) {
            interfaceC5373c2.onChecked(i10, z10);
        }
        setWeightLimitDescribe(z10);
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener;
        if (view.getId() != C4662R.id.truck_rr_navi_passport_item || (onClickListener = this.f26197i) == null) {
            return;
        }
        onClickListener.onClick(view);
    }

    public void setLimitCheckedListener(BNSettingExplainSwitchItem.InterfaceC5373c interfaceC5373c) {
        this.f26198j = interfaceC5373c;
    }

    public void setPassportItemClickListener(View.OnClickListener onClickListener) {
        this.f26197i = onClickListener;
    }

    public void setPlateClickListener(TruckEditPlateView.InterfaceC5357a interfaceC5357a) {
        TruckEditPlateView truckEditPlateView = this.f26200l;
        if (truckEditPlateView != null) {
            truckEditPlateView.setPlateClickListener(interfaceC5357a);
        }
    }

    public void setPlateLimitChecked(boolean z10) {
        BNSettingExplainSwitchItem bNSettingExplainSwitchItem = this.f26195g;
        if (bNSettingExplainSwitchItem != null) {
            bNSettingExplainSwitchItem.setChecked(z10);
            setLimitDescribe(z10);
        }
    }

    public void setPlateWeightLimitChecked(boolean z10) {
        if (this.f26195g != null) {
            this.f26196h.setChecked(z10);
            setWeightLimitDescribe(z10);
        }
    }

    public void setWeightLimitCheckedListener(BNSettingExplainSwitchItem.InterfaceC5373c interfaceC5373c) {
        this.f26199k = interfaceC5373c;
    }

    public TruckVehicleInfoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TruckVehicleInfoView(Context context) {
        this(context, null);
    }
}
