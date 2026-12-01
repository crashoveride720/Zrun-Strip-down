package com.umeng.commonsdk.service;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.utils.UMUtils;

/* JADX INFO: loaded from: classes3.dex */
public class UMGlobalContext {
    private static final String TAG = "UMGlobalContext";
    private String mAppVersion;
    private String mAppkey;
    private Context mApplicationContext;
    private String mChannel;
    private String mProcessName;

    /* JADX INFO: renamed from: com.umeng.commonsdk.service.UMGlobalContext$a */
    public static class C11951a {

        /* JADX INFO: renamed from: a */
        private static final UMGlobalContext f68190a = new UMGlobalContext();

        private C11951a() {
        }
    }

    private UMGlobalContext() {
        this.mProcessName = "";
    }

    public static Context getAppContext(Context context) {
        if (C11951a.f68190a.mApplicationContext == null && context != null) {
            C11951a.f68190a.mApplicationContext = context.getApplicationContext();
        }
        return C11951a.f68190a.mApplicationContext;
    }

    public static UMGlobalContext getInstance(Context context) {
        if (C11951a.f68190a.mApplicationContext == null && context != null) {
            C11951a.f68190a.mApplicationContext = context;
        }
        return C11951a.f68190a;
    }

    public String getAppVersion() {
        if (TextUtils.isEmpty(this.mAppVersion)) {
            this.mAppVersion = UMUtils.getAppVersionName(this.mApplicationContext);
        }
        return this.mAppVersion;
    }

    public String getAppkey() {
        if (TextUtils.isEmpty(this.mAppkey)) {
            this.mAppkey = UMConfigure.sAppkey;
        }
        return this.mAppkey;
    }

    public String getChannel() {
        if (TextUtils.isEmpty(this.mChannel)) {
            this.mChannel = UMConfigure.sChannel;
        }
        return this.mChannel;
    }

    public String getProcessName(Context context) {
        if (TextUtils.isEmpty(this.mProcessName)) {
            if (context != null) {
                Context context2 = C11951a.f68190a.mApplicationContext;
                if (context2 != null) {
                    this.mProcessName = UMFrUtils.getCurrentProcessName(context2);
                } else {
                    this.mProcessName = UMFrUtils.getCurrentProcessName(context);
                }
            } else {
                this.mProcessName = UMFrUtils.getCurrentProcessName(C11951a.f68190a.mApplicationContext);
            }
        }
        return this.mProcessName;
    }

    public boolean isMainProcess(Context context) {
        return UMUtils.isMainProgress(context);
    }

    public String toString() {
        if (C11951a.f68190a.mApplicationContext == null) {
            return "uninitialized.";
        }
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append("appkey:" + this.mAppkey + SystemInfoUtil.COMMA);
        sb2.append("channel:" + this.mChannel + SystemInfoUtil.COMMA);
        sb2.append("procName:" + this.mProcessName + "]");
        return sb2.toString();
    }

    public static Context getAppContext() {
        return C11951a.f68190a.mApplicationContext;
    }
}
