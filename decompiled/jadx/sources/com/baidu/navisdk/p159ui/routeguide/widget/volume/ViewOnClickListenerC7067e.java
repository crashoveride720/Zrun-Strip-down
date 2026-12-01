package com.baidu.navisdk.p159ui.routeguide.widget.volume;

import android.R;
import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractDialogC7061f;
import com.baidu.navisdk.p159ui.widget.BNCommonTitleBar;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.volume.e */
/* JADX INFO: loaded from: classes3.dex */
public class ViewOnClickListenerC7067e extends AbstractDialogC7061f implements View.OnClickListener {

    /* JADX INFO: renamed from: b */
    private int f34436b;

    /* JADX INFO: renamed from: c */
    private BNCommonTitleBar f34437c;

    /* JADX INFO: renamed from: d */
    private ViewGroup f34438d;

    /* JADX INFO: renamed from: e */
    private ViewGroup f34439e;

    /* JADX INFO: renamed from: f */
    private TextView f34440f;

    /* JADX INFO: renamed from: g */
    private TextView f34441g;

    /* JADX INFO: renamed from: h */
    private TextView f34442h;

    /* JADX INFO: renamed from: i */
    private TextView f34443i;

    /* JADX INFO: renamed from: j */
    private TextView f34444j;

    /* JADX INFO: renamed from: k */
    private LinearLayout f34445k;

    /* JADX INFO: renamed from: l */
    private C5978b f34446l;

    public ViewOnClickListenerC7067e(Activity activity, C5978b c5978b) {
        super(activity, R.style.Theme.Translucent.NoTitleBar);
        this.f34436b = 0;
        this.f34437c = null;
        if (Build.VERSION.SDK_INT >= 28) {
            Window window = getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
        try {
            this.f34439e = (ViewGroup) JarUtils.inflate(getContext(), C4662R.layout.nsdk_layout_rg_mapmode_bluetooth_usb_guide, null);
        } catch (Exception unused) {
            this.f34439e = null;
        }
        ViewGroup viewGroup = this.f34439e;
        if (viewGroup == null) {
            return;
        }
        this.f34446l = c5978b;
        setContentView(viewGroup);
        m37747b();
        m37746a();
    }

    /* JADX INFO: renamed from: a */
    private void m37746a() {
        ViewGroup viewGroup = this.f34438d;
        if (viewGroup == null) {
            return;
        }
        viewGroup.findViewById(C4662R.id.left_imageview).setOnClickListener(this);
        this.f34438d.setClickable(true);
    }

    /* JADX INFO: renamed from: b */
    private void m37747b() {
        ViewGroup viewGroup = this.f34439e;
        if (viewGroup == null) {
            return;
        }
        try {
            BNCommonTitleBar bNCommonTitleBar = (BNCommonTitleBar) viewGroup.findViewById(C4662R.id.title_bar);
            this.f34437c = bNCommonTitleBar;
            if (bNCommonTitleBar != null) {
                bNCommonTitleBar.setMiddleTextVisible(true);
                this.f34437c.setMiddleTextSize(18.0f);
                this.f34437c.setRightTextVisible(false);
            }
            this.f34438d = (ViewGroup) this.f34439e.findViewById(C4662R.id.nav_view_bluetooth_usb_guide_panel);
            this.f34440f = (TextView) this.f34439e.findViewById(C4662R.id.bnav_rg_bluetooth_usb_guide_problem_discription_tv);
            this.f34441g = (TextView) this.f34439e.findViewById(C4662R.id.bnav_rg_bluetooth_usb_guide_fix_discription_tv);
            this.f34442h = (TextView) this.f34439e.findViewById(C4662R.id.bnav_rg_bluetooth_usb_guide_still_no_volum_discription_tv);
            this.f34445k = (LinearLayout) this.f34439e.findViewById(C4662R.id.bnav_rg_bluetooth_usb_guide_still_no_volum_ll);
            this.f34443i = (TextView) this.f34439e.findViewById(C4662R.id.bnav_rg_bluetooth_usb_guide_subtitle_1);
            this.f34444j = (TextView) this.f34439e.findViewById(C4662R.id.bnav_rg_bluetooth_usb_guide_subtitle_2);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    private void m37748c() {
        if (C6784b.m34169g0().m34244u().mo21352h()) {
            Window window = getWindow();
            window.setStatusBarColor(0);
            window.getDecorView().setSystemUiVisibility(1280);
            window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 8192);
            window.addFlags(Integer.MIN_VALUE);
        }
        if (C6854a.m35415c().m35423b()) {
            View viewFindViewById = findViewById(C4662R.id.bnav_rg_bluetooth_usb_guide_scroll);
            if (C6828x.m34987a().m35147B() != 2) {
                viewFindViewById.setPadding(0, 0, 0, 0);
                ((LinearLayout.LayoutParams) this.f34437c.getLayoutParams()).leftMargin = 0;
                ((LinearLayout.LayoutParams) this.f34437c.getLayoutParams()).rightMargin = 0;
                this.f34437c.requestLayout();
                return;
            }
            int statusBarHeight = ScreenUtil.getInstance().getStatusBarHeight(getOwnerActivity());
            viewFindViewById.setPadding(statusBarHeight, 0, statusBarHeight, 0);
            ((LinearLayout.LayoutParams) this.f34437c.getLayoutParams()).leftMargin = statusBarHeight;
            ((LinearLayout.LayoutParams) this.f34437c.getLayoutParams()).rightMargin = statusBarHeight;
            this.f34437c.requestLayout();
        }
    }

    /* JADX INFO: renamed from: d */
    private void m37749d() {
        if (this.f34437c == null || this.f34440f == null || this.f34441g == null || this.f34442h == null) {
            return;
        }
        int i10 = this.f34436b;
        if (i10 == 1) {
            this.f34445k.setVisibility(0);
            this.f34442h.setVisibility(0);
            this.f34443i.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_bluetooth_usb_guide_fix));
            this.f34444j.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_bluetooth_usb_guide_still_no_volum));
            this.f34437c.setMiddleText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_bluetooth_guide));
            this.f34440f.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_bluetooth_guide_problem_discription));
            this.f34441g.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_bluetooth_guide_fix_discription));
            this.f34442h.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_bluetooth_guide_still_no_volum_discription));
            return;
        }
        if (i10 == 2) {
            this.f34445k.setVisibility(8);
            this.f34442h.setVisibility(8);
            this.f34437c.setMiddleText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_usb_guide));
            this.f34440f.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_usb_guide_problem_discription));
            this.f34441g.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_usb_guide_fix_discription));
            return;
        }
        if (i10 == 3) {
            this.f34445k.setVisibility(0);
            this.f34442h.setVisibility(0);
            this.f34443i.setText("导航无声：");
            this.f34444j.setText("导航声音卡顿：");
            this.f34437c.setMiddleText("声音问题说明");
            this.f34440f.setVisibility(8);
            this.f34441g.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_bluetooth_guide_quiet_sub_content_1));
            this.f34442h.setText(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_bluetooth_guide_quiet_sub_content_2));
        }
    }

    @Override // com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C5978b c5978b;
        if (view == null) {
            return;
        }
        try {
            if (view.getId() != C4662R.id.left_imageview || (c5978b = this.f34446l) == null) {
                return;
            }
            c5978b.m29098T();
        } catch (Exception unused) {
        }
    }

    @Override // com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog
    public void show() {
        super.show();
        m37748c();
        m37749d();
    }

    /* JADX INFO: renamed from: a */
    public void m37750a(int i10) {
        this.f34436b = i10;
        show();
    }
}
