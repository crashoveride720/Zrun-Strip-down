package com.baidu.p055ar;

import android.content.Context;
import com.baidu.p055ar.arplay.core.message.ARPMessage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.fs */
/* JADX INFO: loaded from: classes.dex */
public class C3140fs extends C2939ap {

    /* JADX INFO: renamed from: bi */
    private boolean f14924bi;

    /* JADX INFO: renamed from: kp */
    private C3142fu f14925kp;

    /* JADX INFO: renamed from: tI */
    private List<WeakReference<InterfaceC3141ft>> f14926tI;

    public C3140fs(Context context) {
        super(context);
        this.f14926tI = Collections.synchronizedList(new ArrayList());
        this.f14924bi = false;
        m12993bd();
        C3142fu c3142fu = new C3142fu();
        this.f14925kp = c3142fu;
        c3142fu.setContext(context);
        m13746c(this.f14925kp);
    }

    /* JADX INFO: renamed from: b */
    private synchronized boolean m13743b(int i10, int i11, HashMap<String, Object> map) {
        try {
            if (i10 == 1001) {
                map.put("audio_status", "audio_play");
                return true;
            }
            if (i10 == 1003) {
                map.put("audio_status", "audio_pause");
                return true;
            }
            if (i10 == 1005) {
                map.put("audio_status", "audio_resume");
                return true;
            }
            if (i10 == 1007) {
                map.put("audio_status", "audio_stop");
                return true;
            }
            if (i10 != 1012) {
                return false;
            }
            map.put("audio_status", "audio_reset");
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: aK */
    public void m13744aK(String str) {
        ARPMessage.getInstance().sendLuaScriptToEngine(str);
    }

    /* JADX INFO: renamed from: c */
    public synchronized boolean m13746c(InterfaceC3141ft interfaceC3141ft) {
        List<WeakReference<InterfaceC3141ft>> list = this.f14926tI;
        if (list == null) {
            return false;
        }
        for (WeakReference<InterfaceC3141ft> weakReference : list) {
            if (weakReference.get() != null && weakReference.get().equals(interfaceC3141ft)) {
                return false;
            }
        }
        C3264kf.m14459c("EngineMsgBridge", "addEngineMsgListener engineMsgListener = " + interfaceC3141ft.hashCode());
        return this.f14926tI.add(new WeakReference<>(interfaceC3141ft));
    }

    /* JADX INFO: renamed from: d */
    public synchronized boolean m13747d(InterfaceC3141ft interfaceC3141ft) {
        List<WeakReference<InterfaceC3141ft>> list = this.f14926tI;
        if (list == null) {
            return false;
        }
        for (WeakReference<InterfaceC3141ft> weakReference : list) {
            if (weakReference.get() != null && weakReference.get().equals(interfaceC3141ft)) {
                C3264kf.m14459c("EngineMsgBridge", "removeEngineMsgListener engineMsgListener = " + interfaceC3141ft.hashCode());
                boolean zRemove = this.f14926tI.remove(weakReference);
                weakReference.clear();
                return zRemove;
            }
        }
        return false;
    }

    public synchronized void destroy() {
        try {
            C3142fu c3142fu = this.f14925kp;
            if (c3142fu != null) {
                c3142fu.destroy();
                this.f14925kp = null;
            }
            List<WeakReference<InterfaceC3141ft>> list = this.f14926tI;
            if (list != null) {
                Iterator<WeakReference<InterfaceC3141ft>> it = list.iterator();
                while (it.hasNext()) {
                    it.next().clear();
                }
                this.f14926tI.clear();
                this.f14926tI = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: ei */
    public C3142fu m13748ei() {
        return this.f14925kp;
    }

    @Override // com.baidu.p055ar.C2939ap, com.baidu.ar.arplay.core.message.ARPMessage.MessageHandler
    public synchronized void handleMessage(int i10, int i11, HashMap<String, Object> map) {
        InterfaceC3141ft interfaceC3141ft;
        try {
            C3264kf.m14459c("EngineMsgBridge", "handleMessage aMessageType = " + i10 + " && aMessageID = " + i11);
            if (this.f14924bi && m13743b(i10, i11, map)) {
                i10 = 1901;
            } else if (i10 != 8200) {
                super.handleMessage(i10, i11, map);
            }
            if (this.f14926tI == null) {
                return;
            }
            for (int i12 = 0; i12 < this.f14926tI.size(); i12++) {
                WeakReference<InterfaceC3141ft> weakReference = this.f14926tI.get(i12);
                if (weakReference != null && (interfaceC3141ft = weakReference.get()) != null && interfaceC3141ft.mo13284q() != null) {
                    Iterator<Integer> it = interfaceC3141ft.mo13284q().iterator();
                    while (it.hasNext()) {
                        if (i10 == it.next().intValue()) {
                            interfaceC3141ft.mo13283a(i10, i11, map);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void setUserPlayAudio(boolean z10) {
        this.f14924bi = z10;
    }

    /* JADX INFO: renamed from: b */
    public void m13745b(int i10, HashMap<String, Object> map) {
        ARPMessage.getInstance().sendMessage(i10, map);
    }
}
