package com.baidu.navisdk.ugc.report.p158ui.innavi.main;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.ugc.BNUgcReportFixBannerView;
import com.baidu.navisdk.ugc.replenishdetails.C6548a;
import com.baidu.navisdk.ugc.replenishdetails.InterfaceC6551d;
import com.baidu.navisdk.ugc.replenishdetails.UgcReplenishDetailsTipsLayout;
import com.baidu.navisdk.ugc.report.data.datastatus.C6569a;
import com.baidu.navisdk.ugc.report.p158ui.innavi.verifyevent.C6595b;
import com.baidu.navisdk.ugc.utils.C6615f;
import com.baidu.navisdk.util.common.C7259d0;
import com.baidu.navisdk.util.common.C7287r0;
import com.baidu.navisdk.util.common.C7289s0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;
import com.hjq.permissions.Permission;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.j */
/* JADX INFO: loaded from: classes2.dex */
public class ViewOnClickListenerC6586j implements InterfaceC6584h, View.OnClickListener, UgcReplenishDetailsTipsLayout.InterfaceC6547d, UgcReplenishDetailsTipsLayout.InterfaceC6546c {

    /* JADX INFO: renamed from: a */
    private Activity f31083a;

    /* JADX INFO: renamed from: c */
    private int f31085c;

    /* JADX INFO: renamed from: e */
    private View f31087e;

    /* JADX INFO: renamed from: f */
    private Button f31088f;

    /* JADX INFO: renamed from: g */
    private ViewGroup f31089g;

    /* JADX INFO: renamed from: i */
    private C6581e f31091i;

    /* JADX INFO: renamed from: j */
    private InterfaceC6551d f31092j;

    /* JADX INFO: renamed from: k */
    private InterfaceC6579c f31093k;

    /* JADX INFO: renamed from: l */
    private InterfaceC6580d f31094l;

    /* JADX INFO: renamed from: m */
    private C6582f f31095m;

    /* JADX INFO: renamed from: n */
    private View f31096n;

    /* JADX INFO: renamed from: b */
    private InterfaceC6583g f31084b = null;

    /* JADX INFO: renamed from: d */
    private View f31086d = null;

    /* JADX INFO: renamed from: h */
    private RecyclerView f31090h = null;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.j$a */
    public class a implements View.OnTouchListener {
        public a(ViewOnClickListenerC6586j viewOnClickListenerC6586j) {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.j$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ViewOnClickListenerC6586j.this.f31084b != null) {
                ViewOnClickListenerC6586j.this.f31084b.mo32950a(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.j$c */
    public class c implements View.OnClickListener {

        /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.j$c$a */
        public class a implements C7289s0.b {
            public a(c cVar) {
            }

            @Override // com.baidu.navisdk.util.common.C7289s0.b
            /* JADX INFO: renamed from: a */
            public void mo30773a(int i10, boolean z10, ArrayList<String> arrayList) {
            }
        }

        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C7411b.m39083r().m39087a("8.8.8.2", C6615f.f31298a.m33266a(), SpeechSynthesizer.REQUEST_HTTP_DNS_ON, C7287r0.m38267a(C4665a.m20958c().m20959a(), Permission.RECORD_AUDIO) ? "1" : SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            if (!C7287r0.m38267a(C4665a.m20958c().m20959a(), Permission.RECORD_AUDIO)) {
                C7289s0.m38274b().m38276a(2, new a(this));
            } else if (ViewOnClickListenerC6586j.this.f31084b != null) {
                ViewOnClickListenerC6586j.this.f31084b.mo32950a(true);
                ViewOnClickListenerC6586j.this.f31084b.mo32954g();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.j$d */
    public class d implements C6581e.f {
        public d() {
        }

        @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.C6581e.f
        /* JADX INFO: renamed from: a */
        public void mo32934a(UgcReplenishDetailsTipsLayout ugcReplenishDetailsTipsLayout) {
            ViewOnClickListenerC6586j.this.m33028a(ugcReplenishDetailsTipsLayout);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.ui.innavi.main.j$e */
    public class e extends RecyclerView.AbstractC1133o {
        public e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1133o
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0) {
            if (view instanceof BNUgcReportFixBannerView) {
                rect.left = ViewOnClickListenerC6586j.this.mo32968b().getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_20dp);
                rect.right = ViewOnClickListenerC6586j.this.mo32968b().getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_20dp);
                rect.top = ViewOnClickListenerC6586j.this.mo32968b().getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_10dp);
                rect.bottom = ViewOnClickListenerC6586j.this.mo32968b().getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_10dp);
            }
        }
    }

    public ViewOnClickListenerC6586j(Activity activity, int i10, ViewGroup viewGroup, InterfaceC6580d interfaceC6580d) {
        this.f31083a = activity;
        this.f31085c = i10;
        this.f31089g = viewGroup;
        this.f31094l = interfaceC6580d;
        if (interfaceC6580d == null) {
            this.f31094l = new C6578b();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m33027a(Context context, int i10, boolean z10, boolean z11, int i11) {
        ViewGroup viewGroup;
        if (context == null || (viewGroup = this.f31089g) == null) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("report panel init context = " + context + "mRootViewContainer = " + this.f31089g);
                return;
            }
            return;
        }
        viewGroup.removeAllViews();
        JarUtils.inflate(context, C4662R.layout.nsdk_layout_ugc_report_navi_portrait_main_view, this.f31089g);
        View viewFindViewById = this.f31089g.findViewById(C4662R.id.ugc_map_navi_content);
        this.f31086d = viewFindViewById;
        if (viewFindViewById == null) {
            return;
        }
        this.f31090h = (RecyclerView) this.f31089g.findViewById(C4662R.id.ugc_map_navi_allitems_recycler);
        this.f31096n = this.f31089g.findViewById(C4662R.id.ugc_report_navi_close);
        this.f31087e = this.f31089g.findViewById(C4662R.id.voice_button_layout);
        this.f31088f = (Button) this.f31089g.findViewById(C4662R.id.voice_report);
        View view = this.f31087e;
        if (z10) {
            if (view != null) {
                view.setVisibility(0);
            }
            RecyclerView recyclerView = this.f31090h;
            if (recyclerView != null) {
                recyclerView.setPadding(0, 0, 0, mo32968b().getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_123dp));
            }
            C7411b.m39083r().m39086a("8.8.8.2", C6615f.f31298a.m33266a(), "1");
        } else {
            if (view != null) {
                view.setVisibility(8);
            }
            if (this.f31090h != null) {
                this.f31090h.setPadding(0, 0, 0, i11 == 2 ? JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_50dp) : 0);
            }
        }
        if (this.f31090h != null) {
            if (this.f31091i == null) {
                this.f31091i = new C6581e(this.f31084b, this.f31083a, i10, z11);
            }
            this.f31091i.m32927a(new d());
            this.f31090h.addItemDecoration(new e(), 0);
            this.f31090h.setLayoutManager(new GridLayoutManager(this.f31083a, 3));
            this.f31090h.setAdapter(this.f31091i);
            if (this.f31092j.mo32333f() || this.f31092j.mo32334g() || (m33034h() && !TextUtils.isEmpty(this.f31092j.mo32327c()))) {
                this.f31091i.m32929a(true);
            }
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f31086d.getLayoutParams();
        if (marginLayoutParams != null) {
            JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.ugc_rg_toolbox_margin_left);
            if (i10 == 1) {
                marginLayoutParams.setMargins(0, m33030i(), 0, 0);
            } else {
                marginLayoutParams.setMargins(0, m33030i(), 0, 0);
            }
            this.f31086d.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: renamed from: i */
    private int m33030i() {
        InterfaceC6583g interfaceC6583g = this.f31084b;
        if (interfaceC6583g != null) {
            return interfaceC6583g.mo32951b();
        }
        return 0;
    }

    /* JADX INFO: renamed from: j */
    private boolean m33031j() {
        if (C7259d0.m38033a(C4665a.m20958c().m20959a())) {
            return true;
        }
        TipTool.onCreateToastDialog(C4665a.m20958c().m20959a(), JarUtils.getResources().getString(C4662R.string.nsdk_string_ugc_report_fail_badwet));
        return false;
    }

    /* JADX INFO: renamed from: k */
    private void m33032k() {
        UgcReplenishDetailsTipsLayout ugcReplenishDetailsTipsLayoutM32935a;
        RecyclerView recyclerView = this.f31090h;
        if (recyclerView != null) {
            RecyclerView.AbstractC1122d0 abstractC1122d0FindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(0);
            if (!(abstractC1122d0FindViewHolderForAdapterPosition instanceof C6581e.i) || (ugcReplenishDetailsTipsLayoutM32935a = ((C6581e.i) abstractC1122d0FindViewHolderForAdapterPosition).m32935a()) == null) {
                return;
            }
            ugcReplenishDetailsTipsLayoutM32935a.m32623a();
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6584h
    /* JADX INFO: renamed from: b */
    public void mo32969b(int i10) {
        if (this.f31095m != null && this.f31084b.mo32956k() == 1) {
            this.f31095m.m32943a(i10);
        }
        InterfaceC6579c interfaceC6579c = this.f31093k;
        if (interfaceC6579c != null) {
            interfaceC6579c.mo32916a(i10);
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6584h
    /* JADX INFO: renamed from: c */
    public int mo32970c() {
        return this.f31085c;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6584h
    /* JADX INFO: renamed from: d */
    public ViewGroup mo32971d() {
        ViewGroup viewGroup = this.f31089g;
        if (viewGroup != null) {
            return viewGroup;
        }
        View view = this.f31086d;
        if (view == null || view.getParent() == null) {
            return null;
        }
        return (ViewGroup) this.f31086d.getParent();
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6584h
    /* JADX INFO: renamed from: e */
    public void mo32972e() {
        m33032k();
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6584h
    /* JADX INFO: renamed from: f */
    public void mo32973f() {
        C6581e c6581e = this.f31091i;
        if (c6581e != null) {
            c6581e.m32928a(this.f31084b.mo32957l());
            this.f31091i.notifyDataSetChanged();
        }
    }

    @Override // com.baidu.navisdk.ugc.report.InterfaceC6557b
    /* JADX INFO: renamed from: g */
    public void mo32712g() {
    }

    /* JADX INFO: renamed from: h */
    public boolean m33034h() {
        C6548a c6548a = C6548a.f30778a;
        return c6548a.m32638c().size() > 0 && c6548a.m32639d() > 0;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f31084b == null) {
            return;
        }
        view.getId();
    }

    public void onDestroy() {
        this.f31083a = null;
        this.f31084b = null;
        this.f31089g = null;
        InterfaceC6579c interfaceC6579c = this.f31093k;
        if (interfaceC6579c != null) {
            interfaceC6579c.onDestroy();
            this.f31093k = null;
        }
        C6582f c6582f = this.f31095m;
        if (c6582f != null) {
            c6582f.m32942a();
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6584h
    public void updateView(int i10) {
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6584h
    /* JADX INFO: renamed from: b */
    public Context mo32968b() {
        return this.f31083a;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6584h
    /* JADX INFO: renamed from: a */
    public void mo32965a(int i10, boolean z10) {
        m33027a(this.f31083a, this.f31085c, z10, C5044f.m23195c().f24110V.f24387e, i10);
        View view = this.f31086d;
        if (view != null) {
            view.setOnTouchListener(new a(this));
        }
        View view2 = this.f31096n;
        if (view2 != null) {
            view2.setOnClickListener(new b());
        }
        Button button = this.f31088f;
        if (button != null) {
            button.setOnClickListener(new c());
        }
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6584h
    /* JADX INFO: renamed from: a */
    public void mo32966a(InterfaceC6551d interfaceC6551d) {
        this.f31092j = interfaceC6551d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m33028a(UgcReplenishDetailsTipsLayout ugcReplenishDetailsTipsLayout) {
        InterfaceC6551d interfaceC6551d = this.f31092j;
        if (interfaceC6551d == null || this.f31084b == null) {
            return;
        }
        boolean zMo32333f = interfaceC6551d.mo32333f();
        InterfaceC6551d interfaceC6551d2 = this.f31092j;
        if (zMo32333f) {
            ugcReplenishDetailsTipsLayout.m32625a(interfaceC6551d2.mo32325b(), this.f31092j.mo32331e(), this.f31092j.mo32335h(), this.f31092j.mo32329d(), this.f31092j.mo32327c(), this, this.f31084b.mo32960s());
            return;
        }
        if (interfaceC6551d2.mo32334g()) {
            ugcReplenishDetailsTipsLayout.m32626a(this.f31092j.mo32325b(), this.f31092j.mo32320a(), this.f31092j.mo32335h(), this.f31092j.mo32327c(), this, this.f31084b.mo32960s());
        } else if (m33034h()) {
            ugcReplenishDetailsTipsLayout.m32624a(C6548a.f30778a.m32639d(), this.f31092j.mo32320a(), this.f31092j.mo32335h(), this.f31092j.mo32327c(), this);
        } else {
            ugcReplenishDetailsTipsLayout.setVisibility(8);
        }
    }

    @Override // com.baidu.navisdk.ugc.report.InterfaceC6557b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo32711a(InterfaceC6583g interfaceC6583g) {
        this.f31084b = interfaceC6583g;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6584h
    /* JADX INFO: renamed from: a */
    public Activity mo32963a() {
        return this.f31083a;
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6584h
    /* JADX INFO: renamed from: a */
    public void mo32964a(int i10) {
        if (this.f31089g == null || this.f31083a == null || this.f31084b == null) {
            return;
        }
        C6582f c6582f = this.f31095m;
        if (c6582f != null) {
            c6582f.m32942a();
        }
        C6582f c6582f2 = new C6582f(this.f31084b);
        this.f31095m = c6582f2;
        View viewM32941a = c6582f2.m32941a(this.f31083a, i10);
        ViewGroup viewGroup = this.f31089g;
        if (viewGroup == null || viewM32941a == null) {
            return;
        }
        viewGroup.removeAllViews();
        this.f31089g.addView(viewM32941a, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // com.baidu.navisdk.ugc.report.p158ui.innavi.main.InterfaceC6584h
    /* JADX INFO: renamed from: a */
    public boolean mo32967a(C6595b c6595b) {
        if (this.f31089g == null || this.f31083a == null || this.f31084b == null || c6595b == null) {
            return false;
        }
        InterfaceC6579c interfaceC6579c = this.f31093k;
        if (interfaceC6579c != null) {
            interfaceC6579c.onDestroy();
        }
        InterfaceC6580d interfaceC6580d = this.f31094l;
        if (interfaceC6580d == null) {
            return false;
        }
        InterfaceC6579c interfaceC6579cMo32919a = interfaceC6580d.mo32919a(this.f31084b, c6595b);
        this.f31093k = interfaceC6579cMo32919a;
        InterfaceC6583g interfaceC6583g = this.f31084b;
        if (interfaceC6583g != null) {
            interfaceC6579cMo32919a.mo32915a(interfaceC6583g.mo32960s());
        }
        return this.f31093k.mo32920a(this.f31083a, this.f31089g);
    }

    @Override // com.baidu.navisdk.ugc.replenishdetails.UgcReplenishDetailsTipsLayout.InterfaceC6547d
    /* JADX INFO: renamed from: a */
    public void mo32629a(String str, int i10, C6569a c6569a) {
        InterfaceC6583g interfaceC6583g;
        if (m33031j()) {
            if (TextUtils.isEmpty(str) || "2bfcb14cf5cb2cfcc23644f2".equals(str)) {
                if (i10 <= 0 || (interfaceC6583g = this.f31084b) == null) {
                    return;
                }
                interfaceC6583g.mo32946a(i10, c6569a);
                return;
            }
            InterfaceC6583g interfaceC6583g2 = this.f31084b;
            if (interfaceC6583g2 != null) {
                interfaceC6583g2.mo32949a(str, c6569a);
            }
        }
    }

    @Override // com.baidu.navisdk.ugc.replenishdetails.UgcReplenishDetailsTipsLayout.InterfaceC6546c
    /* JADX INFO: renamed from: a */
    public void mo32628a(String str, int i10, String str2) {
        InterfaceC6583g interfaceC6583g = this.f31084b;
        if (interfaceC6583g != null) {
            interfaceC6583g.mo32948a(str, i10, str2, false, 4);
        }
    }

    @Override // com.baidu.navisdk.ugc.replenishdetails.UgcReplenishDetailsTipsLayout.InterfaceC6546c
    /* JADX INFO: renamed from: a */
    public void mo32627a(String str, int i10) {
        InterfaceC6583g interfaceC6583g;
        if (m33031j() && (interfaceC6583g = this.f31084b) != null) {
            interfaceC6583g.mo32947a(str, i10, 0);
        }
    }
}
