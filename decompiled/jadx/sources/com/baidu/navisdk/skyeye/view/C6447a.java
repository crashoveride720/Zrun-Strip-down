package com.baidu.navisdk.skyeye.view;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.skyeye.C6433a;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.skyeye.view.a */
/* JADX INFO: loaded from: classes2.dex */
public class C6447a {

    /* JADX INFO: renamed from: m */
    private static final String f29775m = "a";

    /* JADX INFO: renamed from: a */
    private LinearLayout f29776a;

    /* JADX INFO: renamed from: b */
    private WindowManager.LayoutParams f29777b;

    /* JADX INFO: renamed from: c */
    private WindowManager f29778c;

    /* JADX INFO: renamed from: e */
    private float f29780e;

    /* JADX INFO: renamed from: f */
    private float f29781f;

    /* JADX INFO: renamed from: g */
    private float f29782g;

    /* JADX INFO: renamed from: h */
    private float f29783h;

    /* JADX INFO: renamed from: i */
    private int f29784i;

    /* JADX INFO: renamed from: d */
    private boolean f29779d = false;

    /* JADX INFO: renamed from: j */
    private float f29785j = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: k */
    private float f29786k = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: l */
    private boolean f29787l = false;

    /* JADX INFO: renamed from: com.baidu.navisdk.skyeye.view.a$a */
    public class a implements View.OnClickListener {
        public a(C6447a c6447a) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C7086h.m37839a()) {
                return;
            }
            C6433a.m31364m().m31377h();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.skyeye.view.a$b */
    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return C6447a.this.m31441a(motionEvent);
        }
    }

    public C6447a() {
        m31444e();
        m31443d();
        this.f29784i = ViewConfiguration.get(C4665a.m20958c().m20961b()).getScaledTouchSlop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m31441a(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f29780e = motionEvent.getX();
            this.f29781f = motionEvent.getY();
            this.f29785j = motionEvent.getRawX();
            this.f29786k = motionEvent.getRawY();
            this.f29787l = false;
            return false;
        }
        if (action == 1) {
            m31445f();
            return this.f29787l;
        }
        if (action != 2) {
            return false;
        }
        this.f29782g = motionEvent.getRawX();
        this.f29783h = motionEvent.getRawY() - ScreenUtil.getInstance().getStatusBarHeight(C4665a.m20958c().m20961b());
        if (Math.abs(this.f29785j - motionEvent.getRawX()) > this.f29784i || Math.abs(this.f29786k - motionEvent.getRawY()) > this.f29784i) {
            this.f29787l = true;
        }
        if (this.f29787l) {
            m31445f();
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    private void m31443d() {
        this.f29776a = new LinearLayout(C4665a.m20958c().m20959a());
        TextView textView = new TextView(C4665a.m20958c().m20959a());
        textView.setTextSize(1, 20.0f);
        textView.setText("报bug");
        this.f29776a.addView(textView);
        this.f29776a.setOrientation(0);
        this.f29776a.setGravity(17);
        this.f29776a.setBackgroundColor(-65536);
        this.f29776a.setOnClickListener(new a(this));
    }

    /* JADX INFO: renamed from: e */
    private void m31444e() {
        this.f29777b = new WindowManager.LayoutParams();
        this.f29778c = (WindowManager) C4665a.m20958c().m20959a().getSystemService("window");
        WindowManager.LayoutParams layoutParams = this.f29777b;
        layoutParams.type = 2038;
        layoutParams.format = 1;
        layoutParams.flags = 8;
        layoutParams.gravity = 51;
        layoutParams.width = ScreenUtil.getInstance().dip2px(69);
        this.f29777b.height = ScreenUtil.getInstance().dip2px(30);
    }

    /* JADX INFO: renamed from: f */
    private void m31445f() {
        WindowManager.LayoutParams layoutParams = this.f29777b;
        layoutParams.x = (int) (this.f29782g - this.f29780e);
        layoutParams.y = (int) (this.f29783h - this.f29781f);
        try {
            this.f29778c.updateViewLayout(this.f29776a, layoutParams);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m31447b() {
        return this.f29779d;
    }

    /* JADX INFO: renamed from: c */
    public boolean m31448c() {
        LogUtil.m37974e(f29775m, "show :" + m31447b());
        if (m31447b()) {
            return true;
        }
        try {
            this.f29776a.setOnTouchListener(new b());
            this.f29778c.addView(this.f29776a, this.f29777b);
            this.f29779d = true;
            return true;
        } catch (Exception e10) {
            LogUtil.m37974e(f29775m, "float excetion e:" + e10.getMessage());
            this.f29779d = false;
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m31446a() {
        LogUtil.m37974e(f29775m, "hide");
        try {
            LinearLayout linearLayout = this.f29776a;
            if (linearLayout != null && linearLayout.getParent() != null) {
                this.f29778c.removeView(this.f29776a);
            }
            this.f29779d = false;
        } catch (Exception e10) {
            LogUtil.m37974e(f29775m, "hide float excetion e:" + e10.getMessage());
        }
    }
}
