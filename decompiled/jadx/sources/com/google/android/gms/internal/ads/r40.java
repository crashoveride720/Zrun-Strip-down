package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.umeng.ccg.C11902a;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class r40 {

    /* JADX INFO: renamed from: a */
    public final List f55337a = new LinkedList();

    /* JADX INFO: renamed from: b */
    public final Map f55338b;

    /* JADX INFO: renamed from: c */
    public final Object f55339c;

    public r40(boolean z10, String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f55338b = linkedHashMap;
        this.f55339c = new Object();
        linkedHashMap.put(C11902a.f67838w, "make_wv");
        linkedHashMap.put("ad_format", str2);
    }

    /* JADX INFO: renamed from: f */
    public static final o40 m54944f() {
        return new o40(C19070s.m92449o().mo89627a(), null, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m54945a(r40 r40Var) {
        synchronized (this.f55339c) {
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m54946b(o40 o40Var, long j10, String... strArr) {
        synchronized (this.f55339c) {
            this.f55337a.add(new o40(j10, strArr[0], o40Var));
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final q40 m54947c() {
        q40 q40Var;
        boolean zBooleanValue = ((Boolean) C19327a0.m93451c().m58502d(b40.f43506J2)).booleanValue();
        StringBuilder sb2 = new StringBuilder();
        HashMap map = new HashMap();
        synchronized (this.f55339c) {
            try {
                List<o40> list = this.f55337a;
                for (o40 o40Var : list) {
                    long jM53726a = o40Var.m53726a();
                    String strM53727b = o40Var.m53727b();
                    o40 o40VarM53728c = o40Var.m53728c();
                    if (o40VarM53728c != null && jM53726a > 0) {
                        long jM53726a2 = jM53726a - o40VarM53728c.m53726a();
                        sb2.append(strM53727b);
                        sb2.append('.');
                        sb2.append(jM53726a2);
                        sb2.append(',');
                        if (zBooleanValue) {
                            if (map.containsKey(Long.valueOf(o40VarM53728c.m53726a()))) {
                                StringBuilder sb3 = (StringBuilder) map.get(Long.valueOf(o40VarM53728c.m53726a()));
                                sb3.append('+');
                                sb3.append(strM53727b);
                            } else {
                                map.put(Long.valueOf(o40VarM53728c.m53726a()), new StringBuilder(strM53727b));
                            }
                        }
                    }
                }
                list.clear();
                String string = null;
                if (!TextUtils.isEmpty(null)) {
                    sb2.append((String) null);
                } else if (sb2.length() > 0) {
                    sb2.setLength(sb2.length() - 1);
                }
                StringBuilder sb4 = new StringBuilder();
                if (zBooleanValue) {
                    for (Map.Entry entry : map.entrySet()) {
                        sb4.append((CharSequence) entry.getValue());
                        sb4.append('.');
                        sb4.append(C19070s.m92449o().mo89628b() + (((Long) entry.getKey()).longValue() - C19070s.m92449o().mo89627a()));
                        sb4.append(',');
                    }
                    if (sb4.length() > 0) {
                        sb4.setLength(sb4.length() - 1);
                    }
                    string = sb4.toString();
                }
                q40Var = new q40(sb2.toString(), string);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return q40Var;
    }

    /* JADX INFO: renamed from: d */
    public final void m54948d(String str, String str2) {
        g40 g40VarM57504e;
        if (TextUtils.isEmpty(str2) || (g40VarM57504e = C19070s.m92446l().m57504e()) == null) {
            return;
        }
        synchronized (this.f55339c) {
            n40 n40VarM49588d = g40VarM57504e.m49588d(str);
            Map map = this.f55338b;
            map.put(str, n40VarM49588d.mo51100a((String) map.get(str), str2));
        }
    }

    /* JADX INFO: renamed from: e */
    public final Map m54949e() {
        Map map;
        synchronized (this.f55339c) {
            C19070s.m92446l().m57504e();
            map = this.f55338b;
        }
        return map;
    }
}
