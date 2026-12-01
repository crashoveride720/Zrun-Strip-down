package com.efs.sdk.memleaksdk.monitor.internal;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.custommapping.InnerCustomMappingManager;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.efs.sdk.memleaksdk.MemLeakManager;
import com.efs.sdk.memleaksdk.monitor.UMonitor;
import com.efs.sdk.memleaksdk.monitor.UMonitorConfigJava;
import com.efs.sdk.memleaksdk.monitor.UMonitorReporter;
import com.umeng.umcrash.UMCrash;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.a */
/* JADX INFO: loaded from: classes3.dex */
public class C8346a {
    /* JADX INFO: renamed from: a */
    public static void m44114a(final Context context, final EfsReporter efsReporter) {
        if (context == null) {
            Log.e("JavaMonitorManager", "JavaMonitorManager init failed: context is null.");
            return;
        }
        try {
            if (MemLeakManager.getMemLeakConfigManager() == null || !MemLeakManager.getMemLeakConfigManager().enableTracer()) {
                return;
            }
            UMonitor.init((Application) context.getApplicationContext());
            UMonitor.initJavaMonitor(new UMonitorConfigJava.Builder().setHeapThreshold(0.8f).setEnableHprofDumpAnalysis(true).setReporter(new UMonitorReporter() { // from class: com.efs.sdk.memleaksdk.monitor.internal.a.1
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // com.efs.sdk.memleaksdk.monitor.UMonitorReporter
                public void onJavaHeap(File file, JSONObject jSONObject) {
                    try {
                        EfsJSONLog efsJSONLog = new EfsJSONLog("memanalysisperf");
                        efsJSONLog.put("analysis_json", jSONObject);
                        efsJSONLog.put("diskInfo", C8435df.m44620b(context));
                        efsJSONLog.put("batteryInfo", C8435df.m44616a(context));
                        efsJSONLog.put("memInfo", C8435df.m44619b());
                        efsJSONLog.put("memoryInfo", C8435df.m44615a());
                        efsJSONLog.put("um_custom_info", MemLeakManager.getUMCustomInfo());
                        try {
                            String strOnGetCallbackInfo = MemLeakManager.getMemLeakClient().onGetCallbackInfo(UMCrash.KEY_CALLBACK_USER_STRING);
                            if (MemLeakManager.getMemLeakClient() != null && !TextUtils.isEmpty(strOnGetCallbackInfo)) {
                                efsJSONLog.put(UMCrash.KEY_CALLBACK_USER_STRING, strOnGetCallbackInfo);
                            }
                            String strOnGetCallbackInfo2 = MemLeakManager.getMemLeakClient().onGetCallbackInfo(UMCrash.KEY_CALLBACK_PAGE_ACTION);
                            if (MemLeakManager.getMemLeakClient() != null && !TextUtils.isEmpty(strOnGetCallbackInfo2)) {
                                efsJSONLog.put(UMCrash.KEY_CALLBACK_PAGE_ACTION, strOnGetCallbackInfo2);
                            }
                            String customMappingJsonStr = InnerCustomMappingManager.getCustomMappingJsonStr();
                            if (!TextUtils.isEmpty(customMappingJsonStr)) {
                                efsJSONLog.put(UMCrash.KEY_CALLBACK_CUSTOM_MAPPING, customMappingJsonStr);
                            }
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                        EfsReporter efsReporter2 = efsReporter;
                        if (efsReporter2 != null) {
                            efsReporter2.send(efsJSONLog);
                        }
                    } catch (Throwable unused) {
                    }
                }
            }).build());
            UMonitor.startJavaMonitor(2000L);
        } catch (Throwable unused) {
        }
    }
}
