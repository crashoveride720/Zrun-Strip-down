package com.umeng.logsdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.observer.IConfigCallback;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ULogConfigManager {

    /* JADX INFO: renamed from: b */
    private Context f68631b;

    /* JADX INFO: renamed from: c */
    private EfsReporter f68632c;

    /* JADX INFO: renamed from: a */
    private final String f68630a = "ULogConfigManager";

    /* JADX INFO: renamed from: d */
    private Vector<C12020b> f68633d = new Vector<>();

    public ULogConfigManager(Context context, EfsReporter efsReporter) {
        this.f68631b = context.getApplicationContext();
        this.f68632c = efsReporter;
        if (efsReporter != null) {
            Log.m44029i("ULogConfigManager", "[log register] begin.");
            this.f68632c.getAllSdkConfig(new String[]{C12019a.f68657d, C12019a.f68656c, C12019a.f68660g}, new IConfigCallback() { // from class: com.umeng.logsdk.ULogConfigManager.1
                @Override // com.efs.sdk.base.observer.IConfigCallback
                public final void onChange(Map<String, Object> map) {
                    SharedPreferences.Editor editorEdit;
                    String string;
                    String strM66032a;
                    StringBuilder sb2;
                    if (map != null) {
                        try {
                            Log.m44029i("ULogConfigManager", "[log register] call back config.");
                            SharedPreferences sharedPreferences = ULogConfigManager.this.f68631b.getSharedPreferences("efs_ulog", 0);
                            if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
                                return;
                            }
                            Object obj = map.get(C12019a.f68657d);
                            String string2 = "";
                            if (obj != null) {
                                string = obj.toString();
                                editorEdit.putString(C12019a.f68657d, string);
                                Log.m44029i("ULogConfigManager", "[log register] save did is ".concat(String.valueOf(string)));
                            } else {
                                string = "";
                            }
                            Object obj2 = map.get(C12019a.f68656c);
                            if (obj2 != null) {
                                String string3 = obj2.toString();
                                Log.m44029i("ULogConfigManager", "[log register] save uid before base64 is ".concat(String.valueOf(string3)));
                                strM66032a = C12021c.m66032a(string3.getBytes());
                                editorEdit.putString(C12019a.f68656c, strM66032a);
                                Log.m44029i("ULogConfigManager", "[log register] save uid after base64 is ".concat(String.valueOf(strM66032a)));
                            } else {
                                strM66032a = "";
                            }
                            Object obj3 = map.get(C12019a.f68660g);
                            if (obj3 != null && strM66032a.equals(ULogManager.getUserID()) && string.equals(ULogManager.getDeviceID())) {
                                String string4 = obj3.toString();
                                if (!TextUtils.isEmpty(string4)) {
                                    JSONArray jSONArray = new JSONArray(string4);
                                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                                        JSONObject jSONObject = jSONArray.getJSONObject(i10);
                                        if (jSONObject != null) {
                                            String strOptString = jSONObject.optString(C12019a.f68661h, C12019a.f68669p);
                                            if (!TextUtils.isEmpty(strOptString)) {
                                                if (TextUtils.isEmpty(string2)) {
                                                    sb2 = new StringBuilder();
                                                    sb2.append(string2);
                                                } else {
                                                    sb2 = new StringBuilder();
                                                    sb2.append(string2);
                                                    sb2.append(JNISearchConst.LAYER_ID_DIVIDER);
                                                }
                                                sb2.append(strOptString);
                                                string2 = sb2.toString();
                                                editorEdit.putString(strOptString, jSONObject.toString());
                                                Log.m44029i("ULogConfigManager", "[log register] save task id is " + strOptString + ", task is " + jSONObject.toString());
                                                C12020b c12020b = new C12020b();
                                                int iOptInt = jSONObject.optInt(C12019a.f68662i, -1);
                                                int iOptInt2 = jSONObject.optInt(C12019a.f68663j, -1);
                                                if (iOptInt == 0) {
                                                    String str = iOptInt2 == 0 ? strM66032a : iOptInt2 == 1 ? string : null;
                                                    if (!TextUtils.isEmpty(str)) {
                                                        c12020b.f68671a = strOptString;
                                                        c12020b.f68672b = iOptInt;
                                                        c12020b.f68673c = iOptInt2;
                                                        c12020b.f68674d = str;
                                                        c12020b.f68675e = jSONObject.optLong(C12019a.f68665l, 0L);
                                                        c12020b.f68676f = jSONObject.optLong(C12019a.f68666m, 0L);
                                                        Log.m44029i("ULogConfigManager", "[log register] add mem task id is ".concat(String.valueOf(strOptString)));
                                                        ULogConfigManager.this.f68633d.add(c12020b);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            if (!TextUtils.isEmpty(string2)) {
                                editorEdit.putString(C12019a.f68658e, string2);
                                Log.m44029i("ULogConfigManager", "[log register] save task id set is ".concat(String.valueOf(string2)));
                            }
                            editorEdit.commit();
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                }
            });
        }
    }

    public List<C12020b> getTaskList() {
        return this.f68633d;
    }

    public void reMoveTaskFroSP(String str) {
        String[] strArrSplit;
        try {
            Log.m44029i("ULogConfigManager", "[log remove] remove sp. delete task id is ".concat(String.valueOf(str)));
            if (TextUtils.isEmpty(str)) {
                return;
            }
            SharedPreferences sharedPreferences = this.f68631b.getSharedPreferences("efs_ulog", 0);
            if (sharedPreferences == null || sharedPreferences.edit() == null) {
                return;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            String string = sharedPreferences.getString(C12019a.f68657d, "");
            String string2 = sharedPreferences.getString(C12019a.f68656c, "");
            String string3 = sharedPreferences.getString(C12019a.f68658e, "");
            if (!string2.equals(ULogManager.getUserID()) || !string.equals(ULogManager.getDeviceID()) || TextUtils.isEmpty(string3) || (strArrSplit = string3.split(JNISearchConst.LAYER_ID_DIVIDER)) == null) {
                return;
            }
            for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                String str2 = strArrSplit[i10];
                if (!TextUtils.isEmpty(str2) && str2.equals(str)) {
                    Log.m44029i("ULogConfigManager", "[log remove] taskId is ".concat(str2));
                    if (string3.equals(str2)) {
                        string3 = "";
                    } else {
                        string3 = string3.replaceFirst(i10 == strArrSplit.length - 1 ? JNISearchConst.LAYER_ID_DIVIDER.concat(str2) : str2 + JNISearchConst.LAYER_ID_DIVIDER, "");
                    }
                    Log.m44029i("ULogConfigManager", "[log remove] put id set is ".concat(String.valueOf(string3)));
                    editorEdit.putString(C12019a.f68658e, string3);
                    editorEdit.remove(str2);
                    editorEdit.commit();
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void removeTask(C12020b c12020b) {
        Vector<C12020b> vector = this.f68633d;
        if (vector == null || !vector.contains(c12020b)) {
            return;
        }
        Log.m44029i("ULogConfigManager", "[log remove] remove mem. task id is " + c12020b.f68671a);
        this.f68633d.remove(c12020b);
    }
}
