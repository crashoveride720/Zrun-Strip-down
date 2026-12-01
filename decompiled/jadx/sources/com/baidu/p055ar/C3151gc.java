package com.baidu.p055ar;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.ar.gc */
/* JADX INFO: loaded from: classes.dex */
public class C3151gc {

    /* JADX INFO: renamed from: uv */
    private SparseArray<C3150gb> f14990uv = new SparseArray<>();

    /* JADX INFO: renamed from: a */
    private void m13822a(String str, String str2, boolean z10) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i10);
                    int i11 = jSONObject.getInt("type");
                    JSONArray jSONArray2 = jSONObject.getJSONArray("models");
                    int length2 = jSONArray2.length();
                    C3150gb c3150gb = new C3150gb();
                    c3150gb.type = i11;
                    c3150gb.f14988ut = z10;
                    c3150gb.f14989uu = new String[length2];
                    for (int i12 = 0; i12 < length2; i12++) {
                        JSONObject jSONObject2 = jSONArray2.getJSONObject(i12);
                        int iOptInt = jSONObject2.optInt("model_type", i12);
                        File file = new File(str2, jSONObject2.getString(MapBundleKey.MapObjKey.OBJ_DIR));
                        String strOptString = jSONObject2.optString("design_model", "");
                        if (!TextUtils.isEmpty(strOptString)) {
                            file = new File(file, strOptString);
                        }
                        String absolutePath = file.getAbsolutePath();
                        if (z10) {
                            absolutePath = absolutePath.substring(1);
                        }
                        c3150gb.f14989uu[iOptInt] = absolutePath;
                    }
                    try {
                        this.f14990uv.put(i11, c3150gb);
                    } catch (JSONException e10) {
                        e = e10;
                        e.printStackTrace();
                        return;
                    }
                }
            } catch (JSONException e11) {
                e = e11;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m13823b(File file) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
            try {
                try {
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            String string = sb2.toString();
                            try {
                                bufferedReader.close();
                                return string;
                            } catch (IOException e10) {
                                e10.printStackTrace();
                                return string;
                            }
                        }
                        sb2.append(line);
                        th = th;
                        bufferedReader2 = bufferedReader;
                        if (bufferedReader2 != null) {
                            try {
                                bufferedReader2.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Exception e12) {
                    e = e12;
                    e.printStackTrace();
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
            }
        } catch (Exception e14) {
            e = e14;
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: e */
    private static String m13824e(Context context, String str) {
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(context.getAssets().open(str), "UTF-8");
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    inputStreamReader.close();
                    return sb2.toString();
                }
                sb2.append(line);
            }
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: ev */
    public SparseArray<C3150gb> m13826ev() {
        return this.f14990uv;
    }

    /* JADX INFO: renamed from: a */
    public void m13825a(String str, Context context) throws Throwable {
        String strM13823b;
        boolean z10;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.startsWith("file:///android_asset/")) {
            str = str.substring(22);
            if (!str.endsWith(WatchConstant.FAT_FS_ROOT)) {
                str = str.concat(WatchConstant.FAT_FS_ROOT);
            }
            strM13823b = m13824e(context, str.concat("dl_config.json"));
            z10 = true;
        } else {
            strM13823b = m13823b(new File(str, "dl_config.json"));
            z10 = false;
        }
        m13822a(strM13823b, str, z10);
    }
}
