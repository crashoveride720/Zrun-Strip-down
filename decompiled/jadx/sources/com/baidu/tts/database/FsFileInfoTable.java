package com.baidu.tts.database;

import android.content.Context;
import android.os.Build;
import com.baidu.location.LocationConst;
import com.baidu.tts.C8078o4;
import com.baidu.tts.tools.CommonUtility;
import javax.net.ssl.HostnameVerifier;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class FsFileInfoTable {

    public enum Field {
        ABS_PATH("absPath", "varchar primary key"),
        STATE(LocationConst.HDYawConst.KEY_HD_YAW_STATE, "integer");


        /* JADX INFO: renamed from: a */
        public final String f38701a;

        /* JADX INFO: renamed from: b */
        public final String f38702b;

        Field(String str, String str2) {
            this.f38701a = str;
            this.f38702b = str2;
        }

        public String getColumnName() {
            return this.f38701a;
        }

        public String getDataType() {
            return this.f38702b;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m42888a(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("System", Build.VERSION.RELEASE);
            jSONObject.put("SystemVersion", Build.VERSION.SDK + "");
            jSONObject.put("PhoneModel", Build.MODEL);
            jSONObject.put("CPU", Build.CPU_ABI);
            jSONObject.put("NetworkType", CommonUtility.getNetworkInfo(context));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: a */
    public static HostnameVerifier m42889a() {
        return new C8078o4();
    }
}
