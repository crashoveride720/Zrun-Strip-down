package com.efs.sdk.net;

import android.content.Context;
import android.content.SharedPreferences;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.observer.IConfigCallback;
import com.efs.sdk.base.samplingwhitelist.SamplingWhiteListUtil;
import com.efs.sdk.p249pa.config.ConfigManager;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public class NetConfigManager {

    /* JADX INFO: renamed from: c */
    private EfsReporter f41220c;

    /* JADX INFO: renamed from: d */
    private int f41221d;

    /* JADX INFO: renamed from: e */
    private int f41222e;

    /* JADX INFO: renamed from: f */
    private int f41223f;

    /* JADX INFO: renamed from: g */
    private int f41224g;

    /* JADX INFO: renamed from: k */
    private boolean f41228k;

    /* JADX INFO: renamed from: l */
    private Context f41229l;

    /* JADX INFO: renamed from: m */
    private int f41230m;

    /* JADX INFO: renamed from: a */
    private final String f41218a = "NetConfigManager";

    /* JADX INFO: renamed from: b */
    private final int f41219b = 0;

    /* JADX INFO: renamed from: h */
    private int f41225h = 100;

    /* JADX INFO: renamed from: i */
    private int f41226i = 10;

    /* JADX INFO: renamed from: j */
    private int f41227j = 0;

    /* JADX INFO: renamed from: n */
    private boolean f41231n = false;

    /* JADX INFO: renamed from: o */
    private boolean f41232o = false;

    /* JADX INFO: renamed from: p */
    private boolean f41233p = false;

    /* JADX INFO: renamed from: q */
    private boolean f41234q = false;

    /* JADX INFO: renamed from: r */
    private boolean f41235r = false;

    /* JADX WARN: Code duplicated, block: B:69:0x0159  */
    /* JADX WARN: Code duplicated, block: B:74:0x0172  */
    /* JADX WARN: Code duplicated, block: B:76:0x0175 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0177  */
    /* JADX WARN: Code duplicated, block: B:79:0x017a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0183  */
    /* JADX WARN: Code duplicated, block: B:83:0x0186  */
    public NetConfigManager(Context context, EfsReporter efsReporter) {
        int i10;
        boolean z10;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences.Editor editorEdit3;
        SharedPreferences.Editor editorEdit4;
        SharedPreferences sharedPreferences;
        int i11;
        int i12;
        SharedPreferences.Editor editorEdit5;
        this.f41221d = 0;
        this.f41222e = 0;
        this.f41228k = false;
        this.f41230m = -1;
        Context applicationContext = context.getApplicationContext();
        this.f41229l = applicationContext;
        this.f41220c = efsReporter;
        SharedPreferences sharedPreferences2 = applicationContext.getSharedPreferences("net_launch", 0);
        if (sharedPreferences2 != null) {
            this.f41223f = sharedPreferences2.getInt("apm_netperf_sampling_rate_last", 0);
            this.f41224g = sharedPreferences2.getInt("apm_netperf_extra_last", 0);
        }
        SharedPreferences sharedPreferences3 = this.f41229l.getSharedPreferences("net_launch", 0);
        if (sharedPreferences3 != null) {
            i10 = sharedPreferences3.getInt("apm_netperf_sampling_rate", -1);
            this.f41222e = sharedPreferences3.getInt("apm_netperf_extra", -1);
        } else {
            i10 = -1;
        }
        this.f41220c.getAllSdkConfig(new String[]{"apm_netperf_sampling_rate", "apm_netperf_day_limit", "apm_netperf_data_rate", "apm_netperf_dtet", "apm_netperf_extra", "apm_netperf_bd_state", "apm_netperf_res_bd_state", "apm_netperf_req_hd_state", "apm_netperf_res_hd_state"}, new IConfigCallback() { // from class: com.efs.sdk.net.NetConfigManager.1
            @Override // com.efs.sdk.base.observer.IConfigCallback
            public final void onChange(Map<String, Object> map) {
                SharedPreferences sharedPreferences4;
                final SharedPreferences.Editor editorEdit6;
                SharedPreferences sharedPreferences5;
                final SharedPreferences.Editor editorEdit7;
                try {
                    final Object obj = map.get("apm_netperf_sampling_rate");
                    if (obj != null && (sharedPreferences5 = NetConfigManager.this.f41229l.getSharedPreferences("net_launch", 0)) != null && (editorEdit7 = sharedPreferences5.edit()) != null) {
                        new Thread(new Runnable() { // from class: com.efs.sdk.net.NetConfigManager.1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                editorEdit7.putInt("apm_netperf_sampling_rate", Integer.parseInt(obj.toString()));
                                editorEdit7.commit();
                            }
                        }).start();
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                try {
                    final Object obj2 = map.get("apm_netperf_extra");
                    if (obj2 != null && (sharedPreferences4 = NetConfigManager.this.f41229l.getSharedPreferences("net_launch", 0)) != null && (editorEdit6 = sharedPreferences4.edit()) != null) {
                        new Thread(new Runnable() { // from class: com.efs.sdk.net.NetConfigManager.1.2
                            @Override // java.lang.Runnable
                            public final void run() {
                                editorEdit6.putInt("apm_netperf_extra", Integer.parseInt(obj2.toString()));
                                editorEdit6.commit();
                            }
                        }).start();
                    }
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
                try {
                    NetConfigManager.this.f41225h = Integer.parseInt(map.get("apm_netperf_day_limit").toString());
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
                try {
                    Object obj3 = map.get("apm_netperf_data_rate");
                    if (obj3 != null) {
                        NetConfigManager.this.f41226i = Integer.parseInt(obj3.toString());
                    }
                } catch (Throwable th5) {
                    th5.printStackTrace();
                }
                try {
                    Object obj4 = map.get("apm_netperf_dtet");
                    if (obj4 != null) {
                        NetConfigManager.this.f41227j = Integer.parseInt(obj4.toString());
                    }
                } catch (Throwable th6) {
                    th6.printStackTrace();
                }
                try {
                    Object obj5 = map.get("apm_netperf_bd_state");
                    if (obj5 != null) {
                        NetConfigManager.this.f41231n = Integer.parseInt(obj5.toString()) == 100;
                    }
                } catch (Throwable th7) {
                    th7.printStackTrace();
                }
                try {
                    Object obj6 = map.get("apm_netperf_res_bd_state");
                    if (obj6 != null) {
                        NetConfigManager.this.f41232o = Integer.parseInt(obj6.toString()) == 100;
                    }
                } catch (Throwable th8) {
                    th8.printStackTrace();
                }
                try {
                    Object obj7 = map.get("apm_netperf_req_hd_state");
                    if (obj7 != null) {
                        NetConfigManager.this.f41233p = Integer.parseInt(obj7.toString()) == 100;
                    }
                } catch (Throwable th9) {
                    th9.printStackTrace();
                }
                try {
                    Object obj8 = map.get("apm_netperf_res_hd_state");
                    if (obj8 != null) {
                        NetConfigManager.this.f41234q = Integer.parseInt(obj8.toString()) == 100;
                    }
                } catch (Throwable th10) {
                    th10.printStackTrace();
                }
            }
        });
        if (i10 != -1) {
            this.f41221d = i10;
        }
        if (!SamplingWhiteListUtil.isHitWL()) {
            SharedPreferences sharedPreferences4 = this.f41229l.getSharedPreferences("net_launch", 0);
            long j10 = sharedPreferences4 != null ? sharedPreferences4.getLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, 0L) : 0L;
            boolean z11 = sharedPreferences4 != null ? sharedPreferences4.getBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, false) : false;
            int i13 = this.f41221d;
            if (i13 != 0) {
                boolean z12 = Math.max(i13, this.f41222e) != Math.max(this.f41223f, this.f41224g);
                int iMax = Math.max(this.f41221d, this.f41222e);
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j11 = jCurrentTimeMillis - j10;
                if (z11 && j11 < 86400000 && !z12) {
                    Log.m44021d("NetConfigManager", " check in allready");
                } else if (j11 >= 86400000 || z12) {
                    if (m44738a(iMax)) {
                        Log.m44021d("NetConfigManager", "random check in");
                        z10 = true;
                    } else {
                        Log.m44021d("NetConfigManager", "random not check in!");
                        z10 = false;
                    }
                    SharedPreferences sharedPreferences5 = this.f41229l.getSharedPreferences("net_launch", 0);
                    if (sharedPreferences5 != null && (editorEdit2 = sharedPreferences5.edit()) != null) {
                        editorEdit2.putBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, z10);
                        editorEdit2.commit();
                    }
                    if (sharedPreferences5 != null && (editorEdit = sharedPreferences5.edit()) != null) {
                        editorEdit.putLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, jCurrentTimeMillis);
                        editorEdit.commit();
                    }
                } else {
                    Log.m44021d("NetConfigManager", "un repeat check in 24 hour!");
                }
                this.f41228k = z10;
                sharedPreferences = this.f41229l.getSharedPreferences("net_launch", 0);
                if (sharedPreferences != null && (editorEdit5 = sharedPreferences.edit()) != null) {
                    editorEdit5.putInt("apm_netperf_sampling_rate_last", this.f41221d);
                    editorEdit5.putInt("apm_netperf_extra_last", this.f41222e);
                    editorEdit5.commit();
                }
                i11 = this.f41221d;
                i12 = this.f41222e;
                if (i11 >= i12) {
                    this.f41230m = 0;
                    return;
                }
                if (i12 == 0) {
                    this.f41230m = 0;
                } else if (m44738a((i11 * 100) / i12)) {
                    this.f41230m = 0;
                } else {
                    this.f41230m = 1;
                }
            }
            if (z11 && sharedPreferences4 != null && (editorEdit4 = sharedPreferences4.edit()) != null) {
                editorEdit4.putBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, false);
                editorEdit4.commit();
            }
            if (j10 != 0 && sharedPreferences4 != null && (editorEdit3 = sharedPreferences4.edit()) != null) {
                editorEdit3.putLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, 0L);
                editorEdit3.commit();
            }
            z10 = false;
            this.f41228k = z10;
            sharedPreferences = this.f41229l.getSharedPreferences("net_launch", 0);
            if (sharedPreferences != null) {
                editorEdit5.putInt("apm_netperf_sampling_rate_last", this.f41221d);
                editorEdit5.putInt("apm_netperf_extra_last", this.f41222e);
                editorEdit5.commit();
            }
            i11 = this.f41221d;
            i12 = this.f41222e;
            if (i11 >= i12) {
                this.f41230m = 0;
                return;
            }
            if (i12 == 0) {
                this.f41230m = 0;
            } else if (m44738a((i11 * 100) / i12)) {
                this.f41230m = 0;
            } else {
                this.f41230m = 1;
            }
        }
        z10 = true;
        this.f41228k = z10;
        sharedPreferences = this.f41229l.getSharedPreferences("net_launch", 0);
        if (sharedPreferences != null) {
            editorEdit5.putInt("apm_netperf_sampling_rate_last", this.f41221d);
            editorEdit5.putInt("apm_netperf_extra_last", this.f41222e);
            editorEdit5.commit();
        }
        i11 = this.f41221d;
        i12 = this.f41222e;
        if (i11 >= i12) {
            this.f41230m = 0;
            return;
        }
        if (i12 == 0) {
            this.f41230m = 0;
        } else if (m44738a((i11 * 100) / i12)) {
            this.f41230m = 0;
        } else {
            this.f41230m = 1;
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m44738a(int i10) {
        if (i10 == 0) {
            return false;
        }
        return i10 == 100 || new Random().nextInt(100) <= i10;
    }

    public boolean enableTracer() {
        return this.f41228k;
    }

    public int getDataRate() {
        return this.f41226i;
    }

    public int getDayLimit() {
        return this.f41225h;
    }

    public int getExtraDataRate() {
        return this.f41227j;
    }

    public int getExtraRateFlag() {
        return this.f41230m;
    }

    public boolean getNetRequestBodyCollectState() {
        return this.f41231n;
    }

    public boolean getNetRequestHeaderCollectState() {
        return this.f41233p;
    }

    public boolean getNetResponseBodyCollectState() {
        return this.f41232o;
    }

    public boolean getNetResponseHeaderCollectState() {
        return this.f41234q;
    }

    public boolean isStrategyHitCurrentProcess() {
        return this.f41235r;
    }

    public void setStrategyHitCurrentProcess(boolean z10) {
        this.f41235r = z10;
    }
}
