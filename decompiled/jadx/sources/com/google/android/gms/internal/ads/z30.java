package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p641te.C18881c;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class z30 implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: g */
    public Context f60679g;

    /* JADX INFO: renamed from: a */
    public final Object f60673a = new Object();

    /* JADX INFO: renamed from: b */
    public final ConditionVariable f60674b = new ConditionVariable();

    /* JADX INFO: renamed from: c */
    public volatile boolean f60675c = false;

    /* JADX INFO: renamed from: d */
    public volatile boolean f60676d = false;

    /* JADX INFO: renamed from: e */
    public SharedPreferences f60677e = null;

    /* JADX INFO: renamed from: f */
    public Bundle f60678f = new Bundle();

    /* JADX INFO: renamed from: h */
    public JSONObject f60680h = new JSONObject();

    /* JADX INFO: renamed from: i */
    public boolean f60681i = false;

    /* JADX INFO: renamed from: j */
    public boolean f60682j = false;

    /* JADX WARN: Code duplicated, block: B:51:0x00ae A[Catch: all -> 0x0054, TRY_ENTER, TryCatch #2 {all -> 0x0054, blocks: (B:22:0x0046, B:37:0x0064, B:39:0x006d, B:40:0x0075, B:42:0x007b, B:44:0x008b, B:46:0x00a0, B:51:0x00ae, B:53:0x00b2, B:55:0x00c2, B:57:0x00d7, B:60:0x00e0, B:70:0x011f, B:74:0x0128, B:76:0x0135, B:78:0x0143, B:79:0x014c, B:81:0x015a, B:83:0x015e, B:84:0x0161, B:63:0x00f1, B:65:0x00ff, B:67:0x0107, B:68:0x0112, B:26:0x004d, B:32:0x005a), top: B:98:0x0046, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b2 A[Catch: all -> 0x0054, TryCatch #2 {all -> 0x0054, blocks: (B:22:0x0046, B:37:0x0064, B:39:0x006d, B:40:0x0075, B:42:0x007b, B:44:0x008b, B:46:0x00a0, B:51:0x00ae, B:53:0x00b2, B:55:0x00c2, B:57:0x00d7, B:60:0x00e0, B:70:0x011f, B:74:0x0128, B:76:0x0135, B:78:0x0143, B:79:0x014c, B:81:0x015a, B:83:0x015e, B:84:0x0161, B:63:0x00f1, B:65:0x00ff, B:67:0x0107, B:68:0x0112, B:26:0x004d, B:32:0x005a), top: B:98:0x0046, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00e0 A[Catch: all -> 0x0054, TRY_ENTER, TryCatch #2 {all -> 0x0054, blocks: (B:22:0x0046, B:37:0x0064, B:39:0x006d, B:40:0x0075, B:42:0x007b, B:44:0x008b, B:46:0x00a0, B:51:0x00ae, B:53:0x00b2, B:55:0x00c2, B:57:0x00d7, B:60:0x00e0, B:70:0x011f, B:74:0x0128, B:76:0x0135, B:78:0x0143, B:79:0x014c, B:81:0x015a, B:83:0x015e, B:84:0x0161, B:63:0x00f1, B:65:0x00ff, B:67:0x0107, B:68:0x0112, B:26:0x004d, B:32:0x005a), top: B:98:0x0046, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f1 A[Catch: all -> 0x0054, TryCatch #2 {all -> 0x0054, blocks: (B:22:0x0046, B:37:0x0064, B:39:0x006d, B:40:0x0075, B:42:0x007b, B:44:0x008b, B:46:0x00a0, B:51:0x00ae, B:53:0x00b2, B:55:0x00c2, B:57:0x00d7, B:60:0x00e0, B:70:0x011f, B:74:0x0128, B:76:0x0135, B:78:0x0143, B:79:0x014c, B:81:0x015a, B:83:0x015e, B:84:0x0161, B:63:0x00f1, B:65:0x00ff, B:67:0x0107, B:68:0x0112, B:26:0x004d, B:32:0x005a), top: B:98:0x0046, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00ff A[Catch: all -> 0x0054, TryCatch #2 {all -> 0x0054, blocks: (B:22:0x0046, B:37:0x0064, B:39:0x006d, B:40:0x0075, B:42:0x007b, B:44:0x008b, B:46:0x00a0, B:51:0x00ae, B:53:0x00b2, B:55:0x00c2, B:57:0x00d7, B:60:0x00e0, B:70:0x011f, B:74:0x0128, B:76:0x0135, B:78:0x0143, B:79:0x014c, B:81:0x015a, B:83:0x015e, B:84:0x0161, B:63:0x00f1, B:65:0x00ff, B:67:0x0107, B:68:0x0112, B:26:0x004d, B:32:0x005a), top: B:98:0x0046, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0123 A[Catch: all -> 0x000f, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x000f, blocks: (B:7:0x0009, B:9:0x000d, B:13:0x0012, B:15:0x0017, B:16:0x0019, B:18:0x002b, B:19:0x002f, B:20:0x0031, B:47:0x00a4, B:48:0x00a8, B:49:0x00ab, B:58:0x00db, B:72:0x0123, B:85:0x0168, B:86:0x016f, B:88:0x0171, B:89:0x0178, B:22:0x0046, B:37:0x0064, B:39:0x006d, B:40:0x0075, B:42:0x007b, B:44:0x008b, B:46:0x00a0, B:51:0x00ae, B:53:0x00b2, B:55:0x00c2, B:57:0x00d7, B:60:0x00e0, B:70:0x011f, B:74:0x0128, B:76:0x0135, B:78:0x0143, B:79:0x014c, B:81:0x015a, B:83:0x015e, B:84:0x0161, B:63:0x00f1, B:65:0x00ff, B:67:0x0107, B:68:0x0112, B:26:0x004d, B:32:0x005a), top: B:101:0x0009, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0128 A[Catch: all -> 0x0054, TRY_ENTER, TryCatch #2 {all -> 0x0054, blocks: (B:22:0x0046, B:37:0x0064, B:39:0x006d, B:40:0x0075, B:42:0x007b, B:44:0x008b, B:46:0x00a0, B:51:0x00ae, B:53:0x00b2, B:55:0x00c2, B:57:0x00d7, B:60:0x00e0, B:70:0x011f, B:74:0x0128, B:76:0x0135, B:78:0x0143, B:79:0x014c, B:81:0x015a, B:83:0x015e, B:84:0x0161, B:63:0x00f1, B:65:0x00ff, B:67:0x0107, B:68:0x0112, B:26:0x004d, B:32:0x005a), top: B:98:0x0046, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0135 A[Catch: all -> 0x0054, TryCatch #2 {all -> 0x0054, blocks: (B:22:0x0046, B:37:0x0064, B:39:0x006d, B:40:0x0075, B:42:0x007b, B:44:0x008b, B:46:0x00a0, B:51:0x00ae, B:53:0x00b2, B:55:0x00c2, B:57:0x00d7, B:60:0x00e0, B:70:0x011f, B:74:0x0128, B:76:0x0135, B:78:0x0143, B:79:0x014c, B:81:0x015a, B:83:0x015e, B:84:0x0161, B:63:0x00f1, B:65:0x00ff, B:67:0x0107, B:68:0x0112, B:26:0x004d, B:32:0x005a), top: B:98:0x0046, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x015a A[Catch: all -> 0x0054, TryCatch #2 {all -> 0x0054, blocks: (B:22:0x0046, B:37:0x0064, B:39:0x006d, B:40:0x0075, B:42:0x007b, B:44:0x008b, B:46:0x00a0, B:51:0x00ae, B:53:0x00b2, B:55:0x00c2, B:57:0x00d7, B:60:0x00e0, B:70:0x011f, B:74:0x0128, B:76:0x0135, B:78:0x0143, B:79:0x014c, B:81:0x015a, B:83:0x015e, B:84:0x0161, B:63:0x00f1, B:65:0x00ff, B:67:0x0107, B:68:0x0112, B:26:0x004d, B:32:0x005a), top: B:98:0x0046, outer: #4 }] */
    /* JADX INFO: renamed from: a */
    public final void m58499a(Context context) {
        Context applicationContext;
        final SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        ConditionVariable conditionVariable;
        n50 n50Var;
        if (this.f60675c) {
            return;
        }
        synchronized (this.f60673a) {
            try {
                if (this.f60675c) {
                    return;
                }
                if (!this.f60676d) {
                    this.f60676d = true;
                }
                this.f60681i = TextUtils.equals(context.getPackageName(), "com.google.android.gms");
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.f60679g = context;
                try {
                    this.f60678f = C18881c.m91789a(context).m91784c(this.f60679g.getPackageName(), 128).metaData;
                } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
                }
                try {
                    Context context2 = this.f60679g;
                    SharedPreferences sharedPreferencesM56413b = null;
                    if (context2 == null) {
                        context2 = null;
                    } else {
                        try {
                            applicationContext = context2.createPackageContext("com.google.android.gms", 0);
                        } catch (PackageManager.NameNotFoundException unused2) {
                            applicationContext = null;
                        }
                        if (applicationContext != null || (applicationContext = context2.getApplicationContext()) != null) {
                            context2 = applicationContext;
                        }
                    }
                    if (context2 != null) {
                        C19327a0.m93449a();
                        sharedPreferencesM56413b = u30.m56413b(context2);
                    }
                    if (sharedPreferencesM56413b != null) {
                        x60.m57731c(new v30(this, sharedPreferencesM56413b));
                    }
                    if (!this.f60681i) {
                        n50 n50Var2 = w50.f58915d;
                        if (((Long) n50Var2.m53280e()).longValue() > 0 && m30.m52607d(this.f60679g) >= ((Long) n50Var2.m53280e()).longValue()) {
                            this.f60682j = true;
                            this.f60675c = true;
                            this.f60676d = false;
                            conditionVariable = this.f60674b;
                        } else if (this.f60681i) {
                            Context context3 = this.f60679g;
                            if (!((Boolean) e60.f46783k.m53280e()).booleanValue()) {
                                if (((Boolean) e60.f46784l.m53280e()).booleanValue()) {
                                    if (new JSONObject((String) d40.m48051a(new z64() { // from class: com.google.android.gms.internal.ads.x30
                                        @Override // com.google.android.gms.internal.ads.z64
                                        /* JADX INFO: renamed from: k */
                                        public final /* synthetic */ Object mo46013k() {
                                            return sharedPreferences.getString("app_settings_json", "{}");
                                        }
                                    })).optBoolean("local_flags_enabled")) {
                                    }
                                }
                                if (context2 == null) {
                                    C19327a0.m93449a();
                                    this.f60677e = u30.m56413b(context2);
                                    if (!this.f60681i) {
                                        C19327a0.m93452d().m51598a(this.f60679g);
                                    }
                                    if (!((Boolean) e60.f46775c.m53280e()).booleanValue()) {
                                        sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                                    }
                                    m58505g(this.f60677e);
                                    this.f60675c = true;
                                    this.f60676d = false;
                                    this.f60674b.open();
                                    return;
                                }
                                this.f60676d = false;
                                conditionVariable = this.f60674b;
                            }
                            context2 = this.f60679g;
                            if (context2 == null) {
                                C19327a0.m93449a();
                                this.f60677e = u30.m56413b(context2);
                                if (!this.f60681i) {
                                    C19327a0.m93452d().m51598a(this.f60679g);
                                }
                                if (!((Boolean) e60.f46775c.m53280e()).booleanValue()) {
                                    sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                                }
                                m58505g(this.f60677e);
                                this.f60675c = true;
                                this.f60676d = false;
                                this.f60674b.open();
                                return;
                            }
                            this.f60676d = false;
                            conditionVariable = this.f60674b;
                        } else {
                            n50Var = w50.f58917f;
                            if (((Long) n50Var.m53280e()).longValue() > 0 || m30.m52606c(this.f60679g) < ((Long) n50Var.m53280e()).longValue()) {
                                Context context4 = this.f60679g;
                                if (!((Boolean) e60.f46783k.m53280e()).booleanValue()) {
                                    if (((Boolean) e60.f46784l.m53280e()).booleanValue() && (sharedPreferences = context4.getSharedPreferences("admob", 0)) != null) {
                                        try {
                                            if (new JSONObject((String) d40.m48051a(new z64() { // from class: com.google.android.gms.internal.ads.x30
                                                @Override // com.google.android.gms.internal.ads.z64
                                                /* JADX INFO: renamed from: k */
                                                public final /* synthetic */ Object mo46013k() {
                                                    return sharedPreferences.getString("app_settings_json", "{}");
                                                }
                                            })).optBoolean("local_flags_enabled")) {
                                            }
                                        } catch (JSONException unused3) {
                                        }
                                    }
                                    if (context2 == null) {
                                        C19327a0.m93449a();
                                        this.f60677e = u30.m56413b(context2);
                                        if (!this.f60681i && ((Boolean) e60.f46777e.m53280e()).booleanValue()) {
                                            C19327a0.m93452d().m51598a(this.f60679g);
                                        }
                                        if (!((Boolean) e60.f46775c.m53280e()).booleanValue() && (sharedPreferences2 = this.f60677e) != null) {
                                            sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                                        }
                                        m58505g(this.f60677e);
                                        this.f60675c = true;
                                        this.f60676d = false;
                                        this.f60674b.open();
                                        return;
                                    }
                                    this.f60676d = false;
                                    conditionVariable = this.f60674b;
                                }
                                context2 = this.f60679g;
                                if (context2 == null) {
                                    C19327a0.m93449a();
                                    this.f60677e = u30.m56413b(context2);
                                    if (!this.f60681i) {
                                        C19327a0.m93452d().m51598a(this.f60679g);
                                    }
                                    if (!((Boolean) e60.f46775c.m53280e()).booleanValue()) {
                                        sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                                    }
                                    m58505g(this.f60677e);
                                    this.f60675c = true;
                                    this.f60676d = false;
                                    this.f60674b.open();
                                    return;
                                }
                                this.f60676d = false;
                                conditionVariable = this.f60674b;
                            } else {
                                this.f60682j = true;
                                this.f60675c = true;
                                this.f60676d = false;
                                conditionVariable = this.f60674b;
                            }
                        }
                    } else if (this.f60681i) {
                        n50Var = w50.f58917f;
                        if (((Long) n50Var.m53280e()).longValue() > 0) {
                            Context context5 = this.f60679g;
                            if (!((Boolean) e60.f46783k.m53280e()).booleanValue()) {
                                if (((Boolean) e60.f46784l.m53280e()).booleanValue()) {
                                    if (new JSONObject((String) d40.m48051a(new z64() { // from class: com.google.android.gms.internal.ads.x30
                                        @Override // com.google.android.gms.internal.ads.z64
                                        /* JADX INFO: renamed from: k */
                                        public final /* synthetic */ Object mo46013k() {
                                            return sharedPreferences.getString("app_settings_json", "{}");
                                        }
                                    })).optBoolean("local_flags_enabled")) {
                                    }
                                }
                                if (context2 == null) {
                                    C19327a0.m93449a();
                                    this.f60677e = u30.m56413b(context2);
                                    if (!this.f60681i) {
                                        C19327a0.m93452d().m51598a(this.f60679g);
                                    }
                                    if (!((Boolean) e60.f46775c.m53280e()).booleanValue()) {
                                        sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                                    }
                                    m58505g(this.f60677e);
                                    this.f60675c = true;
                                    this.f60676d = false;
                                    this.f60674b.open();
                                    return;
                                }
                                this.f60676d = false;
                                conditionVariable = this.f60674b;
                            }
                            context2 = this.f60679g;
                            if (context2 == null) {
                                C19327a0.m93449a();
                                this.f60677e = u30.m56413b(context2);
                                if (!this.f60681i) {
                                    C19327a0.m93452d().m51598a(this.f60679g);
                                }
                                if (!((Boolean) e60.f46775c.m53280e()).booleanValue()) {
                                    sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                                }
                                m58505g(this.f60677e);
                                this.f60675c = true;
                                this.f60676d = false;
                                this.f60674b.open();
                                return;
                            }
                            this.f60676d = false;
                            conditionVariable = this.f60674b;
                        } else {
                            Context context6 = this.f60679g;
                            if (!((Boolean) e60.f46783k.m53280e()).booleanValue()) {
                                if (((Boolean) e60.f46784l.m53280e()).booleanValue()) {
                                    if (new JSONObject((String) d40.m48051a(new z64() { // from class: com.google.android.gms.internal.ads.x30
                                        @Override // com.google.android.gms.internal.ads.z64
                                        /* JADX INFO: renamed from: k */
                                        public final /* synthetic */ Object mo46013k() {
                                            return sharedPreferences.getString("app_settings_json", "{}");
                                        }
                                    })).optBoolean("local_flags_enabled")) {
                                    }
                                }
                                if (context2 == null) {
                                    C19327a0.m93449a();
                                    this.f60677e = u30.m56413b(context2);
                                    if (!this.f60681i) {
                                        C19327a0.m93452d().m51598a(this.f60679g);
                                    }
                                    if (!((Boolean) e60.f46775c.m53280e()).booleanValue()) {
                                        sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                                    }
                                    m58505g(this.f60677e);
                                    this.f60675c = true;
                                    this.f60676d = false;
                                    this.f60674b.open();
                                    return;
                                }
                                this.f60676d = false;
                                conditionVariable = this.f60674b;
                            }
                            context2 = this.f60679g;
                            if (context2 == null) {
                                C19327a0.m93449a();
                                this.f60677e = u30.m56413b(context2);
                                if (!this.f60681i) {
                                    C19327a0.m93452d().m51598a(this.f60679g);
                                }
                                if (!((Boolean) e60.f46775c.m53280e()).booleanValue()) {
                                    sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                                }
                                m58505g(this.f60677e);
                                this.f60675c = true;
                                this.f60676d = false;
                                this.f60674b.open();
                                return;
                            }
                            this.f60676d = false;
                            conditionVariable = this.f60674b;
                        }
                    } else {
                        Context context7 = this.f60679g;
                        if (!((Boolean) e60.f46783k.m53280e()).booleanValue()) {
                            if (((Boolean) e60.f46784l.m53280e()).booleanValue()) {
                                if (new JSONObject((String) d40.m48051a(new z64() { // from class: com.google.android.gms.internal.ads.x30
                                    @Override // com.google.android.gms.internal.ads.z64
                                    /* JADX INFO: renamed from: k */
                                    public final /* synthetic */ Object mo46013k() {
                                        return sharedPreferences.getString("app_settings_json", "{}");
                                    }
                                })).optBoolean("local_flags_enabled")) {
                                }
                            }
                            if (context2 == null) {
                                C19327a0.m93449a();
                                this.f60677e = u30.m56413b(context2);
                                if (!this.f60681i) {
                                    C19327a0.m93452d().m51598a(this.f60679g);
                                }
                                if (!((Boolean) e60.f46775c.m53280e()).booleanValue()) {
                                    sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                                }
                                m58505g(this.f60677e);
                                this.f60675c = true;
                                this.f60676d = false;
                                this.f60674b.open();
                                return;
                            }
                            this.f60676d = false;
                            conditionVariable = this.f60674b;
                        }
                        context2 = this.f60679g;
                        if (context2 == null) {
                            C19327a0.m93449a();
                            this.f60677e = u30.m56413b(context2);
                            if (!this.f60681i) {
                                C19327a0.m93452d().m51598a(this.f60679g);
                            }
                            if (!((Boolean) e60.f46775c.m53280e()).booleanValue()) {
                                sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                            }
                            m58505g(this.f60677e);
                            this.f60675c = true;
                            this.f60676d = false;
                            this.f60674b.open();
                            return;
                        }
                        this.f60676d = false;
                        conditionVariable = this.f60674b;
                    }
                    conditionVariable.open();
                } catch (Throwable th2) {
                    this.f60676d = false;
                    this.f60674b.open();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m58500b() {
        return this.f60681i;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m58501c() {
        return this.f60682j;
    }

    /* JADX INFO: renamed from: d */
    public final Object m58502d(final s30 s30Var) {
        if (!this.f60674b.block(5000L)) {
            synchronized (this.f60673a) {
                try {
                    if (!this.f60676d) {
                        throw new IllegalStateException("Flags.initialize() was not called!");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        if (!this.f60675c || this.f60677e == null || this.f60682j) {
            synchronized (this.f60673a) {
                if (this.f60675c && this.f60677e != null && !this.f60682j) {
                }
                return s30Var.m55432f();
            }
        }
        if (s30Var.m55434m() != 2) {
            return (s30Var.m55434m() == 1 && this.f60680h.has(s30Var.m55431e())) ? s30Var.mo53255c(this.f60680h) : d40.m48051a(new z64() { // from class: com.google.android.gms.internal.ads.y30
                @Override // com.google.android.gms.internal.ads.z64
                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Object mo46013k() {
                    return this.f60071a.m58504f(s30Var);
                }
            });
        }
        Bundle bundle = this.f60678f;
        return bundle == null ? s30Var.m55432f() : s30Var.mo53253a(bundle);
    }

    /* JADX INFO: renamed from: e */
    public final Object m58503e(s30 s30Var) {
        return (this.f60675c || this.f60676d) ? m58502d(s30Var) : s30Var.m55432f();
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object m58504f(s30 s30Var) {
        return s30Var.mo53256d(this.f60677e);
    }

    /* JADX INFO: renamed from: g */
    public final void m58505g(final SharedPreferences sharedPreferences) {
        if (sharedPreferences != null) {
            try {
                this.f60680h = new JSONObject((String) d40.m48051a(new z64() { // from class: com.google.android.gms.internal.ads.w30
                    @Override // com.google.android.gms.internal.ads.z64
                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ Object mo46013k() {
                        return sharedPreferences.getString("flag_configuration", "{}");
                    }
                }));
            } catch (JSONException unused) {
            }
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if ("flag_configuration".equals(str)) {
            m58505g(sharedPreferences);
        }
    }
}
