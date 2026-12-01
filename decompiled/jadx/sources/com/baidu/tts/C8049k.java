package com.baidu.tts;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.tools.SharedPreferencesUtils;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.tts.k */
/* JADX INFO: loaded from: classes3.dex */
public class C8049k extends C8012e4 {

    /* JADX INFO: renamed from: b */
    public int f38930b;

    /* JADX INFO: renamed from: c */
    public String f38931c;

    /* JADX INFO: renamed from: d */
    public Context f38932d;

    /* JADX INFO: renamed from: e */
    public String f38933e;

    public C8049k() {
        this.f38930b = -2;
        this.f38932d = C8011e3.m42903e().m42905c();
    }

    @Override // com.baidu.tts.C8012e4
    /* JADX INFO: renamed from: a */
    public void mo42909a(int i10, Map<String, List<String>> map, JSONObject jSONObject) throws Throwable {
        EnumC8088q2 enumC8088q2 = EnumC8088q2.STATE;
        int iOptInt = jSONObject.optInt("err_no");
        this.f38930b = iOptInt;
        LoggerProxy.m42870d("GetLicenseHandler", " onSuccess statusCode: " + i10 + " errNo: " + iOptInt);
        String strOptString = jSONObject.optString("err_msg");
        long jOptLong = jSONObject.optLong("expires");
        long jOptLong2 = jSONObject.optLong("time");
        SharedPreferencesUtils.putLong(this.f38932d, SharedPreferencesUtils.LICENSE_EXPIRES, jOptLong);
        SharedPreferencesUtils.putInt(this.f38932d, SharedPreferencesUtils.LICENSE_LAST_ERROR_NO, iOptInt);
        if (!TextUtils.isEmpty(this.f38933e)) {
            SharedPreferencesUtils.putString(this.f38932d, SharedPreferencesUtils.LICENSE_LAST_SN, this.f38933e);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = jCurrentTimeMillis - jOptLong2;
        if (j10 >= 60000 || j10 <= 0) {
            SharedPreferencesUtils.putLong(this.f38932d, SharedPreferencesUtils.LICENSE_TIME, jCurrentTimeMillis);
        } else {
            SharedPreferencesUtils.putLong(this.f38932d, SharedPreferencesUtils.LICENSE_TIME, jOptLong2);
        }
        String strReplaceAll = jSONObject.optString("license").replaceAll("license_begin|license_end", "");
        if (iOptInt == 0 && !strReplaceAll.isEmpty()) {
            File file = new File(this.f38931c);
            if (file.exists()) {
                File file2 = new File(this.f38931c + "_new");
                boolean zM42967a = m42967a(this.f38931c + "_new", strReplaceAll);
                StringBuilder sb2 = new StringBuilder("isSave=");
                sb2.append(zM42967a);
                LoggerProxy.m42870d("GetLicenseHandler", sb2.toString());
                LoggerProxy.m42870d("GetLicenseHandler", "isDelete=" + file.delete());
                LoggerProxy.m42870d("GetLicenseHandler", "isRename=" + file2.renameTo(file));
            } else {
                LoggerProxy.m42870d("GetLicenseHandler", "isSave=" + m42967a(this.f38931c, strReplaceAll));
            }
            SharedPreferencesUtils.putBoolean(this.f38932d, SharedPreferencesUtils.LICENSE_IS_REGISTER, true);
        }
        LoggerProxy.m42870d("GetLicenseHandler", "getLicense statusCode: " + i10 + " err_msg: " + strOptString + " err_no: " + iOptInt);
    }

    public C8049k(String str) {
        this();
        this.f38931c = str;
    }

    @Override // com.baidu.tts.C8012e4
    /* JADX INFO: renamed from: a */
    public void mo42908a(int i10, Map<String, List<String>> map, Throwable th2, JSONObject jSONObject) {
        LoggerProxy.m42870d("GetLicenseHandler", "getLicense statusCode: " + i10);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x005d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public boolean m42967a(String str, String str2) throws Throwable {
        Exception e10;
        Throwable th2;
        FileOutputStream fileOutputStream = null;
        try {
            File file = new File(str);
            if (!file.exists()) {
                new File(file.getParent()).mkdirs();
                file.createNewFile();
            }
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                fileOutputStream2.write(str2.getBytes(DataUtil.UTF8));
                try {
                    fileOutputStream2.close();
                    return true;
                } catch (IOException e11) {
                    e11.printStackTrace();
                    return true;
                }
            } catch (Exception e12) {
                e10 = e12;
                fileOutputStream = fileOutputStream2;
                try {
                    LoggerProxy.m42870d("GetLicenseHandler", "download license success, write file failed");
                    this.f38930b = -1010;
                    e10.printStackTrace();
                    if (fileOutputStream == null) {
                        return false;
                    }
                    try {
                        fileOutputStream.close();
                        return false;
                    } catch (IOException e13) {
                        e13.printStackTrace();
                        return false;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    th = th2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                            throw th;
                        } catch (IOException e14) {
                            e14.printStackTrace();
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th2 = th4;
                fileOutputStream = fileOutputStream2;
                th = th2;
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                    throw th;
                }
                throw th;
            }
        } catch (Exception e15) {
            e10 = e15;
        } catch (Throwable th5) {
            th = th5;
            if (fileOutputStream != null) {
                fileOutputStream.close();
                throw th;
            }
            throw th;
        }
    }
}
