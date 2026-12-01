package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.destrecommend;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.module.pronavi.model.C5255k;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6821q;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.p159ui.widget.BNCommonProgressDialog;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.destrecommend.b */
/* JADX INFO: loaded from: classes3.dex */
public class C6863b extends AbstractC6874h implements InterfaceC6867f {

    /* JADX INFO: renamed from: c */
    InterfaceC6866e f32742c;

    /* JADX INFO: renamed from: d */
    private ViewGroup f32743d;

    /* JADX INFO: renamed from: e */
    private final Context f32744e;

    /* JADX INFO: renamed from: f */
    private GridView f32745f;

    /* JADX INFO: renamed from: g */
    private C6862a f32746g;

    /* JADX INFO: renamed from: h */
    private TextView f32747h;

    /* JADX INFO: renamed from: i */
    private View f32748i;

    /* JADX INFO: renamed from: j */
    private TextView f32749j;

    /* JADX INFO: renamed from: k */
    private BNCommonProgressDialog f32750k;

    /* JADX INFO: renamed from: l */
    private final AbstractRunnableC7425b f32751l = new a("drc_l");

    /* JADX INFO: renamed from: m */
    private boolean f32752m;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.destrecommend.b$a */
    public class a extends AbstractRunnableC7425b {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C6863b.this.m35578n();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.destrecommend.b$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            InterfaceC6866e interfaceC6866e = C6863b.this.f32742c;
            if (interfaceC6866e != null) {
                interfaceC6866e.mo35610c();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.destrecommend.b$c */
    public class c extends AbstractRunnableC7425b {
        public c(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            int iDip2px = ScreenUtil.getInstance().dip2px(20);
            if (1 == C5255k.f25691a) {
                C6378a c6378a = C6378a.f29433a;
                int iM31101e = c6378a.m31101e() - iDip2px;
                BNMapController.getInstance().setMapShowScreenRect(iDip2px, ScreenUtil.getInstance().getStatusBarHeightFullScreen(C6863b.this.f32744e) + iDip2px, iM31101e, (c6378a.m31099d() - C6863b.this.f32743d.getHeight()) - iDip2px);
            } else {
                BNMapController.getInstance().setMapShowScreenRect(iDip2px, iDip2px, C6863b.this.m35576l() - iDip2px, C6378a.f29433a.m31101e() - iDip2px);
            }
            BNMapController.getInstance().resetRouteDetailIndex(false);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.destrecommend.b$d */
    public class d implements AdapterView.OnItemClickListener {
        public d() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            C6863b.this.f32746g.m35569a(i10);
            C6863b.this.f32746g.notifyDataSetChanged();
            C6863b.this.f32742c.mo35607a(i10);
            C6863b.this.f32742c.mo35606a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.destrecommend.b$e */
    public class e implements DialogInterface.OnCancelListener {
        public e() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            C6863b.this.f32742c.mo35611d();
        }
    }

    public C6863b(Context context, C6864c c6864c, boolean z10) {
        this.f32821a = 1008;
        this.f32744e = context;
        this.f32752m = z10;
        m35577m();
        mo35431a(C7080b.m37800b());
        C6865d c6865d = new C6865d(this, c6864c);
        this.f32742c = c6865d;
        c6865d.mo35608b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public int m35576l() {
        return this.f32752m ? C6378a.f29433a.m31099d() / 2 : C6828x.m34987a().m35362x();
    }

    /* JADX INFO: renamed from: m */
    private void m35577m() {
        if (this.f32743d == null) {
            this.f32743d = (ViewGroup) LayoutInflater.from(this.f32744e).inflate(C4662R.layout.nsdk_layout_dest_recommend_card, (ViewGroup) null);
        }
        this.f32745f = (GridView) this.f32743d.findViewById(C4662R.id.grid_view);
        TextView textView = (TextView) this.f32743d.findViewById(C4662R.id.card_title);
        this.f32747h = textView;
        textView.getPaint().setFakeBoldText(true);
        TextView textView2 = (TextView) this.f32743d.findViewById(C4662R.id.finish_navi);
        this.f32749j = textView2;
        textView2.getPaint().setFakeBoldText(true);
        this.f32749j.setOnClickListener(new b());
        this.f32748i = this.f32743d.findViewById(C4662R.id.divide_line);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public void m35578n() {
        if (this.f32750k == null) {
            Activity activityM34220c = C6784b.m34169g0().m34220c();
            if (activityM34220c == null || activityM34220c.isFinishing()) {
                return;
            }
            BNCommonProgressDialog bNCommonProgressDialog = new BNCommonProgressDialog(activityM34220c);
            this.f32750k = bNCommonProgressDialog;
            bNCommonProgressDialog.setMessage("路线规划中...");
            this.f32750k.setOnCancelListener(new e());
        }
        this.f32750k.show();
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: a */
    public void mo35431a(boolean z10) {
        TextView textView = this.f32747h;
        if (z10) {
            textView.setTextColor(Color.parseColor("#222222"));
            this.f32749j.setTextColor(Color.parseColor("#222222"));
            this.f32748i.setBackgroundColor(Color.parseColor("#E3E3E3"));
        } else {
            textView.setTextColor(Color.parseColor("#FFFFFF"));
            this.f32749j.setTextColor(Color.parseColor("#FFFFFF"));
            this.f32748i.setBackgroundColor(Color.parseColor("#2B323D"));
        }
        this.f32743d.setBackground(C7080b.m37802c(C4662R.drawable.nsdk_dest_recommend_card_bg, z10));
        this.f32749j.setBackground(C7080b.m37802c(C4662R.drawable.nsdk_dest_recommend_finish_button_bg, z10));
        C6862a c6862a = this.f32746g;
        if (c6862a != null) {
            c6862a.m35570a(z10);
            this.f32746g.notifyDataSetChanged();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.destrecommend.InterfaceC6867f
    /* JADX INFO: renamed from: b */
    public void mo35582b() {
        C7424a.m39130a(this.f32751l);
        BNCommonProgressDialog bNCommonProgressDialog = this.f32750k;
        if (bNCommonProgressDialog != null) {
            bNCommonProgressDialog.dismiss();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: d */
    public RelativeLayout.LayoutParams mo35432d() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        if (C6828x.m34987a().m35163G0()) {
            layoutParams.setMargins(0, 0, 0, 0);
        } else {
            layoutParams.setMargins(m35576l(), 0, 0, 0);
        }
        layoutParams.addRule(12);
        return layoutParams;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: h */
    public void mo35434h() {
        this.f32742c.onDestroy();
        this.f32750k = null;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: j */
    public void mo35435j() {
        C6821q.m34723c().m34730b();
        this.f32742c.onDestroy();
        this.f32750k = null;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: k */
    public void mo35436k() {
        C7424a.m39137c(new c("drc_s"));
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h
    /* JADX INFO: renamed from: e */
    public View mo35433e() {
        return this.f32743d;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.destrecommend.InterfaceC6867f
    /* JADX INFO: renamed from: b */
    public void mo35583b(String str) {
        TipTool.toast(str);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.destrecommend.InterfaceC6867f
    /* JADX INFO: renamed from: a */
    public void mo35580a(String str) {
        this.f32747h.setText(str);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.destrecommend.InterfaceC6867f
    /* JADX INFO: renamed from: a */
    public void mo35581a(List<C6864c.b> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        this.f32745f.setVisibility(0);
        if (list.size() == 1) {
            this.f32745f.setNumColumns(1);
        }
        C6862a c6862a = new C6862a(this.f32744e, list);
        this.f32746g = c6862a;
        c6862a.m35570a(C7080b.m37800b());
        int dimension = (int) this.f32744e.getResources().getDimension(C4662R.dimen.navi_dimens_10dp);
        this.f32745f.setHorizontalSpacing(dimension);
        this.f32745f.setVerticalSpacing(dimension);
        this.f32745f.setAdapter((ListAdapter) this.f32746g);
        this.f32745f.setVisibility(0);
        this.f32745f.setOnItemClickListener(new d());
        this.f32748i.setVisibility(0);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.destrecommend.InterfaceC6867f
    /* JADX INFO: renamed from: a */
    public synchronized void mo35579a() {
        if (!C6784b.m34169g0().m34178H()) {
            C7424a.m39134a(this.f32751l, 300L);
        }
    }
}
