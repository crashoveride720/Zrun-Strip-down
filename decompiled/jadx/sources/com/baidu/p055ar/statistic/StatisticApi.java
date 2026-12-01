package com.baidu.p055ar.statistic;

import android.content.Context;
import android.os.HandlerThread;
import com.baidu.p055ar.C3228ix;
import com.baidu.p055ar.C3264kf;
import com.baidu.p055ar.C3276kr;
import com.baidu.p055ar.InterfaceC3219io;
import com.baidu.p055ar.InterfaceC3220ip;
import java.lang.reflect.Constructor;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class StatisticApi {

    /* JADX INFO: renamed from: zt */
    private static InterfaceC3220ip f16119zt;

    /* JADX INFO: renamed from: zu */
    private static InterfaceC3219io f16120zu;

    public static InterfaceC3219io getPerformanceApi() {
        if (f16120zu == null) {
            f16120zu = new C3228ix();
        }
        return f16120zu;
    }

    public static void init(Context context) {
        if (f16119zt == null) {
            try {
                Constructor<?> constructorM14518a = C3276kr.m14518a("com.baidu.ar.statistic.StatisticApiImpl", (Class<?>[]) new Class[]{Context.class, HandlerThread.class});
                if (constructorM14518a != null) {
                    f16119zt = (InterfaceC3220ip) C3276kr.m14517a(constructorM14518a, context, null);
                }
            } catch (Throwable th2) {
                f16119zt = null;
                C3264kf.m14463cl("Statistic init fail");
                th2.printStackTrace();
            }
        }
        if (f16120zu == null) {
            f16120zu = new C3228ix();
        }
    }

    public static boolean isAllowPerformanceEvent(String str) {
        InterfaceC3220ip interfaceC3220ip = f16119zt;
        if (interfaceC3220ip != null) {
            return interfaceC3220ip.isAllowPerformanceEvent(str);
        }
        return true;
    }

    public static void onEvent(String str, String str2) {
        InterfaceC3220ip interfaceC3220ip = f16119zt;
        if (interfaceC3220ip != null) {
            interfaceC3220ip.onEvent(str, str2);
        }
    }

    public static void onEventDebounce(String str, long j10, String str2) {
        InterfaceC3220ip interfaceC3220ip = f16119zt;
        if (interfaceC3220ip != null) {
            interfaceC3220ip.onEventDebounce(str, j10, str2);
        }
    }

    public static void onEventEnd(String str) {
        InterfaceC3220ip interfaceC3220ip = f16119zt;
        if (interfaceC3220ip != null) {
            interfaceC3220ip.onEventEnd(str);
        }
    }

    public static void onEventStart(String str) {
        InterfaceC3220ip interfaceC3220ip = f16119zt;
        if (interfaceC3220ip != null) {
            interfaceC3220ip.onEventStart(str);
        }
    }

    public static void onEventStatus(String str, String str2, boolean z10) {
        InterfaceC3220ip interfaceC3220ip = f16119zt;
        if (interfaceC3220ip != null) {
            interfaceC3220ip.onEventStatus(str, str2, z10);
        }
    }

    public static void onPerformance(String str, Map<String, String> map) {
        InterfaceC3220ip interfaceC3220ip = f16119zt;
        if (interfaceC3220ip != null) {
            interfaceC3220ip.onPerformance(str, map);
        }
    }

    public static void pause() {
        InterfaceC3220ip interfaceC3220ip = f16119zt;
        if (interfaceC3220ip != null) {
            interfaceC3220ip.pause();
        }
    }

    public static void release() {
        f16120zu = null;
        InterfaceC3220ip interfaceC3220ip = f16119zt;
        if (interfaceC3220ip != null) {
            interfaceC3220ip.release();
            f16119zt = null;
        }
    }

    public static void resume() {
        InterfaceC3220ip interfaceC3220ip = f16119zt;
        if (interfaceC3220ip != null) {
            interfaceC3220ip.resume();
        }
    }

    public static void setPubParam(String str, String str2) {
        InterfaceC3220ip interfaceC3220ip = f16119zt;
        if (interfaceC3220ip != null) {
            interfaceC3220ip.setPubParam(str, str2);
        }
    }

    public static void setPubParams(Map<String, String> map) {
        InterfaceC3220ip interfaceC3220ip = f16119zt;
        if (interfaceC3220ip != null) {
            interfaceC3220ip.setPubParams(map);
        }
    }

    public static void onEvent(String str) {
        onEvent(str, "");
    }

    public static void onEventDebounce(String str, long j10, Map<String, String> map) {
        InterfaceC3220ip interfaceC3220ip = f16119zt;
        if (interfaceC3220ip != null) {
            interfaceC3220ip.onEventDebounce(str, j10, map);
        }
    }

    public static void onPerformance(String str, JSONObject jSONObject) {
        InterfaceC3220ip interfaceC3220ip = f16119zt;
        if (interfaceC3220ip != null) {
            interfaceC3220ip.onPerformance(str, jSONObject);
        }
    }

    public static void onEvent(String str, Map<String, String> map) {
        InterfaceC3220ip interfaceC3220ip = f16119zt;
        if (interfaceC3220ip != null) {
            interfaceC3220ip.onEvent(str, map);
        }
    }
}
