package com.baidu.navisdk.ugc.report.p158ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.ugc.C5359a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.ugc.eventdetails.model.C6495e;
import com.baidu.navisdk.ugc.report.p158ui.widget.AbstractC6598a;
import com.baidu.navisdk.ugc.report.p158ui.widget.UgcCustomLinearScrollView;
import com.baidu.navisdk.ugc.report.p158ui.widget.UgcReportLayout;
import com.baidu.navisdk.ugc.report.p158ui.widget.ViewOnClickListenerC6599b;
import com.baidu.navisdk.ugc.report.p158ui.widget.ViewOnClickListenerC6601d;
import com.baidu.navisdk.ugc.report.p158ui.widget.ViewOnClickListenerC6602e;
import com.baidu.navisdk.ugc.utils.C6614e;
import com.baidu.navisdk.ugc.utils.C6620k;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6575d implements InterfaceC6573b {

    /* JADX INFO: renamed from: c */
    protected boolean f30987c;

    /* JADX INFO: renamed from: e */
    private c f30989e;

    /* JADX INFO: renamed from: h */
    private UgcReportLayout f30992h;

    /* JADX INFO: renamed from: i */
    private UgcCustomLinearScrollView f30993i;

    /* JADX INFO: renamed from: a */
    protected View f30985a = null;

    /* JADX INFO: renamed from: b */
    protected Context f30986b = null;

    /* JADX INFO: renamed from: d */
    private InterfaceC6572a f30988d = null;

    /* JADX INFO: renamed from: f */
    private ImageView f30990f = null;

    /* JADX INFO: renamed from: g */
    private TextView f30991g = null;

    /* JADX INFO: renamed from: j */
    private int f30994j = 1;

    /* JADX INFO: renamed from: k */
    private Button f30995k = null;

    /* JADX INFO: renamed from: l */
    private Button f30996l = null;

    /* JADX INFO: renamed from: m */
    private ViewTreeObserver.OnGlobalLayoutListener f30997m = null;

    /* JADX INFO: renamed from: n */
    private int f30998n = 0;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.d$b */
    public class b implements ViewTreeObserver.OnGlobalLayoutListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (AbstractC6575d.this.f30992h == null) {
                return;
            }
            int widthPixels = (AbstractC6575d.this.f30994j == 1 && C6620k.f31313a.m33292c()) ? ScreenUtil.getInstance().getWidthPixels() : 0;
            if (widthPixels <= 0) {
                widthPixels = AbstractC6575d.this.f30992h.getWidth();
            }
            if (widthPixels != 0 && widthPixels != AbstractC6575d.this.f30998n) {
                AbstractC6575d.this.f30998n = widthPixels;
                AbstractC6575d.this.f30992h.setLayoutWidth(AbstractC6575d.this.f30998n);
                AbstractC6575d.this.f30992h.m33099b();
            }
            if (AbstractC6575d.this.f30992h.getHeight() > 0) {
                AbstractC6575d.this.m32903i();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.d$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo32904a(int i10, int i11);

        /* JADX INFO: renamed from: a */
        void mo32905a(C6495e.b bVar);

        /* JADX INFO: renamed from: a */
        void mo32906a(String str);

        /* JADX INFO: renamed from: a */
        void mo32907a(String str, int i10);

        /* JADX INFO: renamed from: a */
        void mo32908a(String str, String str2);

        /* JADX INFO: renamed from: b */
        void mo32909b(String str);

        /* JADX INFO: renamed from: b */
        void mo32910b(String str, String str2);

        /* JADX INFO: renamed from: c */
        void mo32911c(String str, String str2);
    }

    public AbstractC6575d(Context context, int i10, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("SubContentView", "SubContentView: " + z10 + ", orientation:" + i10);
        }
        m32892a(context, i10, z10);
        m32899m();
    }

    /* JADX INFO: renamed from: j */
    private void m32896j() {
        AbstractC6598a viewOnClickListenerC6602e;
        this.f30992h.m33094a();
        if (this.f30988d.mo32866m() != null && this.f30988d.mo32866m().size() != 0 && !m32900n()) {
            this.f30992h.m33096a(new ViewOnClickListenerC6601d(this.f30986b, this.f30988d, 2000, this.f30989e, this.f30998n, this.f30994j), 0);
        }
        if (this.f30988d.mo32863f() != null && this.f30988d.mo32863f().size() != 0) {
            this.f30992h.m33096a(new ViewOnClickListenerC6601d(this.f30986b, this.f30988d, 2001, this.f30989e, this.f30998n, this.f30994j), 1);
        }
        if (this.f30988d.mo32864h() != null && this.f30988d.mo32864h().size() != 0) {
            this.f30992h.m33096a(new ViewOnClickListenerC6601d(this.f30986b, this.f30988d, 2002, this.f30989e, this.f30998n, this.f30994j), 2);
        }
        int iMo32868q = this.f30988d.mo32868q();
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("SubContentView", "addNewCard parentType:" + iMo32868q);
        }
        boolean zM25692b = C5359a.m25692b(iMo32868q);
        InterfaceC6572a interfaceC6572a = this.f30988d;
        if (zM25692b) {
            Activity activityMo32852a = interfaceC6572a.mo32852a();
            InterfaceC6572a interfaceC6572a2 = this.f30988d;
            viewOnClickListenerC6602e = new ViewOnClickListenerC6599b(activityMo32852a, interfaceC6572a2, this.f30987c, interfaceC6572a2.mo32868q(), this.f30989e, this.f30994j);
        } else {
            Activity activityMo32852a2 = interfaceC6572a.mo32852a();
            InterfaceC6572a interfaceC6572a3 = this.f30988d;
            viewOnClickListenerC6602e = new ViewOnClickListenerC6602e(activityMo32852a2, interfaceC6572a3, this.f30987c, interfaceC6572a3.mo32868q(), this.f30989e, this.f30994j);
        }
        this.f30992h.m33096a(viewOnClickListenerC6602e, 3);
    }

    /* JADX INFO: renamed from: k */
    private void m32897k() {
        if (this.f30989e == null) {
            this.f30989e = new a();
        }
    }

    /* JADX INFO: renamed from: l */
    private void m32898l() {
        if (this.f30992h == null) {
            return;
        }
        m32897k();
        m32896j();
    }

    /* JADX INFO: renamed from: m */
    private void m32899m() {
        int i10 = this.f30994j;
        Context context = this.f30986b;
        if (i10 == 1) {
            this.f30985a = JarUtils.inflate(context, C4662R.layout.nsdk_layout_ugc_report_sub_detail_view, null);
        } else {
            this.f30985a = JarUtils.inflate(context, C4662R.layout.nsdk_layout_ugc_report_sub_detail_view_land, null);
        }
        View view = this.f30985a;
        if (view == null) {
            return;
        }
        UgcReportLayout ugcReportLayout = (UgcReportLayout) view.findViewById(C4662R.id.ugc_report_detail_layout);
        this.f30992h = ugcReportLayout;
        ugcReportLayout.setTipsMayi(this.f30987c);
        this.f30993i = (UgcCustomLinearScrollView) this.f30985a.findViewById(C4662R.id.ugc_sub_main_content_layout);
        this.f30990f = (ImageView) this.f30985a.findViewById(C4662R.id.ugc_sub_title_iv);
        this.f30991g = (TextView) this.f30985a.findViewById(C4662R.id.ugc_sub_title_type_tv);
        this.f30995k = (Button) this.f30985a.findViewById(C4662R.id.ugc_sub_upload_btn);
        this.f30996l = (Button) this.f30985a.findViewById(C4662R.id.ugc_navi_sub_upload_btn);
    }

    /* JADX INFO: renamed from: n */
    private boolean m32900n() {
        return this.f30988d.mo32868q() == 7 && this.f30988d.mo32869u();
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6573b
    /* JADX INFO: renamed from: a */
    public abstract void mo32870a(String str, String str2);

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6573b
    /* JADX INFO: renamed from: a */
    public void mo32871a(boolean z10) {
        Button button = this.f30995k;
        if (z10) {
            if (button == null || this.f30996l == null) {
                return;
            }
            button.setClickable(true);
            this.f30996l.setClickable(true);
            this.f30995k.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.bnav_common_ugc_blue_button_selector));
            this.f30996l.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.bnav_common_ugc_blue_button_selector));
            return;
        }
        if (button == null || this.f30996l == null) {
            return;
        }
        button.setClickable(false);
        this.f30996l.setClickable(false);
        this.f30995k.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.bnav_common_ugc_gray_button_selector));
        this.f30996l.setBackgroundDrawable(C7080b.m37806f(C4662R.drawable.bnav_common_ugc_gray_button_selector));
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6573b
    /* JADX INFO: renamed from: c */
    public boolean mo32872c(int i10) {
        UgcReportLayout ugcReportLayout = this.f30992h;
        return ugcReportLayout != null && ugcReportLayout.m33098a(i10);
    }

    @Override // com.baidu.navisdk.ugc.report.InterfaceC6557b
    /* JADX INFO: renamed from: g */
    public void mo32712g() {
        InterfaceC6572a interfaceC6572a = this.f30988d;
        if (interfaceC6572a == null) {
            return;
        }
        if (this.f30990f != null) {
            C6614e.m33261b(interfaceC6572a.mo32868q(), this.f30990f);
        }
        TextView textView = this.f30991g;
        if (textView != null) {
            textView.setText(this.f30988d.mo32865j());
        }
        m32898l();
        this.f30992h.m33101d();
        this.f30997m = new b();
        UgcReportLayout ugcReportLayout = this.f30992h;
        if (ugcReportLayout != null) {
            ugcReportLayout.getViewTreeObserver().addOnGlobalLayoutListener(this.f30997m);
        }
    }

    /* JADX INFO: renamed from: h */
    public View m32902h() {
        return this.f30985a;
    }

    /* JADX INFO: renamed from: i */
    public void m32903i() {
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6573b
    public void onActivityResult(int i10, int i11, Intent intent) {
        UgcReportLayout ugcReportLayout = this.f30992h;
        if (ugcReportLayout != null) {
            ugcReportLayout.m33095a(i10, i11, intent);
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6573b
    public void onConfigurationChanged(Configuration configuration) {
        UgcReportLayout ugcReportLayout = this.f30992h;
        if (ugcReportLayout != null) {
            ugcReportLayout.onConfigurationChanged(configuration);
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.InterfaceC6573b
    public void onDestroy() {
        UgcReportLayout ugcReportLayout = this.f30992h;
        if (ugcReportLayout != null) {
            ugcReportLayout.getViewTreeObserver().removeGlobalOnLayoutListener(this.f30997m);
            this.f30992h.m33100c();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.d$a */
    public class a implements c {
        public a() {
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.AbstractC6575d.c
        /* JADX INFO: renamed from: a */
        public void mo32906a(String str) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("SubContentView", "deletePhoto: " + str);
            }
            if (AbstractC6575d.this.f30988d != null) {
                AbstractC6575d.this.f30988d.mo32855a(str);
            }
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.AbstractC6575d.c
        /* JADX INFO: renamed from: b */
        public void mo32909b(String str) {
            if (AbstractC6575d.this.f30988d != null) {
                AbstractC6575d.this.f30988d.mo32858b(str);
            }
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.AbstractC6575d.c
        /* JADX INFO: renamed from: c */
        public void mo32911c(String str, String str2) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("SubContentView", "addPhoto: " + str);
            }
            if (AbstractC6575d.this.f30988d != null) {
                AbstractC6575d.this.f30988d.mo32861c(str, str2);
            }
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.AbstractC6575d.c
        /* JADX INFO: renamed from: b */
        public void mo32910b(String str, String str2) {
            if (AbstractC6575d.this.f30988d != null) {
                AbstractC6575d.this.f30988d.mo32859b(str, str2);
            }
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.AbstractC6575d.c
        /* JADX INFO: renamed from: a */
        public void mo32907a(String str, int i10) {
            if (AbstractC6575d.this.f30988d != null) {
                AbstractC6575d.this.f30988d.mo32856a(str, i10);
            }
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.AbstractC6575d.c
        /* JADX INFO: renamed from: a */
        public void mo32908a(String str, String str2) {
            if (AbstractC6575d.this.f30988d != null) {
                AbstractC6575d.this.f30988d.mo32857a(str, str2);
            }
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.AbstractC6575d.c
        /* JADX INFO: renamed from: a */
        public void mo32905a(C6495e.b bVar) {
            if (AbstractC6575d.this.f30988d != null) {
                AbstractC6575d.this.f30988d.mo32854a(bVar);
            }
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.AbstractC6575d.c
        /* JADX INFO: renamed from: a */
        public void mo32904a(int i10, int i11) {
            if (AbstractC6575d.this.f30988d != null) {
                AbstractC6575d.this.f30988d.mo32853a(i10, i11);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m32892a(Context context, int i10, boolean z10) {
        this.f30986b = context;
        this.f30994j = i10;
        this.f30987c = z10;
    }

    /* JADX INFO: renamed from: a */
    public void mo32901a(InterfaceC6572a interfaceC6572a) {
        this.f30988d = interfaceC6572a;
    }
}
