package com.baidu.navisdk.comapi.tts;

import android.content.Context;
import android.content.SharedPreferences;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.module.cloudconfig.config.jarvis.C5040b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.voicesquare.coupling.copy.apibase.VoiceSwitchListener;
import com.baidu.voicesquare.interfaces.VoiceInterfaceImplProxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import org.json.JSONException;
import org.json.JSONObject;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4623e {

    /* JADX INFO: renamed from: f */
    public static final b f22099f = new b(null);

    /* JADX INFO: renamed from: g */
    private static final InterfaceC20227i<C4623e> f22100g = C20228j.m95604b(EnumC20229k.SYNCHRONIZED, a.f22106a);

    /* JADX INFO: renamed from: a */
    private volatile boolean f22101a;

    /* JADX INFO: renamed from: b */
    private volatile Map<String, String> f22102b;

    /* JADX INFO: renamed from: c */
    private final Object f22103c;

    /* JADX INFO: renamed from: d */
    private final ArrayList<InterfaceC4620b> f22104d;

    /* JADX INFO: renamed from: e */
    private final VoiceSwitchListener f22105e;

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.e$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C4623e> {

        /* JADX INFO: renamed from: a */
        public static final a f22106a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4623e invoke() {
            C4623e c4623e = new C4623e(null);
            c4623e.m20747c();
            VoiceInterfaceImplProxy voiceInterfaceImplProxyM21165o = C4678c.m21147p().m21165o();
            if (voiceInterfaceImplProxyM21165o != null) {
                voiceInterfaceImplProxyM21165o.addVoiceSwitchListener(c4623e.f22105e);
            }
            return c4623e;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.e$c */
    public static final class c implements VoiceSwitchListener {
        public c(C4623e c4623e) {
        }
    }

    private C4623e() {
        this.f22102b = new HashMap();
        this.f22103c = new Object();
        this.f22104d = new ArrayList<>();
        this.f22105e = new c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public final void m20747c() {
        Context contextM20959a = C4665a.m20958c().m20959a();
        if (contextM20959a == null) {
            return;
        }
        boolean z10 = false;
        SharedPreferences sharedPreferences = contextM20959a.getSharedPreferences("_navi_sdk_pres_", 0);
        if (sharedPreferences == null) {
            return;
        }
        boolean z11 = sharedPreferences.getBoolean("tts_voice_is_virtual_human_mode", false);
        String string = sharedPreferences.getString("tts_voice_virtual_human_res_path", "");
        String string2 = sharedPreferences.getString("tts_voice_virtual_human_res_config", "");
        HashMap map = new HashMap();
        EnumC7268i enumC7268i = EnumC7268i.TTS;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("TTSVirtualHumanControl", "parseVirtualHumanSp: " + string2 + ", " + string);
        }
        if (string != null && string.length() != 0 && string2 != null && string2.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(string2);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString = jSONObject.optString(next, "");
                    if (strOptString != null && strOptString.length() != 0) {
                        next.getClass();
                        map.put(next, string + '/' + strOptString);
                    }
                }
            } catch (JSONException e10) {
                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38108a("Create virtual human config json exception!", e10);
                }
            }
        }
        z10 = z11;
        synchronized (this.f22103c) {
            this.f22101a = z10;
            this.f22102b = map;
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m20749a(String str, String str2) {
        str2.getClass();
        if (str == null || str.length() == 0) {
            return null;
        }
        String strM21021b = C4666b.m21021b(str, str2);
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("VirtualHumanControl", "getDigitalHumanResPath:" + str + "-> " + str2 + ':' + strM21021b);
        }
        return strM21021b;
    }

    /* JADX INFO: renamed from: b */
    public final void m20752b(InterfaceC4620b interfaceC4620b) {
        interfaceC4620b.getClass();
        synchronized (this.f22104d) {
            try {
                if (this.f22104d.contains(interfaceC4620b)) {
                    this.f22104d.remove(interfaceC4620b);
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.e$b */
    public static final class b {
        public /* synthetic */ b(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4623e m20753a() {
            return (C4623e) C4623e.f22100g.getValue();
        }

        private b() {
        }
    }

    public /* synthetic */ C4623e(C15509j c15509j) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public final String m20748a(String str) {
        String str2;
        if (str != null && str.length() != 0) {
            synchronized (this.f22103c) {
                str2 = this.f22102b.get(str);
            }
            return str2;
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public final boolean m20751a() {
        boolean z10;
        synchronized (this.f22103c) {
            z10 = this.f22101a && C5040b.f24066g.m23159a().m23156b();
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m20750a(InterfaceC4620b interfaceC4620b) {
        interfaceC4620b.getClass();
        synchronized (this.f22104d) {
            try {
                if (!this.f22104d.contains(interfaceC4620b)) {
                    this.f22104d.add(interfaceC4620b);
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
