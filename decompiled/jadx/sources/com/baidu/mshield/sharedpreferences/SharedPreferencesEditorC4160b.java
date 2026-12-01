package com.baidu.mshield.sharedpreferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.utility.C4162a;
import com.baidu.mshield.utility.C4168g;
import java.util.Set;

/* JADX INFO: renamed from: com.baidu.mshield.sharedpreferences.b */
/* JADX INFO: loaded from: classes2.dex */
public class SharedPreferencesEditorC4160b implements SharedPreferences.Editor {

    /* JADX INFO: renamed from: a */
    public SharedPreferences.Editor f20730a;

    /* JADX INFO: renamed from: b */
    public Context f20731b;

    /* JADX INFO: renamed from: c */
    public int f20732c;

    /* JADX INFO: renamed from: d */
    public String f20733d;

    /* JADX INFO: renamed from: e */
    public boolean f20734e;

    /* JADX INFO: renamed from: f */
    public String f20735f;

    public SharedPreferencesEditorC4160b(Context context, SharedPreferences.Editor editor, String str, boolean z10, int i10, String str2) {
        this.f20731b = context;
        this.f20730a = editor;
        this.f20732c = i10;
        this.f20733d = str;
        this.f20734e = z10;
        this.f20735f = str2;
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m18169a(Bundle bundle) {
        try {
            C4134a.m17967b("SPT callProviderPut:" + bundle);
            bundle.putString("pref_name", this.f20733d);
            if (!this.f20734e) {
                return C4168g.m18232a(this.f20731b, "CallPreferences", bundle);
            }
            boolean zIsEmpty = TextUtils.isEmpty(this.f20735f);
            Context context = this.f20731b;
            return zIsEmpty ? C4168g.m18232a(context, "CallPreferences", bundle) : C4168g.m18234a(context, "CallPreferences", bundle, this.f20735f);
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return null;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public void apply() {
        SharedPreferences.Editor editor;
        if (this.f20732c == 1) {
            if ((!this.f20734e || TextUtils.isEmpty(this.f20735f)) && (editor = this.f20730a) != null) {
                editor.apply();
            }
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        throw new RuntimeException("This editor not allow to call clear.");
    }

    @Override // android.content.SharedPreferences.Editor
    public boolean commit() {
        SharedPreferences.Editor editor;
        if (this.f20732c != 1 || ((this.f20734e && !TextUtils.isEmpty(this.f20735f)) || (editor = this.f20730a) == null)) {
            return true;
        }
        return editor.commit();
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String str, boolean z10) {
        try {
            if (this.f20732c != 1 || (this.f20734e && !TextUtils.isEmpty(this.f20735f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putBoolean");
                bundle.putString("key", str);
                bundle.putBoolean("value", z10);
                m18169a(bundle);
                return this;
            }
            if (this.f20730a != null) {
                C4134a.m17967b("SPT putBoolean:put by mBase");
                SharedPreferences.Editor editor = this.f20730a;
                if (editor != null) {
                    editor.putBoolean(str, z10);
                }
            }
            return this;
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return this;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String str, float f10) {
        try {
            if (this.f20732c != 1 || (this.f20734e && !TextUtils.isEmpty(this.f20735f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putFloat");
                bundle.putString("key", str);
                bundle.putFloat("value", f10);
                m18169a(bundle);
                return this;
            }
            if (this.f20730a != null) {
                C4134a.m17967b("SPT putFloat:put by mBase");
                SharedPreferences.Editor editor = this.f20730a;
                if (editor != null) {
                    editor.putFloat(str, f10);
                }
            }
            return this;
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return this;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String str, int i10) {
        try {
            if (this.f20732c != 1 || (this.f20734e && !TextUtils.isEmpty(this.f20735f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putInt");
                bundle.putString("key", str);
                bundle.putInt("value", i10);
                m18169a(bundle);
                return this;
            }
            if (this.f20730a != null) {
                C4134a.m17967b("SPT putInt:put by mBase");
                SharedPreferences.Editor editor = this.f20730a;
                if (editor != null) {
                    editor.putInt(str, i10);
                }
            }
            return this;
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return this;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String str, long j10) {
        try {
            if (this.f20732c != 1 || (this.f20734e && !TextUtils.isEmpty(this.f20735f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putLong");
                bundle.putString("key", str);
                bundle.putLong("value", j10);
                m18169a(bundle);
                return this;
            }
            if (this.f20730a != null) {
                C4134a.m17967b("SPT putLong:put by mBase");
                SharedPreferences.Editor editor = this.f20730a;
                if (editor != null) {
                    editor.putLong(str, j10);
                }
            }
            return this;
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return this;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String str, String str2) {
        try {
            if (this.f20732c != 1 || (this.f20734e && !TextUtils.isEmpty(this.f20735f))) {
                Bundle bundle = new Bundle();
                bundle.putString("operation", "putString");
                bundle.putString("key", str);
                bundle.putString("value", str2);
                m18169a(bundle);
                return this;
            }
            if (this.f20730a != null) {
                C4134a.m17967b("SPT putString:put by mBase");
                SharedPreferences.Editor editor = this.f20730a;
                if (editor != null) {
                    editor.putString(str, str2);
                }
            }
            return this;
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return this;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
        throw new RuntimeException("This editor not allow to call putStringSet.");
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String str) {
        throw new RuntimeException("This editor not allow to call remove.");
    }
}
