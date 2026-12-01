package com.baidu.navisdk.module.newguide.settings;

import android.text.TextUtils;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.jni.nativeif.JNITrajectoryControl;
import com.baidu.navisdk.module.cloudconfig.C5042d;
import com.baidu.navisdk.module.newguide.settings.voice.C5176c;
import com.baidu.navisdk.module.vehiclemanager.C5369b;
import com.baidu.navisdk.p169vi.VDeviceAPI;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.voicesquare.coupling.copy.apibase.VoiceDownloadListener;
import com.baidu.voicesquare.coupling.copy.apibase.VoiceSwitchListener;
import com.baidu.voicesquare.interfaces.VoiceInterfaceImplProxy;
import com.iflytek.sparkchain.utils.DataUtil;
import com.umeng.analytics.pro.C11807bt;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.C15509j;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5143g {

    /* JADX INFO: renamed from: e */
    public static final a f24844e = new a(null);

    /* JADX INFO: renamed from: a */
    private final C4750d<ArrayList<C5176c>> f24845a = new C4750d<>();

    /* JADX INFO: renamed from: b */
    private final C4750d<C5176c> f24846b = new C4750d<>();

    /* JADX INFO: renamed from: c */
    private final VoiceDownloadListener f24847c = new b(this);

    /* JADX INFO: renamed from: d */
    private final VoiceSwitchListener f24848d = new c(this);

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.g$b */
    public static final class b implements VoiceDownloadListener {
        public b(C5143g c5143g) {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.g$c */
    public static final class c implements VoiceSwitchListener {
        public c(C5143g c5143g) {
        }
    }

    /* JADX INFO: renamed from: a */
    private final C5176c m23984a(String str) {
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
        if (voiceInterfaceImplProxyM21165o == null) {
            return null;
        }
        if (TextUtils.equals(str, "putonghua99")) {
            C5176c c5176cM24362a = C5176c.f25107Z.m24362a();
            c5176cM24362a.m24348b().m24369b(6);
            return c5176cM24362a;
        }
        C5176c.b bVar = C5176c.f25107Z;
        String downloadedVoiceInfoJson = voiceInterfaceImplProxyM21165o.getDownloadedVoiceInfoJson(str);
        downloadedVoiceInfoJson.getClass();
        C5176c c5176cM24363a = bVar.m24363a(downloadedVoiceInfoJson);
        if (c5176cM24363a == null) {
            return null;
        }
        c5176cM24363a.m24348b().m24369b(6);
        c5176cM24363a.m24348b().m24368a(100);
        return c5176cM24363a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m23988b(ArrayList<C5176c> arrayList) {
        if (arrayList != null) {
            VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
            String currentVoice = voiceInterfaceImplProxyM21165o != null ? voiceInterfaceImplProxyM21165o.getCurrentVoice() : null;
            C5176c c5176cM24364a = C5176c.f25107Z.m24364a(arrayList, currentVoice);
            if (c5176cM24364a != null) {
                c5176cM24364a.m24348b().m24369b(6);
                arrayList.remove(c5176cM24364a);
                arrayList.add(0, c5176cM24364a);
            } else {
                C5176c c5176cM23984a = m23984a(currentVoice);
                if (c5176cM23984a != null) {
                    arrayList.add(0, c5176cM23984a);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final void m23990c(ArrayList<C5176c> arrayList) {
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
        String currentVoice = voiceInterfaceImplProxyM21165o != null ? voiceInterfaceImplProxyM21165o.getCurrentVoice() : null;
        if (arrayList != null) {
            for (C5176c c5176c : arrayList) {
                if (TextUtils.equals(currentVoice, c5176c.m24350c())) {
                    c5176c.m24348b().m24369b(6);
                    c5176c.m24348b().m24368a(100);
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m23991e() {
        VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
        if (voiceInterfaceImplProxyM21165o != null) {
            voiceInterfaceImplProxyM21165o.addVoiceDownloadListener(this.f24847c);
            voiceInterfaceImplProxyM21165o.addVoiceSwitchListener(this.f24848d);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m23995d() {
        try {
            m23994c();
        } catch (Throwable th2) {
            if (EnumC7268i.PRO_NAV.m38117c()) {
                EnumC7268i.PRO_NAV.m38108a("start voice", th2);
            }
        }
        m23991e();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.g$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final HashMap<String, String> m23998a() {
            ArrayList arrayList = new ArrayList();
            try {
                String strM21059g = C4666b.m21059g();
                if (strM21059g == null) {
                    strM21059g = "";
                }
                arrayList.add(new C7336j("bduss", strM21059g));
                arrayList.add(new C7336j("cuid", URLEncoder.encode(C7261e0.m38054e(), DataUtil.UTF8)));
                arrayList.add(new C7336j(C11807bt.f67116x, "0"));
                arrayList.add(new C7336j("sv", URLEncoder.encode(C7261e0.m38065k(), DataUtil.UTF8)));
                arrayList.add(new C7336j(HttpConstants.HTTP_ENGINE_VERSION, String.valueOf(C4666b.m20971I())));
                arrayList.add(new C7336j("mb", URLEncoder.encode(VDeviceAPI.getPhoneType() + "", DataUtil.UTF8)));
                arrayList.add(new C7336j("osv", URLEncoder.encode(VDeviceAPI.getOsVersion(), DataUtil.UTF8)));
                int iMo21370c = C5369b.m25766i().mo21370c();
                int i10 = 2;
                if (iMo21370c != 1) {
                    if (iMo21370c != 2) {
                        i10 = iMo21370c != 3 ? 1 : 4;
                    } else {
                        i10 = 3;
                    }
                } else if (C5369b.m25766i().mo21374g()) {
                }
                arrayList.add(new C7336j("source", String.valueOf(i10)));
                arrayList.add(new C7336j(HttpConstants.SIGN, JNITrajectoryControl.sInstance.getUrlParamsSign(C5042d.m23170a(arrayList))));
            } catch (Exception unused) {
            }
            HashMap<String, String> mapM38542a = C7329c.m38542a(arrayList);
            mapM38542a.getClass();
            return mapM38542a;
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public final ArrayList<C5176c> m23996a(int i10, String str) {
            int i11;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSettingVoiceRepository", "fetchBeans " + str);
            }
            try {
                i11 = new JSONObject(str).getInt("errno");
            } catch (JSONException e10) {
                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("RGSettingVoiceRepository", "errno ! " + e10);
                    e10.printStackTrace();
                }
                i11 = -1;
            }
            if (i11 != 0) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str).getJSONObject("data");
                C5176c.b bVar = C5176c.f25107Z;
                String string = jSONObject.getString("top");
                string.getClass();
                return bVar.m24366c(string);
            } catch (JSONException e11) {
                EnumC7268i.PRO_NAV.m38122e("RGSettingVoiceRepository", "e = " + e11);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final C4750d<ArrayList<C5176c>> m23993b() {
        return this.f24845a;
    }

    /* JADX INFO: renamed from: c */
    public final void m23994c() {
        C7328b.m38537a().mo18692a(C7326b.m38528d().m38534b("settingVoiceSquare"), f24844e.m23998a(), new d(), null);
    }

    /* JADX INFO: renamed from: a */
    public final C4750d<C5176c> m23992a() {
        return this.f24846b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m23986a(ArrayList<C5176c> arrayList) {
        if (arrayList != null) {
            if (arrayList.size() >= 3) {
                arrayList.add(1, C5176c.f25107Z.m24362a());
            } else {
                arrayList.add(C5176c.f25107Z.m24362a());
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.g$d */
    public static final class d extends AbstractC7333g {
        public d() {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            str.getClass();
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSettingVoiceRepository", "onSuccess, statusCode = " + i10 + ", responseString = " + str);
            }
            ArrayList<C5176c> arrayListM23996a = C5143g.f24844e.m23996a(i10, str);
            C5143g.this.m23990c(arrayListM23996a);
            C5143g.this.m23986a(arrayListM23996a);
            C5143g.this.m23988b(arrayListM23996a);
            C5143g.this.m23993b().setValue(arrayListM23996a);
            VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
            String currentVoice = voiceInterfaceImplProxyM21165o != null ? voiceInterfaceImplProxyM21165o.getCurrentVoice() : null;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSettingVoiceRepository", "onSuccess list = " + arrayListM23996a);
            }
            C5143g.this.m23992a().setValue(C5176c.f25107Z.m24364a(arrayListM23996a, currentVoice));
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGSettingVoiceRepository", "onFail, statusCode = " + i10 + ", responseString = " + str);
            }
        }
    }
}
