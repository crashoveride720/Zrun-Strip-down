package com.baidu.navisdk.p159ui.speed.interval.p166v2;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.speed.interval.InterfaceC7072a;
import com.baidu.navisdk.p159ui.speed.interval.InterfaceC7073b;
import com.baidu.navisdk.p159ui.speed.interval.RGMMIntervalSpeedBgView;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes3.dex */
public class IntervalSpeedViewV2 extends RelativeLayout {

    /* JADX INFO: renamed from: o */
    private static String f34491o = "IntervalSpeedViewV2Holder";

    /* JADX INFO: renamed from: a */
    private TextView f34492a;

    /* JADX INFO: renamed from: b */
    private TextView f34493b;

    /* JADX INFO: renamed from: c */
    private TextView f34494c;

    /* JADX INFO: renamed from: d */
    private C7074a f34495d;

    /* JADX INFO: renamed from: e */
    private View f34496e;

    /* JADX INFO: renamed from: f */
    private TextView f34497f;

    /* JADX INFO: renamed from: g */
    private TextView f34498g;

    /* JADX INFO: renamed from: h */
    private View f34499h;

    /* JADX INFO: renamed from: i */
    private View f34500i;

    /* JADX INFO: renamed from: j */
    private View f34501j;

    /* JADX INFO: renamed from: k */
    private RGMMIntervalSpeedBgView f34502k;

    /* JADX INFO: renamed from: l */
    private View f34503l;

    /* JADX INFO: renamed from: m */
    private View f34504m;

    /* JADX INFO: renamed from: n */
    private boolean f34505n;

    public IntervalSpeedViewV2(Context context) {
        super(context);
        this.f34505n = false;
        m37771a(context, null);
    }

    private int getPortraitLayoutId() {
        return C4662R.layout.bnav_interval_camera_layout;
    }

    private void setIntervalSpeedLimit(int i10) {
        TextView textView = this.f34493b;
        if (textView != null) {
            textView.setText(i10 + "");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m37772a(View view) {
        this.f34504m = view;
        this.f34502k = (RGMMIntervalSpeedBgView) view.findViewById(C4662R.id.container_bg);
        this.f34499h = view.findViewById(C4662R.id.bnav_remain_dis_container);
        this.f34501j = view.findViewById(C4662R.id.bnav_speed_limit_container);
        this.f34492a = (TextView) view.findViewById(C4662R.id.bnav_remain_dis_tv);
        this.f34494c = (TextView) view.findViewById(C4662R.id.bnav_remain_dis_desc);
        this.f34493b = (TextView) view.findViewById(C4662R.id.bnav_interval_standard_speed_tv);
        this.f34503l = view.findViewById(C4662R.id.bnav_interval_divider);
        this.f34500i = view.findViewById(C4662R.id.bnav_ivel_container);
        this.f34496e = view.findViewById(C4662R.id.bnav_interval_ave_speed_bg);
        this.f34497f = (TextView) view.findViewById(C4662R.id.bnav_interval_ave_speed_value);
        this.f34498g = (TextView) view.findViewById(C4662R.id.bnav_interval_ave_speed_tag);
        this.f34502k.setIsSupportNightMode(this.f34505n);
        C7074a c7074a = new C7074a();
        this.f34495d = c7074a;
        c7074a.m37773a(view.getContext(), this.f34502k, this.f34501j, this.f34500i, this.f34499h, view, this.f34503l);
    }

    public View getContentView() {
        return this.f34504m;
    }

    public void setAnimListener(InterfaceC7072a interfaceC7072a) {
    }

    public void setContentVisibility(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f34491o, "setContentVisibility,visibility:" + i10);
        }
        View view = this.f34504m;
        if (view != null) {
            view.setVisibility(i10);
        }
    }

    public void setIntervalSpeedCallback(InterfaceC7073b interfaceC7073b) {
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f34491o, "setVisibility,visibility:" + i10);
        }
    }

    public IntervalSpeedViewV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f34505n = false;
        m37771a(context, attributeSet);
    }

    public IntervalSpeedViewV2(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f34505n = false;
        m37771a(context, attributeSet);
    }

    /* JADX INFO: renamed from: a */
    public void m37771a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.IntervalSpeedViewV2);
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.IntervalSpeedViewV2_nsdk_interval_speed_is_support_night)) {
                this.f34505n = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.IntervalSpeedViewV2_nsdk_interval_speed_is_support_night, false);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.f34505n) {
            this.f34504m = C7080b.m37782a(context, getPortraitLayoutId(), this);
        } else {
            this.f34504m = JarUtils.inflate(context, getPortraitLayoutId(), this);
        }
        m37772a(this.f34504m);
    }
}
