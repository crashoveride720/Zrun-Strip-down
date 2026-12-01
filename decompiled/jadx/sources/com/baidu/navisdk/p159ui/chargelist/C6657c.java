package com.baidu.navisdk.p159ui.chargelist;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.AbstractC4903i;
import com.baidu.navisdk.p159ui.chargelist.data.beans.C6661c;
import com.baidu.navisdk.p159ui.chargelist.data.beans.C6662d;
import com.baidu.navisdk.p159ui.chargelist.interfaces.InterfaceC6669b;
import com.baidu.navisdk.p159ui.chargelist.widget.ChargeListHeadView;
import com.baidu.navisdk.p159ui.chargelist.widget.ChargeListItemView;
import com.baidu.navisdk.p159ui.chargelist.widget.ChargeListSingleView;
import com.baidu.navisdk.p159ui.widget.dialog.BNCustomDialog;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.p057b.C3582i;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C6657c extends RecyclerView.AbstractC1126h<b> {

    /* JADX INFO: renamed from: a */
    private final Context f31468a;

    /* JADX INFO: renamed from: b */
    private final int f31469b;

    /* JADX INFO: renamed from: c */
    private InterfaceC6669b f31470c;

    /* JADX INFO: renamed from: d */
    private List<? extends AbstractC4903i> f31471d;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.c$a */
    public static final class a extends b {

        /* JADX INFO: renamed from: a */
        private final ChargeListHeadView f31472a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            view.getClass();
            View viewFindViewById = view.findViewById(C4662R.id.charge_list_head_container);
            viewFindViewById.getClass();
            this.f31472a = (ChargeListHeadView) viewFindViewById;
        }

        /* JADX INFO: renamed from: a */
        public final ChargeListHeadView m33531a() {
            return this.f31472a;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.c$b */
    public static class b extends RecyclerView.AbstractC1122d0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            view.getClass();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.c$c */
    public static final class c extends b {

        /* JADX INFO: renamed from: a */
        private final RelativeLayout f31473a;

        /* JADX INFO: renamed from: b */
        private final ChargeListItemView f31474b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(View view) {
            super(view);
            view.getClass();
            View viewFindViewById = view.findViewById(C4662R.id.charge_list_medium_container);
            viewFindViewById.getClass();
            this.f31473a = (RelativeLayout) viewFindViewById;
            View viewFindViewById2 = view.findViewById(C4662R.id.charge_list_medium_item);
            viewFindViewById2.getClass();
            this.f31474b = (ChargeListItemView) viewFindViewById2;
        }

        /* JADX INFO: renamed from: a */
        public final ChargeListItemView m33532a() {
            return this.f31474b;
        }

        /* JADX INFO: renamed from: b */
        public final RelativeLayout m33533b() {
            return this.f31473a;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.c$d */
    public static final class d extends b {

        /* JADX INFO: renamed from: a */
        private final ChargeListSingleView f31475a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view) {
            super(view);
            view.getClass();
            View viewFindViewById = view.findViewById(C4662R.id.charge_list_single_container);
            viewFindViewById.getClass();
            this.f31475a = (ChargeListSingleView) viewFindViewById;
        }

        /* JADX INFO: renamed from: a */
        public final ChargeListSingleView m33534a() {
            return this.f31475a;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.c$e */
    public static final class e extends b {

        /* JADX INFO: renamed from: a */
        private final FrameLayout f31476a;

        /* JADX INFO: renamed from: b */
        private final ChargeListItemView f31477b;

        /* JADX INFO: renamed from: c */
        private final TextView f31478c;

        /* JADX INFO: renamed from: d */
        private final FrameLayout f31479d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(View view) {
            super(view);
            view.getClass();
            View viewFindViewById = view.findViewById(C4662R.id.charge_list_tail_container);
            viewFindViewById.getClass();
            this.f31476a = (FrameLayout) viewFindViewById;
            View viewFindViewById2 = view.findViewById(C4662R.id.charge_list_large_item);
            viewFindViewById2.getClass();
            this.f31477b = (ChargeListItemView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(C4662R.id.charge_list_text);
            viewFindViewById3.getClass();
            this.f31478c = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(C4662R.id.charge_list_fold_container);
            viewFindViewById4.getClass();
            this.f31479d = (FrameLayout) viewFindViewById4;
        }

        /* JADX INFO: renamed from: a */
        public final ChargeListItemView m33535a() {
            return this.f31477b;
        }

        /* JADX INFO: renamed from: b */
        public final FrameLayout m33536b() {
            return this.f31479d;
        }

        /* JADX INFO: renamed from: c */
        public final FrameLayout m33537c() {
            return this.f31476a;
        }

        /* JADX INFO: renamed from: d */
        public final TextView m33538d() {
            return this.f31478c;
        }
    }

    public C6657c(Context context, int i10) {
        context.getClass();
        this.f31468a = context;
        this.f31469b = i10;
    }

    /* JADX INFO: renamed from: a */
    private final void m33506a(e eVar, int i10) {
        int iM33512b = m33512b(i10);
        if (iM33512b == 0 || iM33512b == 1) {
            AbstractC4903i abstractC4903iM33501a = m33501a(i10);
            if (abstractC4903iM33501a instanceof C6662d) {
                C6662d c6662d = (C6662d) abstractC4903iM33501a;
                int iMo22360a = c6662d.mo22360a();
                m33502a((View) eVar.m33535a(), 0);
                m33502a(eVar.m33536b(), 8);
                eVar.m33535a().m33699a(this.f31469b, c6662d);
                m33509a(eVar.m33535a(), i10);
                C6663e.f31518a.m33571a(eVar.m33537c(), m33519d(), C6658d.m33539a(C6658d.f31480a, 3, iMo22360a, false, 4, null));
                return;
            }
            return;
        }
        if (iM33512b != 4) {
            return;
        }
        final AbstractC4903i abstractC4903iM33501a2 = m33501a(i10);
        if (abstractC4903iM33501a2 instanceof C6661c) {
            C6661c c6661c = (C6661c) abstractC4903iM33501a2;
            int iMo22360a2 = c6661c.mo22360a();
            m33502a((View) eVar.m33535a(), 8);
            m33502a(eVar.m33536b(), 0);
            C6663e c6663e = C6663e.f31518a;
            c6663e.m33571a(eVar.m33536b(), m33519d(), C4662R.drawable.bnav_energy_item_bottom_radius_bg);
            Drawable drawableM33573b = c6663e.m33573b(m33519d(), c6661c.m33553i() ? C4662R.drawable.nsdk_energy_charge_arrow_up : C4662R.drawable.nsdk_energy_charge_arrow_down);
            drawableM33573b.getClass();
            drawableM33573b.setBounds(0, 0, ScreenUtil.getInstance().dip2px(10), ScreenUtil.getInstance().dip2px(10));
            eVar.m33538d().setCompoundDrawables(null, null, drawableM33573b, null);
            eVar.m33538d().setText(c6661c.m33552h());
            c6663e.m33572a(eVar.m33538d(), m33519d(), C4662R.color.bnav_charge_list_tail_info_color);
            c6663e.m33571a(eVar.m33537c(), m33519d(), C6658d.f31480a.m33541a(3, iMo22360a2, c6661c.m33553i()));
            eVar.m33536b().setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.chargelist.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C6657c.m33508a(this.f31566a, abstractC4903iM33501a2, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m33513b(C6657c c6657c, int i10, View view) {
        c6657c.getClass();
        AbstractC4903i abstractC4903iM33501a = c6657c.m33501a(i10);
        if (!(abstractC4903iM33501a instanceof C6662d) || c6657c.f31470c == null) {
            return;
        }
        C6662d c6662d = (C6662d) abstractC4903iM33501a;
        boolean zM33568u = c6662d.m33568u();
        InterfaceC6669b interfaceC6669b = c6657c.f31470c;
        if (zM33568u) {
            interfaceC6669b.getClass();
            interfaceC6669b.mo28740a(c6662d);
        } else {
            interfaceC6669b.getClass();
            interfaceC6669b.mo28744c(c6662d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m33515c(final C6657c c6657c, int i10, View view) {
        c6657c.getClass();
        final AbstractC4903i abstractC4903iM33501a = c6657c.m33501a(i10);
        if (abstractC4903iM33501a != null) {
            String strValueOf = abstractC4903iM33501a instanceof C6662d ? String.valueOf(((C6662d) abstractC4903iM33501a).m33557j().m22098l()) : "";
            BNCustomDialog.Builder builder = new BNCustomDialog.Builder(c6657c.f31468a);
            final BNCustomDialog bNCustomDialogBuild = builder.setContentView(C4662R.layout.bnav_layout_charge_route_confirm_dialog).style(C4662R.style.BNCommonDialogStyle).cancelTouchout(true).build();
            builder.setViewText(C4662R.id.modify_dialog_title, "发起路线规划");
            builder.setViewText(C4662R.id.modify_dialog_subtitle, "确定去" + strValueOf + (char) 20040);
            builder.setViewText(C4662R.id.modify_dialog_first_btn, "取消");
            builder.setViewText(C4662R.id.modify_dialog_second_btn, "确定");
            builder.addViewOnclick(C4662R.id.modify_dialog_first_btn, new View.OnClickListener() { // from class: com.baidu.navisdk.ui.chargelist.k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C6657c.m33510a(bNCustomDialogBuild, view2);
                }
            });
            builder.addViewOnclick(C4662R.id.modify_dialog_second_btn, new View.OnClickListener() { // from class: com.baidu.navisdk.ui.chargelist.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C6657c.m33511a(bNCustomDialogBuild, abstractC4903iM33501a, c6657c, view2);
                }
            });
            bNCustomDialogBuild.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m33518d(C6657c c6657c, int i10, View view) {
        c6657c.getClass();
        AbstractC4903i abstractC4903iM33501a = c6657c.m33501a(i10);
        if (!(abstractC4903iM33501a instanceof C6662d) || c6657c.f31470c == null) {
            return;
        }
        C6662d c6662d = (C6662d) abstractC4903iM33501a;
        boolean zM33568u = c6662d.m33568u();
        InterfaceC6669b interfaceC6669b = c6657c.f31470c;
        if (zM33568u) {
            interfaceC6669b.getClass();
            interfaceC6669b.mo28740a(c6662d);
        } else {
            interfaceC6669b.getClass();
            interfaceC6669b.mo28744c(c6662d);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        List<? extends AbstractC4903i> list = this.f31471d;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public long getItemId(int i10) {
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemViewType(int i10) {
        AbstractC4903i abstractC4903iM33501a = m33501a(i10);
        return abstractC4903iM33501a != null ? abstractC4903iM33501a.mo22365e() : i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public b onCreateViewHolder(ViewGroup viewGroup, int i10) {
        viewGroup.getClass();
        if (i10 == 0) {
            View viewInflate = LayoutInflater.from(this.f31468a).inflate(C4662R.layout.bnav_layout_charge_single_container, viewGroup, false);
            viewInflate.getClass();
            return new d(viewInflate);
        }
        if (i10 == 1) {
            View viewInflate2 = LayoutInflater.from(this.f31468a).inflate(C4662R.layout.bnav_layout_charge_head_container, viewGroup, false);
            viewInflate2.getClass();
            return new a(viewInflate2);
        }
        if (i10 == 2) {
            View viewInflate3 = LayoutInflater.from(this.f31468a).inflate(C4662R.layout.bnav_layout_charge_list_view_medium, viewGroup, false);
            viewInflate3.getClass();
            return new c(viewInflate3);
        }
        if (i10 != 3) {
            View viewInflate4 = LayoutInflater.from(this.f31468a).inflate(C4662R.layout.bnav_layout_charge_list_view_medium, viewGroup, false);
            viewInflate4.getClass();
            return new b(viewInflate4);
        }
        View viewInflate5 = LayoutInflater.from(this.f31468a).inflate(C4662R.layout.bnav_layout_charge_list_view_tail, viewGroup, false);
        viewInflate5.getClass();
        return new e(viewInflate5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10, List list) {
        m33527a((b) abstractC1122d0, i10, (List<Object>) list);
    }

    /* JADX INFO: renamed from: d */
    private final boolean m33519d() {
        return this.f31469b == 2;
    }

    /* JADX INFO: renamed from: b */
    public final void m33530b() {
        this.f31470c = null;
    }

    /* JADX INFO: renamed from: b */
    private final int m33512b(int i10) {
        AbstractC4903i abstractC4903iM33501a = m33501a(i10);
        return abstractC4903iM33501a != null ? abstractC4903iM33501a.mo22364d() : i10;
    }

    /* JADX INFO: renamed from: c */
    private final boolean m33517c() {
        return this.f31469b == 2;
    }

    /* JADX INFO: renamed from: a */
    public final void m33529a(List<? extends AbstractC4903i> list) {
        list.getClass();
        this.f31471d = list;
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: a */
    public final void m33528a(InterfaceC6669b interfaceC6669b) {
        interfaceC6669b.getClass();
        this.f31470c = interfaceC6669b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(b bVar, int i10) {
        bVar.getClass();
        int adapterPosition = bVar.getAdapterPosition();
        if (bVar instanceof a) {
            m33503a((a) bVar, adapterPosition);
            return;
        }
        if (bVar instanceof c) {
            m33504a((c) bVar, adapterPosition);
        } else if (bVar instanceof e) {
            m33506a((e) bVar, adapterPosition);
        } else if (bVar instanceof d) {
            m33505a((d) bVar, adapterPosition);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33527a(b bVar, int i10, List<Object> list) {
        bVar.getClass();
        list.getClass();
        super.onBindViewHolder(bVar, i10, list);
    }

    /* JADX INFO: renamed from: a */
    private final AbstractC4903i m33501a(int i10) {
        List<? extends AbstractC4903i> list = this.f31471d;
        if (list == null || list.size() <= i10) {
            return null;
        }
        List<? extends AbstractC4903i> list2 = this.f31471d;
        AbstractC4903i abstractC4903i = list2 != null ? list2.get(i10) : null;
        if (abstractC4903i != null) {
            return abstractC4903i;
        }
        C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.model.datastruct.ChargeWrapper");
        return null;
    }

    /* JADX INFO: renamed from: a */
    private final void m33503a(a aVar, int i10) {
        AbstractC4903i abstractC4903iM33501a = m33501a(i10);
        if (abstractC4903iM33501a instanceof C6662d) {
            aVar.m33531a().m33686a(this.f31469b, (C6662d) abstractC4903iM33501a);
            m33509a(aVar.m33531a().getChargeListItemView(), i10);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m33504a(c cVar, int i10) {
        AbstractC4903i abstractC4903iM33501a = m33501a(i10);
        if (abstractC4903iM33501a instanceof C6662d) {
            C6662d c6662d = (C6662d) abstractC4903iM33501a;
            cVar.m33532a().m33699a(this.f31469b, c6662d);
            C6663e.f31518a.m33571a(cVar.m33533b(), m33519d(), C6658d.m33539a(C6658d.f31480a, 2, c6662d.mo22360a(), false, 4, null));
            m33509a(cVar.m33532a(), i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m33525a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m33508a(C6657c c6657c, AbstractC4903i abstractC4903i, View view) {
        c6657c.getClass();
        InterfaceC6669b interfaceC6669b = c6657c.f31470c;
        if (interfaceC6669b != null) {
            interfaceC6669b.mo28742b(abstractC4903i);
            if (((C6661c) abstractC4903i).m33553i()) {
                C7411b.m39083r().mo21702a("11.11.6", c6657c.m33517c() ? "1" : "0");
            } else {
                C7411b.m39083r().mo21702a("11.11.7", c6657c.m33517c() ? "1" : "0");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m33505a(d dVar, int i10) {
        AbstractC4903i abstractC4903iM33501a = m33501a(i10);
        if (abstractC4903iM33501a != null) {
            dVar.m33534a().m33702a(this.f31469b, abstractC4903iM33501a);
            m33509a(dVar.m33534a().getChargeListItemView(), i10);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m33502a(View view, int i10) {
        view.setVisibility(i10);
    }

    /* JADX INFO: renamed from: a */
    private final void m33509a(ChargeListItemView chargeListItemView, final int i10) {
        chargeListItemView.setItemContainerListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.chargelist.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C6657c.m33507a(this.f31554a, i10, view);
            }
        });
        chargeListItemView.setAddApproachNodeListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.chargelist.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C6657c.m33513b(this.f31556a, i10, view);
            }
        });
        chargeListItemView.setJumpToRouteResultListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.chargelist.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C6657c.m33515c(this.f31558a, i10, view);
            }
        });
        chargeListItemView.setNaviAddNodeListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.chargelist.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C6657c.m33518d(this.f31560a, i10, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m33507a(C6657c c6657c, int i10, View view) {
        AbstractC4903i abstractC4903iM33501a;
        c6657c.getClass();
        if (c6657c.f31470c == null || (abstractC4903iM33501a = c6657c.m33501a(i10)) == null) {
            return;
        }
        InterfaceC6669b interfaceC6669b = c6657c.f31470c;
        interfaceC6669b.getClass();
        interfaceC6669b.mo28739a(abstractC4903iM33501a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m33510a(BNCustomDialog bNCustomDialog, View view) {
        bNCustomDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m33511a(BNCustomDialog bNCustomDialog, AbstractC4903i abstractC4903i, C6657c c6657c, View view) {
        InterfaceC6669b interfaceC6669b;
        abstractC4903i.getClass();
        c6657c.getClass();
        bNCustomDialog.dismiss();
        if (!(abstractC4903i instanceof C6662d) || (interfaceC6669b = c6657c.f31470c) == null) {
            return;
        }
        interfaceC6669b.mo28743b((C6662d) abstractC4903i);
    }
}
