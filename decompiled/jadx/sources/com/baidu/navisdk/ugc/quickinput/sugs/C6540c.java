package com.baidu.navisdk.ugc.quickinput.sugs;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.baidu.navisdk.cmdrequest.C4526b;
import com.baidu.navisdk.cmdrequest.C4538i;
import com.baidu.navisdk.cmdrequest.C4539j;
import com.baidu.navisdk.cmdrequest.InterfaceC4527c;
import com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.module.cloudconfig.C5042d;
import com.baidu.navisdk.ugc.report.data.datarepository.C6568j;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.p055ar.constants.HttpConstants;
import com.umeng.analytics.pro.C11807bt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.quickinput.sugs.c */
/* JADX INFO: loaded from: classes2.dex */
class C6540c {

    /* JADX INFO: renamed from: a */
    private c f30736a;

    /* JADX INFO: renamed from: b */
    private Handler f30737b;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.quickinput.sugs.c$a */
    public class a extends HandlerC7426a {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            C6568j c6568jM32592a;
            Log.e("UgcModule_Sug", "onMessage:" + message.toString());
            if (message.what != 1) {
                return;
            }
            if (message.arg1 == 0) {
                c6568jM32592a = C6540c.this.m32592a((JSONObject) ((C4539j) message.obj).f21758b);
            } else {
                c6568jM32592a = null;
            }
            if (C6540c.this.f30736a != null) {
                C6540c.this.f30736a.mo32598a(c6568jM32592a);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.quickinput.sugs.c$b */
    public class b implements CmdGeneralHttpRequestFunc.InterfaceC4532b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f30739a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f30740b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f30741c;

        public b(String str, int i10, int i11) {
            this.f30739a = str;
            this.f30740b = i10;
            this.f30741c = i11;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        /* JADX INFO: renamed from: a */
        public void mo20083a(byte[] bArr) {
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public List<InterfaceC7339m> getRequestParams() {
            return C6540c.this.m32594b(this.f30739a, this.f30740b, this.f30741c);
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public int getRequestType() {
            return 1;
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public String getUrl() {
            return C7326b.m38528d().m38534b("UgcSugs");
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public boolean parseResponseJSON(JSONObject jSONObject) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.quickinput.sugs.c$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo32598a(C6568j c6568j);
    }

    public C6540c(c cVar) {
        this.f30736a = cVar;
        m32595b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public C6568j m32592a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("errno", 0);
        if (iOptInt != 0) {
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcModule_Sug", String.format(Locale.getDefault(), "parseSugResponseJson errno:%d, %s", Integer.valueOf(iOptInt), jSONObject.optString("errmsg", null)));
            }
            return null;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("data");
            if (jSONObject2 == null) {
                return null;
            }
            C6568j c6568j = new C6568j();
            c6568j.m32819b(jSONObject2.optInt("reqidx", -1));
            c6568j.m32816a(jSONObject2.optString("word", ""));
            JSONArray jSONArray = jSONObject2.getJSONArray("tags");
            if (jSONArray == null) {
                c6568j.m32819b(-1);
                return c6568j;
            }
            int length = jSONArray.length();
            String[] strArr = new String[length];
            for (int i10 = 0; i10 < length; i10++) {
                strArr[i10] = jSONArray.getString(i10);
            }
            c6568j.m32817a(strArr);
            return c6568j;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public List<InterfaceC7339m> m32594b(String str, int i10, int i11) {
        ArrayList arrayList = new ArrayList(6);
        arrayList.add(new C7336j("word", str));
        arrayList.add(new C7336j("reqidx", String.valueOf(i10)));
        arrayList.add(new C7336j("type", String.valueOf(i11)));
        arrayList.add(new C7336j(HttpConstants.SIGN, JNITrajectoryControl.sInstance.getUrlParamsSign(C5042d.m23170a(arrayList))));
        arrayList.add(new C7336j("sv", C7261e0.m38065k()));
        arrayList.add(new C7336j(C11807bt.f67116x, String.valueOf(0)));
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UgcModule", "sug request params: " + Arrays.toString(arrayList.toArray()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public void m32597a(String str, int i10, int i11) {
        C4538i c4538i = new C4538i(InterfaceC4527c.K_COMMAND_KEY_GENERAL_HTTPREQUEST_FUNC, 7, this.f30737b, 1, 2000);
        CmdGeneralHttpRequestFunc.m20079a(c4538i, new b(str, i10, i11));
        C4526b.m20057a().m20064a(c4538i);
    }

    /* JADX INFO: renamed from: b */
    private void m32595b() {
        this.f30737b = new a("UGCSUG");
    }

    /* JADX INFO: renamed from: a */
    public void m32596a() {
        Handler handler = this.f30737b;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f30737b = null;
        }
        this.f30736a = null;
    }
}
