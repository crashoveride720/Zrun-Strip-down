package com.baidu.navisdk.module.newguide.settings.viewholder;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.module.newguide.recommendvoice.C5131a;
import com.baidu.navisdk.module.newguide.settings.C5144h;
import com.baidu.navisdk.module.newguide.settings.model.C5152e;
import com.baidu.navisdk.module.newguide.settings.p131i.InterfaceC5146a;
import com.baidu.navisdk.module.newguide.settings.shortcut.beans.C5155a;
import com.baidu.navisdk.module.newguide.settings.shortcut.views.RGShortcutFunCellView;
import com.baidu.navisdk.module.newguide.settings.viewmodel.C5173a;
import com.baidu.navisdk.module.newguide.widgets.C5195a;
import com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingExplainSwitchItem;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.f */
/* JADX INFO: loaded from: classes2.dex */
public class C5166f extends C5144h.b {

    /* JADX INFO: renamed from: b */
    private final View f25039b;

    /* JADX INFO: renamed from: c */
    private final RecyclerView f25040c;

    /* JADX INFO: renamed from: d */
    private final e f25041d;

    /* JADX INFO: renamed from: e */
    private ArrayList<C5155a> f25042e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC5146a f25043f;

    /* JADX INFO: renamed from: g */
    private C5131a f25044g;

    /* JADX INFO: renamed from: h */
    private View f25045h;

    /* JADX INFO: renamed from: i */
    private BNSettingExplainSwitchItem f25046i;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.f$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C5173a c5173aMo23979q;
            if (C5166f.this.f25043f == null || (c5173aMo23979q = C5166f.this.f25043f.mo23979q()) == null) {
                return;
            }
            c5173aMo23979q.m24279f(C5166f.this.m24179b(C5166f.this.f25040c.getChildAdapterPosition(view)));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.f$b */
    public class b implements InterfaceC1017b0<ArrayList<C5155a>> {
        public b() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ArrayList<C5155a> arrayList) {
            C5166f.this.f25042e = arrayList;
            if (C5166f.this.f25041d != null) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("ShortcutFuncGroupItemVi", "rgShortcutFunData onChanged: " + C5166f.this.f25042e);
                }
                C5166f.this.f25041d.m24191a(C5166f.this.f25042e);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.f$c */
    public class c implements InterfaceC1017b0<Boolean> {
        public c() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("ShortcutFuncGroupItemVi", "SETTING_PAGE_STATUS onChanged: " + bool);
            }
            if (C5166f.this.f25044g != null) {
                C5166f.this.f25044g.m23785a(bool.booleanValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.f$d */
    public class d implements InterfaceC1017b0<Boolean> {
        public d() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean bool) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("ShortcutFuncGroupItemVi", "ROAD_CONDITION onChanged: " + bool);
            }
            if (C5166f.this.f25046i != null) {
                C5166f.this.f25046i.setChecked(bool.booleanValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.f$f */
    public static class f extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: a */
        private final RGShortcutFunCellView f25054a;

        public f(View view) {
            super(view);
            if (view instanceof RGShortcutFunCellView) {
                this.f25054a = (RGShortcutFunCellView) view;
            } else {
                this.f25054a = null;
            }
        }

        /* JADX INFO: renamed from: a */
        public void mo23793a(C5155a c5155a) {
            RGShortcutFunCellView rGShortcutFunCellView = this.f25054a;
            if (rGShortcutFunCellView != null) {
                rGShortcutFunCellView.setTextContent(c5155a.f24890b);
                this.f25054a.m24067a(c5155a.f24891c);
                this.f25054a.m24069a(c5155a.f24896h, c5155a.f24897i);
            }
        }
    }

    public C5166f(Context context, View view, BNSettingExplainSwitchItem.InterfaceC5373c interfaceC5373c, C5144h.a aVar, InterfaceC5146a interfaceC5146a) {
        super(1, view, aVar);
        this.f25043f = interfaceC5146a;
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C4662R.id.bn_rg_setting_group_shortcut);
        this.f25040c = recyclerView;
        View viewFindViewById = view.findViewById(C4662R.id.bn_rg_setting_group_shortcut_l0);
        this.f25039b = viewFindViewById;
        recyclerView.setLayoutManager(new GridLayoutManager(context, 4));
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setFocusableInTouchMode(false);
        recyclerView.addItemDecoration(new C5195a(4, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_10dp), 0));
        if (C4820j.m21710e()) {
            this.f25044g = new C5131a();
        }
        e eVar = new e(new a(), this.f25044g);
        this.f25041d = eVar;
        recyclerView.setAdapter(eVar);
        viewFindViewById.setVisibility(8);
        this.f25045h = view.findViewById(C4662R.id.nav_new_road_condition_layout);
        this.f25046i = (BNSettingExplainSwitchItem) view.findViewById(C4662R.id.nav_new_road_condition_item);
        if (interfaceC5146a != null) {
            C5173a c5173aMo23979q = interfaceC5146a.mo23979q();
            LifecycleOwner lifecycleOwnerMo23980s = interfaceC5146a.mo23980s();
            if (c5173aMo23979q != null && lifecycleOwnerMo23980s != null) {
                c5173aMo23979q.m24285i().observe(lifecycleOwnerMo23980s, new b());
                c5173aMo23979q.m24258a(26).observe(lifecycleOwnerMo23980s, new c());
                c5173aMo23979q.m24258a(32).observe(lifecycleOwnerMo23980s, new d());
            }
        }
        this.f25046i.setOnCheckedListener(interfaceC5373c);
        this.f25045h.setVisibility(0);
        m24181b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public int m24179b(int i10) {
        int size;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ShortcutFuncGroupItemVi", "getShortcutId: " + i10);
        }
        ArrayList<C5155a> arrayList = this.f25042e;
        if (arrayList == null || i10 < 0 || i10 >= (size = arrayList.size())) {
            return 0;
        }
        C5155a c5155a = this.f25042e.get(i10);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ShortcutFuncGroupItemVi", "getShortcutId: " + size + ", " + c5155a);
        }
        if (c5155a != null) {
            return c5155a.f24889a;
        }
        return 0;
    }

    @Override // com.baidu.navisdk.module.newguide.settings.C5144h.b
    /* JADX INFO: renamed from: a */
    public boolean mo24005a() {
        if ((EnumC4802b.FUNC_ROAD_CONDITION_SWITCH.m21675b() && C5032a.m23099b().m23105a("NAVI_SUPPORT_NEW_BTN", true)) || EnumC4802b.FUNC_GROUP_SHORTCUT.m21675b()) {
            return super.mo24005a();
        }
        return true;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.viewholder.f$e */
    public static class e extends RecyclerView.AbstractC1126h<f> {

        /* JADX INFO: renamed from: a */
        private ArrayList<C5155a> f25051a;

        /* JADX INFO: renamed from: b */
        private final View.OnClickListener f25052b;

        /* JADX INFO: renamed from: c */
        private final C5131a f25053c;

        public e(View.OnClickListener onClickListener, C5131a c5131a) {
            this.f25052b = onClickListener;
            this.f25053c = c5131a;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onViewDetachedFromWindow(f fVar) {
            super.onViewDetachedFromWindow(fVar);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("ShortcutFuncGroupItemVi", "onViewDetachedFromWindow: " + fVar);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onViewRecycled(f fVar) {
            super.onViewRecycled(fVar);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("ShortcutFuncGroupItemVi", "onViewRecycled: " + fVar);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        public int getItemCount() {
            ArrayList<C5155a> arrayList = this.f25051a;
            if (arrayList != null) {
                return arrayList.size();
            }
            return 0;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        public int getItemViewType(int i10) {
            C5155a c5155a = this.f25051a.get(i10);
            if (this.f25053c == null || c5155a.f24889a != 6) {
                return (c5155a.f24896h == null && c5155a.f24897i == null) ? 3 : 2;
            }
            return 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        public f onCreateViewHolder(ViewGroup viewGroup, int i10) {
            if (i10 == 1) {
                return this.f25053c.m23784a(viewGroup, this.f25052b);
            }
            View viewM37783a = C7080b.m37783a(viewGroup.getContext(), C4662R.layout.nsdk_layout_rg_setting_shortcut_func_item, viewGroup, false);
            viewM37783a.setOnClickListener(this.f25052b);
            return new f(viewM37783a);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
            super.onDetachedFromRecyclerView(recyclerView);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("ShortcutFuncGroupItemVi", "onDetachedFromRecyclerView: ");
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(f fVar, int i10) {
            boolean z10 = fVar instanceof C5131a.e;
            ArrayList<C5155a> arrayList = this.f25051a;
            if (z10) {
                ((C5131a.e) fVar).mo23793a(arrayList.get(i10));
            } else {
                fVar.mo23793a(arrayList.get(i10));
            }
        }

        /* JADX INFO: renamed from: a */
        public void m24191a(ArrayList<C5155a> arrayList) {
            this.f25051a = arrayList;
            notifyDataSetChanged();
        }
    }

    @Override // com.baidu.navisdk.module.newguide.settings.C5144h.b, com.baidu.navisdk.module.newguide.settings.C5144h.c
    /* JADX INFO: renamed from: a */
    public void mo24004a(C5152e c5152e) {
        super.mo24004a(c5152e);
    }

    /* JADX INFO: renamed from: b */
    private void m24181b() {
        if (!EnumC4802b.FUNC_GROUP_SHORTCUT.m21675b()) {
            this.itemView.findViewById(C4662R.id.shortcut_group).setVisibility(8);
        }
        if (!EnumC4802b.FUNC_ROAD_CONDITION_SWITCH.m21675b()) {
            this.f25045h.setVisibility(8);
        }
        if (mo24005a()) {
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = 0;
            }
            this.itemView.setVisibility(8);
        }
    }
}
