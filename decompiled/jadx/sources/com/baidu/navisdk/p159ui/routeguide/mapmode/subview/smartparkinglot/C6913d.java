package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.smartparkinglot;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.destrec.C4893i;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6854a;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.C3582i;
import java.util.ArrayList;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.smartparkinglot.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C6913d extends AbstractC7059d {

    /* JADX INFO: renamed from: i */
    private final C5978b f33307i;

    /* JADX INFO: renamed from: j */
    private final Context f33308j;

    /* JADX INFO: renamed from: k */
    private ArrayList<C4893i> f33309k;

    /* JADX INFO: renamed from: l */
    private final boolean f33310l;

    /* JADX INFO: renamed from: m */
    private final C6911b.b f33311m;

    /* JADX INFO: renamed from: n */
    private ViewGroup f33312n;

    /* JADX INFO: renamed from: o */
    private View f33313o;

    /* JADX INFO: renamed from: p */
    public TextView f33314p;

    /* JADX INFO: renamed from: q */
    public View f33315q;

    /* JADX INFO: renamed from: r */
    public RecyclerView f33316r;

    /* JADX INFO: renamed from: s */
    private View.OnClickListener f33317s;

    static {
        new a(null);
    }

    public /* synthetic */ C6913d(C5978b c5978b, Context context, ViewGroup viewGroup, ArrayList arrayList, boolean z10, C6911b.b bVar, InterfaceC7030a interfaceC7030a, int i10, int i11, C15509j c15509j) {
        this(c5978b, context, viewGroup, arrayList, z10, bVar, (i11 & 64) != 0 ? null : interfaceC7030a, (i11 & 128) != 0 ? 1 : i10);
    }

    /* JADX INFO: renamed from: V */
    private final void m36218V() {
        ViewGroup viewGroup;
        if (this.f34379f != 2 || (viewGroup = this.f33312n) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams == null) {
            C3582i.m15514a("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int iM37578a = C7050b.m37578a(false, this.f33307i.m26182G());
        int iM37585b = C7050b.m37585b(false, this.f33307i.m26182G());
        marginLayoutParams.width = C7050b.m37596e() - (iM37585b * 2);
        marginLayoutParams.leftMargin = iM37578a + C6854a.m35415c().m35416a();
        marginLayoutParams.rightMargin = iM37585b;
        viewGroup.setLayoutParams(marginLayoutParams);
    }

    /* JADX INFO: renamed from: R */
    public final C6911b m36222R() {
        if (m36224T().getAdapter() == null || !(m36224T().getAdapter() instanceof C6911b)) {
            return null;
        }
        RecyclerView.AbstractC1126h adapter = m36224T().getAdapter();
        if (adapter != null) {
            return (C6911b) adapter;
        }
        C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.ui.routeguide.mapmode.subview.smartparkinglot.ParkingLotListAdapter");
        return null;
    }

    /* JADX INFO: renamed from: S */
    public final View m36223S() {
        View view = this.f33315q;
        if (view != null) {
            return view;
        }
        C15526s.m79949m("mCloseIcon");
        return null;
    }

    /* JADX INFO: renamed from: T */
    public final RecyclerView m36224T() {
        RecyclerView recyclerView = this.f33316r;
        if (recyclerView != null) {
            return recyclerView;
        }
        C15526s.m79949m("mList");
        return null;
    }

    /* JADX INFO: renamed from: U */
    public final TextView m36225U() {
        TextView textView = this.f33314p;
        if (textView != null) {
            return textView;
        }
        C15526s.m79949m("mTitleView");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m36232a(boolean z10, ArrayList<C6910a> arrayList) {
        ViewParent parent;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMParkingLotListView", "init");
        }
        this.f33312n = (ViewGroup) this.f34375b.findViewById(C4662R.id.navi_rg_parking_list_layout);
        if (this.f33313o == null) {
            View viewM37781a = C7080b.m37781a(this.f33308j, C4662R.layout.nsdk_layout_rg_parking_lot_list);
            this.f33313o = viewM37781a;
            if (viewM37781a != null) {
                View viewFindViewById = viewM37781a.findViewById(C4662R.id.parking_lot_title);
                viewFindViewById.getClass();
                m36229a((TextView) viewFindViewById);
                View viewFindViewById2 = viewM37781a.findViewById(C4662R.id.parking_lot_close);
                viewFindViewById2.getClass();
                m36227a(viewFindViewById2);
                View viewFindViewById3 = viewM37781a.findViewById(C4662R.id.parking_lot_list);
                viewFindViewById3.getClass();
                m36230a((RecyclerView) viewFindViewById3);
            }
        }
        ViewGroup viewGroup = this.f33312n;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.routeguide.mapmode.subview.smartparkinglot.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C6913d.m36220b(view);
                }
            });
        }
        View view = this.f33313o;
        if (view != null && (parent = view.getParent()) != null) {
            ((ViewGroup) parent).removeView(this.f33313o);
        }
        ViewGroup viewGroup2 = this.f33312n;
        if (viewGroup2 != null) {
            viewGroup2.addView(this.f33313o);
        }
        m36223S().setOnClickListener(this.f33317s);
        RecyclerView recyclerViewM36224T = m36224T();
        Context context = this.f33308j;
        context.getClass();
        InterfaceC6638b interfaceC6638bM26176A = this.f33307i.m26176A();
        interfaceC6638bM26176A.getClass();
        recyclerViewM36224T.setAdapter(new C6911b(context, interfaceC6638bM26176A, this.f33309k, this.f33311m, this.f33310l, this.f34379f));
        if (z10 && arrayList != null && arrayList.size() > 0) {
            RecyclerView.AbstractC1126h adapter = m36224T().getAdapter();
            if (adapter == null) {
                C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.ui.routeguide.mapmode.subview.smartparkinglot.ParkingLotListAdapter");
                return;
            }
            ((C6911b) adapter).m36176a(arrayList);
        }
        m36224T().setLayoutManager(new LinearLayoutManager(this.f33308j, 0, false));
        m36218V();
    }

    /* JADX INFO: renamed from: b */
    public final void m36233b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m36225U().setText(str);
    }

    /* JADX INFO: renamed from: e */
    public final void m36234e(int i10) {
        RecyclerView.AbstractC1122d0 abstractC1122d0FindViewHolderForAdapterPosition = m36224T().findViewHolderForAdapterPosition(i10);
        if (abstractC1122d0FindViewHolderForAdapterPosition instanceof C6911b.c) {
            ((C6911b.c) abstractC1122d0FindViewHolderForAdapterPosition).m36200g();
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: g */
    public boolean mo23955g() {
        super.mo23955g();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("show + ");
            sb2.append(this.f33312n);
            sb2.append(" parent = ");
            ViewGroup viewGroup = this.f33312n;
            sb2.append(viewGroup != null ? viewGroup.getParent() : null);
            enumC7268i.m38122e("RGMMParkingLotListView", sb2.toString());
        }
        this.f33307i.m20786j().m19141e("RGUgcGroupComponent").m19123a(10003).m19126a();
        ViewGroup viewGroup2 = this.f33312n;
        if (viewGroup2 == null) {
            m36219a(this, false, null, 3, null);
            return true;
        }
        if (viewGroup2.getVisibility() != 8) {
            return false;
        }
        ViewGroup viewGroup3 = this.f33312n;
        if (viewGroup3 == null) {
            return true;
        }
        viewGroup3.setVisibility(0);
        return true;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: h */
    public void mo23869h() {
        m36218V();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.smartparkinglot.d$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m36220b(View view) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6913d(C5978b c5978b, Context context, ViewGroup viewGroup, ArrayList<C4893i> arrayList, boolean z10, C6911b.b bVar, InterfaceC7030a interfaceC7030a, int i10) {
        super(context, viewGroup, interfaceC7030a, i10);
        c5978b.getClass();
        arrayList.getClass();
        bVar.getClass();
        this.f33307i = c5978b;
        this.f33308j = context;
        this.f33309k = arrayList;
        this.f33310l = z10;
        this.f33311m = bVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m36229a(TextView textView) {
        textView.getClass();
        this.f33314p = textView;
    }

    /* JADX INFO: renamed from: a */
    public final void m36227a(View view) {
        view.getClass();
        this.f33315q = view;
    }

    /* JADX INFO: renamed from: a */
    public final void m36230a(RecyclerView recyclerView) {
        recyclerView.getClass();
        this.f33316r = recyclerView;
    }

    /* JADX INFO: renamed from: a */
    public final void m36226a(View.OnClickListener onClickListener) {
        this.f33317s = onClickListener;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23851a() {
        super.mo23851a();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("hide + ");
            sb2.append(this.f33312n);
            sb2.append(" parent = ");
            ViewGroup viewGroup = this.f33312n;
            sb2.append(viewGroup != null ? viewGroup.getParent() : null);
            enumC7268i.m38122e("RGMMParkingLotListView", sb2.toString());
        }
        ViewGroup viewGroup2 = this.f33312n;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m36219a(C6913d c6913d, boolean z10, ArrayList arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            arrayList = null;
        }
        c6913d.m36232a(z10, (ArrayList<C6910a>) arrayList);
    }

    /* JADX INFO: renamed from: a */
    public final void m36231a(ArrayList<C4893i> arrayList) {
        arrayList.getClass();
        this.f33309k = arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final void m36228a(ViewGroup viewGroup, int i10, ArrayList<C6910a> arrayList) {
        super.mo23854a(viewGroup, i10);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("ori change + ");
            sb2.append(this.f33312n);
            sb2.append(" parent = ");
            ViewGroup viewGroup2 = this.f33312n;
            sb2.append(viewGroup2 != null ? viewGroup2.getParent() : null);
            enumC7268i.m38122e("RGMMParkingLotListView", sb2.toString());
        }
        m36232a(true, arrayList);
    }
}
