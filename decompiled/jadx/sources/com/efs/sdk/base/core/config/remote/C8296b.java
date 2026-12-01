package com.efs.sdk.base.core.config.remote;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.baidu.navisdk.p159ui.widget.BNWebViewClient;
import com.baidu.p055ar.constants.HttpConstants;
import com.efs.sdk.base.IConfigRefreshAction;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p240b.C8275h;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.concurrent.C8318a;
import com.efs.sdk.base.observer.IConfigCallback;
import com.efs.sdk.base.observer.IEfsReporterObserver;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.efs.sdk.base.core.config.remote.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C8296b implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public static final Random f40157a = new Random();

    /* JADX INFO: renamed from: b */
    public IConfigRefreshAction f40158b;

    /* JADX INFO: renamed from: c */
    public boolean f40159c;

    /* JADX INFO: renamed from: d */
    public RemoteConfig f40160d;

    /* JADX INFO: renamed from: e */
    public Map<IConfigCallback, String[]> f40161e;

    /* JADX INFO: renamed from: f */
    public Map<IConfigCallback, String[]> f40162f;

    /* JADX INFO: renamed from: g */
    private Handler f40163g;

    /* JADX INFO: renamed from: h */
    private SharedPreferencesOnSharedPreferenceChangeListenerC8298d f40164h;

    /* JADX INFO: renamed from: i */
    private long f40165i;

    /* JADX INFO: renamed from: j */
    private boolean f40166j;

    /* JADX INFO: renamed from: k */
    private int f40167k;

    /* JADX INFO: renamed from: com.efs.sdk.base.core.config.remote.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C8296b f40171a = new C8296b(0);
    }

    private C8296b() {
        this.f40159c = true;
        this.f40161e = new HashMap();
        this.f40162f = new HashMap();
        this.f40166j = false;
        this.f40167k = -1;
        this.f40163g = new Handler(C8318a.f40248a.getLooper(), this);
        this.f40164h = new SharedPreferencesOnSharedPreferenceChangeListenerC8298d();
        this.f40160d = RemoteConfig.m43971a();
        this.f40165i = ControllerCenter.getGlobalEnvStruct().configRefreshDelayMills;
        this.f40166j = ControllerCenter.getGlobalEnvStruct().isOpenCodeLog();
    }

    /* JADX INFO: renamed from: a */
    private boolean m43979a(RemoteConfig remoteConfig) {
        if (this.f40166j) {
            return false;
        }
        if (this.f40160d.mConfigVersion >= remoteConfig.mConfigVersion) {
            return true;
        }
        Log.m44029i("efs.config", "current config version (" + this.f40160d.mConfigVersion + ") is older than another (" + remoteConfig.mConfigVersion + ")");
        return false;
    }

    /* JADX INFO: renamed from: e */
    private void m43984e() {
        if (!C8275h.a.f40105a.m43943a()) {
            Log.m44029i("efs.config", "has no permission to refresh config from remote");
            return;
        }
        if (!this.f40159c) {
            Log.m44029i("efs.config", "disable refresh config from remote");
            return;
        }
        String strRefresh = m43986g().refresh();
        Log.m44029i("efs.config", "from server. efs config is ".concat(String.valueOf(strRefresh)));
        if (TextUtils.isEmpty(strRefresh)) {
            Log.m44025e("efs.config", "config is empty");
        } else {
            m43993a(strRefresh);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m43985f() {
        boolean zM44003a;
        try {
            zM44003a = this.f40164h.m44003a(this.f40160d);
        } catch (Throwable unused) {
            zM44003a = false;
        }
        if (zM44003a) {
            return;
        }
        this.f40163g.sendEmptyMessageDelayed(3, 3000L);
    }

    /* JADX INFO: renamed from: g */
    private IConfigRefreshAction m43986g() {
        IConfigRefreshAction iConfigRefreshAction = this.f40158b;
        return iConfigRefreshAction == null ? C8295a.m43974a() : iConfigRefreshAction;
    }

    /* JADX INFO: renamed from: h */
    private boolean m43987h() {
        SharedPreferencesOnSharedPreferenceChangeListenerC8298d.m44001b();
        long j10 = 0;
        try {
            SharedPreferencesOnSharedPreferenceChangeListenerC8298d sharedPreferencesOnSharedPreferenceChangeListenerC8298d = this.f40164h;
            sharedPreferencesOnSharedPreferenceChangeListenerC8298d.m44004c();
            if (sharedPreferencesOnSharedPreferenceChangeListenerC8298d.f40173a != null) {
                j10 = sharedPreferencesOnSharedPreferenceChangeListenerC8298d.f40173a.getLong("last_refresh_time", 0L);
            }
        } catch (Throwable unused) {
        }
        boolean z10 = System.currentTimeMillis() - j10 >= this.f40160d.f40154d * 60000;
        Log.m44029i("efs.config", "isUpdate ".concat(String.valueOf(z10)));
        return z10;
    }

    /* JADX INFO: renamed from: i */
    private void m43988i() {
        try {
            for (ValueCallback<Pair<Message, Message>> valueCallback : ControllerCenter.getGlobalEnvStruct().getCallback(1)) {
                Message messageObtain = Message.obtain(null, 1, new JSONObject(this.f40160d.mSDKConfigMap).toString());
                Message messageObtain2 = Message.obtain();
                valueCallback.onReceiveValue(new Pair<>(messageObtain, messageObtain2));
                messageObtain.recycle();
                messageObtain2.recycle();
            }
            Iterator<IEfsReporterObserver> it = ControllerCenter.getGlobalEnvStruct().getEfsReporterObservers().iterator();
            while (it.hasNext()) {
                it.next().onConfigChange();
            }
        } catch (Throwable th2) {
            Log.m44027e("efs.config", th2);
        }
    }

    /* JADX INFO: renamed from: j */
    private void m43989j() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.efs.sdk.base.core.config.remote.b.3
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    for (IConfigCallback iConfigCallback : C8296b.this.f40162f.keySet()) {
                        String[] strArr = (String[]) C8296b.this.f40162f.get(iConfigCallback);
                        HashMap map = new HashMap();
                        if (strArr != null && strArr.length != 0) {
                            for (String str : strArr) {
                                if (C8296b.this.f40160d.mSDKConfigMap.containsKey(str)) {
                                    map.put(str, C8296b.this.m43995c().get(str));
                                    Log.m44029i("efs.config.register", "[from server] configCallback key is " + str + " ## value is " + C8296b.this.m43995c().get(str));
                                }
                            }
                        }
                        iConfigCallback.onChange(map);
                    }
                    C8296b.this.f40162f.clear();
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m43994b() {
        this.f40163g.sendEmptyMessage(0);
        this.f40163g.sendEmptyMessageDelayed(2, this.f40165i);
    }

    /* JADX INFO: renamed from: c */
    public final Map<String, String> m43995c() {
        return new HashMap(this.f40160d.mSDKConfigMap);
    }

    /* JADX INFO: renamed from: d */
    public final void m43996d() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.efs.sdk.base.core.config.remote.b.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    for (IConfigCallback iConfigCallback : C8296b.this.f40161e.keySet()) {
                        String[] strArr = (String[]) C8296b.this.f40161e.get(iConfigCallback);
                        HashMap map = new HashMap();
                        if (strArr != null && strArr.length != 0) {
                            for (String str : strArr) {
                                if (C8296b.this.f40160d.mSDKConfigMap.containsKey(str)) {
                                    map.put(str, C8296b.this.m43995c().get(str));
                                    Log.m44029i("efs.config.register", "configCallback key is " + str + " ## value is " + C8296b.this.m43995c().get(str));
                                }
                            }
                        }
                        iConfigCallback.onChange(map);
                    }
                    C8296b.this.f40161e.clear();
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        RemoteConfig remoteConfig;
        String str;
        int i10 = message.what;
        if (i10 == 0) {
            boolean zM44000a = SharedPreferencesOnSharedPreferenceChangeListenerC8298d.m44000a();
            Log.m44029i("efs.config", "delete old config is ".concat(String.valueOf(zM44000a)));
            if (zM44000a) {
                this.f40163g.sendEmptyMessage(1);
            } else {
                SharedPreferencesOnSharedPreferenceChangeListenerC8298d sharedPreferencesOnSharedPreferenceChangeListenerC8298d = this.f40164h;
                sharedPreferencesOnSharedPreferenceChangeListenerC8298d.m44004c();
                if (sharedPreferencesOnSharedPreferenceChangeListenerC8298d.f40173a == null) {
                    remoteConfig = null;
                } else {
                    RemoteConfig remoteConfigM43971a = RemoteConfig.m43971a();
                    remoteConfigM43971a.mConfigVersion = sharedPreferencesOnSharedPreferenceChangeListenerC8298d.f40173a.getInt("cver", -1);
                    Set<String> setKeySet = sharedPreferencesOnSharedPreferenceChangeListenerC8298d.f40173a.getAll().keySet();
                    HashMap map = new HashMap();
                    for (String str2 : setKeySet) {
                        String string = sharedPreferencesOnSharedPreferenceChangeListenerC8298d.f40173a.getString(str2, "");
                        if (!TextUtils.isEmpty(string)) {
                            map.put(str2, string);
                        }
                    }
                    remoteConfigM43971a.m43973a(map);
                    remoteConfigM43971a.m43972a(sharedPreferencesOnSharedPreferenceChangeListenerC8298d.f40173a.getString(HttpConstants.SIGN, ""));
                    remoteConfig = remoteConfigM43971a;
                }
                if (remoteConfig == null) {
                    Log.m44029i("efs.config", "first load local config false.");
                } else if (m43979a(remoteConfig)) {
                    Log.m44029i("efs.config", "current config to same.");
                } else {
                    this.f40160d = remoteConfig;
                    if (-1 != remoteConfig.mConfigVersion) {
                        m43988i();
                        Log.m44029i("efs.config.register", "call back");
                        m43996d();
                        m43989j();
                        str = "load config from storage and notify observer";
                    } else {
                        str = "load config from storage";
                    }
                    Log.m44029i("efs.config", str);
                }
            }
        } else if (i10 == 1) {
            int i11 = message.arg1;
            if (i11 <= this.f40160d.mConfigVersion) {
                Log.m44029i("efs.config", "current config version is " + i11 + ", no need to refresh");
                Log.m44029i("efs.config", "current config version(" + this.f40160d.mConfigVersion + ") is " + i11 + ", no need to refresh");
            } else {
                m43984e();
            }
        } else if (i10 == 2) {
            try {
                if (C8275h.a.f40105a.m43943a()) {
                    if (m43987h()) {
                        Log.m44029i("efs.config", "update config");
                        m43984e();
                    } else {
                        Log.m44029i("efs.config", "No update is required, less than 8h since the last update");
                        try {
                            int i12 = Integer.parseInt(UMEnvelopeBuild.imprintProperty(ControllerCenter.getGlobalEnvStruct().mAppContext, "apm_setting_cver", "-1"));
                            Log.m44021d("efs.config", "APM_CVER_FROM_COMMON from UMEnvelopeBuild.imprintProperty is " + i12 + " and mRemoteConfig.getConfigVersion() is " + this.f40160d.mConfigVersion);
                            if (i12 > this.f40160d.mConfigVersion) {
                                this.f40163g.sendEmptyMessage(4);
                            }
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                    ImprintHandler.getImprintService(ControllerCenter.getGlobalEnvStruct().mAppContext).registImprintCallback("apm_setting_cver", new UMImprintChangeCallback() { // from class: com.efs.sdk.base.core.config.remote.b.1
                        @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
                        public final void onImprintValueChanged(String str3, String str4) {
                            try {
                                int i13 = Integer.parseInt(str4);
                                if (C8296b.this.f40167k == i13) {
                                    Log.m44021d("efs.config", "APM_CVER_FROM_COMMON from onImprintValueChanged is equals to mCverFromCommonListener");
                                    return;
                                }
                                C8296b.this.f40167k = i13;
                                Log.m44021d("efs.config", "APM_CVER_FROM_COMMON from onImprintValueChanged is " + i13 + " and mRemoteConfig.getConfigVersion() is " + C8296b.this.f40160d.mConfigVersion);
                                if (i13 > C8296b.this.f40160d.mConfigVersion) {
                                    C8296b.this.f40163g.sendEmptyMessage(4);
                                }
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                        }
                    });
                }
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        } else if (i10 == 3) {
            m43985f();
        } else if (i10 == 4) {
            m43984e();
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static C8296b m43978a() {
        return a.f40171a;
    }

    /* JADX INFO: renamed from: a */
    public final void m43992a(int i10) {
        if (i10 <= this.f40160d.mConfigVersion) {
            Log.m44029i("efs.config", "current config version is " + i10 + ", no need to refresh");
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.arg1 = i10;
        messageObtain.what = 1;
        this.f40163g.sendMessage(messageObtain);
    }

    /* JADX INFO: renamed from: a */
    public final String m43990a(String str, String str2) {
        String str3 = this.f40160d.mSDKConfigMap.containsKey(str) ? this.f40160d.mSDKConfigMap.get(str) : str2;
        return TextUtils.isEmpty(str3) ? str2 : str3;
    }

    public /* synthetic */ C8296b(byte b10) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public final String m43991a(boolean z10) {
        RemoteConfig remoteConfig = this.f40160d;
        if (z10) {
            return BNWebViewClient.URL_HTTPS_PREFIX + remoteConfig.f40153c;
        }
        return remoteConfig.f40152b + this.f40160d.f40153c;
    }

    /* JADX INFO: renamed from: a */
    public final void m43993a(String str) {
        RemoteConfig remoteConfigM43971a = RemoteConfig.m43971a();
        if (C8297c.m43999a(str, remoteConfigM43971a)) {
            if (m43979a(remoteConfigM43971a)) {
                return;
            }
            this.f40160d = remoteConfigM43971a;
            m43985f();
            m43988i();
            m43996d();
            m43989j();
            return;
        }
        this.f40163g.sendEmptyMessageDelayed(1, 3000L);
    }
}
