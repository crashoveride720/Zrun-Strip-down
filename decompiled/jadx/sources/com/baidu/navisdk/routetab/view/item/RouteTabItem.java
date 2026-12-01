package com.baidu.navisdk.routetab.view.item;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.p159ui.util.C7084f;
import com.baidu.navisdk.p159ui.widget.BNLinearLayout;
import com.baidu.navisdk.p159ui.widget.BNMultiTabLabelTextView;
import com.baidu.navisdk.p159ui.widget.BNTabLabelTextView;
import com.baidu.navisdk.routetab.data.C6414b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.yellowtipdata.model.C7489b;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import p402j1.C14715a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RouteTabItem extends BNLinearLayout {

    /* JADX INFO: renamed from: a */
    protected final String f29603a;

    /* JADX INFO: renamed from: b */
    protected LinearLayout f29604b;

    /* JADX INFO: renamed from: c */
    protected LinearLayout f29605c;

    /* JADX INFO: renamed from: d */
    protected TextView f29606d;

    /* JADX INFO: renamed from: e */
    protected TextView f29607e;

    /* JADX INFO: renamed from: f */
    protected TextView f29608f;

    /* JADX INFO: renamed from: g */
    protected TextView f29609g;

    /* JADX INFO: renamed from: h */
    protected TextView f29610h;

    /* JADX INFO: renamed from: i */
    protected TextView f29611i;

    /* JADX INFO: renamed from: j */
    protected ImageView f29612j;

    /* JADX INFO: renamed from: k */
    protected ImageView f29613k;

    /* JADX INFO: renamed from: l */
    protected ImageView f29614l;

    /* JADX INFO: renamed from: m */
    protected View f29615m;

    /* JADX INFO: renamed from: n */
    protected C6414b.a f29616n;

    /* JADX INFO: renamed from: o */
    protected boolean f29617o;

    /* JADX INFO: renamed from: p */
    protected boolean f29618p;

    /* JADX INFO: renamed from: q */
    protected String f29619q;

    /* JADX INFO: renamed from: r */
    protected int f29620r;

    /* JADX INFO: renamed from: s */
    protected int f29621s;

    /* JADX INFO: renamed from: t */
    private float f29622t;

    /* JADX INFO: renamed from: u */
    protected int f29623u;

    public RouteTabItem(Context context) {
        super(context);
        this.f29603a = getTAG();
        this.f29619q = "#FF11141A";
        this.f29620r = -1;
        this.f29622t = LlmConfig.TEMPERATURE_MIN;
        m31272a(context, (AttributeSet) null);
    }

    /* JADX INFO: renamed from: b */
    private void m31273b(Context context, AttributeSet attributeSet) {
        int resourceId;
        if (context == null || attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.RouteTabItem);
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.RouteTabItem_bn_routetab_time_color) && this.f29606d != null) {
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.RouteTabItem_bn_routetab_time_color, -1);
            this.f29620r = resourceId2;
            if (resourceId2 != -1) {
                this.f29606d.setTextColor(C14715a.m76422c(context, resourceId2));
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.RouteTabItem_bn_routetab_distance_color) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.RouteTabItem_bn_routetab_distance_color, -1)) != -1) {
            ColorStateList colorStateListM76422c = C14715a.m76422c(context, resourceId);
            TextView textView = this.f29607e;
            if (textView != null) {
                textView.setTextColor(colorStateListM76422c);
            }
            TextView textView2 = this.f29608f;
            if (textView2 != null) {
                textView2.setTextColor(colorStateListM76422c);
            }
            TextView textView3 = this.f29609g;
            if (textView3 != null) {
                textView3.setTextColor(colorStateListM76422c);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo31274a();

    /* JADX INFO: renamed from: a */
    public void m31279a(int i10, BNTabLabelTextView bNTabLabelTextView) {
        int iM39534a;
        String strM39539c;
        C7489b.d dVarM39526b;
        C7489b.b bVarM39517a = C7489b.f35884a.m39517a(i10);
        if (bVarM39517a == null || !mo31283a(bVarM39517a, Boolean.valueOf(this.f29618p)) || (dVarM39526b = bVarM39517a.m39526b()) == null) {
            iM39534a = -1;
            strM39539c = "";
        } else {
            iM39534a = dVarM39526b.m39534a();
            if (isSelected()) {
                strM39539c = dVarM39526b.m39537b();
                if (!C7084f.m37827a("setTagIcon", 1000L) && !TextUtils.isEmpty(strM39539c)) {
                    C7411b.m39083r().m39087a("20.0.1.1652", getStaticVehicleType(), String.valueOf(bVarM39517a.m39528c()), String.valueOf(this.f29621s));
                }
            } else {
                strM39539c = dVarM39526b.m39539c();
                if (!C7084f.m37827a("setTagIcon", 1000L) && !TextUtils.isEmpty(strM39539c)) {
                    C7411b.m39083r().m39087a("20.0.2.1651", getStaticVehicleType(), String.valueOf(bVarM39517a.m39528c()), String.valueOf(this.f29621s));
                }
            }
        }
        bNTabLabelTextView.setLabelTagIcon(iM39534a, strM39539c);
    }

    /* JADX INFO: renamed from: c */
    public String m31287c(C6414b.a aVar) {
        int i10;
        C7489b.b bVarM39517a;
        C7489b.c cVarM39522a;
        ArrayList<C6414b.a.C21528a> arrayListM31256c = aVar.m31256c();
        for (int i11 = 0; i11 < arrayListM31256c.size(); i11++) {
            C6414b.a.C21528a c21528a = arrayListM31256c.get(i11);
            if (c21528a != null && (i10 = c21528a.f29575e) >= 0 && (bVarM39517a = C7489b.f35884a.m39517a(i10)) != null && mo31283a(bVarM39517a, Boolean.valueOf(this.f29618p)) && (cVarM39522a = bVarM39517a.m39522a()) != null) {
                String strM39530a = isSelected() ? cVarM39522a.m39530a() : cVarM39522a.m39532b();
                if (!TextUtils.isEmpty(strM39530a)) {
                    EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e(this.f29603a, "getTextColor: canTagIconShow tabType " + bVarM39517a.toString());
                    }
                    return strM39530a;
                }
            }
        }
        if (arrayListM31256c.size() > 0) {
            return isSelected() ? mo31284b(arrayListM31256c.get(0).f29574d) : mo31284b(3);
        }
        if (isSelected()) {
            this.f29619q = "#FF3377ff";
        } else {
            this.f29619q = "#FF11131A";
        }
        return this.f29619q;
    }

    /* JADX INFO: renamed from: d */
    public String m31289d(C6414b.a aVar) {
        return mo31277a(JNIGuidanceControl.getInstance().getETAInCarPage(aVar.m31258e()));
    }

    /* JADX INFO: renamed from: e */
    public String m31290e(C6414b.a aVar) {
        return String.valueOf(aVar.m31254a());
    }

    /* JADX INFO: renamed from: f */
    public String m31291f(C6414b.a aVar) {
        return String.valueOf(aVar.m31259f());
    }

    /* JADX INFO: renamed from: g */
    public String m31292g(C6414b.a aVar) {
        int iM31260g = aVar.m31260g();
        if (iM31260g <= 0 || iM31260g > 99) {
            return "";
        }
        return "个 等" + iM31260g + "分";
    }

    public String getStaticVehicleType() {
        return "0";
    }

    public abstract String getTAG();

    public int getTextBackgroundDrawable() {
        return C4662R.drawable.nsdk_drawable_car_time_text_pressed;
    }

    public int getUnSelectMaxLabels() {
        return -1;
    }

    /* JADX INFO: renamed from: h */
    public void mo31293h(C6414b.a aVar) {
        LinearLayout linearLayout = this.f29604b;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            ArrayList<C6414b.a.C21528a> arrayListM31256c = aVar.m31256c();
            int size = arrayListM31256c.size();
            if (!isSelected() && getUnSelectMaxLabels() > 0) {
                size = Math.min(getUnSelectMaxLabels(), size);
            }
            for (int i10 = 0; i10 < size; i10++) {
                BNTabLabelTextView bNTabLabelTextView = new BNTabLabelTextView(getContext());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
                if (i10 != 0) {
                    layoutParams.leftMargin = ScreenUtil.getInstance().dip2px(2);
                }
                bNTabLabelTextView.setLayoutParams(layoutParams);
                this.f29604b.addView(bNTabLabelTextView);
                if (arrayListM31256c.size() == 1 && isSelected()) {
                    bNTabLabelTextView.setText(arrayListM31256c.get(i10).f29572b, arrayListM31256c.get(i10).f29573c);
                } else {
                    bNTabLabelTextView.setText(arrayListM31256c.get(i10).f29572b);
                }
                m31279a(arrayListM31256c.get(i10).f29575e, bNTabLabelTextView);
                if (isSelected()) {
                    bNTabLabelTextView.setLabelIcon(arrayListM31256c.get(i10).f29571a);
                    if (TextUtils.isEmpty(arrayListM31256c.get(i10).f29571a)) {
                        bNTabLabelTextView.setTextColor(Color.parseColor(this.f29619q));
                        bNTabLabelTextView.setBackgroundColor(m31275a(arrayListM31256c.get(i10).f29574d));
                    } else {
                        bNTabLabelTextView.setTextColor(Color.parseColor("#FFFFFF"));
                        bNTabLabelTextView.setBackground(JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_drawable_shape_ne_tab_label_bg));
                    }
                } else {
                    bNTabLabelTextView.setLabelIcon("");
                    bNTabLabelTextView.setTextColor(Color.parseColor(this.f29619q));
                    bNTabLabelTextView.setBackgroundColor(m31275a(3));
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m31294i(C6414b.a aVar) {
        String strM31276a = m31276a(aVar);
        TextView textView = this.f29607e;
        if (textView != null) {
            textView.setText(strM31276a);
            this.f29607e.setTextColor(Color.parseColor(this.f29619q));
        }
    }

    public void initView() {
        this.f29604b = (LinearLayout) findViewById(C4662R.id.route_tab_item_describe);
        this.f29606d = (TextView) findViewById(C4662R.id.route_tab_item_time);
        this.f29605c = (LinearLayout) findViewById(C4662R.id.route_tab_time_layout);
        this.f29607e = (TextView) findViewById(C4662R.id.route_tab_item_distance);
        this.f29608f = (TextView) findViewById(C4662R.id.route_tab_item_traffic_light);
        this.f29613k = (ImageView) findViewById(C4662R.id.route_tab_item_traffic_light_image);
        this.f29610h = (TextView) findViewById(C4662R.id.route_tab_item_light_time);
        this.f29609g = (TextView) findViewById(C4662R.id.route_tab_item_tolls);
        this.f29614l = (ImageView) findViewById(C4662R.id.route_tab_item_tolls_image);
        this.f29611i = (TextView) findViewById(C4662R.id.route_tab_item_fuel_costs);
        this.f29615m = findViewById(C4662R.id.bottom_collection);
        this.f29612j = (ImageView) findViewById(C4662R.id.route_tab_item_tag);
    }

    /* JADX INFO: renamed from: j */
    public void m31295j(C6414b.a aVar) {
        String strM31285b = m31285b(aVar);
        if (this.f29611i != null) {
            int iM31257d = aVar.m31257d();
            TextView textView = this.f29611i;
            if (iM31257d <= 0) {
                textView.setVisibility(8);
                return;
            }
            textView.setVisibility(0);
            this.f29611i.setText(strM31285b);
            this.f29611i.setTextColor(Color.parseColor(this.f29619q));
        }
    }

    /* JADX INFO: renamed from: k */
    public void mo31296k(C6414b.a aVar) {
        String strM31289d = m31289d(aVar);
        TextView textView = this.f29606d;
        if (textView != null) {
            textView.setText(strM31289d);
            if (this.f29622t == LlmConfig.TEMPERATURE_MIN) {
                this.f29606d.setTextColor(Color.parseColor(this.f29619q));
            } else if (this.f29620r != -1) {
                this.f29606d.setTextColor(C14715a.m76422c(getContext(), this.f29620r));
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m31297l(C6414b.a aVar) {
        String strM31290e = m31290e(aVar);
        if (this.f29609g != null) {
            int iM31254a = aVar.m31254a();
            TextView textView = this.f29609g;
            if (iM31254a <= 0) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                this.f29609g.setText(strM31290e);
                this.f29609g.setTextColor(Color.parseColor(this.f29619q));
            }
        }
        if (this.f29614l != null) {
            int iM31254a2 = aVar.m31254a();
            ImageView imageView = this.f29614l;
            if (iM31254a2 <= 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                this.f29614l.setImageTintList(ColorStateList.valueOf(Color.parseColor(this.f29619q)));
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public void mo31298m(C6414b.a aVar) {
        TextView textView;
        String strM31292g = m31292g(aVar);
        if (this.f29610h != null) {
            if (TextUtils.isEmpty(strM31292g) || !((textView = this.f29608f) == null || textView.getVisibility() == 0)) {
                this.f29610h.setVisibility(8);
                return;
            }
            this.f29610h.setVisibility(4);
            this.f29610h.setText(strM31292g);
            this.f29610h.setTextColor(Color.parseColor(this.f29619q));
        }
    }

    public void setMidStatusScrollProgress(float f10) {
    }

    public RouteTabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29603a = getTAG();
        this.f29619q = "#FF11141A";
        this.f29620r = -1;
        this.f29622t = LlmConfig.TEMPERATURE_MIN;
        m31272a(context, attributeSet);
    }

    public RouteTabItem(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f29603a = getTAG();
        this.f29619q = "#FF11141A";
        this.f29620r = -1;
        this.f29622t = LlmConfig.TEMPERATURE_MIN;
        m31272a(context, attributeSet);
    }

    /* JADX INFO: renamed from: b */
    public String mo31284b(int i10) {
        if (i10 == 0) {
            return "#FF813E";
        }
        if (i10 == 2) {
            return "#FF6E52";
        }
        if (i10 != 4) {
            return i10 != 5 ? "#11141A" : "#377EFF";
        }
        return "#12B3B0";
    }

    /* JADX INFO: renamed from: b */
    public void m31286b() {
        ImageView imageView = this.f29612j;
        if (imageView != null) {
            imageView.setImageTintList(ColorStateList.valueOf(Color.parseColor(this.f29619q)));
        }
    }

    /* JADX INFO: renamed from: b */
    public String m31285b(C6414b.a aVar) {
        return "油费" + aVar.m31257d();
    }

    /* JADX INFO: renamed from: a */
    public String m31275a(int i10) {
        if (i10 == 0) {
            return "#19FF813E";
        }
        if (i10 == 2) {
            return "#19FF6E52";
        }
        if (i10 != 4) {
            return i10 != 5 ? "#195C6373" : "#1937C7FF";
        }
        return "#1E21D9D9";
    }

    /* JADX INFO: renamed from: a */
    private void m31272a(Context context, AttributeSet attributeSet) {
        m31280a(context);
        LayoutInflater.from(context).inflate(mo31274a(), (ViewGroup) this, true);
        initView();
        m31273b(context, attributeSet);
    }

    /* JADX INFO: renamed from: a */
    public void m31280a(Context context) {
        setOrientation(1);
    }

    /* JADX INFO: renamed from: a */
    public void m31278a(int i10, BNMultiTabLabelTextView bNMultiTabLabelTextView) {
        int iM39534a;
        String strM39539c;
        C7489b.d dVarM39526b;
        C7489b.b bVarM39517a = C7489b.f35884a.m39517a(i10);
        if (bVarM39517a != null && mo31283a(bVarM39517a, Boolean.valueOf(this.f29618p)) && (dVarM39526b = bVarM39517a.m39526b()) != null) {
            iM39534a = dVarM39526b.m39534a();
            if (isSelected()) {
                strM39539c = dVarM39526b.m39537b();
                if (!C7084f.m37827a("setTagIcon", 1000L) && !TextUtils.isEmpty(strM39539c)) {
                    C7411b.m39083r().m39087a("20.0.1.1652", getStaticVehicleType(), String.valueOf(bVarM39517a.m39528c()), String.valueOf(this.f29621s));
                }
            } else {
                strM39539c = dVarM39526b.m39539c();
                if (!C7084f.m37827a("setTagIcon", 1000L) && !TextUtils.isEmpty(strM39539c)) {
                    C7411b.m39083r().m39087a("20.0.2.1651", getStaticVehicleType(), String.valueOf(bVarM39517a.m39528c()), String.valueOf(this.f29621s));
                }
            }
        } else {
            iM39534a = -1;
            strM39539c = "";
        }
        bNMultiTabLabelTextView.setLabelTagIcon(iM39534a, strM39539c);
    }

    /* JADX INFO: renamed from: c */
    public void m31288c() {
        C6414b.a aVar = this.f29616n;
        if (aVar != null) {
            this.f29619q = m31287c(aVar);
            mo31296k(this.f29616n);
            m31294i(this.f29616n);
            m31297l(this.f29616n);
            m31281a(this.f29616n, this.f29617o);
            mo31298m(this.f29616n);
            m31295j(this.f29616n);
            mo31293h(this.f29616n);
            m31286b();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean mo31283a(C7489b.b bVar, Boolean bool) {
        return bVar.m39529d() == 0;
    }

    /* JADX INFO: renamed from: a */
    public void m31281a(C6414b.a aVar, boolean z10) {
        String strM31291f = m31291f(aVar);
        if (this.f29608f != null) {
            if (aVar.m31259f() > 0 && !z10) {
                this.f29608f.setVisibility(0);
                this.f29608f.setText(strM31291f);
                this.f29608f.setTextColor(Color.parseColor(this.f29619q));
            } else {
                this.f29608f.setVisibility(8);
            }
        }
        if (this.f29613k != null) {
            if (aVar.m31259f() > 0 && !z10) {
                this.f29613k.setVisibility(0);
                this.f29613k.setImageTintList(ColorStateList.valueOf(Color.parseColor(this.f29619q)));
            } else {
                this.f29613k.setVisibility(8);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public String mo31277a(String str) {
        return TextUtils.isEmpty(str) ? "" : str;
    }

    /* JADX INFO: renamed from: a */
    public String m31276a(C6414b.a aVar) {
        return JNIGuidanceControl.getInstance().getDistanceInCarPage(aVar.m31255b());
    }

    /* JADX INFO: renamed from: a */
    public void mo31282a(boolean z10, int i10, float f10) {
        this.f29621s = i10;
        m31288c();
    }
}
