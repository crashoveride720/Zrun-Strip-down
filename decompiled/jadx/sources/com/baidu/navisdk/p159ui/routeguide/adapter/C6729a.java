package com.baidu.navisdk.p159ui.routeguide.adapter;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.navisdk.comapi.commontool.C4547a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.model.datastruct.C4907m;
import com.baidu.navisdk.model.datastruct.chargestation.C4878b;
import com.baidu.navisdk.module.pronavi.model.C5246b;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.module.routeresultbase.view.support.module.longdistance.C5307e;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.highway.C6885j;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6932d;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.p159ui.routeguide.utils.C7049a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.p159ui.widget.ptrrecyclerview.PtrrvBaseAdapter;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.adapter.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6729a extends PtrrvBaseAdapter<RecyclerView.AbstractC1122d0> {

    /* JADX INFO: renamed from: a */
    private f f31813a;

    /* JADX INFO: renamed from: b */
    private final List<C5249e> f31814b;

    /* JADX INFO: renamed from: c */
    private final List<Object> f31815c;

    /* JADX INFO: renamed from: d */
    private final List<C4907m> f31816d;

    /* JADX INFO: renamed from: e */
    private final int f31817e;

    /* JADX INFO: renamed from: f */
    private final int f31818f;

    /* JADX INFO: renamed from: g */
    private String f31819g;

    /* JADX INFO: renamed from: h */
    private String f31820h;

    /* JADX INFO: renamed from: i */
    private final View f31821i;

    /* JADX INFO: renamed from: j */
    private final d f31822j;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.adapter.a$a */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f31823a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f31824b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C5249e f31825c;

        public a(int i10, int i11, C5249e c5249e) {
            this.f31823a = i10;
            this.f31824b = i11;
            this.f31825c = c5249e;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6729a.this.f31813a != null) {
                C6729a.this.f31813a.mo30244a(this.f31823a, this.f31824b, this.f31825c);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.adapter.a$b */
    public class b extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: a */
        TextView f31827a;

        /* JADX INFO: renamed from: b */
        TextView f31828b;

        public b(C6729a c6729a, View view) {
            super(view);
            this.f31827a = (TextView) view.findViewById(C4662R.id.bnav_rg_weather_update_time);
            this.f31828b = (TextView) view.findViewById(C4662R.id.bnav_rg_weather_source_name);
        }

        /* JADX INFO: renamed from: a */
        public void m33853a(String str, String str2) {
            TextView textView = this.f31827a;
            if (textView != null) {
                textView.setText(str);
            }
            TextView textView2 = this.f31828b;
            if (textView2 != null) {
                textView2.setText(str2);
                this.f31828b.setTextColor(C7080b.m37796b(C4662R.color.nsdk_rg_external_weather_source_name_color));
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.adapter.a$c */
    public class c extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: a */
        public TextView f31829a;

        /* JADX INFO: renamed from: b */
        public TextView f31830b;

        /* JADX INFO: renamed from: c */
        public TextView f31831c;

        /* JADX INFO: renamed from: d */
        public TextView f31832d;

        /* JADX INFO: renamed from: e */
        public TextView f31833e;

        /* JADX INFO: renamed from: f */
        public TextView f31834f;

        /* JADX INFO: renamed from: g */
        public TextView f31835g;

        /* JADX INFO: renamed from: h */
        public View f31836h;

        public c(C6729a c6729a, View view) {
            super(view);
            this.f31829a = (TextView) view.findViewById(C4662R.id.hw_subscript_distance_value);
            this.f31830b = (TextView) view.findViewById(C4662R.id.hw_subscript_service_count);
            this.f31831c = (TextView) view.findViewById(C4662R.id.hw_subscript_toll_station_count);
            this.f31835g = (TextView) view.findViewById(C4662R.id.hw_subscript_charge_station_count);
            this.f31836h = view.findViewById(C4662R.id.hw_subscript_charge_station);
            this.f31832d = (TextView) view.findViewById(C4662R.id.hw_subscript_distance_label);
            this.f31833e = (TextView) view.findViewById(C4662R.id.hw_subscript_service_count_label);
            this.f31834f = (TextView) view.findViewById(C4662R.id.hw_subscript_toll_station_count_label);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.adapter.a$d */
    public static class d {
        /* JADX INFO: renamed from: a */
        public int m33854a(int i10) {
            if (i10 == 3 || i10 == 5) {
                return C4662R.drawable.nsdk_drawable_rg_hw_bg_green_bottom;
            }
            if (i10 != 1 && i10 != 6) {
                return C4662R.drawable.nsdk_drawable_rg_hw_bg_green_bottom;
            }
            return C4662R.drawable.nsdk_drawable_rg_hw_bg_blue_bottom;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.adapter.a$f */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo30244a(int i10, int i11, C5249e c5249e);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.adapter.a$g */
    public class g extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: a */
        ImageView f31869a;

        /* JADX INFO: renamed from: b */
        TextView f31870b;

        /* JADX INFO: renamed from: c */
        TextView f31871c;

        /* JADX INFO: renamed from: d */
        TextView f31872d;

        /* JADX INFO: renamed from: e */
        TextView f31873e;

        public g(C6729a c6729a, View view) {
            super(view);
            this.f31869a = (ImageView) view.findViewById(C4662R.id.bnav_extreme_weather_icon);
            this.f31870b = (TextView) view.findViewById(C4662R.id.bnav_extreme_weather_route_event_tv);
            this.f31871c = (TextView) view.findViewById(C4662R.id.bnav_extreme_weather_route_name);
            this.f31872d = (TextView) view.findViewById(C4662R.id.bnav_extreme_weather_distance);
            this.f31873e = (TextView) view.findViewById(C4662R.id.bnav_extreme_weather_temp);
        }

        /* JADX INFO: renamed from: a */
        public void m33873a(C4907m c4907m) {
            String str;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHwSubscribeAdapter", "WeatherViewHolder update: " + c4907m);
            }
            if (c4907m != null) {
                c4907m.m22384a(C6949t.m36781t().m36788a());
            }
            if (c4907m == null || c4907m.m22385b() <= 0 || c4907m.f23380e == null) {
                this.itemView.setVisibility(8);
                return;
            }
            this.itemView.setVisibility(0);
            C4907m.d dVar = c4907m.f23381f;
            if (dVar == null || TextUtils.isEmpty(dVar.f23402c)) {
                this.f31869a.setVisibility(8);
            } else {
                this.f31869a.setVisibility(0);
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGHwSubscribeAdapter", "WeatherViewHolder update displayImage: " + c4907m.f23381f);
                }
                C5307e.m25289a(this.f31869a, c4907m, C4547a.getInstance().m20135a());
            }
            if (TextUtils.isEmpty(c4907m.f23380e.f23396d) || TextUtils.isEmpty(c4907m.f23380e.f23397e)) {
                boolean zIsEmpty = TextUtils.isEmpty(c4907m.f23380e.f23396d);
                C4907m.c cVar = c4907m.f23380e;
                if (zIsEmpty) {
                    str = !TextUtils.isEmpty(cVar.f23397e) ? c4907m.f23380e.f23397e : null;
                } else {
                    str = cVar.f23396d;
                }
            } else {
                str = c4907m.f23380e.f23396d + "    " + c4907m.f23380e.f23397e;
            }
            if (this.f31870b != null && !TextUtils.isEmpty(str)) {
                this.f31870b.setText(str);
            }
            TextView textView = this.f31871c;
            if (textView != null) {
                textView.setText(c4907m.f23380e.f23394b);
            }
            if (this.f31872d != null) {
                String str2 = "km".equals(c4907m.m22388d()) ? "公里" : "米";
                this.f31872d.setText(c4907m.m22387c() + str2);
            }
            TextView textView2 = this.f31873e;
            if (textView2 != null) {
                textView2.setText(c4907m.f23381f.f23401b);
            }
        }
    }

    public C6729a(Context context, View view, d dVar) {
        super(context);
        this.f31814b = new ArrayList();
        this.f31815c = new ArrayList();
        this.f31816d = new ArrayList();
        this.f31821i = view;
        if (dVar == null) {
            this.f31822j = new d();
        } else {
            this.f31822j = dVar;
        }
        this.f31817e = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_8dp);
        this.f31818f = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_21dp);
    }

    /* JADX INFO: renamed from: b */
    private void m33847b() {
        this.f31815c.clear();
        int i10 = 0;
        int i11 = 0;
        while (i10 < this.f31814b.size()) {
            C5249e c5249e = this.f31814b.get(i10);
            while (i11 < this.f31816d.size()) {
                C4907m c4907m = this.f31816d.get(i11);
                if (c4907m.m22383a() >= c5249e.m24847a()) {
                    break;
                }
                this.f31815c.add(c4907m);
                i11++;
            }
            this.f31815c.add(c5249e);
            i10++;
        }
        while (i10 < this.f31814b.size()) {
            this.f31815c.add(this.f31814b.get(i10));
            i10++;
        }
        while (i11 < this.f31816d.size()) {
            this.f31815c.add(this.f31816d.get(i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m33851a(List<C5249e> list, List<C4907m> list2) {
        this.f31814b.clear();
        this.f31816d.clear();
        if (list != null && !list.isEmpty()) {
            this.f31814b.addAll(list);
        }
        if (list2 != null && !list2.isEmpty()) {
            this.f31816d.addAll(list2);
        }
        if (this.f31816d.isEmpty()) {
            this.f31815c.clear();
            this.f31815c.addAll(this.f31814b);
        } else if (this.f31814b.isEmpty()) {
            this.f31815c.clear();
            this.f31815c.addAll(this.f31816d);
        } else {
            m33847b();
        }
        notifyDataSetChanged();
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.PtrrvBaseAdapter, androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        int size = this.f31815c.size();
        return !this.f31816d.isEmpty() ? size + 2 : size + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemViewType(int i10) {
        if (i10 == 0) {
            return 0;
        }
        int i11 = i10 - 1;
        if (i11 == this.f31815c.size()) {
            return 3;
        }
        return this.f31815c.get(i11) instanceof C5249e ? 1 : 2;
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.PtrrvBaseAdapter, androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public void onBindViewHolder(RecyclerView.AbstractC1122d0 abstractC1122d0, int i10) {
        int iM37804d;
        String str;
        String str2;
        String str3;
        String str4;
        C5246b c5246b;
        String str5;
        super.onBindViewHolder(abstractC1122d0, i10);
        if (C6784b.m34169g0().m34235l().m37233a() == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHwSubscribeAdapter", "onBindViewHolder-> getServiceAreaModel == null,return!");
                return;
            }
            return;
        }
        int itemViewType = getItemViewType(i10);
        if (itemViewType == 0) {
            c cVar = (c) abstractC1122d0;
            int iM36439i = C6929b0.m36405D().m36439i();
            if (C6784b.m34169g0().m34181K()) {
                str5 = iM36439i / 1000 >= 1 ? "km" : "m";
            } else {
                str5 = iM36439i / 1000 >= 1 ? "公里" : "米";
            }
            cVar.f31829a.setText(m33845a(iM36439i));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C6784b.m34169g0().m34181K() ? "总公里" : "全程剩余");
            sb2.append("(");
            sb2.append(str5);
            sb2.append(")");
            cVar.f31832d.setText(sb2.toString());
            cVar.f31834f.setText(C6784b.m34169g0().m34181K() ? "收费站(个)" : "前方收费站(个)");
            cVar.f31830b.setText(String.valueOf(C6784b.m34169g0().m34235l().m37233a().m26491k().m24993d()));
            cVar.f31831c.setText(String.valueOf(C6784b.m34169g0().m34235l().m37233a().m26491k().m24997f()));
            cVar.f31835g.setText(String.valueOf(C6784b.m34169g0().m34235l().m37233a().m26491k().m24986a()));
            InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k == null || !interfaceC4704lM21161k.mo20017m()) {
                cVar.f31836h.setVisibility(8);
                return;
            } else {
                cVar.f31836h.setVisibility(C6784b.m34169g0().m34181K() ? 0 : 8);
                return;
            }
        }
        if (itemViewType == 3) {
            ((b) abstractC1122d0).m33853a(this.f31819g, this.f31820h);
            return;
        }
        int i11 = i10 - 1;
        Object obj = this.f31815c.get(i11);
        if (!(obj instanceof C5249e)) {
            if (obj instanceof C4907m) {
                ((g) abstractC1122d0).m33873a((C4907m) obj);
                return;
            }
            return;
        }
        C5249e c5249e = (C5249e) obj;
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGHwSubscribeAdapter", "onBindViewHolder --> dataIndex = " + i11 + ", bean = " + c5249e);
        }
        e eVar = (e) abstractC1122d0;
        eVar.m33868a(c5249e.m24889s());
        if (c5249e.m24889s() == 3 || c5249e.m24889s() == 5) {
            eVar.m33870a(c5249e.m24870f());
        }
        c5249e.m24850a(C6784b.m34169g0().m34235l().m37233a().m26482d());
        int iM24883m = c5249e.m24883m();
        View view = eVar.itemView;
        if (iM24883m <= 0) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
            eVar.m33869a(c5249e);
            eVar.m33871b(c5249e);
            eVar.m33872c(c5249e);
        }
        eVar.f31843a.setOnClickListener(new a(m33843a(c5249e), i11, c5249e));
        if (m33852a() && c5249e.m24889s() == 4 && c5249e.m24892v() && (c5246b = (C5246b) c5249e.m24848a("parking_lot_info")) != null && c5246b.m24831a() > 0) {
            eVar.f31853k.setText("空车位: " + c5246b.m24831a());
            eVar.f31853k.setVisibility(0);
        } else {
            eVar.f31853k.setVisibility(8);
        }
        if (c5249e.m24889s() == 6 || c5249e.m24889s() == 7) {
            C4878b c4878b = (C4878b) c5249e.m24849a("charge_station_info", null);
            if (c4878b != null) {
                eVar.f31848f.setVisibility(8);
                eVar.f31847e.setVisibility(0);
                if (c5249e.m24889s() == 6) {
                    eVar.f31868z.setTextColor(Color.parseColor("#3883FA"));
                    eVar.f31838B.setTextColor(Color.parseColor("#3883FA"));
                    iM37804d = 0;
                } else {
                    eVar.f31868z.setTextColor(Color.parseColor("#00945B"));
                    eVar.f31838B.setTextColor(Color.parseColor("#00945B"));
                    iM37804d = C7080b.m37804d(C4662R.dimen.navi_dimens_2dp);
                }
                ViewGroup.LayoutParams layoutParams = eVar.f31847e.getLayoutParams();
                if (layoutParams instanceof RelativeLayout.LayoutParams) {
                    ((RelativeLayout.LayoutParams) layoutParams).topMargin = iM37804d;
                    eVar.f31847e.setLayoutParams(layoutParams);
                }
                if (c4878b.m22088e().m22123d() != 0 && c4878b.m22088e().m22131h() != 0) {
                    if (c4878b.m22088e().m22120c() <= 0) {
                        str3 = "快充 共" + c4878b.m22088e().m22123d() + "个";
                    } else {
                        str3 = "快充 " + c4878b.m22088e().m22120c() + WatchConstant.FAT_FS_ROOT + c4878b.m22088e().m22123d();
                    }
                    eVar.f31867y.setVisibility(0);
                    eVar.f31868z.setText(str3);
                    if (c4878b.m22088e().m22129g() <= 0) {
                        str4 = "慢充 共" + c4878b.m22088e().m22131h() + "个";
                    } else {
                        str4 = "慢充 " + c4878b.m22088e().m22129g() + WatchConstant.FAT_FS_ROOT + c4878b.m22088e().m22131h();
                    }
                    eVar.f31837A.setVisibility(0);
                    eVar.f31838B.setText(str4);
                } else if (c4878b.m22088e().m22123d() == 0 && c4878b.m22088e().m22131h() == 0) {
                    eVar.f31867y.setVisibility(8);
                    eVar.f31837A.setVisibility(8);
                } else {
                    eVar.f31867y.setVisibility(0);
                    eVar.f31837A.setVisibility(8);
                    if (c4878b.m22088e().m22123d() != 0) {
                        if (c4878b.m22088e().m22120c() <= 0) {
                            str2 = "快充 共" + c4878b.m22088e().m22123d() + "个";
                        } else {
                            str2 = "快充 " + c4878b.m22088e().m22120c() + WatchConstant.FAT_FS_ROOT + c4878b.m22088e().m22123d();
                        }
                        eVar.f31868z.setText(str2);
                    } else {
                        if (c4878b.m22088e().m22129g() <= 0) {
                            str = "慢充 共" + c4878b.m22088e().m22131h() + "个";
                        } else {
                            str = "慢充 " + c4878b.m22088e().m22129g() + WatchConstant.FAT_FS_ROOT + c4878b.m22088e().m22131h();
                        }
                        eVar.f31868z.setText(str);
                    }
                }
                if (!C6932d.m36467f().m36473b(c4878b.m22104r())) {
                    C6932d.m36467f().m36471a(c4878b.m22104r());
                    if (c5249e.m24855b() == 1) {
                        C7411b.m39083r().m39089b("3.17.1.4");
                    } else if (c5249e.m24855b() == 2) {
                        C7411b.m39083r().m39089b("3.17.1.6");
                    } else {
                        C7411b.m39083r().m39089b("3.17.1.2");
                    }
                }
            } else {
                eVar.itemView.setVisibility(8);
            }
            InterfaceC4704l interfaceC4704lM21161k2 = C4678c.m21147p().m21161k();
            if (interfaceC4704lM21161k2 != null && !interfaceC4704lM21161k2.mo20017m()) {
                if (c5249e.m24889s() == 6) {
                    eVar.itemView.setVisibility(8);
                } else {
                    eVar.f31847e.setVisibility(8);
                }
            }
        } else if (c5249e.m24889s() == 4) {
            eVar.f31847e.setVisibility(8);
            if (c5249e.m24876h() != null) {
                String strM22531a = c5249e.m24876h().m22531a();
                String strM22533b = c5249e.m24876h().m22533b();
                StringBuilder sb3 = new StringBuilder();
                if (!TextUtils.isEmpty(strM22531a)) {
                    sb3.append(c5249e.m24876h().m22531a());
                }
                if (sb3.length() != 0 && !TextUtils.isEmpty(strM22533b)) {
                    sb3.append(" ");
                }
                if (!TextUtils.isEmpty(strM22533b)) {
                    sb3.append(strM22533b);
                }
                if (sb3.toString().length() > 0) {
                    eVar.f31848f.setVisibility(0);
                    eVar.f31849g.setText(sb3.toString());
                } else {
                    eVar.f31848f.setVisibility(8);
                }
            } else {
                eVar.f31848f.setVisibility(8);
            }
        } else {
            eVar.f31847e.setVisibility(8);
            eVar.f31848f.setVisibility(8);
        }
        if (eVar.f31848f.getVisibility() == 8 && eVar.f31853k.getVisibility() == 8) {
            eVar.f31839C.setVisibility(8);
        } else {
            eVar.f31839C.setVisibility(0);
        }
    }

    @Override // com.baidu.navisdk.p159ui.widget.ptrrecyclerview.PtrrvBaseAdapter, androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public RecyclerView.AbstractC1122d0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        RecyclerView.C1135q c1135q = new RecyclerView.C1135q(-1, -2);
        if (i10 == 0) {
            View viewM37781a = C7080b.m37781a(C6784b.m34169g0().m34226e(), C4662R.layout.nsdk_layout_hw_subscript_list_head);
            c1135q.setMargins(0, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_10dp), 0, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_20dp));
            viewM37781a.setLayoutParams(c1135q);
            return new c(this, viewM37781a);
        }
        if (i10 == 1) {
            View viewM37781a2 = C7080b.m37781a(C6784b.m34169g0().m34226e(), C4662R.layout.nsdk_layout_hw_subscript_list_item);
            int i11 = this.f31818f;
            c1135q.setMargins(i11, this.f31817e, i11, 0);
            viewM37781a2.setLayoutParams(c1135q);
            return new e(viewM37781a2);
        }
        if (i10 == 2) {
            View viewM37781a3 = C7080b.m37781a(C6784b.m34169g0().m34226e(), C4662R.layout.nsdk_layout_rg_extreme_weather_list_item);
            int i12 = this.f31818f;
            c1135q.setMargins(i12, this.f31817e, i12, 0);
            viewM37781a3.setLayoutParams(c1135q);
            return new g(this, viewM37781a3);
        }
        if (i10 != 3) {
            return null;
        }
        View viewM37781a4 = C7080b.m37781a(C6784b.m34169g0().m34226e(), C4662R.layout.nsdk_layout_rg_extreme_weather_update_time_item);
        int i13 = this.f31818f;
        c1135q.setMargins(i13, 0, i13, 0);
        viewM37781a4.setLayoutParams(c1135q);
        return new b(this, viewM37781a4);
    }

    /* JADX INFO: renamed from: a */
    public void m33850a(String str, String str2) {
        this.f31819g = str;
        this.f31820h = str2;
    }

    /* JADX INFO: renamed from: a */
    private int m33843a(C5249e c5249e) {
        if (c5249e != null && !this.f31814b.isEmpty()) {
            for (int i10 = 0; i10 < this.f31814b.size(); i10++) {
                C5249e c5249e2 = this.f31814b.get(i10);
                if (c5249e2 != null) {
                    String strM24878i = c5249e2.m24878i();
                    if (!TextUtils.isEmpty(strM24878i) && strM24878i.equals(c5249e.m24878i())) {
                        return i10;
                    }
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public boolean m33852a() {
        boolean z10 = C5369b.m25766i().mo21373f() && C5369b.m25766i().mo21367a() == 0;
        boolean zM21675b = EnumC4802b.FUNC_SERVICE_AREA_EMPTY_PARKING_SPACE_INFO.m21675b();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHwSubscribeAdapter", "isShowEmptyParkingSpaceInfoScene--> isCar-->" + z10 + ", FUNC_SERVICE_AREA_EMPTY_PARKING_SPACE_INFO is -->" + zM21675b);
        }
        return z10 && zM21675b;
    }

    /* JADX INFO: renamed from: a */
    private String m33845a(int i10) {
        StringBuilder sb2 = new StringBuilder();
        C7283p0.m38212a(i10, sb2);
        if (sb2.length() > 1 && sb2.charAt(sb2.length() - 1) == '0' && sb2.charAt(sb2.length() - 2) == '.') {
            return sb2.substring(0, sb2.length() - 2);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m33849a(f fVar) {
        this.f31813a = fVar;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.adapter.a$e */
    public class e extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: A */
        private final LinearLayout f31837A;

        /* JADX INFO: renamed from: B */
        private final TextView f31838B;

        /* JADX INFO: renamed from: C */
        private final View f31839C;

        /* JADX INFO: renamed from: D */
        private int f31840D;

        /* JADX INFO: renamed from: E */
        private boolean f31841E;

        /* JADX INFO: renamed from: a */
        public View f31843a;

        /* JADX INFO: renamed from: b */
        private final View f31844b;

        /* JADX INFO: renamed from: c */
        private final View f31845c;

        /* JADX INFO: renamed from: d */
        private final View f31846d;

        /* JADX INFO: renamed from: e */
        private final View f31847e;

        /* JADX INFO: renamed from: f */
        private final View f31848f;

        /* JADX INFO: renamed from: g */
        private final TextView f31849g;

        /* JADX INFO: renamed from: h */
        private final TextView f31850h;

        /* JADX INFO: renamed from: i */
        private final TextView f31851i;

        /* JADX INFO: renamed from: j */
        private final TextView f31852j;

        /* JADX INFO: renamed from: k */
        private final TextView f31853k;

        /* JADX INFO: renamed from: l */
        private ImageView f31854l;

        /* JADX INFO: renamed from: m */
        private ImageView f31855m;

        /* JADX INFO: renamed from: n */
        private ImageView f31856n;

        /* JADX INFO: renamed from: o */
        private ImageView f31857o;

        /* JADX INFO: renamed from: p */
        private ImageView f31858p;

        /* JADX INFO: renamed from: q */
        private ImageView f31859q;

        /* JADX INFO: renamed from: r */
        private ImageView f31860r;

        /* JADX INFO: renamed from: s */
        private ImageView f31861s;

        /* JADX INFO: renamed from: t */
        private final ImageView f31862t;

        /* JADX INFO: renamed from: u */
        private ImageView f31863u;

        /* JADX INFO: renamed from: v */
        private final ImageView f31864v;

        /* JADX INFO: renamed from: w */
        private final TextView f31865w;

        /* JADX INFO: renamed from: x */
        private final List<ImageView> f31866x;

        /* JADX INFO: renamed from: y */
        private final LinearLayout f31867y;

        /* JADX INFO: renamed from: z */
        private final TextView f31868z;

        public e(View view) {
            super(view);
            this.f31841E = false;
            m33859a(view);
            ArrayList arrayList = new ArrayList();
            this.f31866x = arrayList;
            arrayList.add(this.f31854l);
            arrayList.add(this.f31855m);
            arrayList.add(this.f31858p);
            arrayList.add(this.f31856n);
            arrayList.add(this.f31857o);
            arrayList.add(this.f31859q);
            arrayList.add(this.f31860r);
            arrayList.add(this.f31861s);
            arrayList.add(this.f31863u);
            this.f31844b = view.findViewById(C4662R.id.hw_service_icon_layout);
            this.f31845c = view.findViewById(C4662R.id.hw_service_exit_layout);
            this.f31846d = view.findViewById(C4662R.id.hw_service_name_and_dist_layout);
            this.f31848f = view.findViewById(C4662R.id.hw_service_gas_layout);
            this.f31849g = (TextView) view.findViewById(C4662R.id.hw_service_gas_text);
            this.f31847e = view.findViewById(C4662R.id.hw_service_charge_layout);
            this.f31843a = view.findViewById(C4662R.id.service_subscribe_layout);
            this.f31864v = (ImageView) view.findViewById(C4662R.id.hw_service_script_icon);
            this.f31865w = (TextView) view.findViewById(C4662R.id.hw_service_script_text);
            this.f31850h = (TextView) view.findViewById(C4662R.id.hw_service_name);
            this.f31851i = (TextView) view.findViewById(C4662R.id.hw_service_distance);
            this.f31852j = (TextView) view.findViewById(C4662R.id.bnavi_rg_hw_service_panel_exit_code);
            this.f31862t = (ImageView) view.findViewById(C4662R.id.hw_item_icon_toll_station);
            this.f31867y = (LinearLayout) view.findViewById(C4662R.id.hw_item_charge_1);
            this.f31868z = (TextView) view.findViewById(C4662R.id.hw_item_charge_count_1);
            this.f31837A = (LinearLayout) view.findViewById(C4662R.id.hw_item_charge_2);
            this.f31838B = (TextView) view.findViewById(C4662R.id.hw_item_charge_count_2);
            this.f31839C = view.findViewById(C4662R.id.constraintLayout);
            this.f31853k = (TextView) view.findViewById(C4662R.id.hw_empty_parking_space_info);
        }

        /* JADX INFO: renamed from: a */
        private void m33859a(View view) {
            this.f31854l = (ImageView) view.findViewById(C4662R.id.hw_item_icon_park);
            this.f31855m = (ImageView) view.findViewById(C4662R.id.hw_item_icon_petrol_station);
            this.f31856n = (ImageView) view.findViewById(C4662R.id.hw_item_icon_diningroom);
            this.f31857o = (ImageView) view.findViewById(C4662R.id.hw_item_icon_wc);
            this.f31858p = (ImageView) view.findViewById(C4662R.id.hw_item_icon_charging_station);
            this.f31859q = (ImageView) view.findViewById(C4662R.id.hw_item_icon_shop);
            this.f31860r = (ImageView) view.findViewById(C4662R.id.hw_item_icon_garage);
            this.f31861s = (ImageView) view.findViewById(C4662R.id.hw_item_icon_recreation);
            this.f31863u = (ImageView) view.findViewById(C4662R.id.hw_item_icon_gas);
            this.f31854l.setTag(8);
            this.f31855m.setTag(1);
            this.f31856n.setTag(32);
            this.f31857o.setTag(64);
            this.f31858p.setTag(2);
            this.f31859q.setTag(128);
            this.f31860r.setTag(16);
            this.f31861s.setTag(256);
            this.f31863u.setTag(4);
        }

        /* JADX INFO: renamed from: b */
        public void m33871b(C5249e c5249e) {
            if (c5249e.m24891u() && C6729a.this.m33852a() && c5249e.m24889s() == 4) {
                this.f31864v.setVisibility(8);
                this.f31865w.setVisibility(8);
                return;
            }
            this.f31864v.setVisibility(0);
            this.f31865w.setVisibility(0);
            if (c5249e.m24855b() == 1) {
                this.f31864v.setImageDrawable(C7080b.m37806f(C4662R.drawable.bnav_drawable_hw_add_via_point));
                this.f31865w.setText("途经点");
            } else if (c5249e.m24855b() == 2) {
                this.f31864v.setImageDrawable(C7080b.m37806f(C4662R.drawable.bnav_drawable_hw_go_here));
                this.f31865w.setText("到这去");
            } else {
                boolean zM24893w = c5249e.m24893w();
                this.f31864v.setImageDrawable(C7080b.m37806f(C4662R.drawable.bnav_hw_subscript_selector));
                this.f31864v.setEnabled(!zM24893w);
                this.f31865w.setText(zM24893w ? "取消提醒" : "到达提醒");
            }
        }

        /* JADX INFO: renamed from: c */
        public void m33872c(C5249e c5249e) {
            C4878b c4878b;
            String strM24880j = c5249e.m24880j();
            String str = c5249e.m24885o() + c5249e.m24884n();
            int iM24889s = c5249e.m24889s();
            if (c5249e.m24889s() == 6 && (c4878b = (C4878b) c5249e.m24849a("charge_station_info", null)) != null) {
                strM24880j = c4878b.m22098l();
            }
            if (this.f31846d == null || this.f31850h == null || this.f31851i == null) {
                return;
            }
            int iM33855a = m33855a();
            if (iM33855a <= 0) {
                iM33855a = this.f31846d.getMeasuredWidth();
            }
            int iM37843a = (((iM33855a - C7089k.m37843a(this.f31851i, "99.9公里")) - JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_service_subscribe_list_item_dist_margin_left)) - JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_service_subscribe_list_item_service_name_margin_left)) - JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_3dp);
            this.f31841E = false;
            boolean z10 = iM24889s == 3 || iM24889s == 5;
            String strM33857a = m33857a(iM37843a, strM24880j, z10);
            if (this.f31841E && !z10 && strM33857a.length() > 2) {
                strM33857a = strM33857a.substring(0, strM33857a.length() - 1).concat("..");
            }
            if (!this.f31850h.getText().toString().equals(strM33857a)) {
                this.f31850h.setText(strM33857a);
            }
            this.f31851i.setText(str);
        }

        /* JADX INFO: renamed from: a */
        private String m33857a(int i10, String str, boolean z10) {
            if (!C7283p0.m38228d(str)) {
                str = str.trim();
                if (!C7089k.m37847a(this.f31850h, i10, str)) {
                    String strM33858a = m33858a(str, z10);
                    this.f31841E = true;
                    return m33857a(i10, strM33858a, z10);
                }
            }
            return str;
        }

        /* JADX INFO: renamed from: a */
        private String m33858a(String str, boolean z10) {
            if (z10 && str.contains(" ")) {
                return str.substring(0, str.lastIndexOf(" "));
            }
            return str.substring(0, str.length() - 1);
        }

        /* JADX INFO: renamed from: a */
        private int m33855a() {
            int iM37569b;
            if (C6828x.m34987a().m35163G0()) {
                iM37569b = C6378a.f29433a.m31101e();
            } else {
                iM37569b = C7049a.f34325a.m37569b();
            }
            if (this.f31840D <= 0) {
                if (C6729a.this.f31821i != null && this.itemView != null && this.f31843a != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) C6729a.this.f31821i.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.itemView.getLayoutParams();
                    this.f31840D = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin + this.itemView.getPaddingLeft() + this.itemView.getPaddingRight() + this.f31843a.getPaddingLeft() + this.f31843a.getPaddingRight() + C7089k.m37843a(this.f31865w, "到达提醒") + JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_service_subscribe_list_item_service_name_margin_left);
                } else {
                    EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                    if (!enumC7268i.m38120d()) {
                        return 0;
                    }
                    enumC7268i.m38122e("RGHwSubscribeAdapter", "getMeasureWidth-> return ! mContentView=" + C6729a.this.f31821i + ", itemView=" + this.itemView + ", mServiceSubscriptLayout=" + this.f31843a);
                    return 0;
                }
            }
            return iM37569b - this.f31840D;
        }

        /* JADX INFO: renamed from: a */
        public void m33868a(int i10) {
            if (i10 == 3 || i10 == 5) {
                this.f31862t.setVisibility(8);
                this.f31844b.setVisibility(4);
                this.f31845c.setVisibility(0);
                this.itemView.setBackgroundResource(C6729a.this.f31822j.m33854a(i10));
                return;
            }
            if (i10 == 1) {
                this.f31845c.setVisibility(8);
                this.f31844b.setVisibility(4);
                this.f31862t.setVisibility(0);
                this.itemView.setBackgroundResource(C6729a.this.f31822j.m33854a(i10));
                return;
            }
            View view = this.f31845c;
            if (i10 == 6) {
                view.setVisibility(8);
                this.f31844b.setVisibility(8);
                this.f31862t.setVisibility(8);
                this.itemView.setBackgroundResource(C6729a.this.f31822j.m33854a(i10));
                return;
            }
            view.setVisibility(8);
            this.f31862t.setVisibility(8);
            this.f31844b.setVisibility(0);
            this.itemView.setBackgroundResource(C6729a.this.f31822j.m33854a(i10));
        }

        /* JADX INFO: renamed from: a */
        public void m33870a(String str) {
            boolean zM38228d = C7283p0.m38228d(str);
            TextView textView = this.f31852j;
            if (!zM38228d) {
                textView.setText(str);
                this.f31852j.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m33869a(C5249e c5249e) {
            C6885j.m35716a(new ArrayList(c5249e.m24887q()), this.f31866x, C6784b.m34169g0().m34181K() ? C6885j.f32890b : C6885j.f32889a);
        }
    }
}
