package com.baidu.navisdk.module.asr.busi;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.adapter.IBNRouteResultManager;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.EnumC4341h;
import com.baidu.navisdk.asr.model.C4354a;
import com.baidu.navisdk.asr.p123i.AbstractC4350h;
import com.baidu.navisdk.asr.p123i.C4343a;
import com.baidu.navisdk.asr.p123i.InterfaceC4353k;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.C4864a;
import com.baidu.navisdk.model.datastruct.C4904j;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.datastruct.C4919y;
import com.baidu.navisdk.module.asr.C4975e;
import com.baidu.navisdk.module.asr.C4978h;
import com.baidu.navisdk.module.base.C4984b;
import com.baidu.navisdk.poisearch.C5412c;
import com.baidu.navisdk.poisearch.model.C5415a;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.module.asr.busi.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4967a {

    /* JADX INFO: renamed from: a */
    protected String f23800a;

    /* JADX INFO: renamed from: b */
    protected C4338e f23801b;

    /* JADX INFO: renamed from: c */
    protected e f23802c;

    /* JADX INFO: renamed from: d */
    protected boolean f23803d;

    /* JADX INFO: renamed from: e */
    private boolean f23804e;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.asr.busi.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ List f23805a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C4919y f23806b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f23807c;

        public a(List list, C4919y c4919y, boolean z10) {
            this.f23805a = list;
            this.f23806b = c4919y;
            this.f23807c = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            GeoPoint geoPointM22015e = C4864a.m22006g().m22015e();
            C4904j c4904jM26017a = geoPointM22015e != null ? C5412c.m26017a(geoPointM22015e, 0) : null;
            if (c4904jM26017a == null) {
                C5415a.m26041k().m26043a(C4984b.m22813a());
            } else {
                C5415a.m26041k().m26043a(c4904jM26017a.f23350d);
            }
            AbstractC4967a.this.mo22732a(this.f23805a, this.f23806b, this.f23807c);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.asr.busi.a$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        C4354a mo22741a(List<C4918x> list, int i10);

        /* JADX INFO: renamed from: a */
        String mo22742a();

        /* JADX INFO: renamed from: a */
        void mo22743a(C4918x c4918x);

        /* JADX INFO: renamed from: b */
        void mo22744b();

        /* JADX INFO: renamed from: b */
        void mo22745b(C4918x c4918x);

        /* JADX INFO: renamed from: c */
        void mo22746c();
    }

    public AbstractC4967a(C4338e c4338e, e eVar) {
        this.f23801b = c4338e;
        this.f23802c = eVar;
    }

    /* JADX INFO: renamed from: b */
    private boolean m22726b(List<C4918x> list, String str) {
        if (list == null) {
            return false;
        }
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        for (int i13 = 0; i13 < list.size(); i13++) {
            C4918x c4918x = list.get(i13);
            if (TextUtils.equals(c4918x.f23500t, "推荐")) {
                i10 = i13;
            }
            if (TextUtils.equals(c4918x.f23500t, "最顺路")) {
                i11 = i13;
            }
            if (TextUtils.equals(c4918x.f23500t, "最近")) {
                i12 = i13;
            }
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("XDVoiceAbstractAsrNearbySearchQuery", "handleUnEmergencyPoi() directNearestIndex: " + i10 + "directIndex: " + i11 + "nearestIndex: " + i12);
        }
        if (str.contains(IBNRouteResultManager.NearbySearchKeyword.Bank) || str.contains(IBNRouteResultManager.NearbySearchKeyword.Hotel) || str.contains(IBNRouteResultManager.NearbySearchKeyword.Restaurant) || str.contains(IBNRouteResultManager.NearbySearchKeyword.Service)) {
            if (i10 >= 0 && this.f23803d) {
                this.f23804e = true;
                C7411b.m39083r().m39087a("3.c.n.3", "0", mo22740c(), this.f23801b.m19261v() ? "1" : "0");
                this.f23802c.mo22743a(list.get(i10));
                return true;
            }
            if (i12 >= 0 && this.f23803d) {
                m22731a(str, list, "最近", i12);
                return true;
            }
            if (i10 >= 0 || i11 >= 0) {
                if (i10 < 0) {
                    i10 = i11;
                }
                m22731a(str, list, "最顺路", i10);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private int m22727c(List<C4918x> list) {
        int i10 = 0;
        C4918x c4918x = list.get(0);
        int size = list.size();
        for (int i11 = 1; i11 < size; i11++) {
            if (list.get(i11).f23488h < c4918x.f23488h) {
                i10 = i11;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: a */
    public void m22733a(List<C4918x> list, String str, String str2) {
        String str3;
        String str4;
        String str5;
        String str6;
        if (list.size() == 1) {
            C4918x c4918x = list.get(0);
            if (TextUtils.isEmpty(c4918x.f23501u)) {
                str5 = "";
            } else {
                str5 = ",预计" + c4918x.f23501u.replace(" ", SystemInfoUtil.COMMA);
            }
            StringBuilder sb2 = new StringBuilder();
            C7283p0.m38219a(c4918x.f23488h, C7283p0.a.ZH, sb2);
            if (m22738b(c4918x)) {
                C4904j c4904jM26016a = C5412c.m26016a(c4918x.f23492l);
                str6 = "找到" + (c4904jM26016a != null ? c4904jM26016a.f23349c : "") + "的" + str + ",距您" + ((Object) sb2) + str5 + ",需要途经这里么？";
                C7411b.m39083r().m39087a("3.5.3.2", str2, "3", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            } else if (m22734a(c4918x)) {
                str6 = "找到" + str + ",距您" + ((Object) sb2) + ",预计" + c4918x.f23501u + ",需要途经这里么？";
                C7411b.m39083r().m39087a("3.5.3.2", str2, "4", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            } else {
                str6 = "找到" + str + ",需要途经这里么？";
                C7411b.m39083r().m39087a("3.5.3.2", str2, "1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
            }
            C4338e.m19198E().m19222a(new C4343a(str6, new b(list)));
            return;
        }
        int iM22727c = m22727c(list);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("XDVoiceAbstractAsrNearbySearchQuery", "normalVoiceResponse nearestIndex: " + iM22727c);
        }
        C4918x c4918x2 = list.get(iM22727c);
        int i10 = c4918x2.f23488h;
        if (TextUtils.isEmpty(c4918x2.f23501u)) {
            str3 = "";
        } else {
            str3 = ",预计" + c4918x2.f23501u.replace(" ", SystemInfoUtil.COMMA);
        }
        StringBuilder sb3 = new StringBuilder();
        C7283p0.m38219a(i10, C7283p0.a.ZH, sb3);
        if (m22735a(list)) {
            if (m22739b(list)) {
                str4 = "找到多个跨城的" + str + ",最近的距您" + ((Object) sb3) + str3 + ",需要途经第几个？";
            } else {
                C4904j c4904jM26016a2 = C5412c.m26016a(list.get(0).f23492l);
                str4 = "找到多个" + (c4904jM26016a2 != null ? c4904jM26016a2.f23349c : "") + "的" + str + ",最近的距您" + ((Object) sb3) + str3 + ",需要途经第几个？";
            }
            C7411b.m39083r().m39087a("3.5.3.2", str2, "5", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        } else if (i10 >= 10000) {
            str4 = "找到多个" + str + ",最近的距您" + ((Object) sb3) + str3 + ",需要途经第几个？";
            C7411b.m39083r().m39087a("3.5.3.2", str2, "6", SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        } else {
            str4 = "找到多个" + str + ",需要途经第几个？";
            C7411b.m39083r().m39087a("3.5.3.2", str2, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        }
        C4338e.m19198E().m19222a(new C4343a(str4, new c(list, iM22727c)));
    }

    /* JADX INFO: renamed from: c */
    public abstract String mo22740c();

    /* JADX INFO: renamed from: com.baidu.navisdk.module.asr.busi.a$b */
    public class b extends AbstractC4350h {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ List f23809c;

        public b(List list) {
            this.f23809c = list;
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4350h
        /* JADX INFO: renamed from: a */
        public void mo19314a(String str, int i10) {
            super.mo19314a(str, i10);
            if (i10 < 0 || i10 >= this.f23809c.size()) {
                return;
            }
            AbstractC4967a.this.f23802c.mo22743a((C4918x) this.f23809c.get(i10));
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4350h
        /* JADX INFO: renamed from: c */
        public void mo19315c() {
            super.mo19315c();
            AbstractC4967a.this.f23802c.mo22746c();
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public void mo19310a(EnumC4341h enumC4341h) {
            AbstractC4967a.this.f23802c.mo22744b();
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public C4354a mo19308a(InterfaceC4353k interfaceC4353k) {
            return AbstractC4967a.this.f23802c.mo22741a(this.f23809c, 0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.asr.busi.a$c */
    public class c extends AbstractC4350h {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ List f23811c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f23812d;

        public c(List list, int i10) {
            this.f23811c = list;
            this.f23812d = i10;
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4350h
        /* JADX INFO: renamed from: a */
        public void mo19314a(String str, int i10) {
            super.mo19314a(str, i10);
            if (i10 < 0 || i10 >= this.f23811c.size()) {
                return;
            }
            AbstractC4967a.this.f23802c.mo22743a((C4918x) this.f23811c.get(i10));
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4350h
        /* JADX INFO: renamed from: c */
        public void mo19315c() {
            super.mo19315c();
            AbstractC4967a.this.f23802c.mo22746c();
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public void mo19310a(EnumC4341h enumC4341h) {
            AbstractC4967a.this.f23802c.mo22744b();
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public C4354a mo19308a(InterfaceC4353k interfaceC4353k) {
            return AbstractC4967a.this.f23802c.mo22741a(this.f23811c, this.f23812d);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.asr.busi.a$d */
    public class d extends AbstractC4350h {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ List f23814c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f23815d;

        public d(List list, int i10) {
            this.f23814c = list;
            this.f23815d = i10;
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4350h
        /* JADX INFO: renamed from: a */
        public void mo19314a(String str, int i10) {
            super.mo19314a(str, i10);
            C7411b.m39083r().m39087a("3.c.n.3", "1", AbstractC4967a.this.mo22740c(), AbstractC4967a.this.f23801b.m19261v() ? "1" : "0");
            List list = this.f23814c;
            if (list == null || list.isEmpty()) {
                return;
            }
            AbstractC4967a.this.f23802c.mo22743a((C4918x) this.f23814c.get(i10));
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4350h
        /* JADX INFO: renamed from: c */
        public void mo19315c() {
            C7411b.m39083r().m39087a("3.c.n.3", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, AbstractC4967a.this.mo22740c(), AbstractC4967a.this.f23801b.m19261v() ? "1" : "0");
            AbstractC4967a.this.f23802c.mo22746c();
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public void mo19310a(EnumC4341h enumC4341h) {
            AbstractC4967a.this.f23802c.mo22744b();
        }

        @Override // com.baidu.navisdk.asr.p123i.AbstractC4349g
        /* JADX INFO: renamed from: a */
        public C4354a mo19308a(InterfaceC4353k interfaceC4353k) {
            return AbstractC4967a.this.f23802c.mo22741a(this.f23814c, this.f23815d);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m22738b(C4918x c4918x) {
        return (c4918x == null || c4918x.f23492l == C5415a.m26041k().m26042a()) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public boolean m22739b(List<C4918x> list) {
        boolean z10;
        boolean z11;
        int i10 = list.get(0).f23492l;
        Iterator<C4918x> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z10 = true;
                z11 = true;
                break;
            }
            C4918x next = it.next();
            if (!m22738b(next)) {
                z10 = false;
                z11 = true;
                break;
            }
            if (next.f23492l != i10) {
                z11 = false;
                z10 = true;
                break;
            }
        }
        return z10 && !z11;
    }

    /* JADX INFO: renamed from: b */
    public void m22737b(List<C4918x> list, C4919y c4919y, boolean z10) {
        C4978h.m22786a("XDVoiceAbstractAsrNearbySearchQuery", new a(list, c4919y, z10));
    }

    /* JADX INFO: renamed from: b */
    public e m22736b() {
        return this.f23802c;
    }

    /* JADX INFO: renamed from: a */
    private void m22724a(String str) {
        int i10;
        if (str.contains(IBNRouteResultManager.NearbySearchKeyword.Gas_Station)) {
            i10 = 0;
        } else if (str.contains(IBNRouteResultManager.NearbySearchKeyword.Charging_Station)) {
            i10 = 1;
        } else if (str.contains(IBNRouteResultManager.NearbySearchKeyword.Toilet)) {
            i10 = 2;
        } else if (str.contains(IBNRouteResultManager.NearbySearchKeyword.Bank)) {
            i10 = 3;
        } else if (str.contains(IBNRouteResultManager.NearbySearchKeyword.Hotel)) {
            i10 = 4;
        } else {
            i10 = str.contains(IBNRouteResultManager.NearbySearchKeyword.Restaurant) ? 5 : -1;
        }
        if (i10 >= 0) {
            C7411b.m39083r().m39087a("3.c.n.1", i10 + "", mo22740c(), this.f23801b.m19261v() ? "1" : "0");
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo22732a(List<C4918x> list, C4919y c4919y, boolean z10) {
        if (c4919y != null) {
            this.f23800a = m22729a(c4919y);
        }
        String str = z10 ? SpeechSynthesizer.REQUEST_HTTP_DNS_ON : "1";
        if (list != null && list.size() != 0) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("XDVoiceAbstractAsrNearbySearchQuery", "poiSearchFinishByVoice() mVoiceKey: " + this.f23800a);
                LogUtil.m37974e("XDVoiceAbstractAsrNearbySearchQuery", "route search. finish---> list:" + list.size());
            }
            for (int i10 = 0; i10 < list.size(); i10++) {
                LogUtil.m37974e("XDVoiceAbstractAsrNearbySearchQuery", "route search. finish---> poi :" + i10 + " :" + list.get(i10).toString());
            }
            m22724a(this.f23800a);
            if (m22725a(list, this.f23800a) || m22726b(list, this.f23800a)) {
                return;
            }
            m22733a(list, this.f23800a, str);
            return;
        }
        this.f23801b.m19236b(C4975e.m22779a("未能找到" + this.f23800a + ",将继续当前导航"));
    }

    /* JADX INFO: renamed from: a */
    public String m22729a(C4919y c4919y) {
        if (c4919y == null) {
            return null;
        }
        String strM22439j = c4919y.m22439j();
        if (TextUtils.isEmpty(c4919y.m22446q())) {
            return strM22439j;
        }
        if (!TextUtils.equals(strM22439j, IBNRouteResultManager.NearbySearchKeyword.Gas_Station) && !TextUtils.equals(strM22439j, IBNRouteResultManager.NearbySearchKeyword.Charging_Station)) {
            return c4919y.m22446q();
        }
        return c4919y.m22446q() + strM22439j;
    }

    /* JADX INFO: renamed from: a */
    public boolean m22735a(List<C4918x> list) {
        Iterator<C4918x> it = list.iterator();
        while (it.hasNext()) {
            if (!m22738b(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m22734a(C4918x c4918x) {
        return c4918x != null && c4918x.f23488h >= 10000;
    }

    /* JADX INFO: renamed from: a */
    public String m22730a(boolean z10) {
        if (!z10) {
            this.f23804e = false;
            return JarUtils.getResources().getString(C4662R.string.asr_rg_route_search_error);
        }
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getRouteInfoInUniform(4, 2, bundle);
        String string = JarUtils.getResources().getString(this.f23804e ? C4662R.string.asr_rg_route_search_success_directjump : C4662R.string.asr_rg_route_search_success, this.f23800a, bundle.getString("usWayRoadName"));
        this.f23804e = false;
        return string;
    }

    /* JADX INFO: renamed from: a */
    private boolean m22725a(List<C4918x> list, String str) {
        if (list == null) {
            return false;
        }
        int i10 = -1;
        int i11 = -1;
        for (int i12 = 0; i12 < list.size(); i12++) {
            C4918x c4918x = list.get(i12);
            if (TextUtils.equals(c4918x.f23500t, "推荐")) {
                i10 = i12;
            }
            if (TextUtils.equals(c4918x.f23500t, "最近")) {
                i11 = i12;
            }
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("XDVoiceAbstractAsrNearbySearchQuery", "handleEmergencyPoi() directNearestIndex: " + i10 + "nearestIndex: " + i11);
        }
        if (str.contains(IBNRouteResultManager.NearbySearchKeyword.Toilet) || str.contains(IBNRouteResultManager.NearbySearchKeyword.Gas_Station) || str.contains(IBNRouteResultManager.NearbySearchKeyword.Charging_Station)) {
            if (i10 >= 0 && this.f23803d) {
                this.f23804e = true;
                C7411b.m39083r().m39087a("3.c.n.3", "0", mo22740c(), this.f23801b.m19261v() ? "1" : "0");
                this.f23802c.mo22743a(list.get(i10));
                return true;
            }
            if (i10 >= 0 || i11 >= 0) {
                if (i10 < 0) {
                    i10 = i11;
                }
                m22731a(str, list, "最近", i10);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m22731a(String str, List<C4918x> list, String str2, int i10) {
        C4918x c4918x = list.get(i10);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("XDVoiceAbstractAsrNearbySearchQuery", "poiTagResponse() index = " + i10 + " type = " + str2 + " searchPoi = " + c4918x);
        }
        StringBuilder sb2 = new StringBuilder();
        C7283p0.m38219a(c4918x.f23488h, C7283p0.a.ZH, sb2);
        C4338e.m19198E().m19222a(new C4343a(JarUtils.getResources().getString(C4662R.string.nav_voice_add_vianode_poitag_response, str2, str, sb2), new d(list, i10)));
    }

    /* JADX INFO: renamed from: a */
    public String m22728a() {
        e eVar = this.f23802c;
        return eVar == null ? "" : eVar.mo22742a();
    }
}
