package com.baidu.navisdk.pronavi.logic.service.highway.servicearea;

import android.text.TextUtils;
import ao.C1301a;
import com.baidu.navisdk.module.pronavi.model.C5246b;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.pronavi.data.model.C5466i;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.util.MD5;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import org.json.JSONObject;
import p739xn.C20221e0;
import p765yn.C20771a0;
import p765yn.C20807v;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.highway.servicearea.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5829a {

    /* JADX INFO: renamed from: a */
    private final C5466i f27879a;

    /* JADX INFO: renamed from: b */
    private final HandlerC7426a f27880b;

    /* JADX INFO: renamed from: c */
    private final ArrayList<String> f27881c;

    /* JADX INFO: renamed from: d */
    private final int f27882d;

    /* JADX INFO: renamed from: e */
    private final int f27883e;

    /* JADX INFO: renamed from: f */
    private final int f27884f;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.highway.servicearea.a$b */
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return C1301a.m6936a((String) t10, (String) t11);
        }
    }

    static {
        new a(null);
    }

    public C5829a(C5466i c5466i, HandlerC7426a handlerC7426a) {
        c5466i.getClass();
        handlerC7426a.getClass();
        this.f27879a = c5466i;
        this.f27880b = handlerC7426a;
        this.f27881c = new ArrayList<>();
        this.f27882d = 30;
        this.f27883e = 300000;
        this.f27884f = 1020;
    }

    /* JADX INFO: renamed from: a */
    private final String m28414a(HashMap<String, String> map) {
        Iterator<String> it = map.keySet().iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        if (arrayList.size() > 1) {
            C20807v.m97739z(arrayList, new b());
        }
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            stringBuffer.append(map.get((String) it2.next()));
        }
        stringBuffer.append("846495F9CEED11ACCF8879F555936A7D");
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHighEmptyParkSpaceRepository", "requestEmptyParkSpaceInfo getSignString->sorted params string:" + ((Object) stringBuffer));
        }
        return MD5.getMD5String(stringBuffer.toString());
    }

    /* JADX INFO: renamed from: b */
    public final void m28424b() {
        this.f27881c.clear();
        synchronized (this) {
            try {
                this.f27879a.m26488h().clear();
                if (this.f27879a.m26487g().isEmpty()) {
                    return;
                }
                int size = this.f27879a.m26487g().size();
                for (int i10 = 0; i10 < size; i10++) {
                    C5249e c5249e = this.f27879a.m26487g().get(i10);
                    c5249e.getClass();
                    String strM24881k = c5249e.m24881k();
                    if (!TextUtils.isEmpty(strM24881k)) {
                        this.f27881c.add(String.valueOf(strM24881k));
                    }
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
                if (this.f27881c.isEmpty()) {
                    return;
                }
                List<String> listSubList = this.f27881c.subList(0, Math.min(this.f27881c.size(), this.f27882d));
                listSubList.getClass();
                m28423a(listSubList);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.highway.servicearea.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m28422a() {
        return this.f27884f;
    }

    /* JADX INFO: renamed from: a */
    public final void m28423a(List<String> list) {
        list.getClass();
        String strM28419b = m28419b(list);
        if (TextUtils.isEmpty(strM28419b)) {
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("uids", strM28419b);
        map.put("from", "navi_service");
        map.put(HttpConstants.SIGN, m28414a(map));
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHighEmptyParkSpaceRepository", "requestEmptyParkSpaceInfo->params:" + map);
        }
        C7328b.m38537a().mo18692a(C7326b.m38528d().m38534b("HighwayParkLeft"), map, new c(list), null);
    }

    /* JADX INFO: renamed from: b */
    private final String m28419b(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            String str = list.get(i10);
            if (!TextUtils.isEmpty(str)) {
                sb2.append(str);
                sb2.append(SystemInfoUtil.COMMA);
            }
        }
        int length = sb2.length();
        if (length > 0) {
            sb2.delete(length - 1, length);
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m28416a(String str, List<String> list) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            str.getClass();
            JSONObject jSONObject2 = new JSONObject(str);
            if (jSONObject2.getInt("errono") != 0 || (jSONObject = jSONObject2.getJSONObject("data")) == null) {
                return;
            }
            synchronized (this) {
                m28417a(list, jSONObject);
                C6784b.m34169g0().m34233j().m20786j().m19141e("RGHighwayPanelService").m19123a(800003).m19126a();
            }
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                e10.printStackTrace();
                enumC7268i.m38122e("RGHighEmptyParkSpaceRepository", "handleEmptyParkSpaceInfoResponse-> exception! e = " + e10);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.highway.servicearea.a$c */
    public static final class c extends AbstractC7333g {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ List<String> f27886b;

        /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.highway.servicearea.a$c$a */
        public static final class a extends AbstractC7421f<String, String> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C5829a f27887a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C5829a c5829a) {
                super("handleEmptyParkSpaceInfoResponse-callback", null);
                this.f27887a = c5829a;
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                this.f27887a.f27880b.sendEmptyMessageDelayed(this.f27887a.m28422a(), this.f27887a.f27883e);
                return null;
            }
        }

        public c(List<String> list) {
            this.f27886b = list;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHighEmptyParkSpaceRepository", "requestEmptyParkSpaceInfo->onSuccess ,statusCode + " + i10 + "responseString=" + str);
            }
            C5829a.this.m28416a(str, this.f27886b);
            try {
                C5829a.this.f27881c.removeAll(C20771a0.m97519H0(this.f27886b));
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            if (C5829a.this.f27881c.isEmpty()) {
                C7418c.m39119a().mo18732a((AbstractC7421f) new a(C5829a.this), new C7420e(2, 0));
                return;
            }
            List<String> listSubList = C5829a.this.f27881c.subList(0, Math.min(C5829a.this.f27881c.size(), C5829a.this.f27882d));
            listSubList.getClass();
            C5829a.this.m28423a(listSubList);
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHighEmptyParkSpaceRepository", "requestEmptyParkSpaceInfo->onFailure ,statusCode + " + i10 + "responseString=" + str + ',' + th2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m28417a(List<String> list, JSONObject jSONObject) {
        JSONObject jSONObject2;
        for (String str : list) {
            try {
                jSONObject2 = jSONObject.getJSONObject(str);
            } catch (Exception e10) {
                e10.printStackTrace();
                if (EnumC7268i.PRO_NAV.m38117c()) {
                    EnumC7268i.PRO_NAV.m38116c("RGHighEmptyParkSpaceRepository", "parseEmptyParkingSpaceData-->getJSONObject Exception e = " + e10);
                }
                jSONObject2 = null;
            }
            if (jSONObject2 != null) {
                C5246b c5246b = new C5246b();
                try {
                    c5246b.m24834a(jSONObject2);
                } catch (Exception e11) {
                    e11.printStackTrace();
                    if (EnumC7268i.PRO_NAV.m38117c()) {
                        EnumC7268i.PRO_NAV.m38116c("RGHighEmptyParkSpaceRepository", "parseEmptyParkingSpaceData-->fillParkLotDetailData Exception e = " + e11);
                    }
                }
                this.f27879a.m26488h().put(str, c5246b);
            }
        }
    }
}
