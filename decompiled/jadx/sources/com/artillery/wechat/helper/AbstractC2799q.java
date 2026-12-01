package com.artillery.wechat.helper;

import com.artillery.wechat.exts.SerializationExtsKt;
import com.artillery.wechat.helper.AbstractC2799q;
import com.artillery.wechat.model.ProxyResult;
import com.artillery.wechat.model.WxAccountStatus;
import com.artillery.wechat.model.WxLoginRecord;
import com.baidu.p055ar.constants.HttpConstants;
import com.efs.sdk.base.core.util.NetworkUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.C15114a;
import kotlin.jvm.internal.C15526s;
import mp.C16272f;
import mp.C16360x2;
import no.InterfaceC16556a;
import np.AbstractC16581b;
import p409j8.C14796r;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20233o;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20802q;
import p765yn.C20803r;
import p765yn.C20804s;

/* JADX INFO: renamed from: com.artillery.wechat.helper.q */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2799q {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC20227i f13451a = C20228j.m95604b(EnumC20229k.NONE, new InterfaceC16556a() { // from class: i8.c0
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return AbstractC2799q.m12381c();
        }
    });

    /* JADX INFO: renamed from: a */
    public static final List m12369a(List list, WxLoginRecord wxLoginRecord) {
        list.getClass();
        wxLoginRecord.getClass();
        List listM97716c = C20802q.m97716c();
        listM97716c.add(wxLoginRecord);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            WxLoginRecord wxLoginRecord2 = (WxLoginRecord) obj;
            if (!C15526s.m79938b(wxLoginRecord2.wxid, wxLoginRecord.wxid) && !C15526s.m79938b(wxLoginRecord2.appId, wxLoginRecord.appId)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            listM97716c.add(WxLoginRecord.copy$default((WxLoginRecord) it.next(), null, null, null, null, false, 15, null));
        }
        return C20802q.m97714a(listM97716c);
    }

    /* JADX INFO: renamed from: b */
    public static final void m12380b(String str) {
        str.getClass();
        if (C19614g0.m93923o0(str)) {
            return;
        }
        C14796r c14796rM12377b = m12377b();
        List<WxLoginRecord> listM12388f = m12388f();
        ArrayList arrayList = new ArrayList(C20804s.m97735v(listM12388f, 10));
        for (WxLoginRecord wxLoginRecordCopy$default : listM12388f) {
            if (C15526s.m79938b(wxLoginRecordCopy$default.wxid, str)) {
                wxLoginRecordCopy$default = WxLoginRecord.copy$default(wxLoginRecordCopy$default, null, "", null, null, false, 13, null);
            }
            arrayList.add(wxLoginRecordCopy$default);
        }
        AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
        defaultJson.m83166d();
        c14796rM12377b.m76686i("wechat_login_records", defaultJson.m83164b(C15114a.m78173t(new C16272f(WxLoginRecord.Companion.serializer())), arrayList));
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m12383c(String str, String str2) {
        str.getClass();
        str2.getClass();
        synchronized (C2767a.f13136a.m12000d()) {
            if (!C19614g0.m93923o0(str) && !C19614g0.m93923o0(str2)) {
                List listM12397j = m12397j(str);
                if (listM12397j.contains(str2)) {
                    return false;
                }
                C14796r c14796rM12377b = m12377b();
                String strM12382c = m12382c(str);
                List listM12371a = m12371a(listM12397j, str2, 0, 4, null);
                AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
                defaultJson.m83166d();
                c14796rM12377b.m76686i(strM12382c, defaultJson.m83164b(C15114a.m78173t(new C16272f(C16360x2.f85588a)), listM12371a));
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m12385d(String str) {
        C2767a c2767a = C2767a.f13136a;
        synchronized (c2767a.m12000d()) {
            if (str == null) {
                str = "";
            }
            try {
                String string = C19614g0.m93920m1(str).toString();
                if (!C15526s.m79938b(m12377b().m76683e(HttpConstants.HTTP_APP_ID, ""), string)) {
                    c2767a.m12002f();
                }
                m12377b().m76686i(HttpConstants.HTTP_APP_ID, string);
                m12377b().m76688k("pending_login_app_id");
                m12377b().m76688k("unconfirmed_login_app_id");
                if (!C15526s.m79938b(m12377b().m76683e("confirmed_online_app_id", ""), string)) {
                    m12377b().m76688k("confirmed_online_app_id");
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m12387e(String str) {
        str.getClass();
        synchronized (C2767a.f13136a.m12000d()) {
            m12385d(str);
            m12377b().m76686i("confirmed_online_app_id", C19614g0.m93920m1(str).toString());
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final List m12388f() {
        Object objM95611b;
        String strM76683e = m12377b().m76683e("wechat_login_records", "");
        strM76683e.getClass();
        if (C19614g0.m93923o0(strM76683e)) {
            return C20803r.m97725l();
        }
        try {
            C20233o.a aVar = C20233o.f100018b;
            AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
            defaultJson.m83166d();
            objM95611b = C20233o.m95611b((List) defaultJson.m83163a(new C16272f(WxLoginRecord.Companion.serializer()), strM76683e));
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        List listM97725l = C20803r.m97725l();
        if (C20233o.m95616g(objM95611b)) {
            objM95611b = listM97725l;
        }
        return (List) objM95611b;
    }

    /* JADX INFO: renamed from: g */
    public static final void m12391g(String str) {
        str.getClass();
        synchronized (C2767a.f13136a.m12000d()) {
            m12385d(str);
            m12377b().m76688k("confirmed_online_app_id");
            m12377b().m76686i("pending_login_app_id", C19614g0.m93920m1(str).toString());
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final String m12392h() {
        String strM12386e;
        C2767a c2767a = C2767a.f13136a;
        synchronized (c2767a.m12000d()) {
            try {
                strM12386e = m12386e();
                if (!m12376a(strM12386e) && !C19614g0.m93923o0(strM12386e) && (C15526s.m79938b(m12377b().m76683e("pending_login_app_id", ""), strM12386e) || (C19614g0.m93923o0(m12396j()) && C19614g0.m93923o0(m12398k(strM12386e)) && !C15526s.m79938b(m12377b().m76683e("confirmed_online_app_id", ""), strM12386e)))) {
                    m12399k();
                    c2767a.m11994a(WxAccountStatus.IDLE);
                    strM12386e = "";
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strM12386e;
    }

    /* JADX INFO: renamed from: i */
    public static final void m12395i(String str) {
        C2767a c2767a = C2767a.f13136a;
        synchronized (c2767a.m12000d()) {
            if (str == null) {
                str = "";
            }
            try {
                String string = C19614g0.m93920m1(str).toString();
                if (!C15526s.m79938b(m12377b().m76683e("wx_id", ""), string)) {
                    c2767a.m12002f();
                }
                m12377b().m76686i("wx_id", string);
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static final List m12397j(String str) {
        Object objM95611b;
        String strM76683e = m12377b().m76683e(m12382c(str), "");
        strM76683e.getClass();
        if (C19614g0.m93923o0(strM76683e)) {
            return C20803r.m97725l();
        }
        try {
            C20233o.a aVar = C20233o.f100018b;
            AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
            defaultJson.m83166d();
            objM95611b = C20233o.m95611b((List) defaultJson.m83163a(new C16272f(C16360x2.f85588a), strM76683e));
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        List listM97725l = C20803r.m97725l();
        if (C20233o.m95616g(objM95611b)) {
            objM95611b = listM97725l;
        }
        return (List) objM95611b;
    }

    /* JADX INFO: renamed from: k */
    public static final void m12399k() {
        C2767a c2767a = C2767a.f13136a;
        synchronized (c2767a.m12000d()) {
            c2767a.m12002f();
            m12377b().m76688k(HttpConstants.HTTP_APP_ID);
            m12377b().m76688k("pending_login_app_id");
            m12377b().m76688k("unconfirmed_login_app_id");
            m12377b().m76688k("confirmed_online_app_id");
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: l */
    public static final void m12401l(String str) {
        if (str == null) {
            str = "";
        }
        String string = C19614g0.m93920m1(str).toString();
        if (string.length() > 0) {
            m12377b().m76688k("app_wxid_".concat(string));
        }
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m12402m(String str) {
        Object next;
        WxLoginRecord wxLoginRecord;
        if (str != null && C19614g0.m93923o0(str)) {
            m12399k();
            m12400l();
            return true;
        }
        if (str == null && !C19614g0.m93923o0(m12384d())) {
            return true;
        }
        if (str == null) {
            wxLoginRecord = (WxLoginRecord) C20771a0.m97534Z(m12388f());
        } else {
            Iterator it = m12388f().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!C15526s.m79938b(((WxLoginRecord) next).wxid, str));
            wxLoginRecord = (WxLoginRecord) next;
        }
        if (wxLoginRecord == null) {
            m12399k();
            m12400l();
            return false;
        }
        m12385d(wxLoginRecord.appId);
        m12395i(wxLoginRecord.wxid);
        m12375a(wxLoginRecord.appId, wxLoginRecord.wxid);
        return true;
    }

    /* JADX INFO: renamed from: l */
    public static final void m12400l() {
        C2767a c2767a = C2767a.f13136a;
        synchronized (c2767a.m12000d()) {
            c2767a.m12002f();
            m12377b().m76688k("wx_id");
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final String m12386e() {
        String strM76683e = m12377b().m76683e(HttpConstants.HTTP_APP_ID, "");
        strM76683e.getClass();
        return C19614g0.m93920m1(strM76683e).toString();
    }

    /* JADX INFO: renamed from: g */
    public static final ProxyResult m12390g() {
        String strM76683e = m12377b().m76683e("proxy", "");
        if (strM76683e == null || strM76683e.length() == 0) {
            return null;
        }
        AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
        defaultJson.m83166d();
        return (ProxyResult) defaultJson.m83163a(ProxyResult.Companion.serializer(), strM76683e);
    }

    /* JADX INFO: renamed from: k */
    public static final String m12398k(String str) {
        if (str == null) {
            str = "";
        }
        String string = C19614g0.m93920m1(str).toString();
        if (string.length() == 0) {
            return "";
        }
        String strM76683e = m12377b().m76683e("app_wxid_".concat(string), "");
        strM76683e.getClass();
        return C19614g0.m93920m1(strM76683e).toString();
    }

    /* JADX INFO: renamed from: i */
    public static final ProxyResult m12394i() {
        String strM76683e = m12377b().m76683e("serviceProxy", "");
        if (strM76683e == null || strM76683e.length() == 0) {
            return null;
        }
        AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
        defaultJson.m83166d();
        return (ProxyResult) defaultJson.m83163a(ProxyResult.Companion.serializer(), strM76683e);
    }

    /* JADX INFO: renamed from: j */
    public static final String m12396j() {
        String strM76683e = m12377b().m76683e("wx_id", "");
        strM76683e.getClass();
        return C19614g0.m93920m1(strM76683e).toString();
    }

    /* JADX INFO: renamed from: f */
    public static final void m12389f(String str) {
        m12377b().m76686i("device_id", str);
    }

    /* JADX INFO: renamed from: c */
    public static final String m12382c(String str) {
        if (C19614g0.m93923o0(str)) {
            str = NetworkUtil.NETWORK_CLASS_UNKNOWN;
        }
        return "wechat_msg_seqs_" + ((Object) str);
    }

    /* JADX INFO: renamed from: c */
    public static final C14796r m12381c() {
        return C14796r.m76678a("kv_0911");
    }

    /* JADX INFO: renamed from: a */
    public static final void m12375a(String str, String str2) {
        if (str == null) {
            str = "";
        }
        String string = C19614g0.m93920m1(str).toString();
        if (str2 == null) {
            str2 = "";
        }
        String string2 = C19614g0.m93920m1(str2).toString();
        if (string.length() <= 0 || string2.length() <= 0) {
            return;
        }
        m12377b().m76686i("app_wxid_".concat(string), string2);
    }

    /* JADX INFO: renamed from: h */
    public static final void m12393h(String str) {
        str.getClass();
        synchronized (C2767a.f13136a.m12000d()) {
            m12377b().m76686i("unconfirmed_login_app_id", C19614g0.m93920m1(str).toString());
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final String m12368a(String str, String str2, String str3) {
        Object next;
        Iterator it = C20803r.m97728o(str, str2, str3).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String str4 = (String) next;
            if (str4 != null && !C19614g0.m93923o0(str4)) {
                break;
            }
        }
        String str5 = (String) next;
        String string = str5 != null ? C19614g0.m93920m1(str5).toString() : null;
        return string == null ? "" : string;
    }

    /* JADX INFO: renamed from: b */
    public static final C14796r m12377b() {
        return (C14796r) f13451a.getValue();
    }

    /* JADX INFO: renamed from: d */
    public static final String m12384d() {
        String strM12386e = m12386e();
        return strM12386e.length() == 0 ? m12396j() : strM12386e;
    }

    /* JADX INFO: renamed from: b */
    public static final void m12379b(ProxyResult proxyResult) {
        proxyResult.getClass();
        C14796r c14796rM12377b = m12377b();
        AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
        defaultJson.m83166d();
        c14796rM12377b.m76686i("serviceProxy", defaultJson.m83164b(C15114a.m78173t(ProxyResult.Companion.serializer()), proxyResult));
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m12376a(String str) {
        str.getClass();
        return !C19614g0.m93923o0(str) && C15526s.m79938b(m12377b().m76683e("unconfirmed_login_app_id", ""), str);
    }

    /* JADX INFO: renamed from: a */
    public static final void m12374a(WxLoginRecord wxLoginRecord) {
        wxLoginRecord.getClass();
        if (C19614g0.m93923o0(wxLoginRecord.wxid) || C19614g0.m93923o0(wxLoginRecord.appId)) {
            return;
        }
        C14796r c14796rM12377b = m12377b();
        List listM12369a = m12369a(m12388f(), wxLoginRecord);
        AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
        defaultJson.m83166d();
        c14796rM12377b.m76686i("wechat_login_records", defaultJson.m83164b(C15114a.m78173t(new C16272f(WxLoginRecord.Companion.serializer())), listM12369a));
    }

    /* JADX INFO: renamed from: b */
    public static final String m12378b(String str, String str2) {
        str.getClass();
        str2.getClass();
        String strM76683e = m12377b().m76683e(str, str2);
        strM76683e.getClass();
        return strM76683e;
    }

    /* JADX INFO: renamed from: a */
    public static final void m12372a() {
        for (WxLoginRecord wxLoginRecord : m12388f()) {
            m12377b().m76688k("app_wxid_" + wxLoginRecord.appId);
            m12377b().m76688k(m12382c(wxLoginRecord.wxid));
            m12377b().m76688k(m12382c(wxLoginRecord.appId));
        }
        m12377b().m76688k("wechat_login_records");
    }

    /* JADX INFO: renamed from: a */
    public static final void m12373a(ProxyResult proxyResult) {
        proxyResult.getClass();
        C14796r c14796rM12377b = m12377b();
        AbstractC16581b defaultJson = SerializationExtsKt.getDefaultJson();
        defaultJson.m83166d();
        c14796rM12377b.m76686i("proxy", defaultJson.m83164b(C15114a.m78173t(ProxyResult.Companion.serializer()), proxyResult));
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m12367a(String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        return m12378b(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ List m12371a(List list, String str, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 30;
        }
        return m12370a(list, str, i10);
    }

    /* JADX INFO: renamed from: a */
    public static final List m12370a(List list, String str, int i10) {
        list.getClass();
        str.getClass();
        if (C19614g0.m93923o0(str) || i10 <= 0) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!C15526s.m79938b((String) obj, str)) {
                arrayList.add(obj);
            }
        }
        return C20771a0.m97558x0(C20771a0.m97549o0(arrayList, str), i10);
    }
}
