package com.baidu.navisdk.routetab.view.bar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.navtag.BNAutoScrollViewPager;
import com.baidu.navisdk.p159ui.navtag.C6712a;

/* JADX INFO: loaded from: classes2.dex */
public class MotorRRBottomBar extends AbsRRBottomBar {

    /* JADX INFO: renamed from: b */
    private View f29588b;

    /* JADX INFO: renamed from: c */
    private BNAutoScrollViewPager f29589c;

    /* JADX INFO: renamed from: d */
    private C6712a f29590d;

    /* JADX INFO: renamed from: com.baidu.navisdk.routetab.view.bar.MotorRRBottomBar$a */
    public class ViewOnClickListenerC6418a implements View.OnClickListener {
        public ViewOnClickListenerC6418a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbsRRBottomBar.InterfaceC6417b interfaceC6417b = MotorRRBottomBar.this.f29577a;
            if (interfaceC6417b != null) {
                interfaceC6417b.m31264a((AbsRRBottomBar.EnumC6416a) view.getTag());
            }
        }
    }

    public MotorRRBottomBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m31265a(context);
    }

    /* JADX INFO: renamed from: a */
    public void m31266a() {
        this.f29588b = findViewById(C4662R.id.motor_to_pro_guide);
        this.f29589c = (BNAutoScrollViewPager) findViewById(C4662R.id.to_pro_nav_tag);
        C6712a c6712a = new C6712a(getContext());
        this.f29590d = c6712a;
        this.f29589c.setAdapter(c6712a);
        View view = this.f29588b;
        if (view != null) {
            view.setOnClickListener(new ViewOnClickListenerC6418a());
            this.f29588b.setTag(AbsRRBottomBar.EnumC6416a.TO_PRO_NAV);
        }
    }

    public MotorRRBottomBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MotorRRBottomBar(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    private void m31265a(Context context) {
        LayoutInflater.from(context).inflate(C4662R.layout.nsdk_layout_motor_route_result_bottom_bar, this);
    }
}
