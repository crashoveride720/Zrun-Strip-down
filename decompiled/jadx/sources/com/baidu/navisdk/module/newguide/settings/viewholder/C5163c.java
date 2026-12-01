package com.baidu.navisdk.module.newguide.settings.viewholder;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.module.newguide.settings.C5144h;
import com.baidu.navisdk.module.newguide.settings.model.C5148a;
import com.baidu.navisdk.module.newguide.settings.model.C5149b;
import com.baidu.navisdk.module.newguide.settings.model.C5152e;
import com.baidu.navisdk.module.newguide.settings.p131i.InterfaceC5146a;
import com.baidu.navisdk.module.newguide.settings.viewmodel.C5173a;
import com.baidu.navisdk.module.newguide.widgets.C5195a;
import com.baidu.navisdk.module.routepreference.C5264c;
import com.baidu.navisdk.module.routepreference.C5272j;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingExplainSwitchItem;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5163c extends C5144h.b {

    /* JADX INFO: renamed from: b */
    private RecyclerView f24979b;

    /* JADX INFO: renamed from: c */
    private g f24980c;

    /* JADX INFO: renamed from: d */
    private ArrayList<C5272j> f24981d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC5146a f24982e;

    /* JADX INFO: renamed from: f */
    private TextView f24983f;

    /* JADX INFO: renamed from: g */
    private BNSettingExplainSwitchItem f24984g;

    /* JADX INFO: renamed from: h */
    private BNSettingExplainSwitchItem f24985h;

    /* JADX INFO: renamed from: i */
    private View f24986i;

    /* JADX INFO: renamed from: j */
    private View f24987j;

    /* JADX INFO: renamed from: k */
    private final BNSettingExplainSwitchItem.InterfaceC5373c f24988k;

    /* JADX INFO: renamed from: l */
    private int f24989l;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.c$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5173a c5173aMo23979q;
            if (C5163c.this.f24982e == null || (c5173aMo23979q = C5163c.this.f24982e.mo23979q()) == null) {
                return;
            }
            int iM24122b = C5163c.this.m24122b(C5163c.this.f24979b.getChildAdapterPosition(view));
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("ShortcutFuncGroupItemVi", "onClick clickPrefer: " + iM24122b + ",mCurrentPrefer: " + C5163c.this.f24989l);
            }
            c5173aMo23979q.m24267b(iM24122b, C5163c.this.f24989l);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.c$b */
    public class b implements InterfaceC1017b0<ArrayList<C5272j>> {
        public b() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ArrayList<C5272j> arrayList) {
            C5163c.this.f24981d = arrayList;
            if (C5163c.this.f24980c != null) {
                C5163c.this.f24980c.m24138a(C5163c.this.f24981d);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.c$c */
    public class c implements InterfaceC1017b0<C5149b> {
        public c() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5149b c5149b) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("ShortcutFuncGroupItemVi", "onChanged CURRENT_PREFER_VALUE: " + c5149b);
            }
            if (c5149b != null) {
                C5163c.this.f24989l = c5149b.f24877a;
                if (C5163c.this.f24980c != null) {
                    C5163c.this.f24980c.m24136a(C5163c.this.f24989l, c5149b.f24878b);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.c$d */
    public class d implements InterfaceC1017b0<C5148a> {
        public d() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5148a c5148a) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("ShortcutFuncGroupItemVi", "plate limit onChanged: " + c5148a);
            }
            C5163c.this.m24120a(c5148a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.c$e */
    public class e implements InterfaceC1017b0<Boolean> {
        public e() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("ShortcutFuncGroupItemVi", "DAY_NIGHT_MODE_CHANGE onChanged: " + bool);
            }
            if (C5163c.this.f24980c != null) {
                C5163c.this.f24980c.notifyDataSetChanged();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.c$f */
    public static class f extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: a */
        private final ImageView f24995a;

        /* JADX INFO: renamed from: b */
        private final TextView f24996b;

        /* JADX INFO: renamed from: c */
        private final TextView f24997c;

        public f(View view) {
            super(view);
            this.f24995a = (ImageView) view.findViewById(C4662R.id.bnav_rg_setting_prefer_icon);
            this.f24996b = (TextView) view.findViewById(C4662R.id.bnav_rg_setting_prefer_name);
            this.f24997c = (TextView) view.findViewById(C4662R.id.bnav_rg_setting_default_prefer_tip);
        }

        /* JADX INFO: renamed from: a */
        public void m24135a(C5272j c5272j, int i10, int i11) {
            if (c5272j == null) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38116c("ShortcutFuncGroupItemVi", "update: data null");
                    return;
                }
                return;
            }
            if ((c5272j.f25759b & i10) == 0 || C5264c.m25061g(i10) != 1) {
                if (C7080b.m37800b()) {
                    if (c5272j.f25761d <= 0) {
                        c5272j.f25761d = c5272j.m25093a();
                    }
                    this.f24995a.setImageDrawable(JarUtils.getResources().getDrawable(c5272j.f25761d));
                } else {
                    this.f24995a.setImageDrawable(JarUtils.getResources().getDrawable(c5272j.m25094b()));
                }
                this.itemView.setSelected(false);
            } else {
                if (c5272j.f25760c <= 0) {
                    c5272j.f25760c = c5272j.m25095c();
                }
                this.f24995a.setImageDrawable(JarUtils.getResources().getDrawable(c5272j.f25760c));
                this.itemView.setSelected(true);
            }
            this.f24996b.setText(c5272j.f25758a);
            int i12 = c5272j.f25759b & i11;
            TextView textView = this.f24997c;
            if (i12 != 0) {
                textView.setVisibility(0);
            } else {
                textView.setVisibility(4);
            }
        }
    }

    public C5163c(Context context, View view, View.OnClickListener onClickListener, C5144h.a aVar, InterfaceC5146a interfaceC5146a, BNSettingExplainSwitchItem.InterfaceC5373c interfaceC5373c) {
        super(2, view, aVar);
        this.f24982e = interfaceC5146a;
        this.f24988k = interfaceC5373c;
        m24119a(context);
        m24129d();
        m24127c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m24120a(C5148a c5148a) {
        if (c5148a != null) {
            BNSettingExplainSwitchItem bNSettingExplainSwitchItem = this.f24984g;
            if (bNSettingExplainSwitchItem != null) {
                bNSettingExplainSwitchItem.setChecked(c5148a.f24869b);
                if (C5369b.m25766i().mo21375h()) {
                    this.f24984g.setTitle("避开限行");
                }
                if (TextUtils.isEmpty(c5148a.f24873f)) {
                    this.f24984g.m25770a();
                    this.f24983f = null;
                } else if (this.f24983f == null) {
                    TextView textView = new TextView(this.itemView.getContext());
                    this.f24983f = textView;
                    textView.setTextColor(Color.parseColor("#45cc6a"));
                    this.f24983f.setText(c5148a.f24873f);
                    this.f24984g.m25775b(this.f24983f);
                }
            }
            BNSettingExplainSwitchItem bNSettingExplainSwitchItem2 = this.f24985h;
            if (bNSettingExplainSwitchItem2 != null) {
                bNSettingExplainSwitchItem2.setChecked(c5148a.f24868a);
                this.f24985h.setSubText(c5148a.f24868a ? "已为您避开道路限重区域" : "开启后可避开道路限重区域");
            }
            if (c5148a.f24874g) {
                boolean zM21675b = EnumC4802b.FUNC_PLATE_LIMIT.m21675b();
                BNSettingExplainSwitchItem bNSettingExplainSwitchItem3 = this.f24984g;
                if (bNSettingExplainSwitchItem3 != null) {
                    bNSettingExplainSwitchItem3.setVisibility(zM21675b ? 0 : 8);
                }
                View view = this.f24986i;
                if (view != null) {
                    view.setVisibility(zM21675b ? 0 : 8);
                }
                if (C5369b.m25766i().mo21375h()) {
                    BNSettingExplainSwitchItem bNSettingExplainSwitchItem4 = this.f24984g;
                    if (bNSettingExplainSwitchItem4 != null) {
                        bNSettingExplainSwitchItem4.setVisibility(8);
                    }
                    BNSettingExplainSwitchItem bNSettingExplainSwitchItem5 = this.f24985h;
                    if (bNSettingExplainSwitchItem5 != null) {
                        bNSettingExplainSwitchItem5.setVisibility(0);
                    }
                    View view2 = this.f24987j;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                } else {
                    BNSettingExplainSwitchItem bNSettingExplainSwitchItem6 = this.f24985h;
                    if (bNSettingExplainSwitchItem6 != null) {
                        bNSettingExplainSwitchItem6.setVisibility(8);
                    }
                    View view3 = this.f24987j;
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                }
            } else {
                BNSettingExplainSwitchItem bNSettingExplainSwitchItem7 = this.f24984g;
                if (bNSettingExplainSwitchItem7 != null) {
                    bNSettingExplainSwitchItem7.setVisibility(8);
                }
                View view4 = this.f24986i;
                if (view4 != null) {
                    view4.setVisibility(8);
                }
                BNSettingExplainSwitchItem bNSettingExplainSwitchItem8 = this.f24985h;
                if (bNSettingExplainSwitchItem8 != null) {
                    bNSettingExplainSwitchItem8.setVisibility(8);
                }
                View view5 = this.f24987j;
                if (view5 != null) {
                    view5.setVisibility(8);
                }
            }
        }
        m24125b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public int m24122b(int i10) {
        int size;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ShortcutFuncGroupItemVi", "getPreferValue: " + i10);
        }
        ArrayList<C5272j> arrayList = this.f24981d;
        if (arrayList == null || i10 < 0 || i10 >= (size = arrayList.size())) {
            return -1;
        }
        C5272j c5272j = this.f24981d.get(i10);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ShortcutFuncGroupItemVi", "getPreferValue: " + size + ", " + c5272j);
        }
        if (c5272j != null) {
            return c5272j.f25759b;
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    private void m24127c() {
        this.f24984g.setOnCheckedListener(this.f24988k);
        this.f24985h.setOnCheckedListener(this.f24988k);
    }

    /* JADX INFO: renamed from: d */
    private void m24129d() {
        InterfaceC5146a interfaceC5146a = this.f24982e;
        if (interfaceC5146a != null) {
            C5173a c5173aMo23979q = interfaceC5146a.mo23979q();
            LifecycleOwner lifecycleOwnerMo23980s = this.f24982e.mo23980s();
            if (c5173aMo23979q == null || lifecycleOwnerMo23980s == null) {
                return;
            }
            c5173aMo23979q.m24283h().observe(lifecycleOwnerMo23980s, new b());
            c5173aMo23979q.m24281g().observe(lifecycleOwnerMo23980s, new c());
            c5173aMo23979q.m24278f().observe(lifecycleOwnerMo23980s, new d());
            c5173aMo23979q.m24258a(2).observe(lifecycleOwnerMo23980s, new e());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.c$g */
    public static class g extends RecyclerView.AbstractC1126h<f> {

        /* JADX INFO: renamed from: a */
        private ArrayList<C5272j> f24998a;

        /* JADX INFO: renamed from: b */
        private final View.OnClickListener f24999b;

        /* JADX INFO: renamed from: c */
        private int f25000c;

        /* JADX INFO: renamed from: d */
        private int f25001d;

        public g(View.OnClickListener onClickListener) {
            this.f24999b = onClickListener;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(f fVar, int i10) {
            fVar.m24135a(this.f24998a.get(i10), this.f25000c, this.f25001d);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        public int getItemCount() {
            ArrayList<C5272j> arrayList = this.f24998a;
            if (arrayList != null) {
                return arrayList.size();
            }
            return 0;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        public f onCreateViewHolder(ViewGroup viewGroup, int i10) {
            View viewM37783a = C7080b.m37783a(viewGroup.getContext(), C4662R.layout.nsdk_layout_rg_setting_prefer_item, viewGroup, false);
            viewM37783a.setOnClickListener(this.f24999b);
            return new f(viewM37783a);
        }

        /* JADX INFO: renamed from: a */
        public void m24136a(int i10, int i11) {
            this.f25000c = i10;
            this.f25001d = i11;
            notifyDataSetChanged();
        }

        /* JADX INFO: renamed from: a */
        public void m24138a(ArrayList<C5272j> arrayList) {
            this.f24998a = arrayList;
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m24125b() {
        if (!EnumC4802b.FUNC_ROUTE_PREFER.m21675b()) {
            this.f24979b.setVisibility(8);
        }
        if (!EnumC4802b.FUNC_PLATE_LIMIT.m21675b()) {
            this.f24984g.setVisibility(8);
            this.f24986i.setVisibility(8);
            this.f24985h.setVisibility(8);
            this.f24987j.setVisibility(8);
        }
        if (mo24005a()) {
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = 0;
            }
            this.itemView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m24119a(Context context) {
        this.f24979b = (RecyclerView) this.itemView.findViewById(C4662R.id.bn_rg_setting_group_route_prefer);
        this.f24979b.setLayoutManager(new GridLayoutManager(context, 3));
        int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_2dp);
        this.f24979b.addItemDecoration(new C5195a(3, dimensionPixelSize, dimensionPixelSize));
        this.f24979b.setNestedScrollingEnabled(false);
        this.f24979b.setFocusableInTouchMode(false);
        g gVar = new g(new a());
        this.f24980c = gVar;
        this.f24979b.setAdapter(gVar);
        this.f24984g = (BNSettingExplainSwitchItem) m24006a(C4662R.id.nav_license_plates_limit_layout);
        this.f24986i = m24006a(C4662R.id.bn_rg_setting_group_route_l1);
        this.f24985h = (BNSettingExplainSwitchItem) m24006a(C4662R.id.nav_license_weight_limit_layout);
        this.f24987j = m24006a(C4662R.id.bn_rg_setting_group_route_l4);
        m24125b();
    }

    @Override // com.baidu.navisdk.module.newguide.settings.C5144h.b, com.baidu.navisdk.module.newguide.settings.C5144h.c
    /* JADX INFO: renamed from: a */
    public void mo24004a(C5152e c5152e) {
        super.mo24004a(c5152e);
    }

    @Override // com.baidu.navisdk.module.newguide.settings.C5144h.b
    /* JADX INFO: renamed from: a */
    public boolean mo24005a() {
        if (EnumC4802b.FUNC_ROUTE_PREFER.m21675b() || (EnumC4802b.FUNC_PLATE_LIMIT.m21675b() && this.f24986i.getVisibility() != 8)) {
            return super.mo24005a();
        }
        return true;
    }
}
