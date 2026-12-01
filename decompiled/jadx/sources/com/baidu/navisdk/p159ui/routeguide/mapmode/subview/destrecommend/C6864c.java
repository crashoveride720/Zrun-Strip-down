package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.destrecommend;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.adapter.IBNRouteResultManager;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.umeng.ccg.C11902a;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.bouncycastle.i18n.MessageBundle;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.destrecommend.c */
/* JADX INFO: loaded from: classes3.dex */
public class C6864c {

    /* JADX INFO: renamed from: a */
    String f32758a;

    /* JADX INFO: renamed from: b */
    String f32759b;

    /* JADX INFO: renamed from: c */
    List<b> f32760c;

    /* JADX INFO: renamed from: d */
    int f32761d;

    /* JADX INFO: renamed from: e */
    a f32762e;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.destrecommend.c$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        int f32763a;

        /* JADX INFO: renamed from: b */
        String f32764b;

        /* JADX INFO: renamed from: c */
        String f32765c;

        /* JADX INFO: renamed from: d */
        C7505c f32766d;

        /* JADX INFO: renamed from: e */
        String f32767e;

        /* JADX INFO: renamed from: f */
        String f32768f;

        /* JADX INFO: renamed from: g */
        int f32769g;

        /* JADX INFO: renamed from: h */
        int f32770h;

        public String toString() {
            return "Poi{id=" + this.f32763a + ", uid='" + this.f32764b + "', bubbleTag='" + this.f32765c + "', point=" + this.f32766d + ", name='" + this.f32767e + "', tag='" + this.f32768f + "', patternId=" + this.f32769g + ", calcType=" + this.f32770h + '}';
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.destrecommend.c$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        String f32771a;

        /* JADX INFO: renamed from: b */
        String f32772b;

        /* JADX INFO: renamed from: c */
        int f32773c;

        /* JADX INFO: renamed from: d */
        List<a> f32774d;

        public String toString() {
            return "Tab{title='" + this.f32771a + "', iconUrl='" + this.f32772b + "', calcType=" + this.f32773c + ", poiList=" + this.f32774d + '}';
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0092  */
    /* JADX WARN: Code duplicated, block: B:13:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:15:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:18:0x00dd A[LOOP:1: B:16:0x00d7->B:18:0x00dd, LOOP_END] */
    /* JADX INFO: renamed from: a */
    public static C6864c m35584a(Bundle bundle, boolean z10) {
        ArrayList<Bundle> parcelableArrayList;
        b bVar;
        ArrayList<Bundle> parcelableArrayList2;
        C6864c c6864c = new C6864c();
        c6864c.f32759b = bundle.getString(MessageBundle.TITLE_ENTRY);
        c6864c.f32761d = bundle.getInt(C11902a.f67825j);
        bundle.getString("voice");
        if (c6864c.f32761d == 0) {
            c6864c.f32758a = bundle.getString(MapItem.KEY_CLICK_TAG);
            parcelableArrayList = bundle.getParcelableArrayList("tabs");
            if (parcelableArrayList != null) {
                c6864c.f32760c = new ArrayList();
                for (Bundle bundle2 : parcelableArrayList) {
                    bVar = new b();
                    bVar.f32771a = bundle2.getString(MessageBundle.TITLE_ENTRY);
                    bVar.f32772b = bundle2.getString("icon_url");
                    bVar.f32773c = bundle2.getInt("calc_type");
                    parcelableArrayList2 = bundle2.getParcelableArrayList("poi_list");
                    if (parcelableArrayList2 != null) {
                        bVar.f32774d = new ArrayList();
                        for (Bundle bundle3 : parcelableArrayList2) {
                            a aVar = new a();
                            aVar.f32766d = new C7505c(bundle3.getInt("view_x"), bundle3.getInt("view_y"));
                            aVar.f32770h = bVar.f32773c;
                            aVar.f32769g = bundle3.getInt("pattern_id");
                            aVar.f32764b = bundle3.getString("uid");
                            aVar.f32765c = bundle3.getString("bubble_tag");
                            aVar.f32768f = bundle3.getString(MapItem.KEY_CLICK_TAG);
                            aVar.f32763a = Math.abs(new Random().nextInt());
                            aVar.f32767e = bundle3.getString("name");
                            bVar.f32774d.add(aVar);
                        }
                    }
                    if (TextUtils.equals(bVar.f32771a, IBNRouteResultManager.NearbySearchKeyword.Park) || z10) {
                        c6864c.f32760c.add(bVar);
                    } else {
                        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                        if (enumC7268i.m38120d()) {
                            enumC7268i.m38122e("DestRecommend", "isCanShowDestPark false Park switch off");
                        }
                    }
                }
            }
        } else {
            RoutePlanNode routePlanNodeM22508g = ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22508g();
            if (routePlanNodeM22508g != null) {
                a aVar2 = new a();
                c6864c.f32762e = aVar2;
                aVar2.f32769g = 0;
                aVar2.f32763a = new Random().nextInt();
                GeoPoint geoPoint = routePlanNodeM22508g.getGeoPoint();
                Bundle bundleM38262c = C7286r.m38262c(geoPoint.getLongitudeE6(), geoPoint.getLatitudeE6());
                c6864c.f32762e.f32766d = new C7505c(bundleM38262c.getInt("MCx"), bundleM38262c.getInt("MCy"));
                c6864c.f32762e.f32764b = routePlanNodeM22508g.getUID();
                c6864c.f32762e.f32767e = routePlanNodeM22508g.getName();
                c6864c.f32762e.f32770h = 0;
                c6864c.f32758a = bundle.getString(MapItem.KEY_CLICK_TAG);
                parcelableArrayList = bundle.getParcelableArrayList("tabs");
                if (parcelableArrayList != null) {
                    c6864c.f32760c = new ArrayList();
                    while (r12.hasNext()) {
                        bVar = new b();
                        bVar.f32771a = bundle2.getString(MessageBundle.TITLE_ENTRY);
                        bVar.f32772b = bundle2.getString("icon_url");
                        bVar.f32773c = bundle2.getInt("calc_type");
                        parcelableArrayList2 = bundle2.getParcelableArrayList("poi_list");
                        if (parcelableArrayList2 != null) {
                            bVar.f32774d = new ArrayList();
                            while (r3.hasNext()) {
                                a aVar3 = new a();
                                aVar3.f32766d = new C7505c(bundle3.getInt("view_x"), bundle3.getInt("view_y"));
                                aVar3.f32770h = bVar.f32773c;
                                aVar3.f32769g = bundle3.getInt("pattern_id");
                                aVar3.f32764b = bundle3.getString("uid");
                                aVar3.f32765c = bundle3.getString("bubble_tag");
                                aVar3.f32768f = bundle3.getString(MapItem.KEY_CLICK_TAG);
                                aVar3.f32763a = Math.abs(new Random().nextInt());
                                aVar3.f32767e = bundle3.getString("name");
                                bVar.f32774d.add(aVar3);
                            }
                        }
                        if (TextUtils.equals(bVar.f32771a, IBNRouteResultManager.NearbySearchKeyword.Park)) {
                        }
                        c6864c.f32760c.add(bVar);
                    }
                }
            }
        }
        return c6864c;
    }

    public String toString() {
        return "DestRecommendModel{tag='" + this.f32758a + "', title='" + this.f32759b + "', tabList=" + this.f32760c + ", scene=" + this.f32761d + ", mainPoi=" + this.f32762e + '}';
    }

    /* JADX INFO: renamed from: a */
    public boolean m35585a() {
        if (TextUtils.isEmpty(this.f32759b)) {
            return false;
        }
        if (this.f32761d != 0) {
            return this.f32762e != null;
        }
        List<b> list = this.f32760c;
        return (list == null || list.size() == 0) ? false : true;
    }
}
