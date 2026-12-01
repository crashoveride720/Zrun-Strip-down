package com.baidu.navisdk.yellowtipdata.model.data;

import com.baidu.entity.p068pb.end_button_info;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.data.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C7493b {

    /* JADX INFO: renamed from: f */
    public static final a f35947f = new a(null);

    /* JADX INFO: renamed from: a */
    private final String f35948a;

    /* JADX INFO: renamed from: b */
    private final C7505c f35949b;

    /* JADX INFO: renamed from: c */
    private final String f35950c;

    /* JADX INFO: renamed from: d */
    private final String f35951d;

    /* JADX INFO: renamed from: e */
    private final int f35952e;

    private C7493b(String str, String str2, C7505c c7505c, String str3, String str4, int i10, int i11, int i12) {
        this.f35948a = str2;
        this.f35949b = c7505c;
        this.f35950c = str3;
        this.f35951d = str4;
        this.f35952e = i10;
    }

    /* JADX INFO: renamed from: a */
    public final int m39620a() {
        return this.f35952e;
    }

    /* JADX INFO: renamed from: b */
    public final String m39621b() {
        return this.f35951d;
    }

    /* JADX INFO: renamed from: c */
    public final String m39622c() {
        return this.f35948a;
    }

    /* JADX INFO: renamed from: d */
    public final C7505c m39623d() {
        return this.f35949b;
    }

    /* JADX INFO: renamed from: e */
    public final String m39624e() {
        return this.f35950c;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.data.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final RoutePlanNode m39625a(C7493b c7493b) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("EndBtnInfo", "convertEndInfoToNode --> endButtonInfo = " + c7493b);
            }
            if (c7493b == null) {
                return null;
            }
            try {
                RoutePlanNode routePlanNode = new RoutePlanNode();
                routePlanNode.setDistrictID(c7493b.m39620a());
                routePlanNode.setCityName(c7493b.m39621b());
                routePlanNode.setUID(c7493b.m39624e());
                routePlanNode.setName(c7493b.m39622c());
                if (c7493b.m39623d().m39803e()) {
                    routePlanNode.setFrom(2);
                    routePlanNode.setNodeType(2);
                } else {
                    GeoPoint geoPointM38257a = C7286r.m38257a(c7493b.m39623d());
                    geoPointM38257a.getClass();
                    routePlanNode.setGeoPoint(geoPointM38257a);
                    routePlanNode.setFrom(1);
                    routePlanNode.setNodeType(1);
                    routePlanNode.isUserPokingPoint = true;
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("EndBtnInfo", "convertEndInfoToNode --> routePlanNode = " + routePlanNode);
                }
                return routePlanNode;
            } catch (Exception e10) {
                if (!LogUtil.LOGGABLE) {
                    return null;
                }
                LogUtil.m37974e("EndBtnInfo", "convertEndInfoToNode --> e = " + e10);
                return null;
            }
        }

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final C7493b m39626a(end_button_info end_button_infoVar) {
            if (end_button_infoVar == null) {
                return null;
            }
            try {
                String string = end_button_infoVar.getBtnTitle().toString("GBK");
                string.getClass();
                String string2 = end_button_infoVar.getEndInput().toString("GBK");
                string2.getClass();
                C7505c c7505c = new C7505c(end_button_infoVar.getShowPoint().getX(), end_button_infoVar.getShowPoint().getY());
                String string3 = end_button_infoVar.getUid().toString("GBK");
                string3.getClass();
                String string4 = end_button_infoVar.getCname().toString("GBK");
                string4.getClass();
                return new C7493b(string, string2, c7505c, string3, string4, end_button_infoVar.getCityid(), end_button_infoVar.getBorderColor(), end_button_infoVar.getBackgroundColor(), null);
            } catch (Exception e10) {
                EnumC7268i enumC7268i = EnumC7268i.ROUTE_RESULT;
                if (!enumC7268i.m38120d()) {
                    return null;
                }
                enumC7268i.m38108a("parse end button info error!", e10);
                return null;
            }
        }
    }

    public /* synthetic */ C7493b(String str, String str2, C7505c c7505c, String str3, String str4, int i10, int i11, int i12, C15509j c15509j) {
        this(str, str2, c7505c, str3, str4, i10, i11, i12);
    }
}
