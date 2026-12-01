package com.baidu.p055ar;

import android.content.Context;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.util.Log;
import com.baidu.p055ar.arplay.core.engine.ARPDataInteraction;
import com.baidu.p055ar.arplay.core.engine.ARPEngine;
import com.baidu.p055ar.arplay.core.message.ARPMessage;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.analytics.pro.C11807bt;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.ar.ap */
/* JADX INFO: loaded from: classes.dex */
public class C2939ap implements ARPMessage.MessageHandler {

    /* JADX INFO: renamed from: hX */
    private ARPDataInteraction.InterfaceC2948c f14086hX = new ARPDataInteraction.InterfaceC2948c() { // from class: com.baidu.ar.ap.1
        @Override // com.baidu.p055ar.arplay.core.engine.ARPDataInteraction.InterfaceC2948c
        /* JADX INFO: renamed from: a */
        public void mo12994a(String str, int i10, String str2, String str3) {
            SurfaceTexture surfaceTextureM12880D = C2928ae.m12871aK().m12880D(str);
            if (surfaceTextureM12880D != null) {
                try {
                    if (C2928ae.m12871aK().m12879C(str) != i10) {
                        C2928ae.m12871aK().m12887a(str, i10);
                    }
                    surfaceTextureM12880D.updateTexImage();
                } catch (RuntimeException unused) {
                    C2928ae.m12871aK().m12887a(str, i10);
                }
            }
        }
    };
    private Context mContext;

    public C2939ap(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        C2957at.m13022c(applicationContext);
        m12989be();
    }

    /* JADX INFO: renamed from: G */
    private void m12984G(String str) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("type", str);
        handleMessage(1801, 0, map);
    }

    /* JADX INFO: renamed from: a */
    private void m12987a(HashMap<String, Object> map, int i10) {
        if (map == null) {
            return;
        }
        C2929af c2929af = new C2929af();
        if (map.get("url") != null) {
            c2929af.setUrl(C2956as.m13016a(map.get("url"), (String) null));
        }
        if (map.get("delay") != null) {
            c2929af.setDelay(((Float) map.get("delay")).floatValue());
        }
        if (map.get("id") != null) {
            c2929af.setId(C2956as.m13016a(map.get("id"), (String) null));
        }
        if (map.get("loop") != null) {
            int iIntValue = ((Integer) map.get("loop")).intValue();
            c2929af.m12902f(iIntValue);
            if (iIntValue <= 0) {
                c2929af.m12903k(true);
            }
        }
        if (map.get("target") != null) {
            c2929af.m12897E(C2956as.m13016a(map.get("target"), (String) null));
        }
        if (map.get("from_time") != null) {
            c2929af.m12901b(C2956as.m13014a(map.get("from_time"), 0));
        }
        if (i10 == 1001) {
            C2924aa.m12827aA().m12843a(c2929af, map);
            return;
        }
        if (i10 == 1003) {
            C2924aa.m12827aA().m12847b(c2929af, map);
            return;
        }
        if (i10 == 1005) {
            C2924aa.m12827aA().m12851c(c2929af, map);
        } else if (i10 == 1007) {
            C2924aa.m12827aA().m12853d(c2929af, map);
        } else {
            if (i10 != 1012) {
                return;
            }
            C2924aa.m12827aA().m12855e(c2929af, map);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m12988b(HashMap<String, Object> map, int i10) {
        if (map == null) {
            return;
        }
        C2933aj c2933aj = new C2933aj();
        if (map.get("url") != null) {
            c2933aj.setUrl(C2956as.m13016a(map.get("url"), (String) null));
        }
        if (map.get("id") != null) {
            c2933aj.setId(C2956as.m13016a(map.get("id"), (String) null));
        }
        if (map.get("texture_id") != null) {
            c2933aj.m12913h(C2956as.m13014a(map.get("texture_id"), -1));
        }
        if (map.get("loop") != null) {
            int iM13014a = C2956as.m13014a(map.get("loop"), 0);
            c2933aj.m12912f(C2956as.m13014a(map.get("loop"), 0));
            if (iM13014a <= 0) {
                c2933aj.m12914k(true);
            }
        }
        if (map.get("target") != null) {
            c2933aj.m12906E(C2956as.m13016a(map.get("target"), (String) null));
        }
        if (map.get("from_time") != null) {
            c2933aj.m12911b(C2956as.m13014a(map.get("from_time"), 0));
            Log.e("VideoTest", "bean fromTime: " + c2933aj.m12908aN());
        }
        if (i10 == 1021) {
            C2928ae.m12871aK().m12886a(c2933aj, map);
            return;
        }
        if (i10 == 1023) {
            C2928ae.m12871aK().m12891b(c2933aj, map);
        } else if (i10 == 1025) {
            C2928ae.m12871aK().m12893c(c2933aj, map);
        } else {
            if (i10 != 1027) {
                return;
            }
            C2928ae.m12871aK().m12894d(c2933aj, map);
        }
    }

    /* JADX INFO: renamed from: be */
    private void m12989be() {
        ARPEngine.getInstance().setVideoUpdateCallback(this.f14086hX);
    }

    /* JADX INFO: renamed from: e */
    private void m12990e(HashMap<String, Object> map) {
        if (map == null) {
            return;
        }
        String strM13016a = C2956as.m13016a(map.get("event_name"), "");
        C2962av.a aVar = new C2962av.a();
        if ("load_webview".equals(strM13016a)) {
            aVar.f14132gb = C2956as.m13014a(map.get("texture_id"), 0);
            aVar.width = C2956as.m13014a(map.get("width"), 0);
            aVar.height = C2956as.m13014a(map.get("height"), 0);
            aVar.url = C2956as.m13016a(map.get("url"), (String) null);
            aVar.f14133io = C2956as.m13014a(map.get("is_remote"), 0) == 1;
            C2963aw.m13047bi().m13061c(aVar);
            return;
        }
        if ("update_webview_js".equals(strM13016a)) {
            aVar.f14132gb = C2956as.m13014a(map.get("texture_id"), 0);
            aVar.f14134ip = C2956as.m13016a(map.get("js_code"), (String) null);
            C2963aw.m13047bi().m13063e(aVar);
        } else if ("load_native_webview".equals(strM13016a)) {
            aVar.url = C2956as.m13016a(map.get("url"), (String) null);
            aVar.f14133io = C2956as.m13014a(map.get("is_remote"), 0) == 1;
            C2963aw.m13047bi().m13062d(aVar);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m12991f(HashMap<String, Object> map) {
        if (map == null) {
            return;
        }
        C2932ai c2932ai = new C2932ai();
        if (map.get("type") != null) {
            c2932ai.setType(C2956as.m13014a(map.get("type"), 0));
        }
        if (map.get(C11807bt.f67070ba) != null) {
            c2932ai.m12905g(C2956as.m13014a(map.get(C11807bt.f67070ba), 0));
        }
        if (map.get("pattern") != null) {
            c2932ai.setPattern(C2956as.m13016a(map.get("pattern"), (String) null));
        }
        m12986a(c2932ai);
    }

    /* JADX INFO: renamed from: g */
    private void m12992g(HashMap<String, Object> map) {
        if (map == null) {
            return;
        }
        C2931ah c2931ah = new C2931ah();
        Object obj = map.get("number");
        if (obj != null) {
            c2931ah.m12904F((String) obj);
        }
        m12985a(c2931ah);
    }

    /* JADX INFO: renamed from: bd */
    public void m12993bd() {
        ARPMessage.getInstance().registerMessageHandler(0, this);
        ARPEngine.getInstance().initDataStore(this.mContext.getSharedPreferences("baiduar_lua_data_store", 0));
    }

    @Override // com.baidu.ar.arplay.core.message.ARPMessage.MessageHandler
    public void handleMessage(int i10, int i11, HashMap<String, Object> map) {
        switch (i10) {
            case 0:
                if (i11 == -2) {
                    C2928ae.m12871aK().m12888aB();
                    C2924aa.m12827aA().m12844aB();
                }
                break;
            case 8:
                ARPEngine.getInstance().onCaseLoadCompleted(map);
                break;
            case 9:
                ARPEngine.getInstance().onCaseUnloadCompleted();
                break;
            case 1001:
            case 1003:
            case 1005:
            case 1007:
            case ARPMessageType.MSG_TYPE_MUSIC_RESET /* 1012 */:
                m12987a(map, i10);
                break;
            case 1021:
            case 1023:
            case 1025:
            case 1027:
                m12988b(map, i10);
                break;
            case 1401:
                m12992g(map);
                break;
            case 1501:
                m12991f(map);
                break;
            case 1901:
                m12990e(map);
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m12986a(C2932ai c2932ai) {
        m12984G("vibrate");
        int type = c2932ai.getType();
        if (type == 0) {
            C2927ad.m12863b(this.mContext).m12864a(c2932ai.getInterval());
            return;
        }
        if (type != 1) {
            return;
        }
        long[] jArr = null;
        String[] strArrSplit = c2932ai.getPattern() != null ? c2932ai.getPattern().split(SystemInfoUtil.COMMA) : null;
        if (strArrSplit != null && strArrSplit.length > 0) {
            int length = strArrSplit.length;
            jArr = new long[length];
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    jArr[i10] = Long.parseLong(strArrSplit[i10]);
                } catch (NumberFormatException e10) {
                    e10.printStackTrace();
                }
            }
        }
        C2927ad.m12863b(this.mContext).m12865a(jArr);
    }

    /* JADX INFO: renamed from: a */
    private void m12985a(C2931ah c2931ah) {
        m12984G("phone_call");
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setFlags(268435456);
        intent.setData(Uri.parse("tel:" + c2931ah.getNumber()));
        if (intent.resolveActivity(this.mContext.getPackageManager()) != null) {
            this.mContext.startActivity(intent);
        }
    }
}
