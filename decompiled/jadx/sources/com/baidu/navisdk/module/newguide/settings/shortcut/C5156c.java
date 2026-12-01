package com.baidu.navisdk.module.newguide.settings.shortcut;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.C1068z0;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.C1167l;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.base.C4543c;
import com.baidu.navisdk.comapi.commontool.C4547a;
import com.baidu.navisdk.comapi.commontool.InterfaceC4548b;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.InterfaceC4693i;
import com.baidu.navisdk.framework.interfaces.InterfaceC4707m;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4727l;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4768p;
import com.baidu.navisdk.module.asr.C4965a;
import com.baidu.navisdk.module.newguide.settings.drag.AbstractC5140b;
import com.baidu.navisdk.module.newguide.settings.drag.C5139a;
import com.baidu.navisdk.module.newguide.settings.shortcut.beans.C5155a;
import com.baidu.navisdk.module.newguide.settings.shortcut.p132vm.RGShortcutPageVM;
import com.baidu.navisdk.module.newguide.settings.shortcut.views.C5158a;
import com.baidu.navisdk.module.newguide.settings.shortcut.views.C5159b;
import com.baidu.navisdk.module.newguide.settings.shortcut.views.C5160c;
import com.baidu.navisdk.module.newguide.viewmodels.C5190a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.p159ui.widget.BNCommonTitleBar;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.shortcut.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5156c implements InterfaceC4727l, InterfaceC4693i, C5139a.b {

    /* JADX INFO: renamed from: a */
    private InterfaceC4707m f24898a;

    /* JADX INFO: renamed from: b */
    private Context f24899b;

    /* JADX INFO: renamed from: c */
    private ViewGroup f24900c;

    /* JADX INFO: renamed from: d */
    private BNCommonTitleBar f24901d;

    /* JADX INFO: renamed from: e */
    private View f24902e;

    /* JADX INFO: renamed from: f */
    private RecyclerView f24903f;

    /* JADX INFO: renamed from: g */
    private C5159b f24904g;

    /* JADX INFO: renamed from: h */
    private ArrayList<C5155a> f24905h;

    /* JADX INFO: renamed from: i */
    private C1167l f24906i;

    /* JADX INFO: renamed from: j */
    private C5139a f24907j;

    /* JADX INFO: renamed from: k */
    private AbstractC5140b f24908k;

    /* JADX INFO: renamed from: l */
    private boolean f24909l = false;

    /* JADX INFO: renamed from: m */
    private SparseArray<C5155a> f24910m;

    /* JADX INFO: renamed from: n */
    private RecyclerView f24911n;

    /* JADX INFO: renamed from: o */
    private C5158a f24912o;

    /* JADX INFO: renamed from: p */
    private RGShortcutPageVM f24913p;

    /* JADX INFO: renamed from: q */
    private LifecycleOwner f24914q;

    /* JADX INFO: renamed from: r */
    private C1068z0 f24915r;

    /* JADX INFO: renamed from: s */
    private InterfaceC4548b f24916s;

    /* JADX INFO: renamed from: t */
    private TextView f24917t;

    /* JADX INFO: renamed from: u */
    private TextView f24918u;

    /* JADX INFO: renamed from: v */
    private View f24919v;

    /* JADX INFO: renamed from: w */
    private View f24920w;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.shortcut.c$a */
    public class a implements InterfaceC4548b {
        public a() {
        }

        @Override // com.baidu.navisdk.comapi.base.InterfaceC4542b
        public void update(C4543c c4543c, int i10, int i11, Object obj) {
            if (i10 == 1) {
                if (i11 != 2) {
                    if (i11 != 3) {
                        if (i11 != 4) {
                            if (i11 != 5) {
                                return;
                            }
                        }
                    }
                    C5156c.this.m24053p(false);
                    return;
                }
                C5156c.this.m24053p(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.shortcut.c$b */
    public class b implements View.OnClickListener {
        public b(C5156c c5156c) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGShortcutPageImpl", "onClick: ");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.shortcut.c$c */
    public class c extends AbstractC5140b {
        public c(RecyclerView recyclerView) {
            super(recyclerView);
        }

        @Override // com.baidu.navisdk.module.newguide.settings.drag.AbstractC5140b
        /* JADX INFO: renamed from: a */
        public void mo23947a(RecyclerView.AbstractC1122d0 abstractC1122d0) {
            View view = abstractC1122d0.itemView;
            if (view.getTag() instanceof Integer) {
                C5156c.this.m24054q(((Integer) view.getTag()).intValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.shortcut.c$d */
    public class d extends AbstractC5140b {
        public d(RecyclerView recyclerView) {
            super(recyclerView);
        }

        @Override // com.baidu.navisdk.module.newguide.settings.drag.AbstractC5140b
        /* JADX INFO: renamed from: a */
        public void mo23947a(RecyclerView.AbstractC1122d0 abstractC1122d0) {
            View view = abstractC1122d0.itemView;
            if (view.getTag() instanceof Integer) {
                C5156c.this.m24052p(((Integer) view.getTag()).intValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.shortcut.c$e */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C7086h.m37839a()) {
                return;
            }
            boolean z10 = C5156c.this.f24909l;
            C5156c c5156c = C5156c.this;
            if (z10) {
                c5156c.m24031B0();
            } else {
                c5156c.m24030A0();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.shortcut.c$f */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C7086h.m37839a() || C5156c.this.f24898a == null) {
                return;
            }
            C5156c.this.f24898a.mo18778a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.shortcut.c$g */
    public class g implements InterfaceC1017b0<SparseArray<C5155a>> {
        public g() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(SparseArray<C5155a> sparseArray) {
            C5156c.this.f24910m = sparseArray;
            if (C5156c.this.f24912o != null) {
                C5156c.this.f24912o.m24072a(C5156c.this.f24910m, C5156c.this.f24909l);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.shortcut.c$h */
    public class h implements InterfaceC1017b0<ArrayList<C5155a>> {
        public h() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ArrayList<C5155a> arrayList) {
            C5156c.this.f24905h = arrayList;
            if (C5156c.this.f24904g != null) {
                C5156c.this.f24904g.m24079a(arrayList);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.shortcut.c$i */
    public class i implements InterfaceC1017b0<C5155a> {
        public i() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5155a c5155a) {
            if (C5156c.this.f24912o == null || c5155a == null) {
                return;
            }
            C5156c.this.f24912o.m24073a(c5155a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public void m24030A0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGShortcutPageImpl", "enterEditState: ");
        }
        this.f24909l = true;
        m24032C0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public void m24031B0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGShortcutPageImpl", "exitEditState: ");
        }
        this.f24909l = false;
        m24032C0();
    }

    /* JADX INFO: renamed from: C0 */
    private void m24032C0() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGShortcutPageImpl", "handlerEditStateChange: " + this.f24909l);
        }
        m24038I0();
        View view = this.f24902e;
        if (view != null) {
            view.setVisibility(this.f24909l ? 0 : 8);
        }
        C5159b c5159b = this.f24904g;
        if (c5159b != null) {
            c5159b.m24080a(this.f24909l);
        }
        C5158a c5158a = this.f24912o;
        if (c5158a != null) {
            c5158a.m24075a(this.f24909l);
        }
    }

    /* JADX INFO: renamed from: D0 */
    private void m24033D0() {
        this.f24911n = (RecyclerView) this.f24900c.findViewById(C4662R.id.bn_rg_all_shortcut_recycler);
        this.f24912o = new C5158a(this.f24910m, this.f24909l);
        this.f24911n.setLayoutManager(new GridLayoutManager(this.f24899b, 4));
        this.f24911n.addItemDecoration(new C5160c(4));
        this.f24911n.setAdapter(this.f24912o);
        this.f24911n.setHasFixedSize(true);
    }

    /* JADX INFO: renamed from: E0 */
    private void m24034E0() {
        this.f24903f = (RecyclerView) this.f24900c.findViewById(C4662R.id.bn_rg_all_shortcut_custom_recycler);
        this.f24904g = new C5159b(this.f24905h, this.f24909l);
        C5139a c5139aM23939a = new C5139a(this.f24904g).m23939a(this);
        this.f24907j = c5139aM23939a;
        this.f24906i = new C1167l(c5139aM23939a);
        this.f24902e = this.f24900c.findViewById(C4662R.id.bn_rg_all_shortcut_drag_tip);
        this.f24903f.setLayoutManager(new GridLayoutManager(this.f24899b, 4));
        this.f24903f.addItemDecoration(new C5160c(4));
        this.f24903f.setAdapter(this.f24904g);
        this.f24903f.setHasFixedSize(true);
        this.f24906i.m6324d(this.f24903f);
    }

    /* JADX INFO: renamed from: F0 */
    private void m24035F0() {
        if (this.f24916s == null) {
            this.f24916s = new a();
        }
    }

    /* JADX INFO: renamed from: G0 */
    private void m24036G0() {
        BNCommonTitleBar bNCommonTitleBar = (BNCommonTitleBar) this.f24900c.findViewById(C4662R.id.bn_rg_all_shortcut_title_bar);
        this.f24901d = bNCommonTitleBar;
        bNCommonTitleBar.setTitleBarDivideLineVisibility(8);
        this.f24917t = (TextView) this.f24900c.findViewById(C4662R.id.bn_rg_all_shortcut_my_txt);
        this.f24918u = (TextView) this.f24900c.findViewById(C4662R.id.bn_rg_all_shortcut_all_func_txt);
        this.f24919v = this.f24900c.findViewById(C4662R.id.bn_rg_all_shortcut_line1);
        this.f24920w = this.f24900c.findViewById(C4662R.id.bn_rg_all_shortcut_line2);
        m24038I0();
        m24034E0();
        m24033D0();
    }

    /* JADX INFO: renamed from: H0 */
    private View m24037H0() {
        if (this.f24900c == null) {
            this.f24900c = (ViewGroup) C7080b.m37781a(this.f24899b, C4662R.layout.nsdk_layout_rg_more_shotcut_func_page);
            m24036G0();
            m24057y0();
        }
        m24056z0();
        m24053p(C7080b.m37800b());
        return this.f24900c;
    }

    /* JADX INFO: renamed from: I0 */
    private void m24038I0() {
        BNCommonTitleBar bNCommonTitleBar = this.f24901d;
        if (bNCommonTitleBar != null) {
            if (this.f24909l) {
                bNCommonTitleBar.setRightText("完成");
            } else {
                bNCommonTitleBar.setRightText("编辑");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m24042a(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGShortcutPageImpl", "parseConfig: " + bundle);
        }
        if (bundle != null) {
            bundle.getBoolean("is_new_energy_car", false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m24053p(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGShortcutPageImpl", "onDayNightChanged: " + z10);
        }
        BNCommonTitleBar bNCommonTitleBar = this.f24901d;
        if (bNCommonTitleBar != null) {
            if (z10) {
                bNCommonTitleBar.setTitleBarBackgroundColor(C7080b.m37796b(C4662R.color.bnav_titlebar_bg));
                this.f24901d.setMiddleTextColor(C7080b.m37796b(C4662R.color.bnav_titlebar_middle_text));
                this.f24901d.setLeftImageViewSrc(C7080b.m37806f(C4662R.drawable.bnav_common_titlebar_ic_back_new));
                this.f24901d.setRightTextColor(C7080b.m37796b(C4662R.color.bnav_titlebar_middle_text));
            } else {
                bNCommonTitleBar.setTitleBarBackgroundColor(C7080b.m37778a(C4662R.color.nsdk_cl_bg_d, false));
                this.f24901d.setMiddleTextColor(Color.parseColor("#ffffff"));
                this.f24901d.setLeftImageViewSrc(C7080b.m37802c(C4662R.drawable.bnav_titlebar_ic_back_normal, false));
                this.f24901d.setRightTextColor(Color.parseColor("#ffffff"));
            }
        }
        TextView textView = this.f24918u;
        if (textView != null) {
            textView.setTextColor(C7080b.m37778a(C4662R.color.nsdk_cl_text_a, z10));
        }
        TextView textView2 = this.f24917t;
        if (textView2 != null) {
            textView2.setTextColor(C7080b.m37778a(C4662R.color.nsdk_cl_text_a, z10));
        }
        View view = this.f24919v;
        if (view != null) {
            view.setBackgroundColor(C7080b.m37778a(C4662R.color.nsdk_cl_bg_b, z10));
        }
        View view2 = this.f24920w;
        if (view2 != null) {
            view2.setBackgroundColor(C7080b.m37778a(C4662R.color.nsdk_cl_bg_b, z10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public void m24054q(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGShortcutPageImpl", "handleClickCustomShortcutFunc: " + i10 + ",isEditState: " + this.f24909l);
        }
        if (i10 == 0) {
            return;
        }
        if (!this.f24909l) {
            m24055r(i10);
            return;
        }
        RGShortcutPageVM rGShortcutPageVM = this.f24913p;
        if (rGShortcutPageVM != null) {
            rGShortcutPageVM.removeCustomShortcut(i10);
        }
    }

    /* JADX INFO: renamed from: r */
    private void m24055r(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGShortcutPageImpl", "onClickShortcutFun: " + i10);
        }
        InterfaceC4707m interfaceC4707m = this.f24898a;
        if (interfaceC4707m != null) {
            interfaceC4707m.mo18778a();
        }
        C4751a.m21395a().m21403a(new C4768p(i10));
    }

    /* JADX INFO: renamed from: z0 */
    private void m24056z0() {
        C1068z0 c1068z0;
        if (this.f24914q == null || (c1068z0 = this.f24915r) == null) {
            return;
        }
        RGShortcutPageVM rGShortcutPageVM = (RGShortcutPageVM) c1068z0.m5379a(RGShortcutPageVM.class);
        this.f24913p = rGShortcutPageVM;
        rGShortcutPageVM.getAllShortcutLiveData().observe(this.f24914q, new g());
        this.f24913p.getCustomShortcutLiveData().observe(this.f24914q, new h());
        this.f24913p.getShortcutStateChangeLiveData().observe(this.f24914q, new i());
    }

    @Override // com.baidu.navisdk.module.newguide.settings.drag.C5139a.b
    /* JADX INFO: renamed from: B */
    public void mo23944B() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGShortcutPageImpl", "onFinishDrag: ");
        }
        RGShortcutPageVM rGShortcutPageVM = this.f24913p;
        if (rGShortcutPageVM != null) {
            rGShortcutPageVM.changeCustomShortcutPosition(this.f24905h);
        }
    }

    @Override // com.baidu.navisdk.module.newguide.settings.drag.C5139a.b
    /* JADX INFO: renamed from: c0 */
    public void mo23945c0() {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onActivityResult(int i10, int i11, Intent intent) {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onBackground() {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onDestroy() {
        if (C4820j.m21710e()) {
            C4965a.m22720b().m22722a(true);
        }
        if (this.f24916s != null) {
            C4547a.getInstance().deleteObserver(this.f24916s);
            this.f24916s = null;
        }
        ViewGroup viewGroup = this.f24900c;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            this.f24900c = null;
        }
        this.f24898a = null;
        this.f24899b = null;
        this.f24901d = null;
        this.f24902e = null;
        this.f24903f = null;
        this.f24904g = null;
        this.f24905h = null;
        this.f24906i = null;
        this.f24907j = null;
        this.f24908k = null;
        this.f24909l = false;
        this.f24910m = null;
        this.f24911n = null;
        this.f24912o = null;
        this.f24913p = null;
        this.f24914q = null;
        this.f24915r = null;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onForeground() {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onPause() {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onResume() {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onStart() {
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    public void onStop() {
    }

    /* JADX INFO: renamed from: y0 */
    public void m24057y0() {
        ViewGroup viewGroup = this.f24900c;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new b(this));
        }
        c cVar = new c(this.f24903f);
        this.f24908k = cVar;
        this.f24903f.addOnItemTouchListener(cVar);
        this.f24911n.addOnItemTouchListener(new d(this.f24911n));
        BNCommonTitleBar bNCommonTitleBar = this.f24901d;
        if (bNCommonTitleBar != null) {
            bNCommonTitleBar.setRightOnClickedListener(new e());
            this.f24901d.setLeftOnClickedListener(new f());
        }
    }

    @Override // com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4727l
    /* JADX INFO: renamed from: a */
    public void mo21329a(InterfaceC4707m interfaceC4707m) {
        this.f24898a = interfaceC4707m;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    /* JADX INFO: renamed from: a */
    public void mo21221a(Context context, Bundle bundle) {
        m24035F0();
        C4547a.getInstance().addObserver(this.f24916s);
        if (C4820j.m21710e()) {
            C4965a.m22720b().m22722a(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4702j
    /* JADX INFO: renamed from: a */
    public View mo21220a(Activity activity, Bundle bundle, View view) {
        this.f24899b = activity;
        m24042a(bundle);
        if (activity instanceof FragmentActivity) {
            this.f24914q = (LifecycleOwner) activity;
            this.f24915r = C5190a.m24565b((FragmentActivity) activity, bundle);
        }
        return m24037H0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m24052p(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGShortcutPageImpl", "handleClickAllShortcutFunc: " + i10 + ",isEditState: " + this.f24909l);
        }
        if (this.f24909l) {
            RGShortcutPageVM rGShortcutPageVM = this.f24913p;
            if (rGShortcutPageVM != null) {
                rGShortcutPageVM.addCustomShortcut(i10);
                return;
            }
            return;
        }
        m24055r(i10);
    }
}
