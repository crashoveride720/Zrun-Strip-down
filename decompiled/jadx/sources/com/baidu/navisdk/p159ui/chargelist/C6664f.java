package com.baidu.navisdk.p159ui.chargelist;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1051r;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.C1171p;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.adapter.IBNRouteResultManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.AbstractC4903i;
import com.baidu.navisdk.model.datastruct.chargestation.C4878b;
import com.baidu.navisdk.model.datastruct.chargestation.C4881e;
import com.baidu.navisdk.model.datastruct.chargestation.C4882f;
import com.baidu.navisdk.p159ui.chargelist.data.beans.C6660b;
import com.baidu.navisdk.p159ui.chargelist.data.beans.C6662d;
import com.baidu.navisdk.p159ui.chargelist.interfaces.InterfaceC6668a;
import com.baidu.navisdk.p159ui.chargelist.interfaces.InterfaceC6669b;
import com.baidu.navisdk.p159ui.chargelist.model.C6674a;
import com.baidu.navisdk.p159ui.chargelist.widget.ChargeListTabLayout;
import com.baidu.navisdk.p159ui.widget.BNHeadSelectedLayout;
import com.baidu.navisdk.p159ui.widget.BNRelativeLayout;
import com.baidu.navisdk.p159ui.widget.BNTitleBar;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.navisdk.utils.C7431a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p402j1.C14715a;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C6664f extends BNRelativeLayout implements InterfaceC6669b, LifecycleOwner, C6656b.c {

    /* JADX INFO: renamed from: A */
    private TextView f31519A;

    /* JADX INFO: renamed from: B */
    private ImageView f31520B;

    /* JADX INFO: renamed from: C */
    private final C6674a f31521C;

    /* JADX INFO: renamed from: D */
    private final RecyclerView.AbstractC1144z f31522D;

    /* JADX INFO: renamed from: a */
    private ArrayList<C6660b> f31523a;

    /* JADX INFO: renamed from: b */
    private final C1051r f31524b;

    /* JADX INFO: renamed from: c */
    private ViewGroup f31525c;

    /* JADX INFO: renamed from: d */
    private boolean f31526d;

    /* JADX INFO: renamed from: e */
    private InterfaceC6668a f31527e;

    /* JADX INFO: renamed from: f */
    private InterfaceC6669b f31528f;

    /* JADX INFO: renamed from: g */
    private View.OnClickListener f31529g;

    /* JADX INFO: renamed from: h */
    private C6657c f31530h;

    /* JADX INFO: renamed from: i */
    private RecyclerView f31531i;

    /* JADX INFO: renamed from: j */
    private View f31532j;

    /* JADX INFO: renamed from: k */
    private RecyclerView f31533k;

    /* JADX INFO: renamed from: l */
    private C6656b f31534l;

    /* JADX INFO: renamed from: m */
    private LinearLayoutManager f31535m;

    /* JADX INFO: renamed from: n */
    private BNTitleBar f31536n;

    /* JADX INFO: renamed from: o */
    private BNHeadSelectedLayout f31537o;

    /* JADX INFO: renamed from: p */
    private FrameLayout f31538p;

    /* JADX INFO: renamed from: q */
    private RelativeLayout f31539q;

    /* JADX INFO: renamed from: r */
    private RelativeLayout f31540r;

    /* JADX INFO: renamed from: s */
    private RelativeLayout f31541s;

    /* JADX INFO: renamed from: t */
    private TextView f31542t;

    /* JADX INFO: renamed from: u */
    private TextView f31543u;

    /* JADX INFO: renamed from: v */
    private ChargeListTabLayout f31544v;

    /* JADX INFO: renamed from: w */
    private RelativeLayout f31545w;

    /* JADX INFO: renamed from: x */
    private RelativeLayout f31546x;

    /* JADX INFO: renamed from: y */
    private ImageView f31547y;

    /* JADX INFO: renamed from: z */
    private TextView f31548z;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.f$b */
    public static final class b implements Animation.AnimationListener {
        public b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            animation.getClass();
            if (C6664f.this.getParentView() != null) {
                ViewGroup parentView = C6664f.this.getParentView();
                parentView.getClass();
                parentView.clearAnimation();
            }
            C6664f.this.m33632d();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            animation.getClass();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            animation.getClass();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.f$c */
    public static final class c implements Animation.AnimationListener {
        public c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            animation.getClass();
            ViewGroup parentView = C6664f.this.getParentView();
            if (parentView != null) {
                parentView.clearAnimation();
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            animation.getClass();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            animation.getClass();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.f$d */
    public static final class d extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f31551a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C6664f f31552b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f31553c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z10, C6664f c6664f, int i10) {
            super("smoothScrollToPosition");
            this.f31551a = z10;
            this.f31552b = c6664f;
            this.f31553c = i10;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            boolean z10 = this.f31551a;
            C6664f c6664f = this.f31552b;
            RecyclerView recyclerView = null;
            if (z10) {
                c6664f.getSmoothScroller().setTargetPosition(this.f31553c);
                RecyclerView recyclerView2 = this.f31552b.f31531i;
                if (recyclerView2 == null) {
                    C15526s.m79949m("chargeListRecyclerView");
                } else {
                    recyclerView = recyclerView2;
                }
                RecyclerView.AbstractC1134p layoutManager = recyclerView.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.startSmoothScroll(this.f31552b.getSmoothScroller());
                    return;
                }
                return;
            }
            LinearLayoutManager linearLayoutManager = c6664f.f31535m;
            if (linearLayoutManager == null) {
                C15526s.m79949m("layoutManager");
                linearLayoutManager = null;
            }
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            LinearLayoutManager linearLayoutManager2 = this.f31552b.f31535m;
            if (linearLayoutManager2 == null) {
                C15526s.m79949m("layoutManager");
                linearLayoutManager2 = null;
            }
            int iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
            EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("ChargeListView", "smoothScrollToPosition --> position = " + this.f31553c + ", firstVisibleItemPosition = " + iFindFirstVisibleItemPosition + ", lastVisibleItemPosition = " + iFindLastVisibleItemPosition);
            }
            int i10 = this.f31553c;
            if (iFindFirstVisibleItemPosition > i10 || i10 > iFindLastVisibleItemPosition) {
                this.f31552b.getSmoothScroller().setTargetPosition(this.f31553c);
                RecyclerView recyclerView3 = this.f31552b.f31531i;
                if (recyclerView3 == null) {
                    C15526s.m79949m("chargeListRecyclerView");
                } else {
                    recyclerView = recyclerView3;
                }
                RecyclerView.AbstractC1134p layoutManager2 = recyclerView.getLayoutManager();
                if (layoutManager2 != null) {
                    layoutManager2.startSmoothScroll(this.f31552b.getSmoothScroller());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.f$e */
    public static final class e extends C1171p {
        public e(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C1171p
        public int getVerticalSnapPreference() {
            return -1;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6664f(Context context, AttributeSet attributeSet, int i10, int i11, boolean z10, int i12, int i13, ArrayList<C6660b> arrayList) {
        super(context, attributeSet, i10);
        context.getClass();
        this.f31524b = new C1051r(this);
        this.f31521C = new C6674a();
        this.f31522D = new e(getContext());
        this.f31523a = arrayList;
        m33576a(i11, z10, i12, i13);
        m33577a(context);
    }

    /* JADX INFO: renamed from: a */
    private final void m33576a(int i10, boolean z10, int i11, int i12) {
        this.f31521C.m33662b(z10);
        this.f31521C.m33664c(i10);
        this.f31521C.m33653a(i11);
        this.f31521C.m33661b(i12);
        this.f31521C.m33670i().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.ui.chargelist.u
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6664f.m33581a(this.f31603a, (C4881e) obj);
            }
        });
        this.f31521C.m33663c().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.ui.chargelist.v
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6664f.m33585a(this.f31604a, (ArrayList) obj);
            }
        });
        this.f31521C.m33667f().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.ui.chargelist.w
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6664f.m33584a(this.f31605a, (Integer) obj);
            }
        });
        this.f31521C.m33665d().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.ui.chargelist.x
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6664f.m33583a(this.f31635a, (Boolean) obj);
            }
        });
        this.f31521C.m33668g().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.ui.chargelist.y
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6664f.m33582a(this.f31636a, (C6674a.c) obj);
            }
        });
        this.f31521C.m33671j().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.ui.chargelist.z
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C6664f.m33590b(this.f31637a, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    private final void m33593c(boolean z10) {
        BNHeadSelectedLayout bNHeadSelectedLayout = this.f31537o;
        BNHeadSelectedLayout bNHeadSelectedLayout2 = null;
        if (z10) {
            if (bNHeadSelectedLayout == null) {
                C15526s.m79949m("headSelectedLayout");
                bNHeadSelectedLayout = null;
            }
            bNHeadSelectedLayout.getHeadSecondBtn().setBackground(C14715a.m76423d(getContext(), C4662R.drawable.bnav_charge_head_selected_bg));
            BNHeadSelectedLayout bNHeadSelectedLayout3 = this.f31537o;
            if (bNHeadSelectedLayout3 == null) {
                C15526s.m79949m("headSelectedLayout");
                bNHeadSelectedLayout3 = null;
            }
            bNHeadSelectedLayout3.getHeadFirstBtn().setBackground(null);
            BNHeadSelectedLayout bNHeadSelectedLayout4 = this.f31537o;
            if (bNHeadSelectedLayout4 == null) {
                C15526s.m79949m("headSelectedLayout");
                bNHeadSelectedLayout4 = null;
            }
            bNHeadSelectedLayout4.getHeadSecondBtn().setTextColor(Color.parseColor("#FFFFFFFF"));
            BNHeadSelectedLayout bNHeadSelectedLayout5 = this.f31537o;
            if (bNHeadSelectedLayout5 == null) {
                C15526s.m79949m("headSelectedLayout");
            } else {
                bNHeadSelectedLayout2 = bNHeadSelectedLayout5;
            }
            bNHeadSelectedLayout2.getHeadFirstBtn().setTextColor(Color.parseColor("#FF11141A"));
            return;
        }
        if (bNHeadSelectedLayout == null) {
            C15526s.m79949m("headSelectedLayout");
            bNHeadSelectedLayout = null;
        }
        bNHeadSelectedLayout.getHeadFirstBtn().setBackground(C14715a.m76423d(getContext(), C4662R.drawable.bnav_charge_head_selected_bg));
        BNHeadSelectedLayout bNHeadSelectedLayout6 = this.f31537o;
        if (bNHeadSelectedLayout6 == null) {
            C15526s.m79949m("headSelectedLayout");
            bNHeadSelectedLayout6 = null;
        }
        bNHeadSelectedLayout6.getHeadSecondBtn().setBackground(null);
        BNHeadSelectedLayout bNHeadSelectedLayout7 = this.f31537o;
        if (bNHeadSelectedLayout7 == null) {
            C15526s.m79949m("headSelectedLayout");
            bNHeadSelectedLayout7 = null;
        }
        bNHeadSelectedLayout7.getHeadFirstBtn().setTextColor(Color.parseColor("#FFFFFFFF"));
        BNHeadSelectedLayout bNHeadSelectedLayout8 = this.f31537o;
        if (bNHeadSelectedLayout8 == null) {
            C15526s.m79949m("headSelectedLayout");
        } else {
            bNHeadSelectedLayout2 = bNHeadSelectedLayout8;
        }
        bNHeadSelectedLayout2.getHeadSecondBtn().setTextColor(Color.parseColor("#FF11141A"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m33594d(C6664f c6664f, View view) {
        c6664f.getClass();
        if (C15526s.m79938b(c6664f.f31521C.m33671j().getValue(), Boolean.TRUE)) {
            return;
        }
        c6664f.f31521C.m33656a(true);
        InterfaceC6668a interfaceC6668a = c6664f.f31527e;
        if (interfaceC6668a != null) {
            interfaceC6668a.m33641a(true);
            C7411b.m39083r().mo21702a("11.11.1", "1");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m33595e(C6664f c6664f, View view) {
        c6664f.getClass();
        if (c6664f.f31521C.m33672k()) {
            return;
        }
        InterfaceC6668a interfaceC6668a = c6664f.f31527e;
        if (interfaceC6668a != null) {
            interfaceC6668a.m33643c();
        }
        C7411b.m39083r().m39089b("11.11.2");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m33596f(C6664f c6664f, View view) {
        c6664f.getClass();
        View.OnClickListener onClickListener = c6664f.f31529g;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        } else {
            c6664f.m33630b(true);
        }
        C7411b.m39083r().m39089b("11.11.11");
    }

    private final ArrayList<C4878b> getAddCsInfoList() {
        ArrayList<C4878b> arrayList = new ArrayList<>();
        for (AbstractC4903i abstractC4903i : this.f31521C.m33652a()) {
            if (abstractC4903i instanceof C6662d) {
                arrayList.add(((C6662d) abstractC4903i).m33557j());
            }
        }
        return arrayList;
    }

    private final ArrayList<C4878b> getRemoveCsInfoList() {
        ArrayList<C4878b> arrayList = new ArrayList<>();
        for (AbstractC4903i abstractC4903i : this.f31521C.m33660b()) {
            if (abstractC4903i instanceof C6662d) {
                arrayList.add(((C6662d) abstractC4903i).m33557j());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    private final void m33599i() {
        View viewFindViewById = findViewById(C4662R.id.charge_list_complete_container);
        viewFindViewById.getClass();
        this.f31539q = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(C4662R.id.charge_list_complete);
        viewFindViewById2.getClass();
        this.f31538p = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(C4662R.id.charge_list_select_approach_node);
        viewFindViewById3.getClass();
        this.f31542t = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(C4662R.id.charge_list_complete_text);
        viewFindViewById4.getClass();
        this.f31543u = (TextView) viewFindViewById4;
        FrameLayout frameLayout = this.f31538p;
        RelativeLayout relativeLayout = null;
        if (frameLayout == null) {
            C15526s.m79949m("completeLayout");
            frameLayout = null;
        }
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.chargelist.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C6664f.m33580a(this.f31460a, view);
            }
        });
        RelativeLayout relativeLayout2 = this.f31539q;
        if (relativeLayout2 == null) {
            C15526s.m79949m("completeContainer");
        } else {
            relativeLayout = relativeLayout2;
        }
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.chargelist.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C6664f.m33578a(view);
            }
        });
    }

    /* JADX INFO: renamed from: j */
    private final void m33601j() {
        View viewFindViewById = findViewById(C4662R.id.bnav_layout_charge_list_layout_container);
        viewFindViewById.getClass();
        this.f31541s = (RelativeLayout) viewFindViewById;
        m33605l();
        m33607m();
        m33599i();
    }

    /* JADX INFO: renamed from: k */
    private final void m33603k() {
        View viewFindViewById = findViewById(C4662R.id.bnav_layout_charge_list_view_default_container);
        viewFindViewById.getClass();
        this.f31545w = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(C4662R.id.charge_list_back_container);
        viewFindViewById2.getClass();
        this.f31546x = (RelativeLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(C4662R.id.charge_list_default_icon);
        viewFindViewById3.getClass();
        this.f31547y = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(C4662R.id.charge_list_default_text);
        viewFindViewById4.getClass();
        this.f31548z = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(C4662R.id.charge_list_title);
        viewFindViewById5.getClass();
        this.f31519A = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(C4662R.id.iv_close);
        viewFindViewById6.getClass();
        this.f31520B = (ImageView) viewFindViewById6;
    }

    /* JADX INFO: renamed from: l */
    private final void m33605l() {
        View viewFindViewById = findViewById(C4662R.id.charge_list_title_bar);
        viewFindViewById.getClass();
        BNTitleBar bNTitleBar = (BNTitleBar) viewFindViewById;
        this.f31536n = bNTitleBar;
        BNHeadSelectedLayout bNHeadSelectedLayout = null;
        if (bNTitleBar == null) {
            C15526s.m79949m("titleBar");
            bNTitleBar = null;
        }
        bNTitleBar.setBackClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.chargelist.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C6664f.m33589b(this.f31598a, view);
            }
        });
        View viewFindViewById2 = findViewById(C4662R.id.charge_list_head_selected_container);
        viewFindViewById2.getClass();
        BNHeadSelectedLayout bNHeadSelectedLayout2 = (BNHeadSelectedLayout) viewFindViewById2;
        this.f31537o = bNHeadSelectedLayout2;
        if (bNHeadSelectedLayout2 == null) {
            C15526s.m79949m("headSelectedLayout");
            bNHeadSelectedLayout2 = null;
        }
        bNHeadSelectedLayout2.setFirstBtnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.chargelist.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C6664f.m33592c(this.f31601a, view);
            }
        });
        BNHeadSelectedLayout bNHeadSelectedLayout3 = this.f31537o;
        if (bNHeadSelectedLayout3 == null) {
            C15526s.m79949m("headSelectedLayout");
        } else {
            bNHeadSelectedLayout = bNHeadSelectedLayout3;
        }
        bNHeadSelectedLayout.setSecondBtnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.chargelist.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C6664f.m33594d(this.f31602a, view);
            }
        });
    }

    /* JADX INFO: renamed from: m */
    private final void m33607m() {
        View viewFindViewById = findViewById(C4662R.id.charge_list_container);
        viewFindViewById.getClass();
        this.f31540r = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(C4662R.id.charge_list_tab_layout);
        viewFindViewById2.getClass();
        ChargeListTabLayout chargeListTabLayout = (ChargeListTabLayout) viewFindViewById2;
        this.f31544v = chargeListTabLayout;
        ChargeListTabLayout chargeListTabLayout2 = null;
        if (chargeListTabLayout == null) {
            C15526s.m79949m("chargeListTabLayout");
            chargeListTabLayout = null;
        }
        chargeListTabLayout.setVisibility((m33612o() || m33616q()) ? 8 : 0);
        RelativeLayout relativeLayout = this.f31540r;
        if (relativeLayout == null) {
            C15526s.m79949m("chargeListContainer");
            relativeLayout = null;
        }
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.chargelist.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C6664f.m33588b(view);
            }
        });
        ChargeListTabLayout chargeListTabLayout3 = this.f31544v;
        if (chargeListTabLayout3 == null) {
            C15526s.m79949m("chargeListTabLayout");
        } else {
            chargeListTabLayout2 = chargeListTabLayout3;
        }
        chargeListTabLayout2.setContainerClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.chargelist.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C6664f.m33595e(this.f31599a, view);
            }
        });
        m33609n();
    }

    /* JADX INFO: renamed from: n */
    private final void m33609n() {
        ArrayList<C6660b> arrayList;
        View viewFindViewById = findViewById(C4662R.id.charge_list_recycle_view);
        viewFindViewById.getClass();
        this.f31531i = (RecyclerView) viewFindViewById;
        this.f31535m = new LinearLayoutManager(getContext(), 1, false);
        RecyclerView recyclerView = this.f31531i;
        View view = null;
        C6656b c6656b = null;
        if (recyclerView == null) {
            C15526s.m79949m("chargeListRecyclerView");
            recyclerView = null;
        }
        LinearLayoutManager linearLayoutManager = this.f31535m;
        if (linearLayoutManager == null) {
            C15526s.m79949m("layoutManager");
            linearLayoutManager = null;
        }
        recyclerView.setLayoutManager(linearLayoutManager);
        Context context = getContext();
        context.getClass();
        C6657c c6657c = new C6657c(context, this.f31521C.m33669h());
        this.f31530h = c6657c;
        c6657c.setHasStableIds(true);
        RecyclerView recyclerView2 = this.f31531i;
        if (recyclerView2 == null) {
            C15526s.m79949m("chargeListRecyclerView");
            recyclerView2 = null;
        }
        C6657c c6657c2 = this.f31530h;
        if (c6657c2 == null) {
            C15526s.m79949m("chargeListAdapter");
            c6657c2 = null;
        }
        recyclerView2.setAdapter(c6657c2);
        View viewFindViewById2 = findViewById(C4662R.id.charge_list_choose_electric_view_container);
        viewFindViewById2.getClass();
        this.f31532j = viewFindViewById2;
        View viewFindViewById3 = findViewById(C4662R.id.charge_list_choose_electric_view);
        viewFindViewById3.getClass();
        this.f31533k = (RecyclerView) viewFindViewById3;
        if (!m33616q() || (arrayList = this.f31523a) == null || arrayList.isEmpty()) {
            View view2 = this.f31532j;
            if (view2 == null) {
                C15526s.m79949m("chargeElectricRecyclerViewContainer");
            } else {
                view = view2;
            }
            view.setVisibility(8);
            return;
        }
        View view3 = this.f31532j;
        if (view3 == null) {
            C15526s.m79949m("chargeElectricRecyclerViewContainer");
            view3 = null;
        }
        view3.setVisibility(0);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(getContext(), 0, false);
        RecyclerView recyclerView3 = this.f31533k;
        if (recyclerView3 == null) {
            C15526s.m79949m("chargeElectricRecyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(linearLayoutManager2);
        this.f31534l = new C6656b(getContext(), this.f31523a);
        RecyclerView recyclerView4 = this.f31533k;
        if (recyclerView4 == null) {
            C15526s.m79949m("chargeElectricRecyclerView");
            recyclerView4 = null;
        }
        recyclerView4.addItemDecoration(new C6654a());
        RecyclerView recyclerView5 = this.f31533k;
        if (recyclerView5 == null) {
            C15526s.m79949m("chargeElectricRecyclerView");
            recyclerView5 = null;
        }
        C6656b c6656b2 = this.f31534l;
        if (c6656b2 == null) {
            C15526s.m79949m("chargeElectricRecyclerViewAdapter");
            c6656b2 = null;
        }
        recyclerView5.setAdapter(c6656b2);
        C6656b c6656b3 = this.f31534l;
        if (c6656b3 == null) {
            C15526s.m79949m("chargeElectricRecyclerViewAdapter");
        } else {
            c6656b = c6656b3;
        }
        c6656b.m33498a(this);
    }

    /* JADX INFO: renamed from: o */
    private final boolean m33612o() {
        return this.f31521C.m33669h() == 2;
    }

    /* JADX INFO: renamed from: p */
    private final boolean m33614p() {
        return this.f31521C.m33669h() == 1;
    }

    /* JADX INFO: renamed from: q */
    private final boolean m33616q() {
        return this.f31521C.m33669h() == 3;
    }

    /* JADX INFO: renamed from: r */
    private final boolean m33618r() {
        Resources resources = getContext().getResources();
        Configuration configuration = resources != null ? resources.getConfiguration() : null;
        return (configuration != null && configuration.orientation == 2) && (configuration != null ? ScreenUtil.isTablet(configuration) : false);
    }

    /* JADX INFO: renamed from: s */
    private final boolean m33620s() {
        return this.f31521C.m33669h() == 2;
    }

    private final void setCompleteBtnClickable(boolean z10) {
        FrameLayout frameLayout = this.f31538p;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            C15526s.m79949m("completeLayout");
            frameLayout = null;
        }
        frameLayout.setClickable(z10);
        int i10 = z10 ? C4662R.drawable.nsdk_energy_charge_complete_bg : C4662R.drawable.nsdk_energy_charge_complete_unselected_bg;
        FrameLayout frameLayout3 = this.f31538p;
        if (frameLayout3 == null) {
            C15526s.m79949m("completeLayout");
        } else {
            frameLayout2 = frameLayout3;
        }
        frameLayout2.setBackground(C14715a.m76423d(getContext(), i10));
    }

    /* JADX INFO: renamed from: t */
    private final void m33621t() {
        C6663e c6663e = C6663e.f31518a;
        RelativeLayout relativeLayout = this.f31539q;
        RelativeLayout relativeLayout2 = null;
        if (relativeLayout == null) {
            C15526s.m79949m("completeContainer");
            relativeLayout = null;
        }
        c6663e.m33571a(relativeLayout, m33620s(), C4662R.drawable.bnav_energy_item_normal_bg);
        TextView textView = this.f31542t;
        if (textView == null) {
            C15526s.m79949m("selectApproachNodeInfo");
            textView = null;
        }
        c6663e.m33572a(textView, m33620s(), C4662R.color.bnav_charge_list_complete_text_color);
        RelativeLayout relativeLayout3 = this.f31539q;
        if (relativeLayout3 == null) {
            C15526s.m79949m("completeContainer");
        } else {
            relativeLayout2 = relativeLayout3;
        }
        relativeLayout2.setVisibility(m33612o() ? 8 : 0);
    }

    /* JADX INFO: renamed from: u */
    private final void m33622u() {
        C6663e c6663e = C6663e.f31518a;
        RelativeLayout relativeLayout = this.f31545w;
        ChargeListTabLayout chargeListTabLayout = null;
        TextView textView = null;
        TextView textView2 = null;
        ChargeListTabLayout chargeListTabLayout2 = null;
        if (relativeLayout == null) {
            C15526s.m79949m("defaultContainer");
            relativeLayout = null;
        }
        c6663e.m33571a(relativeLayout, m33620s(), C4662R.color.bnav_charge_list_default_bg);
        ImageView imageView = this.f31520B;
        if (imageView == null) {
            C15526s.m79949m("ivClose");
            imageView = null;
        }
        c6663e.m33571a(imageView, m33620s(), C4662R.drawable.bnav_ugc_main_card_close_icon);
        TextView textView3 = this.f31519A;
        if (textView3 == null) {
            C15526s.m79949m("chargeListTitle");
            textView3 = null;
        }
        c6663e.m33572a(textView3, m33620s(), C4662R.color.nsdk_cl_text_b_mm_title);
        RelativeLayout relativeLayout2 = this.f31546x;
        if (relativeLayout2 == null) {
            C15526s.m79949m("defaultBackContainer");
            relativeLayout2 = null;
        }
        relativeLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.chargelist.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C6664f.m33596f(this.f31600a, view);
            }
        });
        if (!this.f31526d) {
            boolean zM33612o = m33612o();
            RelativeLayout relativeLayout3 = this.f31546x;
            if (zM33612o) {
                if (relativeLayout3 == null) {
                    C15526s.m79949m("defaultBackContainer");
                    relativeLayout3 = null;
                }
                relativeLayout3.setVisibility(0);
                RelativeLayout relativeLayout4 = this.f31545w;
                if (relativeLayout4 == null) {
                    C15526s.m79949m("defaultContainer");
                    relativeLayout4 = null;
                }
                relativeLayout4.setVisibility(8);
                RelativeLayout relativeLayout5 = this.f31541s;
                if (relativeLayout5 == null) {
                    C15526s.m79949m("listContainer");
                    relativeLayout5 = null;
                }
                relativeLayout5.setVisibility(0);
                ChargeListTabLayout chargeListTabLayout3 = this.f31544v;
                if (chargeListTabLayout3 == null) {
                    C15526s.m79949m("chargeListTabLayout");
                } else {
                    chargeListTabLayout2 = chargeListTabLayout3;
                }
                chargeListTabLayout2.setVisibility(8);
                return;
            }
            if (relativeLayout3 == null) {
                C15526s.m79949m("defaultBackContainer");
                relativeLayout3 = null;
            }
            relativeLayout3.setVisibility(8);
            RelativeLayout relativeLayout6 = this.f31545w;
            if (relativeLayout6 == null) {
                C15526s.m79949m("defaultContainer");
                relativeLayout6 = null;
            }
            relativeLayout6.setVisibility(8);
            RelativeLayout relativeLayout7 = this.f31541s;
            if (relativeLayout7 == null) {
                C15526s.m79949m("listContainer");
                relativeLayout7 = null;
            }
            relativeLayout7.setVisibility(0);
            ChargeListTabLayout chargeListTabLayout4 = this.f31544v;
            if (chargeListTabLayout4 == null) {
                C15526s.m79949m("chargeListTabLayout");
            } else {
                chargeListTabLayout = chargeListTabLayout4;
            }
            chargeListTabLayout.setVisibility(m33616q() ? 8 : 0);
            return;
        }
        RelativeLayout relativeLayout8 = this.f31546x;
        if (relativeLayout8 == null) {
            C15526s.m79949m("defaultBackContainer");
            relativeLayout8 = null;
        }
        relativeLayout8.setVisibility(0);
        RelativeLayout relativeLayout9 = this.f31545w;
        if (relativeLayout9 == null) {
            C15526s.m79949m("defaultContainer");
            relativeLayout9 = null;
        }
        relativeLayout9.setVisibility(0);
        RelativeLayout relativeLayout10 = this.f31541s;
        if (relativeLayout10 == null) {
            C15526s.m79949m("listContainer");
            relativeLayout10 = null;
        }
        relativeLayout10.setVisibility(8);
        ChargeListTabLayout chargeListTabLayout5 = this.f31544v;
        if (chargeListTabLayout5 == null) {
            C15526s.m79949m("chargeListTabLayout");
            chargeListTabLayout5 = null;
        }
        chargeListTabLayout5.setVisibility(8);
        TextView textView4 = this.f31548z;
        if (textView4 == null) {
            C15526s.m79949m("defaultText");
            textView4 = null;
        }
        textView4.setText("后续行程充电站可能不足");
        if (m33616q()) {
            RelativeLayout relativeLayout11 = this.f31546x;
            if (relativeLayout11 == null) {
                C15526s.m79949m("defaultBackContainer");
                relativeLayout11 = null;
            }
            relativeLayout11.setVisibility(8);
            Set<Integer> setM33666e = this.f31521C.m33666e();
            HashSet hashSet = setM33666e != null ? new HashSet(setM33666e) : null;
            if (hashSet != null) {
                hashSet.remove(0);
            }
            if (hashSet == null || hashSet.isEmpty()) {
                TextView textView5 = this.f31548z;
                if (textView5 == null) {
                    C15526s.m79949m("defaultText");
                } else {
                    textView2 = textView5;
                }
                textView2.setText("当前筛选条件无充电站");
                return;
            }
            TextView textView6 = this.f31548z;
            if (textView6 == null) {
                C15526s.m79949m("defaultText");
            } else {
                textView = textView6;
            }
            textView.setText("未搜索到沿途充电站");
        }
    }

    /* JADX INFO: renamed from: v */
    private final void m33623v() {
        String str;
        BNTitleBar bNTitleBar = this.f31536n;
        BNHeadSelectedLayout bNHeadSelectedLayout = null;
        if (bNTitleBar == null) {
            C15526s.m79949m("titleBar");
            bNTitleBar = null;
        }
        if (m33614p()) {
            str = "充电详情";
        } else {
            str = m33616q() ? IBNRouteResultManager.NearbySearchKeyword.Charging_Station : "";
        }
        bNTitleBar.setTitleText(str);
        BNTitleBar bNTitleBar2 = this.f31536n;
        if (bNTitleBar2 == null) {
            C15526s.m79949m("titleBar");
            bNTitleBar2 = null;
        }
        int i10 = 8;
        bNTitleBar2.setVisibility(((m33614p() || m33616q()) && m33618r()) ? 0 : 8);
        BNHeadSelectedLayout bNHeadSelectedLayout2 = this.f31537o;
        if (bNHeadSelectedLayout2 == null) {
            C15526s.m79949m("headSelectedLayout");
        } else {
            bNHeadSelectedLayout = bNHeadSelectedLayout2;
        }
        if (!m33612o() && !m33616q()) {
            i10 = 0;
        }
        bNHeadSelectedLayout.setVisibility(i10);
    }

    /* JADX INFO: renamed from: w */
    private final void m33624w() {
        ChargeListTabLayout chargeListTabLayout = null;
        if (m33618r() && (m33616q() || m33614p())) {
            RelativeLayout relativeLayout = this.f31540r;
            if (relativeLayout == null) {
                C15526s.m79949m("chargeListContainer");
                relativeLayout = null;
            }
            relativeLayout.setBackground(null);
            C6663e.f31518a.m33571a(this, m33620s(), C4662R.drawable.bnav_common_card_bg);
        } else {
            setBackground(null);
            C6663e c6663e = C6663e.f31518a;
            RelativeLayout relativeLayout2 = this.f31540r;
            if (relativeLayout2 == null) {
                C15526s.m79949m("chargeListContainer");
                relativeLayout2 = null;
            }
            c6663e.m33571a(relativeLayout2, m33620s(), C4662R.drawable.bnav_common_card_bg);
        }
        C6663e c6663e2 = C6663e.f31518a;
        ChargeListTabLayout chargeListTabLayout2 = this.f31544v;
        if (chargeListTabLayout2 == null) {
            C15526s.m79949m("chargeListTabLayout");
            chargeListTabLayout2 = null;
        }
        c6663e2.m33571a(chargeListTabLayout2, m33620s(), C4662R.drawable.nsdk_energy_charge_tab_green);
        ChargeListTabLayout chargeListTabLayout3 = this.f31544v;
        if (chargeListTabLayout3 == null) {
            C15526s.m79949m("chargeListTabLayout");
        } else {
            chargeListTabLayout = chargeListTabLayout3;
        }
        chargeListTabLayout.setVisibility((m33612o() || m33616q()) ? 8 : 0);
    }

    /* JADX INFO: renamed from: x */
    private final void m33625x() {
        C6663e c6663e = C6663e.f31518a;
        RecyclerView recyclerView = this.f31531i;
        C6657c c6657c = null;
        if (recyclerView == null) {
            C15526s.m79949m("chargeListRecyclerView");
            recyclerView = null;
        }
        c6663e.m33571a(recyclerView, m33620s(), C4662R.color.bnav_charge_list_recycle_bg);
        C6657c c6657c2 = this.f31530h;
        if (c6657c2 == null) {
            C15526s.m79949m("chargeListAdapter");
        } else {
            c6657c = c6657c2;
        }
        c6657c.notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: b */
    public final void m33630b(boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ChargeListView", "hide: " + z10);
        }
        m33579a(AbstractC1035j.a.ON_PAUSE);
        m33579a(AbstractC1035j.a.ON_STOP);
        m33579a(AbstractC1035j.a.ON_DESTROY);
        C6657c c6657c = this.f31530h;
        if (c6657c == null) {
            C15526s.m79949m("chargeListAdapter");
            c6657c = null;
        }
        c6657c.m33530b();
        if (!z10) {
            m33632d();
            return;
        }
        Animation animationM39143a = C7431a.m39143a(C7431a.b.ANIM_DOWN_OUT, 0L, 300L);
        animationM39143a.setFillAfter(true);
        animationM39143a.setAnimationListener(new b());
        ViewGroup viewGroup = this.f31525c;
        if (viewGroup != null) {
            viewGroup.startAnimation(animationM39143a);
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public AbstractC1035j getLifecycle() {
        return this.f31524b;
    }

    public final ViewGroup getParentView() {
        return this.f31525c;
    }

    public final RecyclerView.AbstractC1144z getSmoothScroller() {
        return this.f31522D;
    }

    /* JADX INFO: renamed from: h */
    public final void m33636h() {
        m33622u();
        m33623v();
        m33624w();
        m33625x();
        m33621t();
    }

    public final void setBackBtnClickListener(View.OnClickListener onClickListener) {
        onClickListener.getClass();
        this.f31529g = onClickListener;
    }

    public final void setChargeListContainerHeight(int i10) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, i10);
        layoutParams.addRule(12);
        RelativeLayout relativeLayout = this.f31540r;
        if (relativeLayout == null) {
            C15526s.m79949m("chargeListContainer");
            relativeLayout = null;
        }
        relativeLayout.setLayoutParams(layoutParams);
    }

    public final void setParentView(ViewGroup viewGroup) {
        this.f31525c = viewGroup;
    }

    public final void setShowDefaultLayout(boolean z10) {
        this.f31526d = z10;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.chargelist.f$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m33635g() {
        this.f31528f = null;
    }

    /* JADX INFO: renamed from: f */
    public final void m33634f() {
        C6657c c6657c = null;
        this.f31527e = null;
        C6657c c6657c2 = this.f31530h;
        if (c6657c2 == null) {
            C15526s.m79949m("chargeListAdapter");
        } else {
            c6657c = c6657c2;
        }
        c6657c.m33525a();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m33633e() {
        ViewGroup viewGroup = this.f31525c;
        return viewGroup != null && viewGroup.getVisibility() == 0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C6664f(Context context, AttributeSet attributeSet, int i10, boolean z10, int i11, int i12, ArrayList<C6660b> arrayList) {
        this(context, attributeSet, 0, i10, z10, i11, i12, arrayList);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C6664f(Context context, int i10, boolean z10, int i11, int i12, ArrayList<C6660b> arrayList) {
        this(context, null, i10, z10, i11, i12, arrayList);
        context.getClass();
    }

    /* JADX INFO: renamed from: d */
    public final void m33632d() {
        ViewGroup viewGroup = this.f31525c;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
            ViewGroup viewGroup2 = this.f31525c;
            viewGroup2.getClass();
            viewGroup2.removeAllViews();
            this.f31525c = null;
        }
    }

    @Override // com.baidu.navisdk.p159ui.chargelist.interfaces.InterfaceC6669b
    /* JADX INFO: renamed from: b */
    public void mo28741b() {
        InterfaceC6669b.a.m33644a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m33590b(C6664f c6664f, Boolean bool) {
        c6664f.getClass();
        c6664f.m33593c(bool == null ? false : bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m33588b(View view) {
        EnumC7268i enumC7268i = EnumC7268i.B4NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ChargeListView", "click charge list view background!");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m33589b(C6664f c6664f, View view) {
        c6664f.getClass();
        View.OnClickListener onClickListener = c6664f.f31529g;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        } else {
            c6664f.m33630b(true);
        }
    }

    @Override // com.baidu.navisdk.p159ui.chargelist.interfaces.InterfaceC6669b
    /* JADX INFO: renamed from: b */
    public void mo28742b(AbstractC4903i abstractC4903i) {
        abstractC4903i.getClass();
        if (this.f31521C.m33651a(abstractC4903i) != null) {
            InterfaceC6668a interfaceC6668a = this.f31527e;
            if (interfaceC6668a != null) {
                interfaceC6668a.m33638a(abstractC4903i);
            }
            InterfaceC6669b interfaceC6669b = this.f31528f;
            if (interfaceC6669b != null) {
                interfaceC6669b.mo28739a(abstractC4903i);
            }
        }
    }

    @Override // com.baidu.navisdk.p159ui.chargelist.interfaces.InterfaceC6669b
    /* JADX INFO: renamed from: b */
    public void mo28743b(C6662d c6662d) {
        c6662d.getClass();
        InterfaceC6668a interfaceC6668a = this.f31527e;
        if (interfaceC6668a != null) {
            interfaceC6668a.m33637a(c6662d.m33557j());
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m33587b(int i10, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ChargeListView", "smoothScrollToPosition --> position = " + i10 + ", force = " + z10);
        }
        C7424a.m39137c(new d(z10, this, i10));
    }

    /* JADX INFO: renamed from: a */
    private final void m33577a(Context context) {
        LayoutInflater.from(context).inflate(C4662R.layout.bnav_layout_charge_list_view, (ViewGroup) this, true);
        m33603k();
        m33601j();
        setChargeListContainerHeight(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m33578a(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m33581a(C6664f c6664f, C4881e c4881e) {
        c6664f.getClass();
        if (c4881e != null) {
            ChargeListTabLayout chargeListTabLayout = c6664f.f31544v;
            if (chargeListTabLayout == null) {
                C15526s.m79949m("chargeListTabLayout");
                chargeListTabLayout = null;
            }
            chargeListTabLayout.m33708a(c4881e, c6664f.f31521C.m33672k());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m33585a(C6664f c6664f, ArrayList arrayList) {
        c6664f.getClass();
        if (arrayList != null) {
            c6664f.f31526d = arrayList.size() <= 0;
            c6664f.m33622u();
            C6657c c6657c = c6664f.f31530h;
            if (c6657c == null) {
                C15526s.m79949m("chargeListAdapter");
                c6657c = null;
            }
            c6657c.m33529a(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m33584a(C6664f c6664f, Integer num) {
        c6664f.getClass();
        c6664f.m33575a(num == null ? 0 : num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m33583a(C6664f c6664f, Boolean bool) {
        c6664f.getClass();
        c6664f.setCompleteBtnClickable(bool == null ? false : bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m33582a(C6664f c6664f, C6674a.c cVar) {
        c6664f.getClass();
        if (cVar != null) {
            int iM33682b = cVar.m33682b();
            if (iM33682b < 0) {
                iM33682b = 0;
            }
            c6664f.m33587b(iM33682b, cVar.m33681a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m33580a(C6664f c6664f, View view) {
        c6664f.getClass();
        c6664f.m33631c();
    }

    /* JADX INFO: renamed from: a */
    private final void m33575a(int i10) {
        String str;
        TextView textView = this.f31542t;
        if (textView == null) {
            C15526s.m79949m("selectApproachNodeInfo");
            textView = null;
        }
        if (i10 > 0) {
            str = "已选" + i10 + (char) 20010;
        } else {
            str = "请选择途经点";
        }
        textView.setText(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m33627a(InterfaceC6669b interfaceC6669b) {
        interfaceC6669b.getClass();
        this.f31528f = interfaceC6669b;
    }

    /* JADX INFO: renamed from: a */
    public final void m33626a(ViewGroup viewGroup) {
        viewGroup.getClass();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ChargeListView", "show: ");
        }
        this.f31525c = viewGroup;
        if (viewGroup != null) {
            m33636h();
            ViewGroup viewGroup2 = this.f31525c;
            viewGroup2.getClass();
            viewGroup2.setVisibility(0);
            Animation animationM39143a = C7431a.m39143a(C7431a.b.ANIM_DOWN_IN, 0L, 300L);
            ViewGroup viewGroup3 = this.f31525c;
            viewGroup3.getClass();
            viewGroup3.setLayoutAnimationListener(new c());
            ViewGroup viewGroup4 = this.f31525c;
            if (viewGroup4 != null) {
                viewGroup4.startAnimation(animationM39143a);
            }
            C6657c c6657c = this.f31530h;
            if (c6657c == null) {
                C15526s.m79949m("chargeListAdapter");
                c6657c = null;
            }
            c6657c.m33528a(this);
            m33579a(AbstractC1035j.a.ON_CREATE);
            m33579a(AbstractC1035j.a.ON_START);
            m33579a(AbstractC1035j.a.ON_RESUME);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m33628a(String str, C4882f c4882f, int i10, boolean z10) {
        this.f31521C.m33654a(null, null, str, c4882f, i10, z10);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m33629a(String str) {
        return this.f31521C.m33659a(str);
    }

    /* JADX INFO: renamed from: a */
    private final void m33579a(AbstractC1035j.a aVar) {
        this.f31524b.m5337i(aVar);
    }

    @Override // com.baidu.navisdk.p159ui.chargelist.interfaces.InterfaceC6669b
    /* JADX INFO: renamed from: a */
    public void mo28740a(C6662d c6662d) {
        c6662d.getClass();
        if (!this.f31521C.m33658a(c6662d)) {
            InterfaceC6669b interfaceC6669b = this.f31528f;
            if (interfaceC6669b != null) {
                interfaceC6669b.mo28741b();
            }
            InterfaceC6668a interfaceC6668a = this.f31527e;
            if (interfaceC6668a != null) {
                interfaceC6668a.m33642b();
            }
        }
        InterfaceC6669b interfaceC6669b2 = this.f31528f;
        if (interfaceC6669b2 != null) {
            interfaceC6669b2.mo28740a(c6662d);
        }
        C7411b.m39083r().m39086a("11.11.10", m33612o() ? "1" : "0", m33616q() ? "1" : "0");
    }

    @Override // com.baidu.navisdk.p159ui.chargelist.interfaces.InterfaceC6669b
    /* JADX INFO: renamed from: a */
    public void mo28739a(AbstractC4903i abstractC4903i) {
        abstractC4903i.getClass();
        this.f31521C.m33657a(abstractC4903i, false);
        InterfaceC6668a interfaceC6668a = this.f31527e;
        if (interfaceC6668a != null) {
            interfaceC6668a.m33638a(abstractC4903i);
        }
        InterfaceC6669b interfaceC6669b = this.f31528f;
        if (interfaceC6669b != null) {
            interfaceC6669b.mo28739a(abstractC4903i);
        }
        C7411b.m39083r().m39086a("11.11.8", m33612o() ? "1" : "0", m33616q() ? "1" : "0");
    }

    @Override // com.baidu.navisdk.p159ui.chargelist.C6656b.c
    /* JADX INFO: renamed from: a */
    public void mo33500a(Set<Integer> set) {
        set.getClass();
        this.f31521C.m33655a(set);
        InterfaceC6668a interfaceC6668a = this.f31527e;
        if (interfaceC6668a != null) {
            interfaceC6668a.m33640a(set);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m33592c(C6664f c6664f, View view) {
        c6664f.getClass();
        if (C15526s.m79938b(c6664f.f31521C.m33671j().getValue(), Boolean.TRUE)) {
            c6664f.f31521C.m33656a(false);
            InterfaceC6668a interfaceC6668a = c6664f.f31527e;
            if (interfaceC6668a != null) {
                interfaceC6668a.m33641a(false);
                C7411b.m39083r().mo21702a("11.11.1", "0");
            }
        }
    }

    @Override // com.baidu.navisdk.p159ui.chargelist.interfaces.InterfaceC6669b
    /* JADX INFO: renamed from: c */
    public void mo28744c(C6662d c6662d) {
        c6662d.getClass();
        boolean zM33658a = this.f31521C.m33658a(c6662d);
        InterfaceC6669b interfaceC6669b = this.f31528f;
        if (!zM33658a) {
            if (interfaceC6669b != null) {
                interfaceC6669b.mo28741b();
            }
            InterfaceC6668a interfaceC6668a = this.f31527e;
            if (interfaceC6668a != null) {
                interfaceC6668a.m33642b();
            }
        } else if (interfaceC6669b != null) {
            interfaceC6669b.mo28744c(c6662d);
        }
        C7411b.m39083r().m39086a("11.11.4", m33612o() ? "1" : "0", m33616q() ? "1" : "0");
    }

    /* JADX INFO: renamed from: c */
    public void m33631c() {
        InterfaceC6668a interfaceC6668a = this.f31527e;
        if (interfaceC6668a != null) {
            ArrayList<C4878b> addCsInfoList = getAddCsInfoList();
            ArrayList<C4878b> removeCsInfoList = getRemoveCsInfoList();
            Integer value = this.f31521C.m33667f().getValue();
            if (value == null) {
                value = 0;
            }
            interfaceC6668a.m33639a(addCsInfoList, removeCsInfoList, value.intValue());
        }
    }
}
