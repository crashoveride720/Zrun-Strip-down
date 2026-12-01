package com.baidu.p055ar;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.p055ar.lua.LuaMsgListener;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.fv */
/* JADX INFO: loaded from: classes.dex */
public class C3143fv {

    /* JADX INFO: renamed from: F */
    private C3140fs f14928F;

    /* JADX INFO: renamed from: sB */
    private InterfaceC3141ft f14929sB;

    /* JADX INFO: renamed from: tK */
    private LuaMsgListener f14930tK;

    /* JADX INFO: renamed from: tL */
    private DefinedLuaListener f14931tL;

    public C3143fv(C3140fs c3140fs) {
        if (c3140fs == null) {
            return;
        }
        this.f14928F = c3140fs;
        m13752ej();
        if (this.f14930tK == null) {
            this.f14930tK = new LuaMsgListener() { // from class: com.baidu.ar.fv.1
                @Override // com.baidu.p055ar.lua.LuaMsgListener
                public List<String> getMsgKeyListened() {
                    return Arrays.asList("id", "event_name");
                }

                @Override // com.baidu.p055ar.lua.LuaMsgListener
                public void onLuaMessage(HashMap<String, Object> map) {
                    if (C3143fv.this.f14931tL == null || C3143fv.this.m13753j(map)) {
                        return;
                    }
                    C3143fv.this.m13754k(map);
                }
            };
        }
        if (c3140fs.m13748ei() != null) {
            c3140fs.m13748ei().addLuaMsgListener(this.f14930tK);
        }
    }

    /* JADX INFO: renamed from: ej */
    private void m13752ej() {
        InterfaceC3141ft interfaceC3141ft = new InterfaceC3141ft() { // from class: com.baidu.ar.fv.2
            @Override // com.baidu.p055ar.InterfaceC3141ft
            /* JADX INFO: renamed from: a */
            public void mo13283a(int i10, int i11, HashMap<String, Object> map) {
                if (i10 != 1301 || C3143fv.this.f14931tL == null) {
                    return;
                }
                int iIntValue = ((Integer) map.get("type")).intValue();
                C3143fv.this.f14931tL.onOpenUrl((String) map.get("url"), iIntValue, map);
            }

            @Override // com.baidu.p055ar.InterfaceC3141ft
            /* JADX INFO: renamed from: q */
            public List<Integer> mo13284q() {
                return Arrays.asList(1301);
            }
        };
        this.f14929sB = interfaceC3141ft;
        this.f14928F.m13746c(interfaceC3141ft);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public boolean m13753j(HashMap<String, Object> map) {
        String str = (String) map.get("event_name");
        if (TextUtils.isEmpty(str) || !"camera_switch".equals(str)) {
            return false;
        }
        String str2 = (String) map.get("camera_action");
        Log.d("LuaMsgHelper", "swichCameraByEvent cameraFace = " + str2);
        if ("front".equals(str2)) {
            this.f14931tL.onRequireSwitchCamera(1);
        } else {
            boolean zEquals = "back".equals(str2);
            DefinedLuaListener definedLuaListener = this.f14931tL;
            if (zEquals) {
                definedLuaListener.onRequireSwitchCamera(0);
            } else {
                definedLuaListener.onRequireSwitchCamera(-1);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public boolean m13754k(HashMap<String, Object> map) {
        int iM13014a = C2956as.m13014a(map.get("id"), -1);
        Log.d("LuaMsgHelper", "switchCameraById id = " + iM13014a);
        if (iM13014a != 10202) {
            return false;
        }
        this.f14931tL.onRequireSwitchCamera(-1);
        return true;
    }

    public void release() {
        C3140fs c3140fs = this.f14928F;
        if (c3140fs != null) {
            if (this.f14930tK != null) {
                c3140fs.m13748ei().removeLuaMsgListener(this.f14930tK);
                this.f14930tK = null;
            }
            InterfaceC3141ft interfaceC3141ft = this.f14929sB;
            if (interfaceC3141ft != null) {
                this.f14928F.m13747d(interfaceC3141ft);
                this.f14929sB = null;
            }
            this.f14928F = null;
        }
        this.f14931tL = null;
    }

    public void setDefinedLuaListener(DefinedLuaListener definedLuaListener) {
        this.f14931tL = definedLuaListener;
    }
}
