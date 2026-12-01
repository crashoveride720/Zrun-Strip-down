package com.baidu.navisdk.module.business;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4724i;
import com.baidu.navisdk.module.C4929a;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;

/* JADX INFO: renamed from: com.baidu.navisdk.module.business.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5004b {

    /* JADX INFO: renamed from: n */
    private static final String f23878n = "b";

    /* JADX INFO: renamed from: o */
    private static C5004b f23879o;

    /* JADX INFO: renamed from: p */
    private static Object f23880p = new Object();

    /* JADX INFO: renamed from: a */
    private boolean f23881a = true;

    /* JADX INFO: renamed from: b */
    private boolean f23882b = false;

    /* JADX INFO: renamed from: c */
    private boolean f23883c = false;

    /* JADX INFO: renamed from: d */
    private boolean f23884d = false;

    /* JADX INFO: renamed from: e */
    private View f23885e = null;

    /* JADX INFO: renamed from: f */
    private View f23886f = null;

    /* JADX INFO: renamed from: g */
    private ImageView f23887g = null;

    /* JADX INFO: renamed from: h */
    private TextView f23888h = null;

    /* JADX INFO: renamed from: i */
    private View f23889i = null;

    /* JADX INFO: renamed from: j */
    private ImageView f23890j = null;

    /* JADX INFO: renamed from: k */
    private TextView f23891k = null;

    /* JADX INFO: renamed from: l */
    private TextView f23892l = null;

    /* JADX INFO: renamed from: m */
    private HandlerC7426a f23893m = new e("BAVM");

    /* JADX INFO: renamed from: com.baidu.navisdk.module.business.b$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f23894a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f23895b;

        public a(Context context, boolean z10) {
            this.f23894a = context;
            this.f23895b = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5004b.this.m22881b(this.f23894a, this.f23895b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.business.b$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5004b.this.m22879a(false);
            C4929a.m22560i().m22568a().f23539D = true;
            C4929a.m22560i().m22568a().f23538C++;
            C7411b.m39083r().m39087a("3.n", null, null, "" + C4929a.m22560i().m22568a().f23582k);
            LogUtil.m37974e(C5004b.f23878n, "pop.onClick() receive prize.");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.business.b$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5004b.this.m22894a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.business.b$d */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C5004b.this.m22892i();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.business.b$e */
    public class e extends HandlerC7426a {
        public e(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                C5004b.this.m22891h();
                C4929a.m22560i().m22568a().m22461g();
                C4929a.m22560i().m22568a().m22460f();
                C5004b.this.f23882b = false;
                return;
            }
            if (i10 != 2) {
                return;
            }
            C5004b.this.m22890g();
            C4929a.m22560i().m22568a().m22461g();
            C4929a.m22560i().m22568a().m22460f();
            C5004b.this.f23882b = false;
        }
    }

    private C5004b() {
    }

    /* JADX INFO: renamed from: a */
    private boolean m22880a(Context context) {
        if (context == null) {
            return false;
        }
        try {
            View viewInflate = JarUtils.inflate(context, C4662R.layout.nsdk_layout_rg_mapmode_business, null);
            this.f23885e = viewInflate;
            if (viewInflate == null) {
                return false;
            }
            this.f23886f = viewInflate.findViewById(C4662R.id.nsdk_layout_rg_busi_logo_area);
            this.f23887g = (ImageView) this.f23885e.findViewById(C4662R.id.nsdk_layout_rg_busi_logo_image);
            this.f23888h = (TextView) this.f23885e.findViewById(C4662R.id.nsdk_layout_rg_busi_logo_text);
            this.f23889i = this.f23885e.findViewById(C4662R.id.nsdk_layout_rg_busi_banner_area);
            this.f23891k = (TextView) this.f23885e.findViewById(C4662R.id.nsdk_layout_rg_busi_banner_content);
            this.f23890j = (ImageView) this.f23885e.findViewById(C4662R.id.nsdk_layout_rg_busi_banner_image);
            TextView textView = (TextView) this.f23885e.findViewById(C4662R.id.nsdk_layout_rg_busi_banner_tips);
            this.f23892l = textView;
            View view = this.f23886f;
            if (view != null && this.f23887g != null && this.f23889i != null && this.f23891k != null && this.f23890j != null && textView != null) {
                view.setOnClickListener(new b());
                this.f23889i.setOnClickListener(new c());
                ViewGroup viewGroupM37992f = C7255b0.m37992f();
                if (viewGroupM37992f == null) {
                    return false;
                }
                viewGroupM37992f.removeAllViews();
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                viewGroupM37992f.setPadding(m22889f(), 0, 0, m22888e());
                viewGroupM37992f.addView(this.f23885e, layoutParams);
                boolean z10 = this.f23881a;
                if (!z10) {
                    m22896a(z10, true);
                }
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private void m22883b(boolean z10) {
        View view = this.f23889i;
        if (view != null) {
            view.setVisibility(8);
        }
        if (C4929a.m22560i().m22568a().f23588n == null) {
            return;
        }
        this.f23887g.setImageBitmap(C4929a.m22560i().m22568a().f23588n);
        this.f23886f.setVisibility(0);
        ViewGroup viewGroupM37992f = C7255b0.m37992f();
        if (viewGroupM37992f == null) {
            return;
        }
        viewGroupM37992f.setVisibility(0);
        if (!z10) {
            C4929a.m22560i().m22568a().f23537B++;
            C5003a.m22871f().m22874c();
            C7411b.m39083r().m39087a("3.m", null, null, "" + C4929a.m22560i().m22568a().f23582k);
            this.f23893m.sendEmptyMessageDelayed(1, (long) (C4929a.m22560i().m22568a().f23596r * 1000));
        }
        this.f23882b = true;
        this.f23883c = true;
        this.f23884d = false;
    }

    /* JADX INFO: renamed from: d */
    public static C5004b m22887d() {
        if (f23879o == null) {
            synchronized (f23880p) {
                try {
                    if (f23879o == null) {
                        f23879o = new C5004b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f23879o;
    }

    /* JADX INFO: renamed from: e */
    private int m22888e() {
        int widthPixels;
        double widthPixels2;
        double d10;
        int iDip2px;
        InterfaceC4724i interfaceC4724iM37995i = C7255b0.m37995i();
        String strMo21308r = interfaceC4724iM37995i != null ? interfaceC4724iM37995i.mo21308r() : null;
        if (TextUtils.isEmpty(strMo21308r)) {
            strMo21308r = RGFSMTable.FsmState.Car3D;
        }
        if (C7255b0.m38007u()) {
            if (RGFSMTable.FsmState.Car3D.equals(strMo21308r)) {
                widthPixels = ScreenUtil.getInstance().getHeightPixels() / 2;
                widthPixels2 = ScreenUtil.getInstance().getHeightPixels();
                d10 = 0.23d;
            } else {
                widthPixels = ScreenUtil.getInstance().getHeightPixels() / 2;
                iDip2px = ScreenUtil.getInstance().dip2px(64);
            }
            return (widthPixels - iDip2px) + 80;
        }
        if (RGFSMTable.FsmState.Car3D.equals(strMo21308r)) {
            widthPixels = ScreenUtil.getInstance().getWidthPixels() / 2;
            widthPixels2 = ScreenUtil.getInstance().getWidthPixels();
            d10 = 0.25d;
        } else {
            widthPixels = ScreenUtil.getInstance().getWidthPixels() / 2;
            widthPixels2 = ScreenUtil.getInstance().getWidthPixels();
            d10 = 0.1d;
        }
        iDip2px = (int) (widthPixels2 * d10);
        return (widthPixels - iDip2px) + 80;
    }

    /* JADX INFO: renamed from: f */
    private int m22889f() {
        if (C7255b0.m38007u()) {
            return 0;
        }
        return ScreenUtil.getInstance().getHeightPixels() / 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m22890g() {
        this.f23884d = false;
        this.f23882b = false;
        if (this.f23893m.hasMessages(2)) {
            this.f23893m.removeMessages(2);
        }
        View view = this.f23889i;
        if (view != null) {
            view.setVisibility(8);
        }
        LogUtil.m37974e("BusinessActivityManager", "view.hideBanner() ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m22891h() {
        this.f23883c = false;
        if (this.f23893m.hasMessages(1)) {
            this.f23893m.removeMessages(1);
        }
        View view = this.f23886f;
        if (view != null) {
            view.setVisibility(8);
        }
        LogUtil.m37974e("BusinessActivityManager", "view.hidePop() ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m22892i() {
        if (this.f23893m.hasMessages(1)) {
            this.f23893m.removeMessages(1);
        }
        if (this.f23893m.hasMessages(2)) {
            this.f23893m.removeMessages(2);
        }
        ViewGroup viewGroupM37992f = C7255b0.m37992f();
        if (viewGroupM37992f != null) {
            viewGroupM37992f.removeAllViews();
            viewGroupM37992f.setVisibility(8);
        }
        View view = this.f23885e;
        if (view != null) {
            view.setVisibility(0);
        }
        ImageView imageView = this.f23887g;
        if (imageView != null) {
            C7089k.m37846a(imageView);
            this.f23887g = null;
        }
        ImageView imageView2 = this.f23890j;
        if (imageView2 != null) {
            C7089k.m37846a(imageView2);
            this.f23890j = null;
        }
        this.f23885e = null;
        this.f23882b = false;
        this.f23883c = false;
        this.f23884d = false;
        LogUtil.m37974e("BusinessActivityManager", "view.hideViews() ");
    }

    /* JADX INFO: renamed from: j */
    private void m22893j() {
        View view = this.f23885e;
        if (view != null) {
            view.setVisibility(0);
        }
        ImageView imageView = this.f23887g;
        if (imageView != null) {
            C7089k.m37846a(imageView);
            this.f23887g = null;
        }
        ImageView imageView2 = this.f23890j;
        if (imageView2 != null) {
            C7089k.m37846a(imageView2);
            this.f23890j = null;
        }
        this.f23885e = null;
    }

    /* JADX INFO: renamed from: b */
    public boolean m22897b() {
        return this.f23882b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m22881b(Context context, boolean z10) {
        m22893j();
        if (m22880a(context)) {
            if (z10 && !this.f23883c) {
                if (this.f23884d) {
                    m22879a(z10);
                    return;
                }
                return;
            }
            m22883b(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22895a(Context context, boolean z10) {
        if ((!this.f23882b || z10) && context != null) {
            if (C4929a.m22560i().m22568a() != null && C4929a.m22560i().m22568a().f23580j) {
                if (!z10 && (C4929a.m22560i().m22568a().f23537B >= C4929a.m22560i().m22568a().f23609z || C4929a.m22560i().m22568a().f23538C >= C4929a.m22560i().m22568a().f23536A)) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e(f23878n, "showViews() no show for max. hasShowCount=" + C4929a.m22560i().m22568a().f23537B);
                        return;
                    }
                    return;
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e(f23878n, "showViews() reShowForOrientaionChanged=" + z10 + ", mIsPopShowing=" + this.f23883c + ", mIsBannerShowing=" + this.f23884d);
                }
                this.f23893m.post(new a(context, z10));
                return;
            }
            LogUtil.m37974e(f23878n, "showViews() no show for activity is not open.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m22879a(boolean z10) {
        this.f23884d = true;
        this.f23883c = false;
        View view = this.f23886f;
        if (view != null) {
            view.setVisibility(8);
        }
        if (this.f23889i != null) {
            this.f23891k.setText(C4929a.m22560i().m22568a().f23584l);
            this.f23890j.setImageBitmap(C4929a.m22560i().m22568a().f23592p);
            this.f23889i.setVisibility(0);
            this.f23890j.setVisibility(0);
            ViewGroup viewGroupM37992f = C7255b0.m37992f();
            if (viewGroupM37992f == null) {
                return;
            }
            viewGroupM37992f.setVisibility(0);
            if (z10) {
                return;
            }
            this.f23893m.sendEmptyMessageDelayed(2, C4929a.m22560i().m22568a().f23608y * 1000);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22896a(boolean z10, boolean z11) {
        if (z11 || this.f23881a != z10) {
            this.f23881a = z10;
            View view = this.f23886f;
            if (view == null || this.f23887g == null || this.f23888h == null || this.f23889i == null || this.f23891k == null || this.f23890j == null) {
                return;
            }
            view.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_rg_other_gift_popup_big));
            this.f23888h.setTextColor(C7080b.m37796b(C4662R.color.nsdk_cl_text_a));
            this.f23889i.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.nsdk_rg_other_gift_popup_big));
            this.f23892l.setTextColor(C7080b.m37796b(C4662R.color.nsdk_cl_text_c));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22894a() {
        this.f23893m.post(new d());
    }
}
