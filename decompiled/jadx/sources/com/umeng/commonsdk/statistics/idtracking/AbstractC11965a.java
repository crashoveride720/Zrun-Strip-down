package com.umeng.commonsdk.statistics.idtracking;

import com.efs.sdk.base.core.util.NetworkUtil;
import com.umeng.commonsdk.statistics.proto.C11988a;
import com.umeng.commonsdk.statistics.proto.C11989b;
import com.umeng.commonsdk.statistics.proto.C11990c;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.umeng.commonsdk.statistics.idtracking.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC11965a {

    /* JADX INFO: renamed from: a */
    private final int f68284a = 10;

    /* JADX INFO: renamed from: b */
    private final int f68285b = 100;

    /* JADX INFO: renamed from: c */
    private final String f68286c;

    /* JADX INFO: renamed from: d */
    private List<C11988a> f68287d;

    /* JADX INFO: renamed from: e */
    private C11989b f68288e;

    public AbstractC11965a(String str) {
        this.f68286c = str;
    }

    /* JADX INFO: renamed from: g */
    private boolean m65668g() {
        C11989b c11989b = this.f68288e;
        String strM65781b = c11989b == null ? null : c11989b.m65781b();
        int iM65789h = c11989b == null ? 0 : c11989b.m65789h();
        String strM65669a = m65669a(mo65678f());
        if (strM65669a == null || strM65669a.equals(strM65781b)) {
            return false;
        }
        if (c11989b == null) {
            c11989b = new C11989b();
        }
        c11989b.m65778a(strM65669a);
        c11989b.m65777a(System.currentTimeMillis());
        c11989b.m65776a(iM65789h + 1);
        C11988a c11988a = new C11988a();
        c11988a.m65740a(this.f68286c);
        c11988a.m65745c(strM65669a);
        c11988a.m65742b(strM65781b);
        c11988a.m65739a(c11989b.m65786e());
        if (this.f68287d == null) {
            this.f68287d = new ArrayList(2);
        }
        this.f68287d.add(c11988a);
        if (this.f68287d.size() > 10) {
            this.f68287d.remove(0);
        }
        this.f68288e = c11989b;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m65671a(C11990c c11990c) {
        this.f68288e = c11990c.m65818c().get(this.f68286c);
        List<C11988a> listM65824h = c11990c.m65824h();
        if (listM65824h == null || listM65824h.size() <= 0) {
            return;
        }
        if (this.f68287d == null) {
            this.f68287d = new ArrayList();
        }
        for (C11988a c11988a : listM65824h) {
            if (this.f68286c.equals(c11988a.f68354a)) {
                this.f68287d.add(c11988a);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public String m65674b() {
        return this.f68286c;
    }

    /* JADX INFO: renamed from: c */
    public boolean m65675c() {
        C11989b c11989b = this.f68288e;
        return c11989b == null || c11989b.m65789h() <= 100;
    }

    /* JADX INFO: renamed from: d */
    public C11989b m65676d() {
        return this.f68288e;
    }

    /* JADX INFO: renamed from: e */
    public List<C11988a> m65677e() {
        return this.f68287d;
    }

    /* JADX INFO: renamed from: f */
    public abstract String mo65678f();

    /* JADX INFO: renamed from: a */
    public void m65670a(C11989b c11989b) {
        this.f68288e = c11989b;
    }

    /* JADX INFO: renamed from: a */
    public void m65672a(List<C11988a> list) {
        this.f68287d = list;
    }

    /* JADX INFO: renamed from: a */
    public String m65669a(String str) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.length() == 0 || "0".equals(strTrim) || NetworkUtil.NETWORK_CLASS_UNKNOWN.equals(strTrim.toLowerCase(Locale.US))) {
            return null;
        }
        return strTrim;
    }

    /* JADX INFO: renamed from: a */
    public boolean m65673a() {
        return m65668g();
    }
}
