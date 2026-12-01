package p781zd;

import ae.C0195o;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.b40;
import com.google.android.gms.internal.ads.so3;
import com.google.android.gms.internal.ads.to3;
import com.google.android.gms.internal.ads.u54;
import com.google.android.gms.internal.ads.uo3;
import com.google.android.gms.internal.ads.w64;
import java.io.IOException;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: renamed from: zd.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C21145d {
    /* JADX INFO: renamed from: a */
    public static void m98793a(Context context) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f44159u7)).booleanValue() && context != null) {
            context.deleteDatabase("OfflineUpload.db");
        }
        try {
            so3 so3VarM55756i = so3.m55756i(context);
            to3 to3VarM56307i = to3.m56307i(context);
            uo3 uo3VarM56660a = uo3.m56660a(context);
            so3VarM55756i.m55759l();
            so3VarM55756i.m55760m();
            to3VarM56307i.m56309k();
            uo3VarM56660a.m56661b(null);
        } catch (IOException e10) {
            C19070s.m92446l().m57511l(e10, "clearStorageOnIdlessMode");
        }
    }

    /* JADX INFO: renamed from: b */
    public static Bundle m98794b(Context context, String str) {
        JSONArray jSONArray;
        int i10;
        Object obj;
        SharedPreferences sharedPreferences;
        String str2;
        if (TextUtils.isEmpty(str)) {
            jSONArray = null;
        } else {
            try {
                jSONArray = new JSONArray(str);
            } catch (JSONException e10) {
                int i11 = C21183m1.f102850b;
                C0195o.m903b("JSON parsing error", e10);
                jSONArray = null;
            }
        }
        if (jSONArray == null) {
            return Bundle.EMPTY;
        }
        Bundle bundle = new Bundle();
        for (int i12 = 0; i12 < jSONArray.length(); i12++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i12);
            String strOptString = jSONObjectOptJSONObject.optString("bk");
            String strOptString2 = jSONObjectOptJSONObject.optString("sk");
            int iOptInt = jSONObjectOptJSONObject.optInt("type", -1);
            if (iOptInt == 0) {
                i10 = 1;
            } else if (iOptInt != 1) {
                i10 = iOptInt != 2 ? 0 : 3;
            } else {
                i10 = 2;
            }
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && i10 != 0) {
                List listM57268g = w64.m57262a(u54.m56421d('/')).m57268g(strOptString2);
                if (listM57268g.size() > 2 || listM57268g.isEmpty()) {
                    obj = null;
                } else {
                    if (listM57268g.size() == 1) {
                        sharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                        str2 = (String) listM57268g.get(0);
                    } else {
                        sharedPreferences = context.getSharedPreferences((String) listM57268g.get(0), 0);
                        str2 = (String) listM57268g.get(1);
                    }
                    obj = sharedPreferences.getAll().get(str2);
                }
                if (obj != null) {
                    int i13 = i10 - 1;
                    if (i13 != 0) {
                        if (i13 != 1) {
                            if (obj instanceof Boolean) {
                                bundle.putBoolean(strOptString, ((Boolean) obj).booleanValue());
                            }
                        } else if (obj instanceof Integer) {
                            bundle.putInt(strOptString, ((Integer) obj).intValue());
                        } else if (obj instanceof Long) {
                            bundle.putLong(strOptString, ((Long) obj).longValue());
                        } else if (obj instanceof Float) {
                            bundle.putFloat(strOptString, ((Float) obj).floatValue());
                        }
                    } else if (obj instanceof String) {
                        bundle.putString(strOptString, (String) obj);
                    }
                }
            }
        }
        return bundle;
    }

    /* JADX INFO: renamed from: c */
    public static Bundle m98795c(Context context, String str, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        if (TextUtils.isEmpty(str)) {
            return Bundle.EMPTY;
        }
        PreferenceManager.getDefaultSharedPreferences(context).registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
        return m98794b(context, str);
    }
}
