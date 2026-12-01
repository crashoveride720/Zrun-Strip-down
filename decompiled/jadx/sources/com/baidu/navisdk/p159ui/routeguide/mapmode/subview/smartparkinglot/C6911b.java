package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.smartparkinglot;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.C1014a0;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.destrec.C4889e;
import com.baidu.navisdk.model.datastruct.destrec.C4893i;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.p159ui.destrec.C6702n;
import com.baidu.navisdk.p159ui.destrec.InterfaceC6701m;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.widget.BNFlowLayout;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.smartparkinglot.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C6911b extends RecyclerView.AbstractC1126h<c> {

    /* JADX INFO: renamed from: a */
    private final Context f33275a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6638b f33276b;

    /* JADX INFO: renamed from: c */
    private final ArrayList<C4893i> f33277c;

    /* JADX INFO: renamed from: d */
    private final b f33278d;

    /* JADX INFO: renamed from: e */
    private final int f33279e;

    /* JADX INFO: renamed from: f */
    private ArrayList<C6910a> f33280f;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.smartparkinglot.b$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo30862a(C4893i c4893i);

        /* JADX INFO: renamed from: a */
        void mo30863a(boolean z10, int i10, C4893i c4893i);
    }

    static {
        new a(null);
    }

    public C6911b(Context context, InterfaceC6638b interfaceC6638b, ArrayList<C4893i> arrayList, b bVar, boolean z10, int i10) {
        context.getClass();
        interfaceC6638b.getClass();
        arrayList.getClass();
        bVar.getClass();
        this.f33275a = context;
        this.f33276b = interfaceC6638b;
        this.f33277c = arrayList;
        this.f33278d = bVar;
        this.f33279e = i10;
        this.f33280f = new ArrayList<>();
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            ArrayList<C6910a> arrayList2 = this.f33280f;
            C4893i c4893i = this.f33277c.get(i11);
            c4893i.getClass();
            arrayList2.add(m36172a(c4893i));
            TextUtils.equals(this.f33277c.get(0).m22314a(), "当前终点");
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m36173a(c cVar, int i10, C4893i c4893i) {
        if (this.f33280f.size() <= 0) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ParkingLotListAdapter", "updateView pos = " + i10 + " + data = " + this.f33280f.get(i10));
        }
        cVar.m36188a(c4893i);
        C6910a c6910a = this.f33280f.get(i10);
        c6910a.getClass();
        C6910a c6910a2 = c6910a;
        cVar.m36195b(c6910a2.m36170h());
        cVar.m36192a(c6910a2.m36168f(), c6910a2.m36169g());
        cVar.m36190a(cVar.m36194b(), c6910a2.m36164b(), C7080b.m37804d(C4662R.dimen.navi_dimens_16dp));
        cVar.m36190a(cVar.m36196c(), c6910a2.m36165c(), C7080b.m37804d(C4662R.dimen.navi_dimens_16dp));
        cVar.m36190a(cVar.m36197d(), c6910a2.m36166d(), C7080b.m37804d(C4662R.dimen.navi_dimens_16dp));
        cVar.m36190a(cVar.m36198e(), c6910a2.m36167e(), C7080b.m37804d(C4662R.dimen.navi_dimens_16dp));
        cVar.m36191a(c6910a2.m36162a());
        cVar.m36187a(i10);
        cVar.m36193a(c6910a2.m36171i());
        cVar.m36189a(this.f33278d);
        if (this.f33279e == 2) {
            cVar.m36186a();
        }
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList<C6910a> m36177b() {
        return this.f33280f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        return this.f33277c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public long getItemId(int i10) {
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemViewType(int i10) {
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public c onCreateViewHolder(ViewGroup viewGroup, int i10) {
        viewGroup.getClass();
        View viewM37783a = C7080b.m37783a(this.f33275a, C4662R.layout.bnav_layout_smart_parking_lot_item, viewGroup, false);
        viewM37783a.getClass();
        return new c(this.f33275a, this.f33276b, viewM37783a);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.smartparkinglot.b$c */
    public static final class c extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: a */
        private final Context f33281a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC6638b f33282b;

        /* JADX INFO: renamed from: c */
        private final C1014a0<Boolean> f33283c;

        /* JADX INFO: renamed from: d */
        private C4893i f33284d;

        /* JADX INFO: renamed from: e */
        private b f33285e;

        /* JADX INFO: renamed from: f */
        private ConstraintLayout f33286f;

        /* JADX INFO: renamed from: g */
        private ImageView f33287g;

        /* JADX INFO: renamed from: h */
        private TextView f33288h;

        /* JADX INFO: renamed from: i */
        private TextView f33289i;

        /* JADX INFO: renamed from: j */
        private View f33290j;

        /* JADX INFO: renamed from: k */
        private TextView f33291k;

        /* JADX INFO: renamed from: l */
        private ImageView f33292l;

        /* JADX INFO: renamed from: m */
        private final BNFlowLayout f33293m;

        /* JADX INFO: renamed from: n */
        private final BNFlowLayout f33294n;

        /* JADX INFO: renamed from: o */
        private final BNFlowLayout f33295o;

        /* JADX INFO: renamed from: p */
        private final BNFlowLayout f33296p;

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.smartparkinglot.b$c$a */
        public static final class a implements InterfaceC1017b0<Boolean> {
            public a() {
            }

            @Override // androidx.lifecycle.InterfaceC1017b0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(Boolean bool) {
                if (bool == null) {
                    return;
                }
                boolean zBooleanValue = bool.booleanValue();
                c cVar = c.this;
                if (zBooleanValue) {
                    cVar.m36184h();
                } else {
                    cVar.m36185i();
                }
            }
        }

        static {
            new b(null);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, InterfaceC6638b interfaceC6638b, View view) {
            super(view);
            context.getClass();
            interfaceC6638b.getClass();
            view.getClass();
            this.f33281a = context;
            this.f33282b = interfaceC6638b;
            C1014a0<Boolean> c1014a0 = new C1014a0<>();
            this.f33283c = c1014a0;
            View viewFindViewById = view.findViewById(C4662R.id.parking_lot_item_layout);
            viewFindViewById.getClass();
            this.f33286f = (ConstraintLayout) viewFindViewById;
            View viewFindViewById2 = view.findViewById(C4662R.id.parking_lot_order);
            viewFindViewById2.getClass();
            this.f33287g = (ImageView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(C4662R.id.parking_lot_name);
            viewFindViewById3.getClass();
            this.f33288h = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(C4662R.id.parking_lot_highlight_label);
            viewFindViewById4.getClass();
            this.f33289i = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(C4662R.id.nav_to_park_btn);
            viewFindViewById5.getClass();
            this.f33290j = viewFindViewById5;
            View viewFindViewById6 = view.findViewById(C4662R.id.nav_to_park);
            viewFindViewById6.getClass();
            this.f33291k = (TextView) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(C4662R.id.nav_to_park_icon);
            viewFindViewById7.getClass();
            this.f33292l = (ImageView) viewFindViewById7;
            View viewFindViewById8 = view.findViewById(C4662R.id.parking_lot_line1);
            viewFindViewById8.getClass();
            this.f33293m = (BNFlowLayout) viewFindViewById8;
            View viewFindViewById9 = view.findViewById(C4662R.id.parking_lot_line2);
            viewFindViewById9.getClass();
            this.f33294n = (BNFlowLayout) viewFindViewById9;
            View viewFindViewById10 = view.findViewById(C4662R.id.parking_lot_line3);
            viewFindViewById10.getClass();
            this.f33295o = (BNFlowLayout) viewFindViewById10;
            View viewFindViewById11 = view.findViewById(C4662R.id.parking_lot_line4);
            viewFindViewById11.getClass();
            this.f33296p = (BNFlowLayout) viewFindViewById11;
            c1014a0.setValue(Boolean.FALSE);
            LifecycleOwner lifecycleOwnerM34231h = C6784b.m34169g0().m34231h();
            lifecycleOwnerM34231h.getClass();
            c1014a0.observe(lifecycleOwnerM34231h, new a());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static final void m36181b(c cVar, b bVar, View view) {
            cVar.getClass();
            bVar.getClass();
            Boolean value = cVar.f33283c.getValue();
            value.getClass();
            boolean z10 = !value.booleanValue();
            bVar.mo30863a(z10, cVar.getLayoutPosition(), cVar.f33284d);
            cVar.m36193a(z10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public final void m36184h() {
            boolean zM36199f = m36199f();
            View view = this.f33290j;
            if (zM36199f) {
                view.setAlpha(0.6f);
            } else {
                view.setAlpha(1.0f);
            }
            C7080b.m37787a(this.f33290j, C4662R.drawable.nsdk_smart_park_list_item_btn_onchecked_bg);
            C7080b.m37789a(this.f33292l, C4662R.drawable.nsdk_smart_park_list_item_navi_icon);
            this.f33291k.setTextColor(Color.parseColor("#ffffff"));
            C7080b.m37787a(this.f33286f, C4662R.drawable.bnav_smart_park_list_item_checked_bg);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public final void m36185i() {
            C7080b.m37787a(this.f33290j, C4662R.drawable.nsdk_smart_park_list_item_btn_unchecked_bg);
            C7080b.m37789a(this.f33292l, C4662R.drawable.nsdk_smart_park_list_item_navi_unchecked_icon);
            this.f33291k.setTextColor(Color.parseColor("#3377ff"));
            C7080b.m37787a(this.f33286f, C4662R.drawable.bnav_smart_park_list_item_bg);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m36190a(BNFlowLayout bNFlowLayout, List<C4889e> list, int i10) {
            bNFlowLayout.getClass();
            list.getClass();
            bNFlowLayout.removeAllViews();
            bNFlowLayout.setVisibility(list.isEmpty() ? 8 : 0);
            for (C4889e c4889e : list) {
                InterfaceC6701m interfaceC6701mM33729a = C6702n.m33729a(this.f33281a, "parking", this.f33282b, c4889e.f23244a, true);
                interfaceC6701mM33729a.mo33709a(c4889e);
                if (interfaceC6701mM33729a instanceof View) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, i10);
                    marginLayoutParams.rightMargin = C7080b.m37804d(C4662R.dimen.navi_dimens_4dp);
                    bNFlowLayout.addView((View) interfaceC6701mM33729a, marginLayoutParams);
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final BNFlowLayout m36198e() {
            return this.f33296p;
        }

        /* JADX INFO: renamed from: f */
        public final boolean m36199f() {
            return TextUtils.equals(this.f33291k.getText(), "当前终点");
        }

        /* JADX INFO: renamed from: g */
        public final void m36200g() {
            b bVar = this.f33285e;
            if (bVar != null) {
                C4893i c4893i = this.f33284d;
                c4893i.getClass();
                bVar.mo30862a(c4893i);
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.smartparkinglot.b$c$b */
        public static final class b {
            public /* synthetic */ b(C15509j c15509j) {
                this();
            }

            private b() {
            }
        }

        /* JADX INFO: renamed from: c */
        public final BNFlowLayout m36196c() {
            return this.f33294n;
        }

        /* JADX INFO: renamed from: d */
        public final BNFlowLayout m36197d() {
            return this.f33295o;
        }

        /* JADX INFO: renamed from: b */
        public final BNFlowLayout m36194b() {
            return this.f33293m;
        }

        /* JADX INFO: renamed from: b */
        public final void m36195b(String str) {
            boolean zIsEmpty = TextUtils.isEmpty(str);
            TextView textView = this.f33288h;
            if (zIsEmpty) {
                textView.setVisibility(8);
            } else {
                textView.setText(str);
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m36189a(final b bVar) {
            bVar.getClass();
            this.f33285e = bVar;
            this.f33290j.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.routeguide.mapmode.subview.smartparkinglot.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C6911b.c.m36179a(this.f33318a, bVar, view);
                }
            });
            this.f33286f.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.routeguide.mapmode.subview.smartparkinglot.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C6911b.c.m36181b(this.f33320a, bVar, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m36179a(c cVar, b bVar, View view) {
            cVar.getClass();
            bVar.getClass();
            if (cVar.m36199f()) {
                return;
            }
            bVar.mo30862a(cVar.f33284d);
        }

        /* JADX INFO: renamed from: a */
        public final void m36188a(C4893i c4893i) {
            c4893i.getClass();
            this.f33284d = c4893i;
        }

        /* JADX INFO: renamed from: a */
        public final void m36187a(int i10) {
            int i11;
            if (m36199f()) {
                this.f33287g.setVisibility(0);
                C7080b.m37789a(this.f33287g, C4662R.drawable.bnav_smart_park_list_item_order_bg_end_node);
                return;
            }
            if (i10 >= 0 && i10 < 5) {
                this.f33287g.setVisibility(0);
                ImageView imageView = this.f33287g;
                if (i10 == 0) {
                    i11 = C4662R.drawable.bnav_smart_park_list_item_order_bg_one;
                } else if (i10 == 1) {
                    i11 = C4662R.drawable.bnav_smart_park_list_item_order_bg_two;
                } else if (i10 == 2) {
                    i11 = C4662R.drawable.bnav_smart_park_list_item_order_bg_three;
                } else if (i10 != 3) {
                    i11 = C4662R.drawable.bnav_smart_park_list_item_order_bg_five;
                } else {
                    i11 = C4662R.drawable.bnav_smart_park_list_item_order_bg_four;
                }
                C7080b.m37789a(imageView, i11);
                return;
            }
            this.f33287g.setVisibility(4);
        }

        /* JADX INFO: renamed from: a */
        public final void m36192a(String str, int i10) {
            boolean zIsEmpty = TextUtils.isEmpty(str);
            TextView textView = this.f33289i;
            if (zIsEmpty) {
                textView.setVisibility(8);
                return;
            }
            textView.setVisibility(0);
            this.f33289i.setText(str);
            if (i10 != 1) {
                TextView textView2 = this.f33289i;
                if (i10 != 2) {
                    textView2.setBackgroundResource(C4662R.drawable.nsdk_drawable_dest_rec_poi_item_light_blue_background);
                    return;
                } else {
                    textView2.setBackgroundResource(C4662R.drawable.nsdk_drawable_dest_rec_poi_item_red_background);
                    return;
                }
            }
            this.f33289i.setBackgroundResource(C4662R.drawable.nsdk_drawable_dest_rec_poi_item_dark_blue_background);
        }

        /* JADX INFO: renamed from: a */
        public final void m36191a(String str) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f33291k.setText(str);
        }

        /* JADX INFO: renamed from: a */
        public final void m36193a(boolean z10) {
            this.f33283c.setValue(Boolean.valueOf(z10));
        }

        /* JADX INFO: renamed from: a */
        public final void m36186a() {
            ViewGroup.LayoutParams layoutParams = this.f33286f.getLayoutParams();
            boolean zM31110k = C6378a.f29433a.m31110k();
            Context context = this.f33281a;
            if (zM31110k) {
                layoutParams.width = context.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_270dp);
            } else {
                layoutParams.width = context.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_250dp);
            }
            this.f33286f.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.smartparkinglot.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m36176a(ArrayList<C6910a> arrayList) {
        arrayList.getClass();
        this.f33280f = arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(c cVar, int i10) {
        cVar.getClass();
        C4893i c4893i = this.f33277c.get(i10);
        c4893i.getClass();
        m36173a(cVar, i10, c4893i);
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList<C4893i> m36174a() {
        return this.f33277c;
    }

    /* JADX INFO: renamed from: a */
    private final C6910a m36172a(C4893i c4893i) {
        String strM22325k = c4893i.m22325k();
        String str = c4893i.m22322h().size() > 0 ? c4893i.m22322h().get(0) : null;
        int iM22323i = c4893i.m22323i();
        ArrayList<C4889e> arrayListM22317c = c4893i.m22317c();
        arrayListM22317c.getClass();
        ArrayList<C4889e> arrayListM22318d = c4893i.m22318d();
        arrayListM22318d.getClass();
        ArrayList<C4889e> arrayListM22319e = c4893i.m22319e();
        arrayListM22319e.getClass();
        ArrayList<C4889e> arrayListM22320f = c4893i.m22320f();
        arrayListM22320f.getClass();
        return new C6910a(strM22325k, str, iM22323i, arrayListM22317c, arrayListM22318d, arrayListM22319e, arrayListM22320f, c4893i.m22314a(), false, 256, null);
    }
}
