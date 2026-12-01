package com.baidu.navisdk.p159ui.routeguide.widget.volume;

import android.R;
import android.app.Activity;
import android.graphics.Color;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.pronavi.model.C5255k;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.volume.a */
/* JADX INFO: loaded from: classes3.dex */
public class DialogC7063a extends AbstractDialogC7065c {

    /* JADX INFO: renamed from: k */
    private static final String f34411k = "a";

    /* JADX INFO: renamed from: b */
    private RelativeLayout f34412b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f34413c;

    /* JADX INFO: renamed from: d */
    private ProgressBar f34414d;

    /* JADX INFO: renamed from: e */
    private ImageView f34415e;

    /* JADX INFO: renamed from: f */
    private TextView f34416f;

    /* JADX INFO: renamed from: g */
    private TextView f34417g;

    /* JADX INFO: renamed from: h */
    private View f34418h;

    /* JADX INFO: renamed from: i */
    private C5978b f34419i;

    /* JADX INFO: renamed from: j */
    private final AbstractC7421f<String, String> f34420j;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.volume.a$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) DialogC7063a.this.f34420j, false);
            DialogC7063a.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.volume.a$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view == null) {
                return;
            }
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) DialogC7063a.this.f34420j, false);
            DialogC7063a.this.dismiss();
            DialogC7063a.this.m37731a(1);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.widget.volume.a$c */
    public class c extends AbstractC7421f<String, String> {
        public c(String str, String str2) {
            super(str, str2);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            DialogC7063a.this.dismiss();
            if (DialogC7063a.this.f34412b == null) {
                return null;
            }
            DialogC7063a.this.f34412b.setVisibility(8);
            return null;
        }
    }

    public DialogC7063a(Activity activity, C5978b c5978b) {
        super(activity, R.style.Theme.Translucent.NoTitleBar);
        this.f34416f = null;
        this.f34418h = null;
        this.f34420j = new c("mDisappearVolumeTask-".concat(DialogC7063a.class.getSimpleName()), null);
        requestWindowFeature(1);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
            window.clearFlags(2);
        }
        try {
            View viewInflate = JarUtils.inflate(activity, C4662R.layout.nsdk_layout_volume_bluetooth_dialog, null);
            this.f34419i = c5978b;
            setContentView(viewInflate);
            setCanceledOnTouchOutside(false);
            setCancelable(true);
            this.f34412b = (RelativeLayout) findViewById(C4662R.id.navi_rg_rl_volume);
            this.f34414d = (ProgressBar) findViewById(C4662R.id.navi_rg_pg_volume);
            this.f34415e = (ImageView) findViewById(C4662R.id.bnav_rg_volume_icon);
            this.f34413c = (LinearLayout) findViewById(C4662R.id.navi_rg_ll_volume);
            this.f34418h = findViewById(C4662R.id.navi_rg_pg_volume_split_line);
            this.f34416f = (TextView) findViewById(C4662R.id.navi_rg_volume_describe_tv);
            this.f34417g = (TextView) findViewById(C4662R.id.volume_blue_title);
            m37734b();
            mo37737a(C7080b.m37800b());
            this.f34412b.setOnClickListener(new a());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private void m37734b() {
        TextView textView = this.f34416f;
        if (textView == null) {
            return;
        }
        textView.setOnClickListener(new b());
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.volume.AbstractDialogC7065c
    /* JADX INFO: renamed from: a */
    public void mo37736a(int i10, int i11, int i12, int i13, boolean z10, int i14, int i15) {
        int iM35362x;
        int iDip2px;
        LinearLayout linearLayout = this.f34413c;
        if (linearLayout == null || this.f34415e == null || this.f34414d == null) {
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
            this.f34413c.setLayoutParams(layoutParams);
        } else {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
            layoutParams2.setMargins(ScreenUtil.getInstance().dip2px(58), (i14 <= 0 || i15 <= 0) ? ScreenUtil.getInstance().dip2px(160) : ScreenUtil.getInstance().dip2px(8) + i14 + i15, ScreenUtil.getInstance().dip2px(58), 0);
            this.f34413c.setLayoutParams(layoutParams2);
        }
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f34420j, false);
        ImageView imageView = this.f34415e;
        if (i10 == 0) {
            if (imageView != null) {
                imageView.setImageDrawable(C7080b.m37806f(C4662R.drawable.nsdk_bluetooth_volume_icon_2));
            }
        } else if (imageView != null) {
            imageView.setImageDrawable(C7080b.m37806f(C4662R.drawable.nsdk_bluetooth_volume_icon_1));
        }
        String str = f34411k;
        StringBuilder sb2 = new StringBuilder("curSystemVolume = ");
        sb2.append(i10);
        sb2.append(", maxSystemVolume = ");
        sb2.append(i12);
        sb2.append(", curSystemVolume * 100 / maxSystemVolume = ");
        int i16 = (i10 * 100) / i12;
        sb2.append(i16);
        LogUtil.m37974e(str, sb2.toString());
        this.f34414d.setProgress(i16);
        this.f34412b.setVisibility(0);
        C7418c.m39119a().mo39124a(this.f34420j, new C7420e(99, 0), 3000L);
    }

    @Override // com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f34420j, false);
        super.dismiss();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        dismiss();
        RelativeLayout relativeLayout = this.f34412b;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.volume.AbstractDialogC7065c
    /* JADX INFO: renamed from: a */
    public void mo37735a(int i10, int i11, int i12) {
        int iDip2px;
        int iM35362x;
        int iDip2px2;
        LinearLayout linearLayout = this.f34413c;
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
            this.f34413c.setLayoutParams(layoutParams);
            return;
        }
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
        if (i11 > 0 && i12 > 0) {
            iDip2px = ScreenUtil.getInstance().dip2px(8) + i11 + i12;
        } else {
            iDip2px = ScreenUtil.getInstance().dip2px(160);
        }
        layoutParams2.setMargins(ScreenUtil.getInstance().dip2px(58), iDip2px, ScreenUtil.getInstance().dip2px(58), 0);
        this.f34413c.setLayoutParams(layoutParams2);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.volume.AbstractDialogC7065c
    /* JADX INFO: renamed from: a */
    public void mo37737a(boolean z10) {
        LinearLayout linearLayout = this.f34413c;
        if (linearLayout != null) {
            linearLayout.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.bnav_common_cp_button_selector));
        }
        View view = this.f34418h;
        if (view != null) {
            if (z10) {
                view.setBackgroundColor(Color.parseColor("#d6d6d6"));
            } else {
                view.setBackgroundColor(Color.parseColor("#2b2d31"));
            }
        }
        TextView textView = this.f34417g;
        if (textView != null) {
            if (z10) {
                textView.setTextColor(Color.parseColor("#000000"));
            } else {
                textView.setTextColor(Color.parseColor("#ffffff"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m37731a(int i10) {
        if (i10 == 1) {
            C7411b.m39083r().m39087a("3.r.3", "1", null, null);
        } else if (i10 == 2) {
            C7411b.m39083r().m39087a("3.r.3", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
        }
        C5978b c5978b = this.f34419i;
        if (c5978b != null) {
            c5978b.m29111c(i10);
        }
    }
}
