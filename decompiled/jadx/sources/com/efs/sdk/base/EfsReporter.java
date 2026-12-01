package com.efs.sdk.base;

import android.app.Application;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.efs.sdk.base.core.cache.CacheManager;
import com.efs.sdk.base.core.cache.IFileFilter;
import com.efs.sdk.base.core.config.GlobalEnvStruct;
import com.efs.sdk.base.core.config.remote.C8296b;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p240b.HandlerC8272e;
import com.efs.sdk.base.core.util.C8311a;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.custommapping.IUMPerfCallback;
import com.efs.sdk.base.custommapping.InnerCustomMappingManager;
import com.efs.sdk.base.http.HttpResponse;
import com.efs.sdk.base.observer.IConfigCallback;
import com.efs.sdk.base.observer.IEfsReporterObserver;
import com.efs.sdk.base.processor.action.ILogEncryptAction;
import com.efs.sdk.base.protocol.ILogProtocol;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.umeng.umcrash.UMCrash;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes3.dex */
public class EfsReporter {
    private static ControllerCenter sControllerCenter;
    private static IUMPerfCallback sUMPerfCallback;
    private final String TAG;

    private EfsReporter(Builder builder) {
        this.TAG = "efs.reporter";
        sControllerCenter = new ControllerCenter(builder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public GlobalEnvStruct getGlobalEnvStruct() {
        return ControllerCenter.getGlobalEnvStruct();
    }

    public static void registerPerfCallback(IUMPerfCallback iUMPerfCallback) {
        sUMPerfCallback = iUMPerfCallback;
    }

    public void addPublicParams(Map<String, String> map) {
        if (map.size() > 0) {
            getGlobalEnvStruct().addPublicParams(map);
        }
    }

    public void flushRecordLogImmediately(String str) {
        CacheManager.getInstance().flushImmediately((byte) 1, str);
    }

    public Map<String, String> getAllConfig() {
        return C8296b.m43978a().m43995c();
    }

    public void getAllSdkConfig(String[] strArr, IConfigCallback iConfigCallback) {
        C8296b c8296bM43978a = C8296b.m43978a();
        c8296bM43978a.f40161e.put(iConfigCallback, strArr);
        if (c8296bM43978a.f40160d.mSDKConfigMap.isEmpty()) {
            return;
        }
        c8296bM43978a.m43996d();
    }

    public void getAllSdkConfigFromServer(String[] strArr, IConfigCallback iConfigCallback) {
        C8296b.m43978a().f40162f.put(iConfigCallback, strArr);
    }

    public Map<String, Object> getStrategyMap() {
        return new HashMap(C8296b.m43978a().f40160d.mStrategyMap);
    }

    public void refreshConfig(String str) {
        C8296b.m43978a().m43993a(str);
    }

    public void registerCallback(int i10, ValueCallback<Pair<Message, Message>> valueCallback) {
        getGlobalEnvStruct().registerCallback(i10, valueCallback);
    }

    public void send(ILogProtocol iLogProtocol) {
        try {
            if (iLogProtocol instanceof EfsJSONLog) {
                String logType = iLogProtocol.getLogType();
                int iHashCode = logType.hashCode();
                if (iHashCode != -2128464309) {
                    if (iHashCode == 846000494 && logType.equals("powerperf")) {
                        IUMPerfCallback iUMPerfCallback = sUMPerfCallback;
                        if (iUMPerfCallback != null) {
                            iUMPerfCallback.onCallback(IUMPerfCallback.PerfType.PERF_TYPE_POWER);
                        }
                        ((EfsJSONLog) iLogProtocol).put(UMCrash.KEY_CALLBACK_CUSTOM_MAPPING, InnerCustomMappingManager.getCustomMappingJsonStr());
                    }
                } else if (logType.equals(Constants.LOG_TYPE_STARTPERF)) {
                    IUMPerfCallback iUMPerfCallback2 = sUMPerfCallback;
                    if (iUMPerfCallback2 != null) {
                        iUMPerfCallback2.onCallback(IUMPerfCallback.PerfType.PERF_TYPE_START);
                    }
                    ((EfsJSONLog) iLogProtocol).put(UMCrash.KEY_CALLBACK_CUSTOM_MAPPING, InnerCustomMappingManager.getCustomMappingJsonStr());
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        sControllerCenter.send(iLogProtocol);
    }

    public HttpResponse sendSyncImediatelly(String str, int i10, String str2, boolean z10, File file) {
        return sControllerCenter.sendSyncImmediately(str, i10, str2, z10, file);
    }

    public void setEnableRefreshConfigFromRemote(boolean z10) {
        C8296b.m43978a().f40159c = z10;
    }

    public void setFileFilterCodeLog(IFileFilter iFileFilter) {
        HandlerC8272e.m43938a().f40086d = iFileFilter;
    }

    public HttpResponse sendSyncImediatelly(String str, int i10, String str2, File file) {
        return sendSyncImediatelly(str, i10, str2, true, file);
    }

    public Map<String, Object> getAllSdkConfig() {
        return new HashMap(C8296b.m43978a().f40160d.mSDKConfigMap);
    }

    public static class Builder {
        private static Map<String, EfsReporter> sInstanceMap = new ConcurrentHashMap();
        private static boolean sUseAppContext = true;
        private final String TAG;
        private GlobalEnvStruct mGlobalEnvStruct;

        public interface IPublicParams {
            Map<String, String> getRecordHeaders();
        }

        public Builder(Context context, String str, String str2) {
            this.TAG = "efs.reporter.builder";
            Context contextCheckContext = checkContext(context);
            if (TextUtils.isEmpty(str)) {
                C3552j.m15396a("EfsReporter init, appid is empty");
                throw null;
            }
            if (TextUtils.isEmpty(str2)) {
                C3552j.m15396a("EfsReporter init, secret is empty");
                throw null;
            }
            GlobalEnvStruct globalEnvStruct = new GlobalEnvStruct();
            this.mGlobalEnvStruct = globalEnvStruct;
            globalEnvStruct.mAppContext = contextCheckContext;
            globalEnvStruct.setAppid(str);
            this.mGlobalEnvStruct.setSecret(str2);
        }

        private static Context checkContext(Context context) {
            if (context == null) {
                Log.m44024e("context can not be null!");
                throw null;
            }
            if (!sUseAppContext || (context instanceof Application)) {
                return context;
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null && (applicationContext instanceof Application)) {
                return applicationContext;
            }
            Log.m44024e("Can not get Application context from given context!");
            C16412h0.m82600a("Can not get Application context from given context!");
            return null;
        }

        private void checkParam(String str) {
            GlobalEnvStruct globalEnvStruct = sInstanceMap.get(str).getGlobalEnvStruct();
            if (!globalEnvStruct.mAppContext.equals(getGlobalEnvStruct().mAppContext)) {
                C3552j.m15396a("efs-core: duplicate init, but application context is different");
                return;
            }
            if (!TextUtils.isEmpty(globalEnvStruct.getSecret()) && !globalEnvStruct.getSecret().equals(getGlobalEnvStruct().getSecret())) {
                C3552j.m15396a("efs-core: duplicate init, but secret is different");
                return;
            }
            if (globalEnvStruct.isIntl() != getGlobalEnvStruct().isIntl()) {
                C3552j.m15396a("efs-core: duplicate init, but intl setting is different");
                return;
            }
            if (!TextUtils.isEmpty(getGlobalEnvStruct().getUid()) && !getGlobalEnvStruct().getUid().equals(globalEnvStruct.getUid())) {
                Log.m44037w("efs.reporter.builder", "efs-core: duplicate init, but  uid is different");
            }
            if (getGlobalEnvStruct().getPublicParamMap() == null || getGlobalEnvStruct().getPublicParamMap().size() <= 0) {
                return;
            }
            globalEnvStruct.addPublicParams(getGlobalEnvStruct().getPublicParamMap());
        }

        public Builder addEfsReporterObserver(IEfsReporterObserver iEfsReporterObserver) {
            this.mGlobalEnvStruct.addConfigObserver(iEfsReporterObserver);
            return this;
        }

        public EfsReporter build() {
            String appid = getGlobalEnvStruct().getAppid();
            if (!sInstanceMap.containsKey(appid)) {
                synchronized (EfsReporter.class) {
                    try {
                        if (!sInstanceMap.containsKey(appid)) {
                            EfsReporter efsReporter = new EfsReporter(this);
                            sInstanceMap.put(appid, efsReporter);
                            return efsReporter;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            Log.m44037w("efs.reporter.builder", "efs-core: duplicate init");
            checkParam(appid);
            return sInstanceMap.get(appid);
        }

        public Builder configRefreshAction(IConfigRefreshAction iConfigRefreshAction) {
            C8296b.m43978a().f40158b = iConfigRefreshAction;
            return this;
        }

        public Builder configRefreshDelayMills(long j10) {
            this.mGlobalEnvStruct.configRefreshDelayMills = j10;
            return this;
        }

        public Builder debug(boolean z10) {
            this.mGlobalEnvStruct.setDebug(z10);
            return this;
        }

        public Builder efsDirRootName(String str) {
            C8311a.m44042a(str);
            return this;
        }

        public Builder enablePaBackup(boolean z10) {
            this.mGlobalEnvStruct.setEnablePaBackup(z10);
            return this;
        }

        public Builder enableSendLog(boolean z10) {
            this.mGlobalEnvStruct.setEnableSendLog(z10);
            return this;
        }

        public Builder enableWaStat(boolean z10) {
            this.mGlobalEnvStruct.setEnableWaStat(z10);
            return this;
        }

        public GlobalEnvStruct getGlobalEnvStruct() {
            return this.mGlobalEnvStruct;
        }

        public Builder intl(boolean z10) {
            this.mGlobalEnvStruct.setIsIntl(z10);
            return this;
        }

        public Builder logDid(String str) {
            this.mGlobalEnvStruct.setLogDid(str);
            return this;
        }

        public Builder logEncryptAction(ILogEncryptAction iLogEncryptAction) {
            this.mGlobalEnvStruct.setLogEncryptAction(iLogEncryptAction);
            return this;
        }

        public Builder logUid(String str) {
            this.mGlobalEnvStruct.setLogUid(str);
            return this;
        }

        public Builder maxConcurrentUploadCnt(int i10) {
            HandlerC8272e.m43938a().f40083a = i10;
            return this;
        }

        public Builder maxConcurrentUploadCntCodeLog(int i10) {
            HandlerC8272e.m43938a().f40084b = i10;
            return this;
        }

        public Builder printLogDetail(boolean z10) {
            this.mGlobalEnvStruct.setPrintLogDetail(z10);
            return this;
        }

        public Builder publicParams(IPublicParams iPublicParams) {
            if (iPublicParams.getRecordHeaders() != null && iPublicParams.getRecordHeaders().size() > 0) {
                this.mGlobalEnvStruct.addPublicParams(iPublicParams.getRecordHeaders());
            }
            return this;
        }

        public Builder setOpenCodeLog(boolean z10) {
            this.mGlobalEnvStruct.setOpenCodeLog(z10);
            return this;
        }

        public Builder uid(String str) {
            this.mGlobalEnvStruct.setUid(str);
            return this;
        }

        public Builder publicParams(Map<String, String> map) {
            if (map.size() > 0) {
                this.mGlobalEnvStruct.addPublicParams(map);
            }
            return this;
        }

        public Builder(Application application, String str, String str2) {
            this(application.getApplicationContext(), str, str2);
        }
    }
}
