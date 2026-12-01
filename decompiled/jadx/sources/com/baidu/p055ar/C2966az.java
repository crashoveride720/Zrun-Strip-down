package com.baidu.p055ar;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import com.baidu.p055ar.arplay.core.engine.ARPScriptEnvironment;
import com.baidu.p055ar.bean.ARConfig;
import com.baidu.p055ar.constants.ARConfigKey;
import com.baidu.p055ar.constants.HttpConstants;
import com.umeng.analytics.pro.C11807bt;
import java.util.HashMap;
import java.util.UUID;

/* JADX INFO: renamed from: com.baidu.ar.az */
/* JADX INFO: loaded from: classes.dex */
public class C2966az {

    /* JADX INFO: renamed from: iO */
    private String f14170iO;

    /* JADX INFO: renamed from: iP */
    private String f14171iP;

    /* JADX INFO: renamed from: iQ */
    private String f14172iQ;

    /* JADX INFO: renamed from: iR */
    private String f14173iR;

    public C2966az(Context context) {
        this.f14170iO = "default";
        this.f14172iQ = "0";
        this.f14173iR = "0";
        UUID uuidM14471hg = new C3269kk(context).m14471hg();
        if (uuidM14471hg != null) {
            this.f14170iO = uuidM14471hg.toString();
        }
        this.f14171iP = C3265kg.m14468n(context);
        for (Sensor sensor : ((SensorManager) context.getSystemService(C11807bt.f67045ac)).getSensorList(-1)) {
            if (sensor.getType() == 4) {
                this.f14172iQ = "1";
            }
            if (sensor.getType() == 11) {
                this.f14173iR = "1";
            }
        }
    }

    /* JADX INFO: renamed from: bn */
    private void m13071bn() {
        HashMap map = new HashMap();
        map.put("app_version", String.valueOf(C3265kg.getVersionCode()));
        map.put("ar_key", ARConfig.getARKey());
        map.put("ar_type", Integer.valueOf(ARConfig.getARType()));
        map.put("os_version", String.valueOf(Build.VERSION.SDK_INT));
        map.put("device_id", this.f14170iO);
        map.put(ARConfigKey.EXTRA_INFO, ARConfig.getARExtraInfo());
        map.put(HttpConstants.HTTP_OS_TYPE, HttpConstants.OS_TYPE_VALUE);
        map.put("device_type", Build.BRAND);
        map.put("channel", this.f14171iP);
        ARPScriptEnvironment.getInstance().setSharedEnvironmentKV("userinfo", map);
    }

    /* JADX INFO: renamed from: bo */
    private void m13072bo() {
        HashMap map = new HashMap();
        map.put("android.sensor.gyroscope", this.f14172iQ);
        map.put("android.sensor.rotation_vector", this.f14173iR);
        ARPScriptEnvironment.getInstance().setSharedEnvironmentKV("deviceinfo", map);
    }

    /* JADX INFO: renamed from: bm */
    public void m13073bm() {
        m13071bn();
        m13072bo();
    }

    public void setDataPipKV(String str, Object obj) {
        ARPScriptEnvironment.getInstance().setDataPipKV(str, obj);
    }
}
