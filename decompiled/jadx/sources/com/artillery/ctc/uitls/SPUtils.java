package com.artillery.ctc.uitls;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import androidx.annotation.Keep;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import p278d8.AbstractC13032i;

/* JADX INFO: loaded from: classes.dex */
@Keep
@SuppressLint({"ApplySharedPref"})
public final class SPUtils {
    private static final Map<String, SPUtils> SP_UTILS_MAP = new HashMap();

    /* JADX INFO: renamed from: sp */
    private SharedPreferences f12975sp;

    private SPUtils(String str) {
        this.f12975sp = AbstractC13032i.m70189a().getSharedPreferences(str, 0);
    }

    public static SPUtils getInstance(String str, int i10) {
        SPUtils sPUtils;
        if (isSpace(str)) {
            str = "spUtils";
        }
        Map<String, SPUtils> map = SP_UTILS_MAP;
        SPUtils sPUtils2 = map.get(str);
        if (sPUtils2 != null) {
            return sPUtils2;
        }
        synchronized (SPUtils.class) {
            try {
                sPUtils = map.get(str);
                if (sPUtils == null) {
                    sPUtils = new SPUtils(str, i10);
                    map.put(str, sPUtils);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return sPUtils;
    }

    private static boolean isSpace(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!Character.isWhitespace(str.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public void clear(boolean z10) {
        SharedPreferences sharedPreferences = this.f12975sp;
        if (z10) {
            sharedPreferences.edit().clear().commit();
        } else {
            sharedPreferences.edit().clear().apply();
        }
    }

    public boolean contains(String str) {
        return this.f12975sp.contains(str);
    }

    public Map<String, ?> getAll() {
        return this.f12975sp.getAll();
    }

    public boolean getBoolean(String str, boolean z10) {
        return this.f12975sp.getBoolean(str, z10);
    }

    public float getFloat(String str) {
        return getFloat(str, -1.0f);
    }

    public int getInt(String str, int i10) {
        return this.f12975sp.getInt(str, i10);
    }

    public long getLong(String str) {
        return getLong(str, -1L);
    }

    public String getString(String str) {
        return getString(str, "");
    }

    public Set<String> getStringSet(String str) {
        return getStringSet(str, Collections.EMPTY_SET);
    }

    public void put(String str, String str2, boolean z10) {
        SharedPreferences sharedPreferences = this.f12975sp;
        if (z10) {
            sharedPreferences.edit().putString(str, str2).commit();
        } else {
            sharedPreferences.edit().putString(str, str2).apply();
        }
    }

    public void remove(String str, boolean z10) {
        SharedPreferences sharedPreferences = this.f12975sp;
        if (z10) {
            sharedPreferences.edit().remove(str).commit();
        } else {
            sharedPreferences.edit().remove(str).apply();
        }
    }

    public boolean getBoolean(String str) {
        return getBoolean(str, false);
    }

    public float getFloat(String str, float f10) {
        return this.f12975sp.getFloat(str, f10);
    }

    public int getInt(String str) {
        return getInt(str, -1);
    }

    public long getLong(String str, long j10) {
        return this.f12975sp.getLong(str, j10);
    }

    public String getString(String str, String str2) {
        return this.f12975sp.getString(str, str2);
    }

    public Set<String> getStringSet(String str, Set<String> set) {
        return this.f12975sp.getStringSet(str, set);
    }

    private SPUtils(String str, int i10) {
        this.f12975sp = AbstractC13032i.m70189a().getSharedPreferences(str, i10);
    }

    public void clear() {
        clear(false);
    }

    public void put(String str, String str2) {
        put(str, str2, false);
    }

    public void remove(String str) {
        remove(str, false);
    }

    public void put(String str, int i10) {
        put(str, i10, false);
    }

    public void put(String str, int i10, boolean z10) {
        SharedPreferences sharedPreferences = this.f12975sp;
        if (z10) {
            sharedPreferences.edit().putInt(str, i10).commit();
        } else {
            sharedPreferences.edit().putInt(str, i10).apply();
        }
    }

    public void put(String str, long j10) {
        put(str, j10, false);
    }

    public void put(String str, long j10, boolean z10) {
        SharedPreferences sharedPreferences = this.f12975sp;
        if (z10) {
            sharedPreferences.edit().putLong(str, j10).commit();
        } else {
            sharedPreferences.edit().putLong(str, j10).apply();
        }
    }

    public void put(String str, float f10) {
        put(str, f10, false);
    }

    public void put(String str, float f10, boolean z10) {
        SharedPreferences sharedPreferences = this.f12975sp;
        if (z10) {
            sharedPreferences.edit().putFloat(str, f10).commit();
        } else {
            sharedPreferences.edit().putFloat(str, f10).apply();
        }
    }

    public void put(String str, boolean z10) {
        put(str, z10, false);
    }

    public void put(String str, boolean z10, boolean z11) {
        SharedPreferences sharedPreferences = this.f12975sp;
        if (z11) {
            sharedPreferences.edit().putBoolean(str, z10).commit();
        } else {
            sharedPreferences.edit().putBoolean(str, z10).apply();
        }
    }

    public static SPUtils getInstance(int i10) {
        return getInstance("", i10);
    }

    public void put(String str, Set<String> set) {
        put(str, set, false);
    }

    public static SPUtils getInstance(String str) {
        return getInstance(str, 0);
    }

    public void put(String str, Set<String> set, boolean z10) {
        SharedPreferences sharedPreferences = this.f12975sp;
        if (z10) {
            sharedPreferences.edit().putStringSet(str, set).commit();
        } else {
            sharedPreferences.edit().putStringSet(str, set).apply();
        }
    }

    public static SPUtils getInstance() {
        return getInstance("", 0);
    }
}
