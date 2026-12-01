package com.baidu.mshield.sharedpreferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.utility.C4162a;
import com.baidu.mshield.utility.C4168g;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.baidu.mshield.sharedpreferences.c */
/* JADX INFO: loaded from: classes2.dex */
public class SharedPreferencesC4161c implements SharedPreferences {

    /* JADX INFO: renamed from: a */
    public SharedPreferences f20736a;

    /* JADX INFO: renamed from: b */
    public Context f20737b;

    /* JADX INFO: renamed from: c */
    public int f20738c;

    /* JADX INFO: renamed from: d */
    public SharedPreferences.Editor f20739d;

    /* JADX INFO: renamed from: e */
    public boolean f20740e;

    /* JADX INFO: renamed from: f */
    public String f20741f;

    /* JADX INFO: renamed from: g */
    public String f20742g;

    public SharedPreferencesC4161c(Context context, SharedPreferences sharedPreferences, String str, boolean z10, int i10, String str2) {
        this.f20737b = context;
        this.f20738c = i10;
        this.f20736a = sharedPreferences;
        this.f20739d = new SharedPreferencesEditorC4160b(context, sharedPreferences != null ? sharedPreferences.edit() : null, str, z10, this.f20738c, str2);
        this.f20740e = z10;
        this.f20741f = str;
        this.f20742g = str2;
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m18170a(String str, String str2, String str3) {
        try {
            C4134a.m17967b("SPT callProviderGet:" + str + JNISearchConst.LAYER_ID_DIVIDER + str2 + JNISearchConst.LAYER_ID_DIVIDER + str3);
            Bundle bundle = new Bundle();
            bundle.putString("operation", str);
            bundle.putString("pref_name", this.f20741f);
            bundle.putString("key", str2);
            bundle.putString("defult_value", str3);
            if (!this.f20740e) {
                return C4168g.m18232a(this.f20737b, "CallPreferences", bundle);
            }
            boolean zIsEmpty = TextUtils.isEmpty(this.f20742g);
            Context context = this.f20737b;
            return zIsEmpty ? C4168g.m18232a(context, "CallPreferences", bundle) : C4168g.m18234a(context, "CallPreferences", bundle, this.f20742g);
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return null;
        }
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        throw new RuntimeException("This preference not allow to call contains.");
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        SharedPreferences.Editor editor = this.f20739d;
        if (editor != null) {
            return editor;
        }
        SharedPreferences sharedPreferences = this.f20736a;
        if (sharedPreferences != null) {
            return sharedPreferences.edit();
        }
        return null;
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        throw new RuntimeException("This preference not allow to call getAll.");
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z10) {
        try {
            if (this.f20738c != 1 || (this.f20740e && !TextUtils.isEmpty(this.f20742g))) {
                Bundle bundleM18170a = m18170a("getBoolean", str, String.valueOf(z10));
                if (bundleM18170a != null) {
                    C4134a.m17967b("SPT getBoolean:return by resultBundle");
                    return bundleM18170a.getBoolean("result", z10);
                }
            } else if (this.f20736a != null) {
                C4134a.m17967b("SPT getBoolean:return by mBase");
                return this.f20736a.getBoolean(str, z10);
            }
            return z10;
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return z10;
        }
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f10) {
        try {
            if (this.f20738c != 1 || (this.f20740e && !TextUtils.isEmpty(this.f20742g))) {
                Bundle bundleM18170a = m18170a("getFloat", str, String.valueOf(f10));
                if (bundleM18170a != null) {
                    C4134a.m17967b("SPT getFloat:return by resultBundle");
                    return bundleM18170a.getFloat("result", f10);
                }
            } else if (this.f20736a != null) {
                C4134a.m17967b("SPT getFloat:return by mBase");
                return this.f20736a.getFloat(str, f10);
            }
            return f10;
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return f10;
        }
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i10) {
        try {
            if (this.f20738c != 1 || (this.f20740e && !TextUtils.isEmpty(this.f20742g))) {
                Bundle bundleM18170a = m18170a("getInt", str, String.valueOf(i10));
                if (bundleM18170a != null) {
                    C4134a.m17967b("SPT getInt:return by resultBundle");
                    return bundleM18170a.getInt("result", i10);
                }
            } else if (this.f20736a != null) {
                C4134a.m17967b("SPT getInt:return by mBase");
                return this.f20736a.getInt(str, i10);
            }
            return i10;
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return i10;
        }
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j10) {
        try {
            if (this.f20738c != 1 || (this.f20740e && !TextUtils.isEmpty(this.f20742g))) {
                Bundle bundleM18170a = m18170a("getLong", str, String.valueOf(j10));
                if (bundleM18170a != null) {
                    C4134a.m17967b("SPT getLong:return by resultBundle");
                    return bundleM18170a.getLong("result", j10);
                }
            } else if (this.f20736a != null) {
                C4134a.m17967b("SPT getLong:return by mBase");
                return this.f20736a.getLong(str, j10);
            }
            return j10;
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return j10;
        }
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        try {
            if (this.f20738c != 1 || (this.f20740e && !TextUtils.isEmpty(this.f20742g))) {
                Bundle bundleM18170a = m18170a("getString", str, str2);
                if (bundleM18170a != null) {
                    C4134a.m17967b("SPT getString:return by resultBundle");
                    return bundleM18170a.getString("result", str2);
                }
            } else if (this.f20736a != null) {
                C4134a.m17967b("SPT getString:return by mBase");
                return this.f20736a.getString(str, str2);
            }
            return str2;
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return str2;
        }
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        throw new RuntimeException("This preference not allow to call getStringSet.");
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        try {
            SharedPreferences sharedPreferences = this.f20736a;
            if (sharedPreferences != null) {
                sharedPreferences.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            }
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        try {
            SharedPreferences sharedPreferences = this.f20736a;
            if (sharedPreferences != null) {
                sharedPreferences.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
            }
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }

    public SharedPreferencesC4161c(Context context, SharedPreferences sharedPreferences, String str, boolean z10, int i10) {
        this(context, sharedPreferences, str, z10, i10, null);
    }
}
