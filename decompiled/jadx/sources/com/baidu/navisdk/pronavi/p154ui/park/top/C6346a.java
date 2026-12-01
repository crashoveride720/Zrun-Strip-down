package com.baidu.navisdk.pronavi.p154ui.park.top;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.destrec.C4887c;
import com.baidu.navisdk.model.datastruct.destrec.C4889e;
import com.baidu.navisdk.p159ui.adapter.p160i.InterfaceC6638b;
import com.baidu.navisdk.p159ui.destrec.C6702n;
import com.baidu.navisdk.p159ui.destrec.InterfaceC6701m;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.C3582i;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import p739xn.C20221e0;
import p765yn.C20803r;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.top.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6346a {

    /* JADX INFO: renamed from: a */
    private final String f29263a;

    /* JADX INFO: renamed from: b */
    private b f29264b;

    /* JADX INFO: renamed from: c */
    private LinearLayout f29265c;

    /* JADX INFO: renamed from: d */
    private C5978b f29266d;

    /* JADX INFO: renamed from: e */
    private C4887c f29267e;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.top.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo28713a(C4887c c4887c);

        /* JADX INFO: renamed from: a */
        void mo28714a(C4889e c4889e, C4887c c4887c);
    }

    static {
        new a(null);
    }

    public C6346a(String str) {
        str.getClass();
        this.f29263a = str;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX INFO: renamed from: a */
    private final ViewGroup.MarginLayoutParams m30876a(int i10, int i11, int i12, int i13) {
        int iM37804d;
        int iM37804d2;
        int iM37804d3;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int iM37804d4 = C7080b.m37804d(C4662R.dimen.navi_dimens_7dp);
        int i14 = 0;
        int iM37804d5 = i12 == 0 ? C7080b.m37804d(C4662R.dimen.navi_dimens_3dp) : 0;
        int iM37804d6 = i12 == i13 + (-1) ? C7080b.m37804d(C4662R.dimen.navi_dimens_8dp) : 0;
        if (i10 == 22) {
            iM37804d = (i11 == 0 && i12 == 0) ? C7080b.m37804d(C4662R.dimen.navi_dimens_5dp) : C7080b.m37804d(C4662R.dimen.navi_dimens_7dp);
        } else if (i10 != 23) {
            iM37804d = i10 != 31 ? C7080b.m37804d(C4662R.dimen.navi_dimens_5dp) : C7080b.m37804d(C4662R.dimen.navi_dimens_8dp);
        } else {
            iM37804d = C7080b.m37804d(C4662R.dimen.navi_dimens_1dp);
        }
        if (i10 != 22) {
            if (i10 != 23) {
                iM37804d2 = 0;
            } else {
                iM37804d2 = -C7080b.m37804d(C4662R.dimen.navi_dimens_4dp);
            }
        } else if (i11 == 0 && i12 == 0) {
            iM37804d2 = 0;
        } else {
            iM37804d2 = C7080b.m37804d(C4662R.dimen.navi_dimens_2dp);
        }
        int i15 = i10 == 23 ? -C7080b.m37804d(C4662R.dimen.navi_dimens_2dp) : 0;
        if (i10 != 22 && i10 != 23) {
            if (i10 == 101) {
                iM37804d3 = C7080b.m37804d(C4662R.dimen.navi_dimens_4dp);
            }
            layoutParams.setMargins(i15 + iM37804d4, iM37804d + iM37804d5, i14 + iM37804d4, iM37804d2 + iM37804d6);
            return layoutParams;
        }
        iM37804d3 = C7080b.m37804d(C4662R.dimen.navi_dimens_2dp);
        i14 = -iM37804d3;
        layoutParams.setMargins(i15 + iM37804d4, iM37804d + iM37804d5, i14 + iM37804d4, iM37804d2 + iM37804d6);
        return layoutParams;
    }

    /* JADX INFO: renamed from: b */
    private final void m30881b(int i10) {
        int iM30875a = m30875a(C4662R.dimen.nsdk_rg_ne_charge_bg_shadow_width);
        LinearLayout linearLayout = this.f29265c;
        if (linearLayout != null) {
            linearLayout.setPadding(iM30875a, iM30875a, iM30875a, iM30875a);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.park.top.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30877a(C6346a c6346a, View view) {
        c6346a.getClass();
        b bVar = c6346a.f29264b;
        if (bVar != null) {
            bVar.mo28713a(c6346a.f29267e);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30885a(C4887c c4887c, int i10) {
        c4887c.getClass();
        this.f29267e = c4887c;
        m30881b(c4887c.m22268c().size());
        m30879a(Integer.valueOf(c4887c.m22262a()));
        m30880a(c4887c.m22268c(), i10);
    }

    /* JADX INFO: renamed from: a */
    public final void m30886a(b bVar) {
        this.f29264b = bVar;
    }

    /* JADX INFO: renamed from: a */
    private final int m30875a(int i10) {
        InterfaceC6638b interfaceC6638bM26176A;
        C5978b c5978b = this.f29266d;
        Integer numValueOf = (c5978b == null || (interfaceC6638bM26176A = c5978b.m26176A()) == null) ? null : Integer.valueOf(interfaceC6638bM26176A.mo26157a(this.f29263a, i10));
        return numValueOf != null ? numValueOf.intValue() : C7080b.m37804d(i10);
    }

    /* JADX INFO: renamed from: a */
    private final void m30879a(Integer num) {
        if (num == null) {
            return;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 1) {
            LinearLayout linearLayout = this.f29265c;
            if (iIntValue != 2) {
                if (linearLayout != null) {
                    linearLayout.setBackgroundResource(C4662R.drawable.bnav_rg_panel_blue_bg);
                    return;
                }
                return;
            } else {
                if (linearLayout != null) {
                    linearLayout.setBackgroundResource(C4662R.drawable.bnav_rg_panel_green_bg);
                    return;
                }
                return;
            }
        }
        LinearLayout linearLayout2 = this.f29265c;
        if (linearLayout2 != null) {
            linearLayout2.setBackgroundResource(C4662R.drawable.bnav_rg_panel_red_bg);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private final void m30880a(List<C4889e> list, int i10) {
        C20221e0 c20221e0;
        LinearLayout linearLayout;
        LinearLayout linearLayout2 = this.f29265c;
        if (linearLayout2 != null) {
            linearLayout2.removeAllViews();
        }
        int size = list.size();
        int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                C20803r.m97734u();
            }
            final C4889e c4889e = (C4889e) obj;
            LinearLayout linearLayout3 = this.f29265c;
            linearLayout3.getClass();
            Context context = linearLayout3.getContext();
            context.getClass();
            String str = this.f29263a;
            C5978b c5978b = this.f29266d;
            c5978b.getClass();
            InterfaceC6638b interfaceC6638bM26176A = c5978b.m26176A();
            interfaceC6638bM26176A.getClass();
            InterfaceC6701m interfaceC6701mM33729a = C6702n.m33729a(context, str, interfaceC6638bM26176A, c4889e.f23244a, true);
            interfaceC6701mM33729a.mo33709a(c4889e);
            if (c4889e.f23247d != null) {
                if (interfaceC6701mM33729a instanceof View) {
                    ((View) interfaceC6701mM33729a).setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.park.top.e
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            C6346a.m30878a(this.f29290a, c4889e, view);
                        }
                    });
                }
                c20221e0 = C20221e0.f100007a;
            } else {
                c20221e0 = null;
            }
            if (c20221e0 == null && (interfaceC6701mM33729a instanceof View)) {
                ((View) interfaceC6701mM33729a).setClickable(false);
            }
            if ((interfaceC6701mM33729a instanceof View) && (linearLayout = this.f29265c) != null) {
                linearLayout.addView((View) interfaceC6701mM33729a, m30876a(c4889e.f23244a, i10, i11, size));
            }
            i11 = i12;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m30878a(C6346a c6346a, C4889e c4889e, View view) {
        c6346a.getClass();
        c4889e.getClass();
        b bVar = c6346a.f29264b;
        if (bVar != null) {
            bVar.mo28714a(c4889e, c6346a.f29267e);
        }
    }

    /* JADX INFO: renamed from: a */
    public final View m30884a(C5978b c5978b) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMParkingTipView", "onCreateView: " + c5978b);
        }
        this.f29266d = c5978b;
        if (c5978b == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(c5978b.mo20774a());
        this.f29265c = linearLayout;
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = this.f29265c;
        if (linearLayout2 != null) {
            linearLayout2.setBackgroundResource(C4662R.drawable.bnav_rg_panel_blue_bg);
        }
        LinearLayout linearLayout3 = this.f29265c;
        if (linearLayout3 != null) {
            linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.pronavi.ui.park.top.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C6346a.m30877a(this.f29289a, view);
                }
            });
        }
        LinearLayout linearLayout4 = this.f29265c;
        if (linearLayout4 != null) {
            return linearLayout4;
        }
        C3582i.m15514a("null cannot be cast to non-null type android.widget.LinearLayout");
        return null;
    }
}
