package com.baidu.navisdk.yellowtipdata.model.data;

import android.os.Bundle;
import com.baidu.entity.p068pb.action_t;
import com.baidu.entity.p068pb.yellow_tips_list_t;
import com.baidu.entity.pb.yellow_tip_point;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.data.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C7498g {

    /* JADX INFO: renamed from: T */
    public static final a f35990T = new a(null);

    /* JADX INFO: renamed from: A */
    private C7505c f35991A;

    /* JADX INFO: renamed from: B */
    private String f35992B;

    /* JADX INFO: renamed from: C */
    private String f35993C;

    /* JADX INFO: renamed from: D */
    private int f35994D;

    /* JADX INFO: renamed from: E */
    private int f35995E;

    /* JADX INFO: renamed from: F */
    private String f35996F;

    /* JADX INFO: renamed from: G */
    private String f35997G;

    /* JADX INFO: renamed from: H */
    private String f35998H;

    /* JADX INFO: renamed from: I */
    private List<String> f35999I;

    /* JADX INFO: renamed from: J */
    private C7492a f36000J;

    /* JADX INFO: renamed from: K */
    private C7492a f36001K;

    /* JADX INFO: renamed from: L */
    private C7492a f36002L;

    /* JADX INFO: renamed from: M */
    private int f36003M;

    /* JADX INFO: renamed from: N */
    private String f36004N;

    /* JADX INFO: renamed from: O */
    private String f36005O;

    /* JADX INFO: renamed from: P */
    private List<String> f36006P;

    /* JADX INFO: renamed from: Q */
    private boolean f36007Q;

    /* JADX INFO: renamed from: R */
    private String f36008R;

    /* JADX INFO: renamed from: S */
    private ArrayList<String> f36009S;

    /* JADX INFO: renamed from: c */
    private String f36012c;

    /* JADX INFO: renamed from: d */
    private String f36013d;

    /* JADX INFO: renamed from: e */
    private String f36014e;

    /* JADX INFO: renamed from: f */
    private String f36015f;

    /* JADX INFO: renamed from: g */
    private String f36016g;

    /* JADX INFO: renamed from: h */
    private boolean f36017h;

    /* JADX INFO: renamed from: j */
    private String f36019j;

    /* JADX INFO: renamed from: m */
    private boolean f36022m;

    /* JADX INFO: renamed from: o */
    private String f36024o;

    /* JADX INFO: renamed from: p */
    private List<C7493b> f36025p;

    /* JADX INFO: renamed from: q */
    private boolean f36026q;

    /* JADX INFO: renamed from: s */
    private int f36028s;

    /* JADX INFO: renamed from: t */
    private int f36029t;

    /* JADX INFO: renamed from: u */
    private String f36030u;

    /* JADX INFO: renamed from: v */
    private ArrayList<String> f36031v;

    /* JADX INFO: renamed from: x */
    private List<String> f36033x;

    /* JADX INFO: renamed from: y */
    private List<String> f36034y;

    /* JADX INFO: renamed from: z */
    private int f36035z;

    /* JADX INFO: renamed from: a */
    private int f36010a = -1;

    /* JADX INFO: renamed from: b */
    private int f36011b = -1;

    /* JADX INFO: renamed from: i */
    private int f36018i = -1;

    /* JADX INFO: renamed from: k */
    private int f36020k = -1;

    /* JADX INFO: renamed from: l */
    private int f36021l = -1;

    /* JADX INFO: renamed from: n */
    private int f36023n = -1;

    /* JADX INFO: renamed from: r */
    private int f36027r = -1;

    /* JADX INFO: renamed from: w */
    private final InterfaceC20227i f36032w = C20228j.m95603a(new b());

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.data.g$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<Integer> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final Integer invoke() {
            String strM39724f = C7498g.this.m39724f();
            int i10 = 0;
            if (strM39724f != null && strM39724f.length() != 0) {
                Bundle bundle = new Bundle();
                BNRouteGuider.getInstance().checkUgcEvent(C7498g.this.m39724f(), bundle);
                if (bundle.getBoolean("isEventExist", false)) {
                    i10 = bundle.getInt("eventType", 0);
                }
            }
            return Integer.valueOf(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m39695a() {
        return this.f36016g;
    }

    /* JADX INFO: renamed from: b */
    public final int m39703b() {
        return this.f36023n;
    }

    /* JADX INFO: renamed from: c */
    public final void m39711c(int i10) {
        this.f36018i = i10;
    }

    /* JADX INFO: renamed from: d */
    public final void m39717d(int i10) {
        this.f36010a = i10;
    }

    /* JADX INFO: renamed from: e */
    public final String m39720e() {
        return this.f36004N;
    }

    /* JADX INFO: renamed from: f */
    public final String m39724f() {
        return this.f36030u;
    }

    /* JADX INFO: renamed from: g */
    public final int m39727g() {
        return ((Number) this.f36032w.getValue()).intValue();
    }

    /* JADX INFO: renamed from: h */
    public final void m39732h(String str) {
        this.f36014e = str;
    }

    /* JADX INFO: renamed from: i */
    public final int m39733i() {
        return this.f36010a;
    }

    /* JADX INFO: renamed from: j */
    public final List<C7493b> m39736j() {
        return this.f36025p;
    }

    /* JADX INFO: renamed from: k */
    public final String m39739k() {
        ArrayList<String> arrayList = this.f36009S;
        if (arrayList == null || arrayList.size() <= 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        ArrayList<String> arrayList2 = this.f36009S;
        arrayList2.getClass();
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList<String> arrayList3 = this.f36009S;
            arrayList3.getClass();
            sb2.append(arrayList3.get(i10));
            ArrayList<String> arrayList4 = this.f36009S;
            arrayList4.getClass();
            if (i10 != arrayList4.size() - 1) {
                sb2.append(SystemInfoUtil.COMMA);
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: l */
    public final String m39742l() {
        return this.f36024o;
    }

    /* JADX INFO: renamed from: m */
    public final void m39747m(String str) {
        this.f36013d = str;
    }

    /* JADX INFO: renamed from: n */
    public final void m39748n(String str) {
        this.f35996F = str;
    }

    /* JADX INFO: renamed from: o */
    public final String m39750o() {
        return this.f36013d;
    }

    /* JADX INFO: renamed from: p */
    public final String m39752p() {
        return this.f35996F;
    }

    /* JADX INFO: renamed from: q */
    public final void m39755q(String str) {
        this.f36012c = str;
    }

    /* JADX INFO: renamed from: r */
    public final String m39756r() {
        return this.f36012c;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m39757s() {
        return this.f36028s == 1;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m39758t() {
        return this.f36029t == 1;
    }

    public String toString() {
        return "RouteCarYBannerInfo{tipType=" + this.f36010a + ", subType=" + this.f36011b + ", title='" + this.f36012c + "', subTitle='" + this.f36013d + "', explainTitle='" + this.f36014e + "', explainSubTitle='" + this.f36015f + "', assistInfo='" + this.f36016g + "', isUseLocalIcon=" + this.f36017h + ", iconId=" + this.f36018i + ", iconPath='" + this.f36019j + "', style=" + this.f36020k + ", priority=" + this.f36021l + ", isShow=" + this.f36022m + ", backGroundId=" + this.f36023n + ", permitInfoId='" + this.f36024o + "', list=" + this.f36025p + ", flag=" + this.f36026q + ", roadNo=" + this.f36027r + ", jumpFlag=" + this.f36028s + ", panelFlag=" + this.f36029t + ", eventID='" + this.f36030u + "', eventIDs='" + this.f36031v + "', imageUrlList=" + this.f36033x + ", labelList=" + this.f36034y + ", newPattern=" + this.f36035z + ", bubblePoint=" + this.f35991A + ", bubbleContent='" + this.f35992B + "', bubbleSubContent='" + this.f35993C + "', displayPos=" + this.f35994D + ", tipsType=" + this.f35995E + ", tag='" + this.f35996F + "', tagInfo='" + this.f35997G + "', firstLine='" + this.f35998H + "', secondLines=" + this.f35999I + ", mainLabelAction=" + this.f36000J + ", subLabelAction=" + this.f36001K + ", btnAction=" + this.f36002L + ", routeTagOff=" + this.f36003M + ", cityId=" + this.f36004N + ", carLimitInfoId=" + this.f36005O + ", showPanel=" + this.f36007Q + ", tipsBroadcast=" + this.f36008R + ", trafficLimitInfoIds=" + this.f36006P + '}';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.yellowtipdata.model.data.g$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C7498g m39760a(yellow_tips_list_t yellow_tips_list_tVar) {
            if (yellow_tips_list_tVar == null) {
                return null;
            }
            try {
                C7498g c7498g = new C7498g();
                c7498g.m39740k(yellow_tips_list_tVar.getType());
                c7498g.m39755q(yellow_tips_list_tVar.getTitle().toString("GBK"));
                c7498g.m39747m(yellow_tips_list_tVar.hasSubTitle() ? yellow_tips_list_tVar.getSubTitle().toString("GBK") : "");
                c7498g.m39732h(yellow_tips_list_tVar.hasExpalnTitle() ? yellow_tips_list_tVar.getExpalnTitle().toString("GBK") : "");
                c7498g.m39699a(yellow_tips_list_tVar.hasAssistInfo() ? yellow_tips_list_tVar.getAssistInfo().toString("GBK") : "");
                c7498g.m39717d(yellow_tips_list_tVar.getTipId());
                c7498g.m39711c(yellow_tips_list_tVar.hasIconId() ? yellow_tips_list_tVar.getIconId() : -1);
                c7498g.m39696a(yellow_tips_list_tVar.hasBackColorId() ? yellow_tips_list_tVar.getBackColorId() : -1);
                c7498g.m39744l(yellow_tips_list_tVar.hasPermitInfoId() ? yellow_tips_list_tVar.getPermitInfoId().toString("GBK") : "");
                c7498g.m39709b(yellow_tips_list_tVar.getShowPanel());
                c7498g.m39753p(yellow_tips_list_tVar.hasTipsBroadcast() ? yellow_tips_list_tVar.getTipsBroadcast().toString("GBK") : "");
                ArrayList arrayList = new ArrayList();
                int endBtnCount = yellow_tips_list_tVar.getEndBtnCount();
                for (int i10 = 0; i10 < endBtnCount; i10++) {
                    C7493b c7493bM39626a = C7493b.f35947f.m39626a(yellow_tips_list_tVar.getEndBtn(i10));
                    if (c7493bM39626a != null) {
                        arrayList.add(c7493bM39626a);
                    }
                }
                c7498g.m39715c((List<C7493b>) arrayList);
                c7498g.m39734i(yellow_tips_list_tVar.getRoadNo());
                c7498g.m39704b(yellow_tips_list_tVar.getDisplayPos());
                c7498g.m39725f(yellow_tips_list_tVar.getJumpFlag() ? 1 : 0);
                c7498g.m39731h(yellow_tips_list_tVar.getPanelFlag() ? 1 : 0);
                c7498g.m39726f(yellow_tips_list_tVar.getEventId() == 0 ? "" : JNIGuidanceControl.getInstance().uidCodecEncode(yellow_tips_list_tVar.getEventId()));
                if (yellow_tips_list_tVar.getEventIdsCount() > 0) {
                    ArrayList<String> arrayList2 = new ArrayList<>();
                    int eventIdsCount = yellow_tips_list_tVar.getEventIdsCount();
                    for (int i11 = 0; i11 < eventIdsCount; i11++) {
                        arrayList2.add(yellow_tips_list_tVar.getEventIds(i11) == 0 ? "" : JNIGuidanceControl.getInstance().uidCodecEncode(yellow_tips_list_tVar.getEventIds(i11)));
                    }
                    c7498g.m39707b(arrayList2);
                }
                if (yellow_tips_list_tVar.getImageUrlCount() > 0) {
                    ArrayList arrayList3 = new ArrayList();
                    int imageUrlCount = yellow_tips_list_tVar.getImageUrlCount();
                    for (int i12 = 0; i12 < imageUrlCount; i12++) {
                        String string = yellow_tips_list_tVar.getImageUrl(i12).toString("GBK");
                        string.getClass();
                        arrayList3.add(string);
                    }
                    c7498g.m39701a((List<String>) arrayList3);
                }
                if (yellow_tips_list_tVar.getCopyWritingsCount() > 0) {
                    ArrayList arrayList4 = new ArrayList();
                    int copyWritingsCount = yellow_tips_list_tVar.getCopyWritingsCount();
                    for (int i13 = 0; i13 < copyWritingsCount; i13++) {
                        String string2 = yellow_tips_list_tVar.getCopyWritings(i13).toString("GBK");
                        string2.getClass();
                        arrayList4.add(string2);
                    }
                    c7498g.m39708b((List<String>) arrayList4);
                }
                c7498g.m39728g(yellow_tips_list_tVar.getNewPattern() ? 1 : 0);
                c7498g.m39729g(yellow_tips_list_tVar.hasExplainSubTitle() ? yellow_tips_list_tVar.getExplainSubTitle().toString("GBK") : "");
                if (yellow_tips_list_tVar.getExplainBubble() != null) {
                    c7498g.m39706b(yellow_tips_list_tVar.getExplainBubble().getContent().toString("GBK"));
                    c7498g.m39713c(yellow_tips_list_tVar.getExplainBubble().getSubContent().toString("GBK"));
                    yellow_tip_point point = yellow_tips_list_tVar.getExplainBubble().getPoint();
                    if (point != null) {
                        c7498g.m39698a(new C7505c(point.getX(), point.getY()));
                    }
                }
                c7498g.m39743l(yellow_tips_list_tVar.getTipsType());
                c7498g.m39748n(yellow_tips_list_tVar.hasTag() ? yellow_tips_list_tVar.getTag().toString("GBK") : "");
                c7498g.m39751o(yellow_tips_list_tVar.hasTagInfo() ? yellow_tips_list_tVar.getTagInfo().toString("GBK") : "");
                c7498g.m39735i(yellow_tips_list_tVar.hasFirstLine() ? yellow_tips_list_tVar.getFirstLine().toString("GBK") : "");
                if (yellow_tips_list_tVar.getSecondLineCount() > 0) {
                    ArrayList arrayList5 = new ArrayList();
                    int secondLineCount = yellow_tips_list_tVar.getSecondLineCount();
                    for (int i14 = 0; i14 < secondLineCount; i14++) {
                        String string3 = yellow_tips_list_tVar.getSecondLine(i14).toString("GBK");
                        string3.getClass();
                        arrayList5.add(string3);
                    }
                    c7498g.m39719d(arrayList5);
                }
                c7498g.m39697a(m39759a(yellow_tips_list_tVar.getButtonAction()));
                c7498g.m39705b(m39759a(yellow_tips_list_tVar.getMainAction()));
                c7498g.m39712c(m39759a(yellow_tips_list_tVar.getLittleAction()));
                c7498g.m39702a(yellow_tips_list_tVar.getRoutePreviewOff());
                c7498g.m39737j(yellow_tips_list_tVar.getRouteTagOff() ? 1 : 0);
                c7498g.m39722e(yellow_tips_list_tVar.hasCityId() ? yellow_tips_list_tVar.getCityId().toString("GBK") : "");
                c7498g.m39718d(yellow_tips_list_tVar.hasCarlimitInfoId() ? yellow_tips_list_tVar.getCarlimitInfoId().toString("GBK") : "");
                if (yellow_tips_list_tVar.getTrafficLimitInfoIdCount() > 0) {
                    ArrayList arrayList6 = new ArrayList();
                    int trafficLimitInfoIdCount = yellow_tips_list_tVar.getTrafficLimitInfoIdCount();
                    for (int i15 = 0; i15 < trafficLimitInfoIdCount; i15++) {
                        String string4 = yellow_tips_list_tVar.getTrafficLimitInfoId(i15).toString("GBK");
                        string4.getClass();
                        arrayList6.add(string4);
                    }
                    c7498g.m39723e(arrayList6);
                }
                c7498g.m39721e(yellow_tips_list_tVar.getIdssCardId());
                c7498g.m39746m(yellow_tips_list_tVar.getUiType());
                c7498g.m39741k(yellow_tips_list_tVar.hasGifUrl() ? yellow_tips_list_tVar.getGifUrl().toString("GBK") : "");
                c7498g.m39738j(yellow_tips_list_tVar.hasGifUrlDark() ? yellow_tips_list_tVar.getGifUrlDark().toString("GBK") : "");
                if (yellow_tips_list_tVar.getPassIdCount() > 0) {
                    ArrayList<String> arrayList7 = new ArrayList<>();
                    int passIdCount = yellow_tips_list_tVar.getPassIdCount();
                    for (int i16 = 0; i16 < passIdCount; i16++) {
                        arrayList7.add(yellow_tips_list_tVar.getPassId(i16).toStringUtf8());
                    }
                    c7498g.m39714c(arrayList7);
                }
                if (yellow_tips_list_tVar.getAllPassIdCount() > 0) {
                    ArrayList<String> arrayList8 = new ArrayList<>();
                    int allPassIdCount = yellow_tips_list_tVar.getAllPassIdCount();
                    for (int i17 = 0; i17 < allPassIdCount; i17++) {
                        arrayList8.add(yellow_tips_list_tVar.getAllPassId(i17).toStringUtf8());
                    }
                    c7498g.m39700a(arrayList8);
                }
                return c7498g;
            } catch (Exception e10) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("YellowTipInfo", "parse --> e = " + e10);
                }
                return null;
            }
        }

        private a() {
        }

        /* JADX INFO: renamed from: a */
        private final C7492a m39759a(action_t action_tVar) {
            if (action_tVar == null) {
                return null;
            }
            try {
                int key = action_tVar.getKey();
                String string = action_tVar.getValue().toString("GBK");
                string.getClass();
                String string2 = action_tVar.getText().toString("GBK");
                string2.getClass();
                return new C7492a(key, string, string2);
            } catch (Exception e10) {
                if (!LogUtil.LOGGABLE) {
                    return null;
                }
                LogUtil.m37974e("YellowTipInfo", "parseAction --> e = " + e10);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m39702a(boolean z10) {
    }

    /* JADX INFO: renamed from: b */
    public final void m39707b(ArrayList<String> arrayList) {
        this.f36031v = arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final void m39715c(List<C7493b> list) {
        this.f36025p = list;
    }

    /* JADX INFO: renamed from: d */
    public final void m39719d(List<String> list) {
        this.f35999I = list;
    }

    /* JADX INFO: renamed from: e */
    public final void m39721e(int i10) {
    }

    /* JADX INFO: renamed from: f */
    public final void m39726f(String str) {
        this.f36030u = str;
    }

    /* JADX INFO: renamed from: h */
    public final int m39730h() {
        return this.f36018i;
    }

    /* JADX INFO: renamed from: i */
    public final void m39734i(int i10) {
        this.f36027r = i10;
    }

    /* JADX INFO: renamed from: j */
    public final void m39738j(String str) {
    }

    /* JADX INFO: renamed from: l */
    public final void m39744l(String str) {
        this.f36024o = str;
    }

    /* JADX INFO: renamed from: m */
    public final void m39746m(int i10) {
    }

    /* JADX INFO: renamed from: n */
    public final boolean m39749n() {
        return this.f36007Q;
    }

    /* JADX INFO: renamed from: o */
    public final void m39751o(String str) {
        this.f35997G = str;
    }

    /* JADX INFO: renamed from: p */
    public final void m39753p(String str) {
        this.f36008R = str;
    }

    /* JADX INFO: renamed from: q */
    public final String m39754q() {
        return this.f36008R;
    }

    /* JADX INFO: renamed from: a */
    public final void m39700a(ArrayList<String> arrayList) {
    }

    /* JADX INFO: renamed from: b */
    public final void m39706b(String str) {
        this.f35992B = str;
    }

    /* JADX INFO: renamed from: c */
    public final void m39713c(String str) {
        this.f35993C = str;
    }

    /* JADX INFO: renamed from: d */
    public final String m39716d() {
        return this.f36005O;
    }

    /* JADX INFO: renamed from: e */
    public final void m39722e(String str) {
        this.f36004N = str;
    }

    /* JADX INFO: renamed from: f */
    public final void m39725f(int i10) {
        this.f36028s = i10;
    }

    /* JADX INFO: renamed from: h */
    public final void m39731h(int i10) {
        this.f36029t = i10;
    }

    /* JADX INFO: renamed from: i */
    public final void m39735i(String str) {
        this.f35998H = str;
    }

    /* JADX INFO: renamed from: j */
    public final void m39737j(int i10) {
        this.f36003M = i10;
    }

    /* JADX INFO: renamed from: l */
    public final void m39743l(int i10) {
        this.f35995E = i10;
    }

    /* JADX INFO: renamed from: m */
    public final int m39745m() {
        return this.f36027r;
    }

    /* JADX INFO: renamed from: a */
    public final void m39699a(String str) {
        this.f36016g = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m39704b(int i10) {
        this.f35994D = i10;
    }

    /* JADX INFO: renamed from: c */
    public final void m39712c(C7492a c7492a) {
        this.f36001K = c7492a;
    }

    /* JADX INFO: renamed from: d */
    public final void m39718d(String str) {
        this.f36005O = str;
    }

    /* JADX INFO: renamed from: e */
    public final void m39723e(List<String> list) {
        this.f36006P = list;
    }

    /* JADX INFO: renamed from: a */
    public final void m39696a(int i10) {
        this.f36023n = i10;
    }

    /* JADX INFO: renamed from: b */
    public final void m39705b(C7492a c7492a) {
        this.f36000J = c7492a;
    }

    /* JADX INFO: renamed from: c */
    public final C7492a m39710c() {
        return this.f36002L;
    }

    /* JADX INFO: renamed from: a */
    public final void m39701a(List<String> list) {
        this.f36033x = list;
    }

    /* JADX INFO: renamed from: b */
    public final void m39709b(boolean z10) {
        this.f36007Q = z10;
    }

    /* JADX INFO: renamed from: c */
    public final void m39714c(ArrayList<String> arrayList) {
        this.f36009S = arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final void m39698a(C7505c c7505c) {
        this.f35991A = c7505c;
    }

    /* JADX INFO: renamed from: b */
    public final void m39708b(List<String> list) {
        this.f36034y = list;
    }

    /* JADX INFO: renamed from: a */
    public final void m39697a(C7492a c7492a) {
        this.f36002L = c7492a;
    }

    /* JADX INFO: renamed from: g */
    public final void m39729g(String str) {
        this.f36015f = str;
    }

    /* JADX INFO: renamed from: g */
    public final void m39728g(int i10) {
        this.f36035z = i10;
    }

    /* JADX INFO: renamed from: k */
    public final void m39740k(int i10) {
        this.f36020k = i10;
    }

    /* JADX INFO: renamed from: k */
    public final void m39741k(String str) {
    }
}
