package com.baidu.navisdk.crash;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import org.json.JSONArray;
import org.json.JSONObject;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20232n;

/* JADX INFO: renamed from: com.baidu.navisdk.crash.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4642a {

    /* JADX INFO: renamed from: a */
    private final ArrayList<C4643b> f22143a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    private SharedPreferences f22144b;

    /* JADX INFO: renamed from: com.baidu.navisdk.crash.a$b */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f22145a;

        static {
            int[] iArr = new int[C4643b.a.values().length];
            iArr[C4643b.a.EQUALS.ordinal()] = 1;
            iArr[C4643b.a.CONTAINS.ordinal()] = 2;
            iArr[C4643b.a.STARTSWITH.ordinal()] = 3;
            f22145a = iArr;
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: b */
    private final List<C4643b> m20803b() {
        ArrayList arrayList;
        String strM20804c;
        try {
            synchronized (this) {
                try {
                    if (this.f22143a.isEmpty() && (strM20804c = m20804c()) != null && strM20804c.length() != 0) {
                        m20807a(new JSONObject(strM20804c), false);
                    }
                    if (this.f22143a.isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList();
                        arrayList.addAll(this.f22143a);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private final synchronized String m20804c() {
        String string;
        string = null;
        try {
            SharedPreferences sharedPreferences = this.f22144b;
            if (sharedPreferences != null) {
                string = sharedPreferences.getString("exception_rules", null);
            }
        } catch (Exception unused) {
        }
        return string;
    }

    /* JADX INFO: renamed from: a */
    public final C20232n<Boolean, Integer> m20805a(Thread thread, Throwable th2) {
        thread.getClass();
        try {
            String stackTraceString = Log.getStackTraceString(th2);
            stackTraceString.getClass();
            List<C4643b> listM20803b = m20803b();
            if (listM20803b != null && !listM20803b.isEmpty() && !TextUtils.isEmpty(stackTraceString)) {
                for (C4643b c4643b : listM20803b) {
                    if (c4643b.m20810c() != null) {
                        if (!TextUtils.isEmpty(c4643b.m20809b())) {
                            C4643b.a aVarM20810c = c4643b.m20810c();
                            int i10 = aVarM20810c == null ? -1 : b.f22145a[aVarM20810c.ordinal()];
                            if (i10 == 1) {
                                if (C15526s.m79938b(stackTraceString, c4643b.m20809b())) {
                                    return new C20232n<>(Boolean.FALSE, Integer.valueOf(c4643b.m20808a()));
                                }
                            } else if (i10 == 2) {
                                if (C19614g0.m93895a0(stackTraceString, c4643b.m20809b(), false, 2, null)) {
                                    return new C20232n<>(Boolean.FALSE, Integer.valueOf(c4643b.m20808a()));
                                }
                            } else if (i10 == 3 && C19606c0.m93828U(stackTraceString, c4643b.m20809b(), false, 2, null)) {
                                return new C20232n<>(Boolean.FALSE, Integer.valueOf(c4643b.m20808a()));
                            }
                        } else if (TextUtils.isEmpty(c4643b.m20811d())) {
                            continue;
                        } else {
                            C4643b.a aVarM20810c2 = c4643b.m20810c();
                            int i11 = aVarM20810c2 == null ? -1 : b.f22145a[aVarM20810c2.ordinal()];
                            if (i11 == 1) {
                                if (C15526s.m79938b(thread.getName(), c4643b.m20811d())) {
                                    return new C20232n<>(Boolean.FALSE, Integer.valueOf(c4643b.m20808a()));
                                }
                            } else if (i11 == 2) {
                                String name = thread.getName();
                                name.getClass();
                                if (C19614g0.m93895a0(name, c4643b.m20811d(), false, 2, null)) {
                                    return new C20232n<>(Boolean.FALSE, Integer.valueOf(c4643b.m20808a()));
                                }
                            } else if (i11 == 3) {
                                String name2 = thread.getName();
                                name2.getClass();
                                if (C19606c0.m93828U(name2, c4643b.m20811d(), false, 2, null)) {
                                    return new C20232n<>(Boolean.FALSE, Integer.valueOf(c4643b.m20808a()));
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return new C20232n<>(Boolean.TRUE, -1);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.crash.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    private final synchronized void m20800a() {
        try {
            SharedPreferences sharedPreferences = this.f22144b;
            if (sharedPreferences != null) {
                sharedPreferences.edit().remove("exception_rules").apply();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private final synchronized void m20802a(String str) {
        SharedPreferences sharedPreferences;
        try {
            if (!TextUtils.isEmpty(str) && (sharedPreferences = this.f22144b) != null) {
                sharedPreferences.edit().putString("exception_rules", str).apply();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m20801a(C4642a c4642a, JSONObject jSONObject, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        c4642a.m20807a(jSONObject, z10);
    }

    /* JADX INFO: renamed from: a */
    public final void m20807a(JSONObject jSONObject, boolean z10) {
        if (jSONObject == null) {
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rules");
        if (jSONArrayOptJSONArray == null) {
            m20800a();
            synchronized (this) {
                this.f22143a.clear();
                C20221e0 c20221e0 = C20221e0.f100007a;
            }
            return;
        }
        try {
            List<C4643b> listM20799a = m20799a(jSONArrayOptJSONArray);
            if (listM20799a != null && !listM20799a.isEmpty()) {
                synchronized (this) {
                    this.f22143a.clear();
                    this.f22143a.addAll(listM20799a);
                }
                if (z10) {
                    String string = jSONObject.toString();
                    string.getClass();
                    m20802a(string);
                    return;
                }
                return;
            }
            m20800a();
            synchronized (this) {
                this.f22143a.clear();
                C20221e0 c20221e1 = C20221e0.f100007a;
            }
            return;
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        th2.printStackTrace();
    }

    /* JADX INFO: renamed from: a */
    private final List<C4643b> m20799a(JSONArray jSONArray) throws Exception {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("rule", "");
                String strOptString2 = jSONObjectOptJSONObject.optString("log", "");
                String strOptString3 = jSONObjectOptJSONObject.optString("thread", "");
                int iOptInt = jSONObjectOptJSONObject.optInt("id", 0);
                if (!TextUtils.isEmpty(strOptString) && (!TextUtils.isEmpty(strOptString3) || !TextUtils.isEmpty(strOptString2))) {
                    strOptString.getClass();
                    strOptString2.getClass();
                    strOptString3.getClass();
                    C4643b c4643b = new C4643b(strOptString, strOptString2, strOptString3, iOptInt);
                    if (c4643b.m20810c() != null) {
                        arrayList.add(c4643b);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final void m20806a(Context context) {
        this.f22144b = context != null ? context.getSharedPreferences("bn_exception_rule", 0) : null;
    }
}
