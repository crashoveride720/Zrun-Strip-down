package com.baidu.navisdk.p159ui.speed;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes3.dex */
public class SpeedView extends RelativeLayout {

    /* JADX INFO: renamed from: h */
    private static String f34465h = "SpeedView";

    /* JADX INFO: renamed from: a */
    private TextView f34466a;

    /* JADX INFO: renamed from: b */
    private TextView f34467b;

    /* JADX INFO: renamed from: c */
    private View f34468c;

    /* JADX INFO: renamed from: d */
    private View f34469d;

    /* JADX INFO: renamed from: e */
    private View f34470e;

    /* JADX INFO: renamed from: f */
    private View f34471f;

    /* JADX INFO: renamed from: g */
    private boolean f34472g;

    public SpeedView(Context context) {
        super(context);
        this.f34472g = false;
        m37756a(context, null);
    }

    /* JADX INFO: renamed from: a */
    private void m37756a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.SpeedView);
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.SpeedView_nsdk_speed_is_support_night_mode)) {
                this.f34472g = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.SpeedView_nsdk_speed_is_support_night_mode, false);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        m37757a(this.f34472g ? C7080b.m37782a(context, getPortraitLayoutId(), this) : JarUtils.inflate(context, getPortraitLayoutId(), this));
    }

    private Context getCtx() {
        View view = this.f34471f;
        if (view != null) {
            return view.getContext();
        }
        View view2 = this.f34470e;
        if (view2 != null) {
            return view2.getContext();
        }
        return null;
    }

    public final View getContentView() {
        return this.f34471f;
    }

    public int getPortraitLayoutId() {
        return C4662R.layout.nsdk_layout_speed;
    }

    @Deprecated
    public void setContentVisibility(int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f34465h, "setContentVisibility,visibility:" + i10);
        }
        View view = this.f34471f;
        if (view != null) {
            view.setVisibility(i10);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f34465h, "setVisibility,visibility:" + i10);
        }
    }

    public SpeedView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f34472g = false;
        m37756a(context, attributeSet);
    }

    public SpeedView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f34472g = false;
        m37756a(context, attributeSet);
    }

    /* JADX INFO: renamed from: a */
    private void m37757a(View view) {
        this.f34471f = view;
        this.f34466a = (TextView) view.findViewById(C4662R.id.bnav_rg_cp_cur_car_speed);
        this.f34468c = view.findViewById(C4662R.id.bnav_rg_cp_car_speed_bg);
        this.f34469d = view.findViewById(C4662R.id.bnav_rg_cp_cur_overspeed_anim_view);
        this.f34467b = (TextView) view.findViewById(C4662R.id.bnav_rg_cp_cur_car_speed_tv);
    }
}
