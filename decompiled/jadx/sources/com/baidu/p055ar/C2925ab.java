package com.baidu.p055ar;

import android.content.SharedPreferences;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.ar.ab */
/* JADX INFO: loaded from: classes.dex */
public class C2925ab {

    /* JADX INFO: renamed from: fA */
    private static int f13933fA = 3;

    /* JADX INFO: renamed from: fy */
    private static int f13934fy = 1;

    /* JADX INFO: renamed from: fz */
    private static int f13935fz = 2;

    /* JADX INFO: renamed from: fB */
    private Map<String, String> f13936fB = new HashMap();

    /* JADX INFO: renamed from: fC */
    private Map<String, String> f13937fC = new HashMap();

    /* JADX INFO: renamed from: fD */
    private SharedPreferences f13938fD;

    /* JADX INFO: renamed from: a */
    public void m12860a(SharedPreferences sharedPreferences) {
        this.f13938fD = sharedPreferences;
    }

    public void clearARMemory() {
        this.f13936fB.clear();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x002e A[RETURN] */
    public String getValue(int i10, String str) {
        String string;
        Map<String, String> map;
        if (i10 != f13934fy) {
            if (i10 == f13935fz) {
                map = this.f13937fC;
            } else if (i10 != f13933fA) {
                string = null;
            } else {
                SharedPreferences sharedPreferences = this.f13938fD;
                if (sharedPreferences != null) {
                    string = sharedPreferences.getString(str, "");
                } else {
                    Log.e("TAG", "prefs data store is null");
                    string = null;
                }
            }
            if (string == null) {
                return "";
            }
            return string;
        }
        map = this.f13936fB;
        string = map.get(str);
        if (string == null) {
            return "";
        }
        return string;
    }

    public void setValue(int i10, String str, String str2) {
        if (i10 == f13934fy) {
            this.f13936fB.put(str, str2);
            return;
        }
        if (i10 == f13935fz) {
            this.f13937fC.put(str, str2);
            return;
        }
        if (i10 == f13933fA) {
            SharedPreferences sharedPreferences = this.f13938fD;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString(str, str2).commit();
            } else {
                Log.e("TAG", "prefs data store is null");
            }
        }
    }
}
