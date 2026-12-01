package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway;

import com.baidu.navisdk.adapter.IBNRouteResultManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.module.pronavi.model.C5246b;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.module.pronavi.model.C5251g;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15509j;
import p687vo.C19614g0;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C6886k {

    /* JADX INFO: renamed from: a */
    public static final a f32894a = new a(null);

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.k$b */
    public static final class b {

        /* JADX INFO: renamed from: f */
        public static final a f32895f = new a(null);

        /* JADX INFO: renamed from: a */
        private String f32896a;

        /* JADX INFO: renamed from: b */
        private int f32897b;

        /* JADX INFO: renamed from: c */
        private int f32898c;

        /* JADX INFO: renamed from: d */
        private int f32899d;

        /* JADX INFO: renamed from: e */
        private boolean f32900e;

        public b(String str, int i10, int i11, int i12, boolean z10) {
            str.getClass();
            this.f32896a = str;
            this.f32897b = i10;
            this.f32898c = i11;
            this.f32899d = i12;
            this.f32900e = z10;
        }

        /* JADX INFO: renamed from: a */
        public final int m35723a() {
            return this.f32899d;
        }

        /* JADX INFO: renamed from: b */
        public final int m35725b() {
            return this.f32898c;
        }

        /* JADX INFO: renamed from: c */
        public final String m35727c() {
            return this.f32896a;
        }

        /* JADX INFO: renamed from: d */
        public final int m35729d() {
            return this.f32897b;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m35730e() {
            return this.f32900e;
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.k$b$a */
        public static final class a {
            public /* synthetic */ a(C15509j c15509j) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final b m35732a(String str) {
                str.getClass();
                return new b(str, C4662R.color.bnav_service_dyna_text_red_new, C4662R.drawable.bnav_service_icon_charge_red, C4662R.color.bnav_service_dyna_bg_white, false, 16, null);
            }

            /* JADX INFO: renamed from: b */
            public final b m35734b(String str) {
                str.getClass();
                return new b(str, C4662R.color.bnav_service_dyna_text_red_new, C4662R.drawable.bnav_service_icon_charge_red, C4662R.color.bnav_service_dyna_text_white, false, 16, null);
            }

            /* JADX INFO: renamed from: c */
            public final b m35735c(String str) {
                str.getClass();
                return new b(str, C4662R.color.bnav_service_dyna_text_red_new, C4662R.drawable.bnav_service_icon_charge_red, C4662R.color.bnav_service_dyna_bg_white, false, 16, null);
            }

            /* JADX INFO: renamed from: d */
            public final b m35736d(String str) {
                str.getClass();
                return new b(str, C4662R.color.bnav_service_dyna_text_red_new, C4662R.drawable.bnav_service_icon_charge_red, C4662R.color.bnav_service_dyna_text_white, false, 16, null);
            }

            /* JADX INFO: renamed from: e */
            public final b m35737e(String str) {
                str.getClass();
                return new b(str, C4662R.color.bnav_service_dyna_text_green, C4662R.drawable.bnav_service_icon_charge_green, C4662R.color.bnav_service_dyna_bg_white, false, 16, null);
            }

            /* JADX INFO: renamed from: f */
            public final b m35738f(String str) {
                str.getClass();
                return new b(str, C4662R.color.bnav_service_dyna_text_orange, C4662R.drawable.bnav_service_icon_charge_orange, C4662R.color.bnav_service_dyna_bg_white, false, 16, null);
            }

            /* JADX INFO: renamed from: g */
            public final b m35739g(String str) {
                str.getClass();
                return new b(str, C4662R.color.bnav_service_dyna_text_green, C4662R.drawable.bnav_service_icon_charge_green, C4662R.color.bnav_service_dyna_bg_white, false, 16, null);
            }

            /* JADX INFO: renamed from: h */
            public final b m35740h(String str) {
                str.getClass();
                return new b(str, C4662R.color.bnav_service_dyna_text_orange_new, C4662R.drawable.bnav_service_icon_charge_orange, C4662R.color.bnav_service_dyna_bg_white, false, 16, null);
            }

            /* JADX INFO: renamed from: i */
            public final b m35741i(String str) {
                str.getClass();
                return new b(str, C4662R.color.bnav_service_dyna_text_red_new, C4662R.drawable.bnav_service_dyna_close, C4662R.color.bnav_service_dyna_bg_white, false, 16, null);
            }

            /* JADX INFO: renamed from: j */
            public final b m35742j(String str) {
                str.getClass();
                return new b(str, C4662R.color.bnav_service_dyna_text_red_new, C4662R.drawable.bnav_service_dyna_close, C4662R.color.bnav_service_dyna_bg_white, false, 16, null);
            }

            /* JADX INFO: renamed from: k */
            public final b m35743k(String str) {
                str.getClass();
                return new b(str, C4662R.color.bnav_service_dyna_text_green, -1, C4662R.color.bnav_service_dyna_bg_white, false, 16, null);
            }

            /* JADX INFO: renamed from: l */
            public final b m35744l(String str) {
                str.getClass();
                return new b(str, C4662R.color.bnav_service_dyna_text_orange_new, -1, C4662R.color.bnav_service_dyna_bg_white, false, 16, null);
            }

            /* JADX INFO: renamed from: m */
            public final b m35745m(String str) {
                str.getClass();
                return new b(str, C4662R.color.bnav_service_dyna_text_red_new, C4662R.drawable.bnav_service_icon_gas_station_red, C4662R.color.bnav_service_dyna_bg_white, false, 16, null);
            }

            /* JADX INFO: renamed from: n */
            public final b m35746n(String str) {
                str.getClass();
                return new b(str, C4662R.color.bnav_service_dyna_text_red_new, C4662R.drawable.bnav_service_icon_gas_station_red, C4662R.color.bnav_service_dyna_text_white, false, 16, null);
            }

            /* JADX INFO: renamed from: o */
            public final b m35747o(String str) {
                str.getClass();
                return new b(str, C4662R.color.bnav_service_dyna_text_red_new, C4662R.drawable.bnav_service_icon_gas_station_red, C4662R.color.bnav_service_dyna_bg_white, false, 16, null);
            }

            /* JADX INFO: renamed from: p */
            public final b m35748p(String str) {
                str.getClass();
                return new b(str, C4662R.color.bnav_service_dyna_text_red_new, C4662R.drawable.bnav_service_icon_gas_station_red, C4662R.color.bnav_service_dyna_text_white, false, 16, null);
            }

            /* JADX INFO: renamed from: q */
            public final b m35749q(String str) {
                str.getClass();
                return new b(str, C4662R.color.bnav_service_dyna_text_green, C4662R.drawable.bnav_service_icon_gas_station_green, C4662R.color.bnav_service_dyna_bg_white, false, 16, null);
            }

            /* JADX INFO: renamed from: r */
            public final b m35750r(String str) {
                str.getClass();
                return new b(str, C4662R.color.bnav_service_dyna_text_orange_new, C4662R.drawable.bnav_service_icon_gas_station_orange, C4662R.color.bnav_service_dyna_text_white, false, 16, null);
            }

            /* JADX INFO: renamed from: s */
            public final b m35751s(String str) {
                str.getClass();
                return new b(str, C4662R.color.bnav_service_dyna_text_orange, C4662R.drawable.bnav_service_dyna_special, C4662R.color.bnav_service_dyna_bg_white, false, 16, null);
            }

            /* JADX INFO: renamed from: t */
            public final b m35752t(String str) {
                str.getClass();
                return new b(str, C4662R.color.bnav_service_dyna_text_white, C4662R.drawable.bnav_service_dyna_special_white, C4662R.color.bnav_service_dyna_bg_orange, false, 16, null);
            }

            /* JADX INFO: renamed from: u */
            public final b m35753u(String str) {
                str.getClass();
                return new b(str, C4662R.color.bnav_service_dyna_text_red_new, C4662R.drawable.bnav_service_dyna_warn, C4662R.color.bnav_service_dyna_bg_white, false, 16, null);
            }

            /* JADX INFO: renamed from: v */
            public final b m35754v(String str) {
                str.getClass();
                return new b(str, C4662R.color.bnav_service_dyna_text_red_new, C4662R.drawable.bnav_service_dyna_warn, C4662R.color.bnav_service_dyna_bg_white, false, 16, null);
            }

            private a() {
            }

            /* JADX INFO: renamed from: a */
            public final b m35731a() {
                return new b(IBNRouteResultManager.NearbySearchKeyword.Service, C4662R.color.bnav_service_dyna_text_green, C4662R.drawable.bnav_service_icon_service, C4662R.color.bnav_service_dyna_bg_white, false, 16, null);
            }

            /* JADX INFO: renamed from: b */
            public final b m35733b() {
                return new b(IBNRouteResultManager.NearbySearchKeyword.Service, C4662R.color.bnav_service_dyna_text_orange, C4662R.drawable.bnav_service_icon_service_orange, C4662R.color.bnav_service_dyna_bg_white, false, 16, null);
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m35724a(int i10) {
            this.f32899d = i10;
        }

        /* JADX INFO: renamed from: b */
        public final void m35726b(int i10) {
            this.f32898c = i10;
        }

        /* JADX INFO: renamed from: c */
        public final void m35728c(int i10) {
            this.f32897b = i10;
        }

        public /* synthetic */ b(String str, int i10, int i11, int i12, boolean z10, int i13, C15509j c15509j) {
            this(str, i10, i11, i12, (i13 & 16) != 0 ? true : z10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.highway.k$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final b m35720a(C5249e c5249e, boolean z10) {
            b bVarM35733b;
            int iM35725b;
            String strM35721a;
            c5249e.getClass();
            C5251g c5251gM24860c = c5249e.m24860c();
            String strValueOf = String.valueOf(c5251gM24860c != null ? c5251gM24860c.m24910b() : null);
            C5251g c5251gM24860c2 = c5249e.m24860c();
            Integer numValueOf = c5251gM24860c2 != null ? Integer.valueOf(c5251gM24860c2.m24913c()) : null;
            if (numValueOf != null && numValueOf.intValue() == 1000) {
                bVarM35733b = c5249e.m24893w() ? b.f32895f.m35733b() : b.f32895f.m35731a();
            } else if (numValueOf != null && numValueOf.intValue() == 0) {
                bVarM35733b = c5249e.m24893w() ? b.f32895f.m35742j(strValueOf) : b.f32895f.m35741i(strValueOf);
            } else if (numValueOf != null && numValueOf.intValue() == 1) {
                bVarM35733b = c5249e.m24893w() ? b.f32895f.m35754v(strValueOf) : b.f32895f.m35753u(strValueOf);
            } else if (numValueOf != null && numValueOf.intValue() == 2) {
                bVarM35733b = c5249e.m24893w() ? b.f32895f.m35752t(strValueOf) : b.f32895f.m35751s(strValueOf);
            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                bVarM35733b = c5249e.m24893w() ? b.f32895f.m35746n(strValueOf) : b.f32895f.m35745m(strValueOf);
            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                bVarM35733b = c5249e.m24893w() ? b.f32895f.m35748p(strValueOf) : b.f32895f.m35747o(strValueOf);
            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                bVarM35733b = c5249e.m24893w() ? b.f32895f.m35750r(strValueOf) : b.f32895f.m35749q(strValueOf);
            } else if (numValueOf != null && numValueOf.intValue() == 8) {
                bVarM35733b = c5249e.m24893w() ? b.f32895f.m35734b(strValueOf) : b.f32895f.m35732a(strValueOf);
            } else if (numValueOf != null && numValueOf.intValue() == 7) {
                bVarM35733b = c5249e.m24893w() ? b.f32895f.m35736d(strValueOf) : b.f32895f.m35735c(strValueOf);
            } else if (numValueOf != null && numValueOf.intValue() == 6) {
                bVarM35733b = c5249e.m24893w() ? b.f32895f.m35740h(strValueOf) : b.f32895f.m35739g(strValueOf);
            } else if (numValueOf != null && numValueOf.intValue() == 9) {
                bVarM35733b = c5249e.m24893w() ? b.f32895f.m35738f(strValueOf) : b.f32895f.m35737e(strValueOf);
            } else {
                bVarM35733b = c5249e.m24893w() ? b.f32895f.m35733b() : b.f32895f.m35731a();
            }
            if (m35722a() && (strM35721a = m35721a(c5249e)) != null && !C19614g0.m93923o0(strM35721a)) {
                bVarM35733b = c5249e.m24893w() ? b.f32895f.m35744l(strM35721a) : b.f32895f.m35743k(strM35721a);
            }
            if (z10) {
                bVarM35733b.m35724a(C4662R.color.nsdk_rg_transparent);
                bVarM35733b.m35728c(C4662R.color.bnav_service_dyna_text_white);
                int iM35725b2 = bVarM35733b.m35725b();
                if (iM35725b2 == C4662R.drawable.bnav_service_icon_charge || iM35725b2 == C4662R.drawable.bnav_service_icon_charge_orange || iM35725b2 == C4662R.drawable.bnav_service_icon_charge_red || iM35725b2 == C4662R.drawable.bnav_service_icon_charge_green) {
                    iM35725b = C4662R.drawable.bnav_service_icon_charge_white;
                } else if (iM35725b2 == C4662R.drawable.bnav_service_dyna_close) {
                    iM35725b = C4662R.drawable.bnav_service_dyna_close_white;
                } else if (iM35725b2 == C4662R.drawable.bnav_service_icon_gas_station || iM35725b2 == C4662R.drawable.bnav_service_icon_gas_station_orange || iM35725b2 == C4662R.drawable.bnav_service_icon_gas_station_red || iM35725b2 == C4662R.drawable.bnav_service_icon_gas_station_green) {
                    iM35725b = C4662R.drawable.bnav_service_icon_gas_station_white;
                } else if (iM35725b2 == C4662R.drawable.bnav_service_icon_service || iM35725b2 == C4662R.drawable.bnav_service_icon_service_orange) {
                    iM35725b = C4662R.drawable.bnav_service_icon_service_white;
                } else if (iM35725b2 == C4662R.drawable.bnav_service_dyna_special) {
                    iM35725b = C4662R.drawable.bnav_service_dyna_special_white;
                } else {
                    iM35725b = iM35725b2 == C4662R.drawable.bnav_service_dyna_warn ? C4662R.drawable.bnav_service_dyna_warn_white : bVarM35733b.m35725b();
                }
                bVarM35733b.m35726b(iM35725b);
            }
            return bVarM35733b;
        }

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final boolean m35722a() {
            boolean z10 = C5369b.m25766i().mo21373f() && C5369b.m25766i().mo21367a() == 0;
            boolean zM21675b = EnumC4802b.FUNC_SERVICE_AREA_EMPTY_PARKING_SPACE_INFO.m21675b();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("isShowEmptyParkingSpaceInfoScene--> isCar-->" + z10 + ", FUNC_SERVICE_AREA_EMPTY_PARKING_SPACE_INFO is -->" + zM21675b);
            }
            return z10 && zM21675b;
        }

        /* JADX INFO: renamed from: a */
        public final String m35721a(C5249e c5249e) {
            C5246b c5246b;
            c5249e.getClass();
            if (!c5249e.m24892v() || (c5246b = (C5246b) c5249e.m24848a("parking_lot_info")) == null || c5246b.m24831a() <= 0) {
                return null;
            }
            return "空车位" + c5246b.m24831a();
        }
    }
}
