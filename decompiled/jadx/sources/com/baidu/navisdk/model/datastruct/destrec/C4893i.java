package com.baidu.navisdk.model.datastruct.destrec;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.entity.pb.RecPoiInfo;
import com.baidu.entity.pb.StreetView;
import com.baidu.navisdk.model.datastruct.C4873b;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.destrec.i */
/* JADX INFO: loaded from: classes2.dex */
public class C4893i {

    /* JADX INFO: renamed from: K */
    private static final int f23262K = ScreenUtil.getInstance().dip2px(74);

    /* JADX INFO: renamed from: L */
    private static final int f23263L = ScreenUtil.getInstance().dip2px(17);

    /* JADX INFO: renamed from: M */
    private static final int f23264M = ScreenUtil.getInstance().dip2px(23);

    /* JADX INFO: renamed from: N */
    private static final int f23265N = ScreenUtil.getInstance().dip2px(6);

    /* JADX INFO: renamed from: O */
    private static final int f23266O = ScreenUtil.getInstance().dip2px(18);

    /* JADX INFO: renamed from: P */
    private static final int f23267P = ScreenUtil.getInstance().dip2px(6);

    /* JADX INFO: renamed from: Q */
    private static final int f23268Q = ScreenUtil.getInstance().dip2px(16);

    /* JADX INFO: renamed from: C */
    private int f23271C;

    /* JADX INFO: renamed from: D */
    private int f23272D;

    /* JADX INFO: renamed from: E */
    private int f23273E;

    /* JADX INFO: renamed from: F */
    private boolean f23274F;

    /* JADX INFO: renamed from: G */
    private int f23275G;

    /* JADX INFO: renamed from: H */
    private int f23276H;

    /* JADX INFO: renamed from: I */
    private String f23277I;

    /* JADX INFO: renamed from: J */
    private int f23278J;

    /* JADX INFO: renamed from: a */
    private String f23279a;

    /* JADX INFO: renamed from: b */
    private String f23280b;

    /* JADX INFO: renamed from: c */
    private int f23281c;

    /* JADX INFO: renamed from: d */
    private int f23282d;

    /* JADX INFO: renamed from: e */
    private C7505c f23283e;

    /* JADX INFO: renamed from: f */
    private String f23284f;

    /* JADX INFO: renamed from: g */
    private String f23285g;

    /* JADX INFO: renamed from: h */
    private C4873b f23286h;

    /* JADX INFO: renamed from: k */
    private int f23289k;

    /* JADX INFO: renamed from: m */
    private C4898n f23291m;

    /* JADX INFO: renamed from: o */
    private int f23293o;

    /* JADX INFO: renamed from: p */
    private String f23294p;

    /* JADX INFO: renamed from: q */
    private int f23295q;

    /* JADX INFO: renamed from: r */
    private String f23296r;

    /* JADX INFO: renamed from: s */
    private String[] f23297s;

    /* JADX INFO: renamed from: t */
    private String[] f23298t;

    /* JADX INFO: renamed from: u */
    private String[] f23299u;

    /* JADX INFO: renamed from: v */
    private C4886b f23300v;

    /* JADX INFO: renamed from: w */
    private C4892h f23301w;

    /* JADX INFO: renamed from: i */
    private final List<String> f23287i = new ArrayList();

    /* JADX INFO: renamed from: j */
    private final List<C4897m> f23288j = new ArrayList();

    /* JADX INFO: renamed from: l */
    private final ArrayList<C4889e> f23290l = new ArrayList<>();

    /* JADX INFO: renamed from: n */
    private final List<String> f23292n = new ArrayList();

    /* JADX INFO: renamed from: x */
    private final List<C4885a> f23302x = new ArrayList();

    /* JADX INFO: renamed from: y */
    private final ArrayList<C4889e> f23303y = new ArrayList<>();

    /* JADX INFO: renamed from: z */
    private final ArrayList<C4889e> f23304z = new ArrayList<>();

    /* JADX INFO: renamed from: A */
    private final ArrayList<C4889e> f23269A = new ArrayList<>();

    /* JADX INFO: renamed from: B */
    final Map<String, Integer> f23270B = new HashMap();

    /* JADX INFO: renamed from: a */
    public static C4893i m22309a(RecPoiInfo recPoiInfo, int i10, int i11, int i12, String[] strArr) {
        if (recPoiInfo == null) {
            return null;
        }
        C4893i c4893i = new C4893i();
        c4893i.f23271C = i10;
        c4893i.f23272D = i11;
        c4893i.f23273E = i12;
        c4893i.f23280b = recPoiInfo.getUid().toStringUtf8();
        c4893i.f23281c = recPoiInfo.getPoiType();
        c4893i.f23279a = recPoiInfo.getName().toStringUtf8();
        c4893i.f23282d = recPoiInfo.getIconId();
        c4893i.f23283e = new C7505c(recPoiInfo.getPoint().getX(), recPoiInfo.getPoint().getY());
        c4893i.f23284f = recPoiInfo.getRichText().toStringUtf8();
        c4893i.f23285g = recPoiInfo.getButtonText().toStringUtf8();
        c4893i.f23289k = recPoiInfo.getHighlightTextType();
        c4893i.f23291m = c4893i.m22310a(recPoiInfo.getStreetView());
        c4893i.f23293o = recPoiInfo.getRelatPoiType();
        c4893i.f23295q = recPoiInfo.getPatternid();
        c4893i.f23294p = recPoiInfo.getBibleText().toStringUtf8();
        c4893i.f23300v = C4886b.m22233a(recPoiInfo.getParkingInfo());
        c4893i.f23301w = C4892h.f23255g.m22308a(recPoiInfo.getParkingSpace(), c4893i.f23280b);
        c4893i.f23278J = recPoiInfo.getDis2End();
        recPoiInfo.getRichText().toStringUtf8();
        c4893i.f23277I = recPoiInfo.getExtJson().toStringUtf8();
        if (recPoiInfo.getDestRouteMd5Count() > 0) {
            for (int i13 = 0; i13 < recPoiInfo.getDestRouteMd5Count(); i13++) {
                String stringUtf8 = recPoiInfo.getDestRouteMd5(i13).toStringUtf8();
                if (!TextUtils.isEmpty(stringUtf8)) {
                    c4893i.f23292n.add(stringUtf8);
                }
            }
        }
        c4893i.m22311a(strArr);
        for (int i14 = 0; i14 < recPoiInfo.getFirstParkingSpaceCount(); i14++) {
            C4885a c4885aM22232a = C4885a.f23207e.m22232a(recPoiInfo.getFirstParkingSpace(i14));
            if (c4885aM22232a != null) {
                c4893i.f23302x.add(c4885aM22232a);
            }
        }
        if (recPoiInfo.hasVisionContents()) {
            String stringUtf9 = recPoiInfo.getVisionContents().toStringUtf8();
            c4893i.f23296r = stringUtf9;
            String[] strArrSplit = stringUtf9.split("\\$", -1);
            c4893i.f23297s = strArrSplit;
            c4893i.f23299u = strArrSplit;
            c4893i.f23298t = strArrSplit;
        }
        if (recPoiInfo.getHighlightTextCount() > 0) {
            for (int i15 = 0; i15 < recPoiInfo.getHighlightTextCount(); i15++) {
                String stringUtf10 = recPoiInfo.getHighlightText(i15).toStringUtf8();
                if (!TextUtils.isEmpty(stringUtf10)) {
                    c4893i.f23287i.add(stringUtf10);
                    c4893i.f23288j.add(new C4897m(stringUtf10, recPoiInfo.getHighlightTextType()));
                }
            }
        }
        if (recPoiInfo.getDestItemsCount() > 0) {
            for (int i16 = 0; i16 < recPoiInfo.getDestItemsCount(); i16++) {
                C4889e c4889eM22288a = C4889e.f23243e.m22288a(recPoiInfo.getDestItems(i16));
                if (c4889eM22288a != null) {
                    c4893i.f23290l.add(c4889eM22288a);
                }
            }
        }
        if (recPoiInfo.getDestItems2Count() > 0) {
            for (int i17 = 0; i17 < recPoiInfo.getDestItems2Count(); i17++) {
                C4889e c4889eM22288a2 = C4889e.f23243e.m22288a(recPoiInfo.getDestItems2(i17));
                if (c4889eM22288a2 != null) {
                    c4893i.f23303y.add(c4889eM22288a2);
                }
            }
        }
        if (recPoiInfo.getDestItems3Count() > 0) {
            for (int i18 = 0; i18 < recPoiInfo.getDestItems3Count(); i18++) {
                C4889e c4889eM22288a3 = C4889e.f23243e.m22288a(recPoiInfo.getDestItems3(i18));
                if (c4889eM22288a3 != null) {
                    c4893i.f23304z.add(c4889eM22288a3);
                }
            }
        }
        if (recPoiInfo.getDestItems4Count() > 0) {
            for (int i19 = 0; i19 < recPoiInfo.getDestItems4Count(); i19++) {
                C4889e c4889eM22288a4 = C4889e.f23243e.m22288a(recPoiInfo.getDestItems4(i19));
                if (c4889eM22288a4 != null) {
                    c4893i.f23269A.add(c4889eM22288a4);
                }
            }
        }
        if (c4893i.f23295q > 0) {
            C4873b c4873b = new C4873b();
            c4893i.f23286h = c4873b;
            c4873b.m22038a(c4893i.m22329o());
            c4893i.f23286h.m22037a(c4893i.f23283e);
            c4893i.f23286h.m22040a(c4893i.f23297s);
            c4893i.f23286h.m22042b(c4893i.f23295q);
            c4893i.f23286h.m22039a(c4893i.f23292n);
            c4893i.f23286h.m22043b(c4893i.f23298t);
            c4893i.f23286h.m22044c(c4893i.f23299u);
        }
        c4893i.f23275G = c4893i.m22312p();
        return c4893i;
    }

    /* JADX INFO: renamed from: p */
    private int m22312p() {
        int i10 = (f23263L * 2) + f23264M;
        if (this.f23290l.size() > 0) {
            i10 += f23265N + f23266O;
        }
        if (!TextUtils.isEmpty(this.f23284f)) {
            i10 += f23267P + f23268Q;
        }
        return Math.max(i10, f23262K);
    }

    /* JADX INFO: renamed from: b */
    public int m22316b() {
        return this.f23278J;
    }

    /* JADX INFO: renamed from: c */
    public ArrayList<C4889e> m22317c() {
        return this.f23290l;
    }

    /* JADX INFO: renamed from: d */
    public ArrayList<C4889e> m22318d() {
        return this.f23303y;
    }

    /* JADX INFO: renamed from: e */
    public ArrayList<C4889e> m22319e() {
        return this.f23304z;
    }

    /* JADX INFO: renamed from: f */
    public ArrayList<C4889e> m22320f() {
        return this.f23269A;
    }

    /* JADX INFO: renamed from: g */
    public int m22321g() {
        return this.f23275G;
    }

    /* JADX INFO: renamed from: h */
    public List<String> m22322h() {
        return this.f23287i;
    }

    /* JADX INFO: renamed from: i */
    public int m22323i() {
        return this.f23289k;
    }

    /* JADX INFO: renamed from: j */
    public C4873b m22324j() {
        return this.f23286h;
    }

    /* JADX INFO: renamed from: k */
    public String m22325k() {
        return this.f23279a;
    }

    /* JADX INFO: renamed from: l */
    public C4892h m22326l() {
        return this.f23301w;
    }

    /* JADX INFO: renamed from: m */
    public int m22327m() {
        return this.f23281c;
    }

    /* JADX INFO: renamed from: n */
    public C7505c m22328n() {
        return this.f23283e;
    }

    /* JADX INFO: renamed from: o */
    public String m22329o() {
        return this.f23280b;
    }

    public String toString() {
        return "DestRecPoiData{name='" + this.f23279a + "', uid='" + this.f23280b + "', poiType=" + this.f23281c + ", iconId=" + this.f23282d + ", point=" + this.f23283e + ", describe='" + this.f23284f + "', buttonText='" + this.f23285g + "', mapGData=" + this.f23286h + ", highlightList=" + this.f23287i + ", highlightTextType=" + this.f23289k + ", elementDataList=" + this.f23290l + ", elementDataList2=" + this.f23303y + ", elementDataList3=" + this.f23304z + ", elementDataList4=" + this.f23269A + ", streetView=" + this.f23291m + ", routeMd5=" + this.f23292n + ", relatePoiType=" + this.f23293o + ", bibleText='" + this.f23294p + "', patternId=" + this.f23295q + ", orgVisionContents='" + this.f23296r + "', visionContents=" + Arrays.toString(this.f23297s) + ", curDestContents=" + Arrays.toString(this.f23298t) + ", notCurDestContents=" + Arrays.toString(this.f23299u) + ", destParkingInfoData=" + this.f23300v + ", parkingSpace=" + this.f23301w + ", firstParkingSpaceList=" + this.f23302x + ", tabPos=" + this.f23271C + ", multiPos=" + this.f23272D + ", poiPos=" + this.f23273E + ", selected=" + this.f23274F + ", height=" + this.f23275G + ", extraInfo=" + this.f23277I + ", poiPosition=" + this.f23276H + '}';
    }

    /* JADX INFO: renamed from: a */
    private C4898n m22310a(StreetView streetView) {
        C4898n c4898n = new C4898n();
        if (streetView != null) {
            c4898n.m22353b(streetView.getStreetViewUrl().toStringUtf8());
            c4898n.m22351a(streetView.getImageUrl().toStringUtf8());
            c4898n.m22348a(streetView.getImageType());
            c4898n.m22352b(streetView.getPatternid());
            Bundle bundleM38260b = C7286r.m38260b(streetView.getPoint().getX(), streetView.getPoint().getY());
            c4898n.m22350a(new C7505c(bundleM38260b.getInt("MCx"), bundleM38260b.getInt("MCy")));
            c4898n.m22349a(streetView.getPoint());
        }
        return c4898n;
    }

    /* JADX INFO: renamed from: a */
    private void m22311a(String[] strArr) {
        if (strArr == null) {
            return;
        }
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                this.f23270B.put(str, Integer.valueOf(this.f23292n.contains(str) ? 1 : 0));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public int m22313a(String str) {
        Integer num = this.f23270B.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: a */
    public String m22314a() {
        return this.f23285g;
    }

    /* JADX INFO: renamed from: a */
    public void m22315a(int i10) {
        this.f23276H = i10;
    }
}
