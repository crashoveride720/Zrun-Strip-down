package com.baidu.navisdk.p159ui.routeguide.pip;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.C4912r;
import com.baidu.navisdk.p159ui.routeguide.pip.config.C7026b;
import com.baidu.navisdk.p159ui.routeguide.pip.config.InterfaceC7025a;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.List;
import p739xn.C20232n;

/* JADX INFO: loaded from: classes3.dex */
public class RGPipView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private TextView f34154a;

    /* JADX INFO: renamed from: b */
    private TextView f34155b;

    /* JADX INFO: renamed from: c */
    private TextView f34156c;

    /* JADX INFO: renamed from: d */
    private ImageView f34157d;

    /* JADX INFO: renamed from: e */
    private RGPipConditionView f34158e;

    /* JADX INFO: renamed from: f */
    private TextView f34159f;

    /* JADX INFO: renamed from: g */
    private View f34160g;

    /* JADX INFO: renamed from: h */
    private RelativeLayout f34161h;

    /* JADX INFO: renamed from: i */
    private InterfaceC7025a f34162i;

    public RGPipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m37367a(context, null);
    }

    /* JADX INFO: renamed from: a */
    public void m37370a(InterfaceC7025a interfaceC7025a) {
        if (interfaceC7025a == null) {
            return;
        }
        this.f34162i = interfaceC7025a;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f34158e.getLayoutParams();
        layoutParams.height = interfaceC7025a.mo37413b();
        Rect rectMo37415d = interfaceC7025a.mo37415d();
        layoutParams.setMargins(rectMo37415d.left, rectMo37415d.top, rectMo37415d.right, rectMo37415d.bottom);
        this.f34158e.setCarPointSize(interfaceC7025a.mo37417f());
        this.f34158e.setLineWidth(interfaceC7025a.mo37419h());
        this.f34158e.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = this.f34161h.getLayoutParams();
        layoutParams2.height = interfaceC7025a.mo37422k();
        this.f34161h.setLayoutParams(layoutParams2);
        ViewGroup.LayoutParams layoutParams3 = this.f34157d.getLayoutParams();
        C20232n<Integer, Integer> c20232nMo37418g = interfaceC7025a.mo37418g();
        layoutParams3.width = c20232nMo37418g.m95608c().intValue();
        layoutParams3.height = c20232nMo37418g.m95609d().intValue();
        this.f34157d.setLayoutParams(layoutParams3);
        this.f34159f.setTextSize(0, interfaceC7025a.mo37414c());
        this.f34154a.setTextSize(0, interfaceC7025a.mo37416e());
        this.f34155b.setTextSize(0, interfaceC7025a.mo37411a());
        this.f34156c.setTextSize(0, interfaceC7025a.mo37421j());
    }

    /* JADX INFO: renamed from: b */
    public void m37372b() {
        this.f34159f.setVisibility(8);
        this.f34160g.setVisibility(0);
    }

    public void setRemainDistEnd(String str) {
        this.f34155b.setText(str);
    }

    public void setRemainDistStart(String str) {
        this.f34154a.setText(str);
    }

    public void setSecondLineText(String str) {
        this.f34156c.setText(str);
    }

    public void setSingleText(String str) {
        this.f34159f.setText(str);
    }

    public void setTurnIcon(Drawable drawable) {
        ImageView imageView = this.f34157d;
        if (drawable == null) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
        }
        this.f34157d.setImageDrawable(drawable);
    }

    public void setTurnIconResource(int i10) {
        this.f34157d.setImageResource(i10);
    }

    public RGPipView(Context context, InterfaceC7025a interfaceC7025a) {
        super(context);
        m37367a(context, interfaceC7025a);
    }

    /* JADX INFO: renamed from: a */
    public void m37368a() {
        this.f34159f.setVisibility(0);
        this.f34160g.setVisibility(8);
    }

    /* JADX INFO: renamed from: a */
    public void m37371a(List<C4912r> list) {
        this.f34158e.m37366a(list);
        this.f34158e.invalidate();
    }

    /* JADX INFO: renamed from: a */
    public void m37369a(double d10) {
        this.f34158e.m37365a(d10);
        this.f34158e.invalidate();
    }

    /* JADX INFO: renamed from: a */
    private void m37367a(Context context, InterfaceC7025a interfaceC7025a) {
        if (interfaceC7025a != null) {
            this.f34162i = interfaceC7025a;
        } else {
            this.f34162i = new C7026b();
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGPipView", "init: " + this.f34162i);
        }
        LayoutInflater.from(context).inflate(C4662R.layout.nsdk_layout_layout_pip, this);
        this.f34154a = (TextView) findViewById(C4662R.id.remain_start);
        this.f34155b = (TextView) findViewById(C4662R.id.remain_end);
        this.f34156c = (TextView) findViewById(C4662R.id.next_road);
        this.f34157d = (ImageView) findViewById(C4662R.id.turn_icon);
        this.f34158e = (RGPipConditionView) findViewById(C4662R.id.condition_view);
        this.f34159f = (TextView) findViewById(C4662R.id.single_text);
        this.f34160g = findViewById(C4662R.id.next_layout);
        this.f34161h = (RelativeLayout) findViewById(C4662R.id.pip_guide_layout);
        m37370a(this.f34162i);
    }
}
