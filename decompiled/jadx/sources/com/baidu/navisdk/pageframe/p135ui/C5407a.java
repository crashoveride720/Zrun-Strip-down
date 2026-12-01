package com.baidu.navisdk.pageframe.p135ui;

import android.app.Activity;
import android.text.TextUtils;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.framework.data.C4668a;
import com.baidu.navisdk.logicframe.LogicFunc;
import com.baidu.navisdk.logicframe.LogicService;
import com.baidu.navisdk.pageframe.logic.BNLogicFrame;
import com.baidu.navisdk.pageframe.store.data.C5403b;
import com.baidu.navisdk.pageframe.store.data.C5404c;
import com.baidu.navisdk.pageframe.store.p134i.InterfaceC5406b;
import com.baidu.navisdk.uiframe.state.AbstractC7248b;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.pageframe.ui.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5407a extends AbstractC7248b {

    /* JADX INFO: renamed from: g */
    private final InterfaceC5406b f26387g;

    /* JADX INFO: renamed from: h */
    private final BNLogicFrame f26388h;

    public C5407a(Activity activity, String str, C4668a c4668a, InterfaceC5406b interfaceC5406b, BNLogicFrame bNLogicFrame) {
        super(activity, str, c4668a);
        this.f26388h = bNLogicFrame;
        this.f26387g = interfaceC5406b;
        if (interfaceC5406b != null) {
            interfaceC5406b.mo25955a(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public <T extends C5403b> T m25968b(Class<T> cls) {
        BNLogicFrame bNLogicFrame = this.f26388h;
        if (bNLogicFrame != null) {
            return (T) bNLogicFrame.m25950a((Class) cls);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public <T extends C5404c> T mo25969c(Class<T> cls) {
        InterfaceC5406b interfaceC5406b = this.f26387g;
        if (interfaceC5406b != null) {
            return (T) interfaceC5406b.mo25952a(cls);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r6v10, types: [com.baidu.navisdk.context.business.a] */
    /* JADX INFO: renamed from: d */
    public C4330h m25970d(String str) {
        try {
            URI uri = new URI(str);
            String scheme = uri.getScheme();
            String authority = uri.getAuthority();
            int i10 = Integer.parseInt(uri.getRawPath().substring(1));
            C4323a c4323aM19123a = "ui".equals(scheme) ? m20786j().m19141e(authority).m19123a(i10) : this.f26388h.m21129l().m20786j().m19141e(authority).m19123a(i10);
            String query = uri.getQuery();
            if (TextUtils.isEmpty(query)) {
                return c4323aM19123a.m19126a();
            }
            String strTrim = query.split("=", 2)[1].trim();
            if (TextUtils.isEmpty(strTrim)) {
                return c4323aM19123a.m19126a();
            }
            JSONObject jSONObject = new JSONObject(strTrim);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                c4323aM19123a.m19132b(next, jSONObject.opt(next));
            }
            return c4323aM19123a.m19126a();
        } catch (URISyntaxException e10) {
            e = e10;
            EnumC7268i.PRO_NAV.m38118d("execApi fail : " + e.getLocalizedMessage());
            return null;
        } catch (JSONException e11) {
            e = e11;
            EnumC7268i.PRO_NAV.m38118d("execApi fail : " + e.getLocalizedMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public <T extends LogicService> T m25971e(String str) {
        BNLogicFrame bNLogicFrame = this.f26388h;
        if (bNLogicFrame != null) {
            return (T) bNLogicFrame.m21970d(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public <T extends LogicFunc> T m25972f(String str) {
        BNLogicFrame bNLogicFrame = this.f26388h;
        if (bNLogicFrame != null) {
            return (T) bNLogicFrame.m21969c(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public BNLogicFrame m25973l() {
        return this.f26388h;
    }
}
