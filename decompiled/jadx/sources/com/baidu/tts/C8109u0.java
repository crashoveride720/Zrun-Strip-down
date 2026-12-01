package com.baidu.tts;

import com.baidu.p055ar.baidumap.bean.NavigationLuaField;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.baidu.tts.u0 */
/* JADX INFO: loaded from: classes3.dex */
public class C8109u0 {

    /* JADX INFO: renamed from: d */
    public static boolean f39280d = false;

    /* JADX INFO: renamed from: a */
    public Method f39281a;

    /* JADX INFO: renamed from: b */
    public Method f39282b;

    /* JADX INFO: renamed from: c */
    public Object f39283c;

    public C8109u0(long j10) {
        try {
            Object objNewInstance = Class.forName("com.baidu.speech.PlayCache").getConstructor(Long.TYPE).newInstance(Long.valueOf(j10));
            this.f39283c = objNewInstance;
            Class<?> cls = objNewInstance.getClass();
            Class<?> cls2 = new byte[0].getClass();
            Class cls3 = Integer.TYPE;
            this.f39281a = cls.getDeclaredMethod("write", cls2, cls3, cls3);
            this.f39282b = this.f39283c.getClass().getDeclaredMethod(NavigationLuaField.NAVI_LUA_NPC_CLOSE, null);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m43043a(int i10) {
        try {
            Class<?> cls = Class.forName("com.baidu.speech.spil.sdk.aec.AecManager");
            cls.getMethod("resetAEC", Integer.TYPE).invoke(cls.newInstance(), Integer.valueOf(i10));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m43044a() {
        Method method = this.f39282b;
        if (method == null && this.f39283c == null) {
            return;
        }
        try {
            method.invoke(this.f39283c, null);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
