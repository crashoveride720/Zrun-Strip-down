package com.baidu.navisdk.p159ui.routeguide.widget.volume;

import android.R;
import android.app.Activity;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.pronavi.model.C5255k;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.volume.b */
/* JADX INFO: loaded from: classes3.dex */
public class DialogC7064b extends AbstractDialogC7065c {

    /* JADX INFO: renamed from: j */
    private static final String f34424j = "b";

    /* JADX INFO: renamed from: b */
    private RelativeLayout f34425b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f34426c;

    /* JADX INFO: renamed from: d */
    private ProgressBar f34427d;

    /* JADX INFO: renamed from: e */
    private ImageView f34428e;

    /* JADX INFO: renamed from: f */
    private View f34429f;

    /* JADX INFO: renamed from: g */
    private View f34430g;

    /* JADX INFO: renamed from: h */
    private C5978b f34431h;

    /* JADX INFO: renamed from: i */
    private final AbstractC7421f<String, String> f34432i;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.volume.b$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) DialogC7064b.this.f34432i, false);
            DialogC7064b.this.dismiss();
            C7411b.m39083r().m39087a("3.r.3", "3", null, null);
            if (DialogC7064b.this.f34431h != null) {
                DialogC7064b.this.f34431h.m29111c(3);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.volume.b$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) DialogC7064b.this.f34432i, false);
            DialogC7064b.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.volume.b$c */
    public class c extends AbstractC7421f<String, String> {
        public c(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            DialogC7064b.this.dismiss();
            if (DialogC7064b.this.f34425b == null) {
                return null;
            }
            DialogC7064b.this.f34425b.setVisibility(8);
            return null;
        }
    }

    public DialogC7064b(Activity activity, C5978b c5978b) {
        super(activity, R.style.Theme.Translucent.NoTitleBar);
        View viewInflate = null;
        this.f34432i = new c("mDisapperVolumeTask-".concat(DialogC7064b.class.getSimpleName()), null);
        try {
            viewInflate = JarUtils.inflate(activity, C4662R.layout.nsdk_layout_volume_adjust_dialog, null);
        } catch (Exception unused) {
        }
        if (viewInflate == null) {
            return;
        }
        this.f34431h = c5978b;
        setContentView(viewInflate);
        setCanceledOnTouchOutside(false);
        setCancelable(true);
        this.f34425b = (RelativeLayout) findViewById(C4662R.id.navi_rg_rl_volume);
        this.f34427d = (ProgressBar) findViewById(C4662R.id.navi_rg_pg_volume);
        this.f34428e = (ImageView) findViewById(C4662R.id.bnav_rg_volume_icon);
        this.f34426c = (LinearLayout) findViewById(C4662R.id.navi_rg_ll_volume);
        this.f34429f = findViewById(C4662R.id.navi_rg_pg_default_volume_split_line);
        View viewFindViewById = findViewById(C4662R.id.navi_rg_default_volume_describe_tv);
        this.f34430g = viewFindViewById;
        viewFindViewById.setOnClickListener(new a());
        mo37737a(C7080b.m37800b());
        this.f34425b.setOnClickListener(new b());
    }

    /* JADX INFO: renamed from: b */
    private void m37740b(boolean z10) {
        View view = this.f34429f;
        if (view == null || this.f34430g == null) {
            return;
        }
        if (!z10) {
            view.setVisibility(8);
            this.f34430g.setVisibility(8);
        } else {
            C7411b.m39083r().m39089b("3.k.2");
            this.f34429f.setVisibility(0);
            this.f34430g.setVisibility(0);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.volume.AbstractDialogC7065c
    /* JADX INFO: renamed from: a */
    public void mo37736a(int i10, int i11, int i12, int i13, boolean z10, int i14, int i15) {
        int i16;
        C5978b c5978b;
        int iM35362x;
        int iDip2px;
        LinearLayout linearLayout = this.f34426c;
        if (linearLayout == null || this.f34428e == null || this.f34427d == null) {
            if (LogUtil.LOGGABLE) {
                String str = f34424j;
                StringBuilder sb2 = new StringBuilder("showVolume,mRGLLVolume is null=");
                sb2.append(this.f34426c == null);
                sb2.append(",mRGIVVolume is null=");
                sb2.append(this.f34428e == null);
                sb2.append(",mRGPBVolume is null=");
                sb2.append(this.f34427d == null);
                LogUtil.m37974e(str, sb2.toString());
                return;
            }
            return;
        }
        if (2 == C5255k.f25691a) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
            if (m37743a()) {
                iM35362x = ScreenUtil.getInstance().dip2px(58) + (C6828x.m34987a().m35362x() / 2);
                iDip2px = iM35362x;
            } else {
                iM35362x = C6828x.m34987a().m35362x() + ScreenUtil.getInstance().dip2px(58);
                iDip2px = ScreenUtil.getInstance().dip2px(58);
            }
            layoutParams.setMargins(iM35362x, ScreenUtil.getInstance().dip2px(8), iDip2px, 0);
            this.f34426c.setLayoutParams(layoutParams);
        } else {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
            layoutParams2.setMargins(ScreenUtil.getInstance().dip2px(58), (i14 <= 0 || i15 <= 0) ? ScreenUtil.getInstance().dip2px(160) : ScreenUtil.getInstance().dip2px(8) + i14 + i15, ScreenUtil.getInstance().dip2px(58), 0);
            this.f34426c.setLayoutParams(layoutParams2);
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f34424j, "curSystemVolume = " + i10 + ", maxSystemVolume = " + i12 + ", curSystemVolume * 100 / maxSystemVolume = " + ((i10 * 100) / i12));
        }
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f34432i, false);
        ImageView imageView = this.f34428e;
        if (i10 == 0) {
            if (imageView != null) {
                imageView.setImageDrawable(C7080b.m37806f(C4662R.drawable.nsdk_drawable_rg_no_voice_icon));
            }
        } else if (imageView != null) {
            imageView.setImageDrawable(C7080b.m37806f(C4662R.drawable.nsdk_drawable_rg_voume_icon));
        }
        if (i11 == i12 && z10 && ((c5978b = this.f34431h) == null || !c5978b.m29102X())) {
            m37740b(true);
            i16 = 5000;
        } else {
            m37740b(false);
            i16 = 3000;
        }
        this.f34427d.setProgress((i10 * 100) / i12);
        this.f34425b.setVisibility(0);
        C7418c.m39119a().mo39124a(this.f34432i, new C7420e(99, 0), i16);
    }

    @Override // com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g(f34424j, "BNVolumeDefaultDialog dismiss");
        }
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f34432i, false);
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        dismiss();
        RelativeLayout relativeLayout = this.f34425b;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.volume.AbstractDialogC7065c
    /* JADX INFO: renamed from: a */
    public void mo37735a(int i10, int i11, int i12) {
        int iDip2px;
        int iM35362x;
        int iDip2px2;
        LinearLayout linearLayout = this.f34426c;
        if (2 == i10) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
            if (m37743a()) {
                iM35362x = ScreenUtil.getInstance().dip2px(58) + (C6828x.m34987a().m35362x() / 2);
                iDip2px2 = iM35362x;
            } else {
                iM35362x = C6828x.m34987a().m35362x() + ScreenUtil.getInstance().dip2px(58);
                iDip2px2 = ScreenUtil.getInstance().dip2px(58);
            }
            layoutParams.setMargins(iM35362x, ScreenUtil.getInstance().dip2px(8), iDip2px2, 0);
            this.f34426c.setLayoutParams(layoutParams);
            return;
        }
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
        if (i11 > 0 && i12 > 0) {
            iDip2px = ScreenUtil.getInstance().dip2px(8) + i11 + i12;
        } else {
            iDip2px = ScreenUtil.getInstance().dip2px(160);
        }
        layoutParams2.setMargins(ScreenUtil.getInstance().dip2px(58), iDip2px, ScreenUtil.getInstance().dip2px(58), 0);
        this.f34426c.setLayoutParams(layoutParams2);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.volume.AbstractDialogC7065c
    /* JADX INFO: renamed from: a */
    public void mo37737a(boolean z10) {
        LinearLayout linearLayout = this.f34426c;
        if (linearLayout != null) {
            linearLayout.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.bnav_common_cp_button_selector));
        }
        View view = this.f34429f;
        if (view != null) {
            if (z10) {
                view.setBackgroundColor(Color.parseColor("#d6d6d6"));
            } else {
                view.setBackgroundColor(Color.parseColor("#2b2d31"));
            }
        }
    }
}
