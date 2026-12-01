package com.efs.sdk.base.core.config.remote;

import android.content.SharedPreferences;
import com.baidu.p055ar.constants.HttpConstants;
import com.efs.sdk.base.core.config.GlobalEnvStruct;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p240b.C8275h;
import com.efs.sdk.base.core.p240b.HandlerC8270c;
import com.efs.sdk.base.core.util.C8311a;
import com.efs.sdk.base.core.util.FileUtil;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.secure.EncodeUtil;
import com.efs.sdk.base.newsharedpreferences.SharedPreferencesUtils;
import java.io.File;
import java.util.Map;

/* JADX INFO: renamed from: com.efs.sdk.base.core.config.remote.d */
/* JADX INFO: loaded from: classes3.dex */
public final class SharedPreferencesOnSharedPreferenceChangeListenerC8298d implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a */
    volatile SharedPreferences f40173a;

    /* JADX INFO: renamed from: b */
    public static void m44001b() {
        File fileM44041a = C8311a.m44041a(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
        if (fileM44041a.exists()) {
            fileM44041a.delete();
        }
    }

    /* JADX INFO: renamed from: d */
    private void m44002d() {
        if (this.f40173a == null) {
            synchronized (HandlerC8270c.class) {
                try {
                    if (this.f40173a == null) {
                        this.f40173a = SharedPreferencesUtils.getSharedPreferences(ControllerCenter.getGlobalEnvStruct().mAppContext, EncodeUtil.base64EncodeToStr(("config_" + ControllerCenter.getGlobalEnvStruct().getAppid().toLowerCase()).getBytes()));
                        this.f40173a.registerOnSharedPreferenceChangeListener(this);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m44003a(RemoteConfig remoteConfig) {
        m44004c();
        if (this.f40173a == null) {
            return false;
        }
        SharedPreferences.Editor editorEdit = this.f40173a.edit();
        editorEdit.clear();
        editorEdit.putInt("cver", remoteConfig.mConfigVersion);
        editorEdit.putLong("last_refresh_time", System.currentTimeMillis());
        for (Map.Entry<String, String> entry : remoteConfig.mSDKConfigMap.entrySet()) {
            editorEdit.putString(entry.getKey(), entry.getValue());
        }
        editorEdit.putString(HttpConstants.SIGN, remoteConfig.f40151a);
        editorEdit.apply();
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m44004c() {
        try {
            m44002d();
        } catch (Throwable th2) {
            Log.m44026e("efs.config", "init sharedpreferences error", th2);
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (C8275h.a.f40105a.m43943a()) {
            return;
        }
        C8296b.m43978a().m43994b();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m44000a() {
        GlobalEnvStruct globalEnvStruct = ControllerCenter.getGlobalEnvStruct();
        File fileM44043b = C8311a.m44043b(globalEnvStruct.mAppContext, globalEnvStruct.getAppid());
        if (!fileM44043b.exists()) {
            return false;
        }
        FileUtil.delete(fileM44043b);
        return true;
    }
}
