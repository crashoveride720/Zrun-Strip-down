package com.baidu.navisdk.ugc.eventdetails.control;

import android.annotation.SuppressLint;
import android.os.Handler;
import com.baidu.navisdk.cmdrequest.C4526b;
import com.baidu.navisdk.cmdrequest.C4538i;
import com.baidu.navisdk.cmdrequest.InterfaceC4527c;
import com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.module.cloudconfig.C5042d;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.C7325a;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.p055ar.constants.HttpConstants;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11807bt;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.control.c */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6484c implements CmdGeneralHttpRequestFunc.InterfaceC4532b {

    /* JADX INFO: renamed from: a */
    protected StringBuffer f30031a = new StringBuffer();

    /* JADX INFO: renamed from: b */
    protected List<InterfaceC7339m> f30032b = new ArrayList();

    /* JADX INFO: renamed from: a */
    public abstract void mo31795a() throws UnsupportedEncodingException;

    /* JADX INFO: renamed from: a */
    public void m31809a(Handler handler, int i10) {
        C4538i c4538i = new C4538i(InterfaceC4527c.K_COMMAND_KEY_GENERAL_HTTPREQUEST_FUNC, 7, handler, i10, 10000);
        CmdGeneralHttpRequestFunc.m20079a(c4538i, this);
        C4526b.m20057a().m20064a(c4538i);
    }

    @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
    @SuppressLint({"DefaultLocale"})
    public List<InterfaceC7339m> getRequestParams() {
        try {
            this.f30032b.add(new C7336j(MapItem.KEY_ITEM_SID, String.valueOf(1)));
            this.f30031a.append("&sid=");
            this.f30031a.append(URLEncoder.encode(String.valueOf(1), DataUtil.UTF8));
            this.f30032b.add(new C7336j("cuid", C7261e0.m38054e()));
            this.f30031a.append("&cuid=");
            this.f30031a.append(URLEncoder.encode(C7261e0.m38054e(), DataUtil.UTF8));
            this.f30032b.add(new C7336j(C11807bt.f67116x, String.valueOf(0)));
            this.f30031a.append("&os=");
            this.f30031a.append(URLEncoder.encode(String.valueOf(0), DataUtil.UTF8));
            String strValueOf = String.valueOf(C7261e0.m38062i());
            this.f30032b.add(new C7336j("osv", strValueOf));
            this.f30031a.append("&osv=");
            this.f30031a.append(URLEncoder.encode(strValueOf, DataUtil.UTF8));
            this.f30032b.add(new C7336j("sv", C7261e0.m38065k()));
            this.f30031a.append("&sv=");
            this.f30031a.append(URLEncoder.encode(C7261e0.m38065k(), DataUtil.UTF8));
            C7325a.m38526a(this.f30032b);
            mo31795a();
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_EventDetailsHttp", "getRequestParams: " + this.f30031a.toString());
            }
            this.f30032b.add(new C7336j(HttpConstants.SIGN, JNITrajectoryControl.sInstance.getUrlParamsSign(C5042d.m23170a(this.f30032b))));
            return this.f30032b;
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
    public int getRequestType() {
        return 1;
    }

    @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
    public boolean parseResponseJSON(JSONObject jSONObject) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (!enumC7268i.m38120d()) {
            return true;
        }
        enumC7268i.m38122e("UgcModule_EventDetailsHttp", "parseResponseJSON: " + jSONObject.toString());
        return true;
    }

    @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
    /* JADX INFO: renamed from: a */
    public void mo20083a(byte[] bArr) {
    }
}
