package com.baidu.navisdk.ugc.replenishdetails;

import android.text.TextUtils;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.model.modelfactory.AbstractC4922a;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.p169vi.VDeviceAPI;
import com.baidu.navisdk.ugc.utils.C6620k;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.C3582i;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import org.json.JSONObject;
import p687vo.C19614g0;
import p765yn.C20803r;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.replenishdetails.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6548a {

    /* JADX INFO: renamed from: a */
    public static final C6548a f30778a = new C6548a();

    /* JADX INFO: renamed from: b */
    private static final ArrayList<Integer> f30779b;

    static {
        new JSONObject();
        f30779b = new ArrayList<>();
    }

    private C6548a() {
    }

    /* JADX INFO: renamed from: g */
    private final String m32631g() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("cp_cuid=" + URLEncoder.encode(C7261e0.m38054e(), "UTF-8") + '&');
        sb2.append("cp_sv=" + URLEncoder.encode(C7261e0.m38065k(), "UTF-8") + '&');
        sb2.append("cp_zid=" + URLEncoder.encode(C4666b.m20974L(), "UTF-8") + '&');
        sb2.append("cp_os=" + URLEncoder.encode("0", "UTF-8") + '&');
        sb2.append("cp_sid=" + URLEncoder.encode("1", "UTF-8") + '&');
        sb2.append("cp_osv=" + URLEncoder.encode(String.valueOf(C7261e0.m38062i()), "UTF-8") + '&');
        sb2.append("cp_mb=" + URLEncoder.encode(VDeviceAPI.getPhoneType(), "UTF-8") + '&');
        sb2.append("cp_brand=" + URLEncoder.encode(C7261e0.m38049b(), "UTF-8") + '&');
        StringBuilder sb3 = new StringBuilder("cp_city_name=");
        C6620k c6620k = C6620k.f31313a;
        sb3.append(URLEncoder.encode(c6620k.m33291b(), "UTF-8"));
        sb3.append('&');
        sb2.append(sb3.toString());
        sb2.append("cp_cityid=" + URLEncoder.encode(String.valueOf(c6620k.m33290a()), "UTF-8") + '&');
        sb2.append("cp_from_name=" + URLEncoder.encode(m32632h(), "UTF-8") + '&');
        sb2.append("cp_to_name=" + URLEncoder.encode(m32634j(), "UTF-8") + '&');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: h */
    private final String m32632h() {
        AbstractC4922a abstractC4922aM22466a = C4924c.m22463a().m22466a("RoutePlanModel");
        if (abstractC4922aM22466a == null) {
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.model.modelfactory.RoutePlanModel");
            return null;
        }
        String strM22478a = ((C4927f) abstractC4922aM22466a).m22478a(C4665a.m20958c().m20959a(), false);
        strM22478a.getClass();
        String strM32630a = m32630a(strM22478a);
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNUgcReplenishDetailsH5LogicController", "name = " + strM22478a + " after format = " + strM32630a);
        }
        return strM32630a;
    }

    /* JADX INFO: renamed from: i */
    private final String m32633i() throws UnsupportedEncodingException {
        StringBuilder sb2 = new StringBuilder();
        int size = f30779b.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList<Integer> arrayList = f30779b;
            if (i10 == arrayList.size() - 1) {
                sb2.append(String.valueOf(arrayList.get(i10).intValue()));
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(arrayList.get(i10).intValue());
                sb3.append(',');
                sb2.append(sb3.toString());
            }
        }
        String strEncode = URLEncoder.encode(sb2.toString(), "UTF-8");
        strEncode.getClass();
        return strEncode;
    }

    /* JADX INFO: renamed from: j */
    private final String m32634j() {
        AbstractC4922a abstractC4922aM22466a = C4924c.m22463a().m22466a("RoutePlanModel");
        if (abstractC4922aM22466a == null) {
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.model.modelfactory.RoutePlanModel");
            return null;
        }
        String strM22480a = ((C4927f) abstractC4922aM22466a).m22480a(false);
        strM22480a.getClass();
        String strM32630a = m32630a(strM22480a);
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNUgcReplenishDetailsH5LogicController", "name = " + strM22480a + " after format = " + strM32630a);
        }
        return strM32630a;
    }

    /* JADX INFO: renamed from: a */
    public final void m32636a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNUgcReplenishDetailsH5LogicController", "current id has " + f30779b + " put id = " + i10);
        }
        if (i10 <= 0) {
            return;
        }
        f30779b.add(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: b */
    public final String m32637b() throws UnsupportedEncodingException {
        return "baidumap://map/cost_share?hideshare=1&popRoot=no&url=https%3A%2F%2Fnewclient.map.baidu.com%2Ftangram%2Fugcreport%2F%3Fa%3Da" + URLEncoder.encode("&" + m32631g() + "cp_report_ids=" + m32633i(), "UTF-8");
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList<Integer> m32638c() {
        return f30779b;
    }

    /* JADX INFO: renamed from: d */
    public final int m32639d() {
        ArrayList<Integer> arrayList = f30779b;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        Integer num = arrayList.get(C20803r.m97727n(arrayList));
        num.getClass();
        return num.intValue();
    }

    /* JADX INFO: renamed from: e */
    public final void m32640e() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNUgcReplenishDetailsH5LogicController", "jump url = " + m32637b());
        }
        C4666b.m20990a(m32637b());
    }

    /* JADX INFO: renamed from: f */
    public final void m32641f() {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNUgcReplenishDetailsH5LogicController", "current list = " + f30779b);
        }
        ArrayList<Integer> arrayList = f30779b;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        arrayList.remove(C20803r.m97727n(arrayList));
    }

    /* JADX INFO: renamed from: a */
    private final String m32630a(String str) {
        if (TextUtils.isEmpty(str) || !C19614g0.m93895a0(str, "+", false, 2, null)) {
            return (TextUtils.isEmpty(str) || !C19614g0.m93895a0(str, " ", false, 2, null)) ? str : C19614g0.m93908g1(str, " ", null, 2, null);
        }
        return C19614g0.m93908g1(str, "+", null, 2, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m32635a() {
        f30779b.clear();
    }
}
