package com.baidu.navisdk.module.routeresultbase.view.support.module.level;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.p159ui.widget.BNRelativeLayout;
import com.baidu.navisdk.p159ui.widget.BNScaleLevelViewPlugin;

/* JADX INFO: loaded from: classes2.dex */
public class BNRRLevelView extends BNRelativeLayout {

    /* JADX INFO: renamed from: a */
    private TextView f25883a;

    /* JADX INFO: renamed from: b */
    private TextView f25884b;

    /* JADX INFO: renamed from: c */
    private TextView f25885c;

    /* JADX INFO: renamed from: d */
    private View f25886d;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.view.support.module.level.BNRRLevelView$a */
    public class C5301a implements BNScaleLevelViewPlugin.SwitchModeCallback {
        public C5301a() {
        }

        @Override // com.baidu.navisdk.ui.widget.BNScaleLevelViewPlugin.SwitchModeCallback
        public void switchMode(int i10) {
            BNRRLevelView.this.m25257a(i10);
        }
    }

    public BNRRLevelView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        init(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m25257a(int i10) {
        View view;
        TextView textView = this.f25884b;
        if (textView == null || this.f25885c == null || this.f25883a == null || (view = this.f25886d) == null) {
            return;
        }
        if (i10 == 1) {
            textView.setVisibility(4);
            this.f25885c.setVisibility(4);
            this.f25883a.setVisibility(4);
            this.f25886d.setVisibility(0);
            return;
        }
        view.setVisibility(4);
        this.f25884b.setVisibility(0);
        this.f25885c.setVisibility(0);
        this.f25883a.setVisibility(0);
    }

    private void init(Context context) {
        LayoutInflater.from(context).inflate(C4662R.layout.nsdk_layout_route_result_level_view, (ViewGroup) this, true);
        this.f25883a = (TextView) findViewById(C4662R.id.level_tv);
        this.f25884b = (TextView) findViewById(C4662R.id.level_bg);
        this.f25885c = (TextView) findViewById(C4662R.id.level_drawable);
        this.f25886d = findViewById(C4662R.id.baidu_map_logo);
        new BNScaleLevelViewPlugin(new C5301a());
    }

    public void setCallback(InterfaceC5302a interfaceC5302a) {
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNRelativeLayout, android.view.View
    public void setVisibility(int i10) {
        if (i10 != 0 || C4666b.m20975M()) {
            super.setVisibility(i10);
        } else {
            setVisibility(8);
        }
    }

    public BNRRLevelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BNRRLevelView(Context context) {
        this(context, null);
    }
}
