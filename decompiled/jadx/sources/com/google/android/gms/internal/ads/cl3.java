package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import com.baidu.mapapi.UIMsg;
import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.voicelib.common.VoiceErrorCode;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class cl3 implements yj3 {

    /* JADX INFO: renamed from: a */
    public final Object f45398a;

    /* JADX INFO: renamed from: b */
    public final dl3 f45399b;

    /* JADX INFO: renamed from: c */
    public final ml3 f45400c;

    /* JADX INFO: renamed from: d */
    public final tj3 f45401d;

    /* JADX INFO: renamed from: e */
    public final boolean f45402e;

    public cl3(Object obj, dl3 dl3Var, ml3 ml3Var, tj3 tj3Var, boolean z10) {
        this.f45398a = obj;
        this.f45399b = dl3Var;
        this.f45400c = ml3Var;
        this.f45401d = tj3Var;
        this.f45402e = z10;
    }

    /* JADX INFO: renamed from: i */
    public static String m47831i(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        C9387qq c9387qqM55223f0 = C9424rq.m55223f0();
        c9387qqM55223f0.m54789D(5);
        c9387qqM55223f0.m54786A(c85.m47680F(bArr, 0, bArr.length));
        return Base64.encodeToString(((C9424rq) c9387qqM55223f0.m48133v()).m51687e(), 11);
    }

    @Override // com.google.android.gms.internal.ads.yj3
    /* JADX INFO: renamed from: a */
    public final synchronized void mo47832a(String str, MotionEvent motionEvent) throws kl3 {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Map mapMo48851i = this.f45400c.mo48851i();
            mapMo48851i.put("aid", null);
            mapMo48851i.put("evt", motionEvent);
            Object obj = this.f45398a;
            obj.getClass().getDeclaredMethod("he", Map.class).invoke(obj, mapMo48851i);
            this.f45401d.mo56155b(3003, System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Exception e10) {
            throw new kl3(2005, e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.yj3
    /* JADX INFO: renamed from: b */
    public final synchronized String mo47833b(Context context, String str) {
        byte[] bArrM47840j;
        try {
            Map mapMo48853p = this.f45400c.mo48853p();
            mapMo48853p.put("f", "q");
            mapMo48853p.put("ctx", context);
            mapMo48853p.put("aid", null);
            bArrM47840j = m47840j(null, mapMo48853p);
            if (this.f45402e) {
                mapMo48853p.clear();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return m47831i(bArrM47840j);
    }

    @Override // com.google.android.gms.internal.ads.yj3
    /* JADX INFO: renamed from: c */
    public final synchronized String mo47834c(Context context, String str, View view, Activity activity) {
        byte[] bArrM47840j;
        try {
            Map mapZzc = this.f45400c.zzc();
            mapZzc.put("f", C11807bt.f67027aK);
            mapZzc.put("ctx", context);
            mapZzc.put("aid", null);
            mapZzc.put("view", view);
            mapZzc.put("act", activity);
            bArrM47840j = m47840j(null, mapZzc);
            if (this.f45402e) {
                mapZzc.clear();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return m47831i(bArrM47840j);
    }

    @Override // com.google.android.gms.internal.ads.yj3
    /* JADX INFO: renamed from: d */
    public final synchronized String mo47835d(Context context, String str, String str2, View view, Activity activity) {
        byte[] bArrM47840j;
        try {
            Map mapMo48852j = this.f45400c.mo48852j();
            mapMo48852j.put("f", C11807bt.f67028aL);
            mapMo48852j.put("ctx", context);
            mapMo48852j.put("cs", str2);
            mapMo48852j.put("aid", null);
            mapMo48852j.put("view", view);
            mapMo48852j.put("act", activity);
            bArrM47840j = m47840j(null, mapMo48852j);
            if (this.f45402e) {
                mapMo48852j.clear();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return m47831i(bArrM47840j);
    }

    /* JADX INFO: renamed from: e */
    public final dl3 m47836e() {
        return this.f45399b;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized boolean m47837f() throws kl3 {
        Object obj;
        try {
            obj = this.f45398a;
        } catch (Exception e10) {
            throw new kl3(2001, e10);
        }
        return ((Boolean) obj.getClass().getDeclaredMethod("init", null).invoke(obj, null)).booleanValue();
    }

    /* JADX INFO: renamed from: g */
    public final synchronized void m47838g() throws kl3 {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Object obj = this.f45398a;
            obj.getClass().getDeclaredMethod(NavigationLuaField.NAVI_LUA_NPC_CLOSE, null).invoke(obj, null);
            this.f45401d.mo56155b(3001, System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Exception e10) {
            throw new kl3(VoiceErrorCode.ASR_RECOGNITION_FAILED, e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public final synchronized int m47839h() throws kl3 {
        Object obj;
        try {
            obj = this.f45398a;
        } catch (Exception e10) {
            throw new kl3(UIMsg.m_AppUI.MSG_APP_VERSION_COMMEND, e10);
        }
        return ((Integer) obj.getClass().getDeclaredMethod("lcs", null).invoke(obj, null)).intValue();
    }

    /* JADX INFO: renamed from: j */
    public final synchronized byte[] m47840j(Map map, Map map2) {
        Object obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            obj = this.f45398a;
        } catch (Exception e10) {
            this.f45401d.mo56156c(UIMsg.m_AppUI.MSG_APP_VERSION_NAV_MODULE, System.currentTimeMillis() - jCurrentTimeMillis, e10);
            return null;
        }
        return (byte[]) obj.getClass().getDeclaredMethod("xss", Map.class, Map.class).invoke(obj, null, map2);
    }
}
