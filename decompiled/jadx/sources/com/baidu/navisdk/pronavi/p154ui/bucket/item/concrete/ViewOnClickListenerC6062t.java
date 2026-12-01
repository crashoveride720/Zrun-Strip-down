package com.baidu.navisdk.pronavi.p154ui.bucket.item.concrete;

import android.content.Context;
import android.content.res.Resources;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6803d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.BNImageView;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.bucket.config.C6002c;
import com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.t */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnClickListenerC6062t extends AbstractC6005a implements View.OnClickListener {

    /* JADX INFO: renamed from: i */
    private BNImageView f28457i;

    /* JADX INFO: renamed from: j */
    private BNImageView f28458j;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.t$a */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return true;
            }
            ViewOnClickListenerC6062t.this.m29529y();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.bucket.item.concrete.t$b */
    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return true;
            }
            ViewOnClickListenerC6062t.this.m29530z();
            return true;
        }
    }

    public ViewOnClickListenerC6062t(C5978b c5978b, C6002c c6002c, LifecycleOwner lifecycleOwner) {
        super(c5978b, c6002c, lifecycleOwner);
    }

    /* JADX INFO: renamed from: b */
    private void m29525b(boolean z10) {
        BNImageView bNImageView = this.f28458j;
        if (bNImageView != null) {
            bNImageView.setEnabled(z10);
            this.f28458j.setImageAlpha(z10 ? 255 : 51);
        }
    }

    /* JADX INFO: renamed from: d */
    private Size m29527d(int i10) {
        Resources resources = JarUtils.getResources();
        return i10 == 2 ? new Size(resources.getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_panel_btn_width), resources.getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_zoom_layout_height)) : new Size(resources.getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_panel_btn_width_new), resources.getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_zoom_layout_height_new));
    }

    /* JADX INFO: renamed from: e */
    private Size m29528e(int i10) {
        Resources resources = JarUtils.getResources();
        return i10 == 2 ? new Size(resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_24dp), resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_24dp)) : new Size(resources.getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_panel_zoomin_btn_img_width), resources.getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_panel_zoomin_btn_img_height));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public void m29529y() {
        InterfaceC7030a interfaceC7030aM29261c = m29261c();
        if (interfaceC7030aM29261c != null) {
            if (C6803d.m34416j().m34426e() >= 20 && C6784b.m34169g0().m34175E()) {
                TipTool.onCreateToastDialog(this.f28270a.mo20774a(), "已放大至最高级别");
            }
            interfaceC7030aM29261c.mo37343m();
            m29531x();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public void m29530z() {
        InterfaceC7030a interfaceC7030aM29261c = m29261c();
        if (interfaceC7030aM29261c != null) {
            interfaceC7030aM29261c.mo37323a();
            if (C6803d.m34416j().m34426e() <= 5 && C6784b.m34169g0().m34175E()) {
                TipTool.onCreateToastDialog(this.f28270a.mo20774a(), "已缩小到最小级别");
            }
            m29531x();
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: a */
    public View mo28704a(ViewGroup viewGroup, int i10, Context context, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ZoomInOutBtn", "loadBucketItem: " + i10);
        }
        View viewM37783a = C7080b.m37783a(context, C4662R.layout.nsdk_layout_rg_zoom_in_out, viewGroup, false);
        this.f28458j = (BNImageView) viewM37783a.findViewById(C4662R.id.bnav_rg_cp_zoomin);
        BNImageView bNImageView = (BNImageView) viewM37783a.findViewById(C4662R.id.bnav_rg_cp_zoomout);
        this.f28457i = bNImageView;
        bNImageView.setOnClickListener(this);
        this.f28458j.setOnClickListener(this);
        if (!m29259b(i10)) {
            onRefreshViewStyle(i10);
        }
        this.f28458j.setOnTouchListener(new a());
        this.f28457i.setOnTouchListener(new b());
        return viewM37783a;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: c */
    public int mo28706c(int i10) {
        if (!BNSettingManager.isZoomButtonVisible() || m29263f()) {
            return 8;
        }
        if (!this.f28270a.m29115f0()) {
            return m29260b(RGFSMTable.FsmState.NearbySearch) ? 0 : 8;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ZoomInOutBtn", "visibility: isRoused");
        }
        return 8;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: g */
    public boolean mo29264g() {
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ZoomInOutBtn", "onClick: " + view);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a, com.baidu.navisdk.p159ui.widget.bucket.BNBucketItem
    public void onRefreshViewStyle(int i10) {
        super.onRefreshViewStyle(i10);
        BNImageView bNImageView = this.f28458j;
        if (bNImageView != null) {
            bNImageView.changeSize(m29527d(i10), m29528e(i10));
        }
        BNImageView bNImageView2 = this.f28457i;
        if (bNImageView2 != null) {
            bNImageView2.changeSize(m29527d(i10), m29528e(i10));
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.bucket.item.AbstractC6005a
    /* JADX INFO: renamed from: q */
    public String[] mo28710q() {
        return new String[]{RGFSMTable.FsmState.Voice, RGFSMTable.FsmState.NaviReady, RGFSMTable.FsmState.ArriveDest};
    }

    /* JADX INFO: renamed from: x */
    public void m29531x() {
        int iM34426e = C6803d.m34416j().m34426e();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ZoomInOutBtn", "updateZoomButton. level = " + iM34426e);
        }
        if (iM34426e <= 4) {
            m29525b(true);
            m29526c(false);
        } else if (iM34426e >= 21) {
            m29525b(false);
            m29526c(true);
        } else {
            m29525b(true);
            m29526c(true);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m29526c(boolean z10) {
        BNImageView bNImageView = this.f28457i;
        if (bNImageView != null) {
            bNImageView.setEnabled(z10);
            this.f28457i.setImageAlpha(z10 ? 255 : 51);
        }
    }
}
