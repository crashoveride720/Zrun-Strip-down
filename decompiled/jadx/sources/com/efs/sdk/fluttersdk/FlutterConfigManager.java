package com.efs.sdk.fluttersdk;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Environment;
import android.os.StatFs;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.config.GlobalInfoManager;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.observer.IConfigCallback;
import com.efs.sdk.base.samplingwhitelist.SamplingWhiteListUtil;
import com.umeng.analytics.pro.C11807bt;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public class FlutterConfigManager {

    /* JADX INFO: renamed from: c */
    private EfsReporter f40256c;

    /* JADX INFO: renamed from: k */
    private Context f40264k;

    /* JADX INFO: renamed from: a */
    private final String f40254a = "FlutterConfigManager";

    /* JADX INFO: renamed from: b */
    private final int f40255b = 0;

    /* JADX INFO: renamed from: d */
    private int f40257d = 0;

    /* JADX INFO: renamed from: e */
    private int f40258e = 0;

    /* JADX INFO: renamed from: f */
    private int f40259f = 0;

    /* JADX INFO: renamed from: g */
    private int f40260g = 0;

    /* JADX INFO: renamed from: h */
    private boolean f40261h = false;

    /* JADX INFO: renamed from: i */
    private boolean f40262i = false;

    /* JADX INFO: renamed from: j */
    private boolean f40263j = false;

    /* JADX INFO: renamed from: l */
    private boolean f40265l = false;

    public FlutterConfigManager(Context context, EfsReporter efsReporter) {
        this.f40264k = context;
        this.f40256c = efsReporter;
        efsReporter.getAllSdkConfig(new String[]{"flutter_pv_sampling_rate", "flutter_pv_max_count", "flutter_dart_exception_state", "flutter_dart_exception_max_count", "flutter_http_state", "flutter_http_rate", "flutter_page_state", "flutter_page_rate"}, new IConfigCallback() { // from class: com.efs.sdk.fluttersdk.FlutterConfigManager.1
            @Override // com.efs.sdk.base.observer.IConfigCallback
            public final void onChange(Map<String, Object> map) {
                try {
                    Object obj = map.get("flutter_pv_sampling_rate");
                    if (obj != null) {
                        FlutterConfigManager.this.f40257d = Integer.parseInt(obj.toString());
                        FlutterConfigManager flutterConfigManager = FlutterConfigManager.this;
                        flutterConfigManager.f40261h = FlutterConfigManager.m44077a(flutterConfigManager.f40257d);
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                try {
                    Object obj2 = map.get("flutter_pv_max_count");
                    if (obj2 != null) {
                        FlutterConfigManager.this.f40258e = Integer.parseInt(obj2.toString());
                    }
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
                try {
                    Object obj3 = map.get("flutter_dart_exception_state");
                    if (obj3 != null) {
                        FlutterConfigManager.this.f40259f = Integer.parseInt(obj3.toString());
                    }
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
                try {
                    Object obj4 = map.get("flutter_dart_exception_max_count");
                    if (obj4 != null) {
                        FlutterConfigManager.this.f40260g = Integer.parseInt(obj4.toString());
                    }
                } catch (Throwable th5) {
                    th5.printStackTrace();
                }
                boolean z10 = false;
                try {
                    Object obj5 = map.get("flutter_page_state");
                    Object obj6 = map.get("flutter_page_rate");
                    if (obj5 != null && obj6 != null) {
                        FlutterConfigManager.this.f40262i = Integer.parseInt(obj5.toString()) == 100 && FlutterConfigManager.m44077a(Integer.parseInt(obj6.toString()));
                    }
                } catch (Throwable th6) {
                    th6.printStackTrace();
                }
                try {
                    Object obj7 = map.get("flutter_http_state");
                    Object obj8 = map.get("flutter_http_rate");
                    if (obj7 != null && obj8 != null) {
                        int i10 = Integer.parseInt(obj7.toString());
                        int i11 = Integer.parseInt(obj8.toString());
                        FlutterConfigManager flutterConfigManager2 = FlutterConfigManager.this;
                        if (i10 == 100 && FlutterConfigManager.m44077a(i11)) {
                            z10 = true;
                        }
                        flutterConfigManager2.f40263j = z10;
                    }
                } catch (Throwable th7) {
                    th7.printStackTrace();
                }
                FlutterConfigManager.m44080b(FlutterConfigManager.this);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m44077a(int i10) {
        if (SamplingWhiteListUtil.isHitWL()) {
            return true;
        }
        if (i10 != 0) {
            return i10 == 100 || new Random().nextInt(100) <= i10;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m44080b(FlutterConfigManager flutterConfigManager) {
        flutterConfigManager.f40265l = true;
        return true;
    }

    public Map<String, Object> getCloudConfig() {
        if (!this.f40265l) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("flutter_pv_max_count", Integer.valueOf(this.f40258e));
        map.put("flutter_dart_exception_state", Integer.valueOf(this.f40259f));
        map.put("flutter_dart_exception_max_count", Integer.valueOf(this.f40260g));
        map.put("flutter_pv_sampling_hit", Boolean.valueOf(this.f40261h));
        map.put("flutter_pv_detail_sampling_hit", Boolean.valueOf(this.f40262i));
        map.put("flutter_http_sampling_hit", Boolean.valueOf(this.f40263j));
        return map;
    }

    public Map<String, Object> getNativeParams() {
        if (!this.f40265l) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            try {
                Intent intentRegisterReceiver = this.f40264k.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                map.put(C11807bt.f67015Z, Integer.valueOf(intentRegisterReceiver.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, 0)));
                map.put("temperature", Integer.valueOf(intentRegisterReceiver.getIntExtra("temperature", 0)));
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                long blockSizeLong = statFs.getBlockSizeLong();
                map.put("disk_ratio", String.format(Locale.getDefault(), "%.2f", Double.valueOf(((statFs.getAvailableBlocksLong() * blockSizeLong) / (statFs.getBlockCountLong() * blockSizeLong)) * 100.0d)));
                map.putAll(GlobalInfoManager.getInstance().getGlobalInfo().getGlobalInfoMap());
                map.putAll(ControllerCenter.getGlobalEnvStruct().getPublicParamMap());
                return map;
            } catch (Throwable unused) {
                return map;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public boolean isFlutterEnable() {
        return this.f40261h;
    }
}
