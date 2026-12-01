package com.google.android.gms.internal.ads;

import com.baidu.p057b.p060c.p062b.C3558d;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class as4 {

    /* JADX INFO: renamed from: a */
    public final Map f42995a;

    /* JADX INFO: renamed from: b */
    public final Map f42996b;

    /* JADX INFO: renamed from: c */
    public final Map f42997c;

    /* JADX INFO: renamed from: d */
    public final Map f42998d;

    public as4(bs4 bs4Var) {
        this.f42995a = new HashMap(bs4Var.m47273g());
        this.f42996b = new HashMap(bs4Var.m47274h());
        this.f42997c = new HashMap(bs4Var.m47275i());
        this.f42998d = new HashMap(bs4Var.m47276j());
    }

    /* JADX INFO: renamed from: a */
    public final as4 m46565a(dq4 dq4Var) throws GeneralSecurityException {
        Map map = this.f42995a;
        if (!map.containsKey(dq4Var.m48315b())) {
            map.put(dq4Var.m48315b(), dq4Var);
            return this;
        }
        dq4 dq4Var2 = (dq4) map.get(dq4Var.m48315b());
        if (dq4Var2.equals(dq4Var) && dq4Var.equals(dq4Var2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(dq4Var.m48315b().toString()));
    }

    /* JADX INFO: renamed from: b */
    public final as4 m46566b(aq4 aq4Var) throws GeneralSecurityException {
        Map map = this.f42996b;
        String strM46425b = aq4Var.m46425b();
        if (!map.containsKey(strM46425b)) {
            map.put(strM46425b, aq4Var);
            return this;
        }
        aq4 aq4Var2 = (aq4) map.get(strM46425b);
        if (aq4Var2.equals(aq4Var) && aq4Var.equals(aq4Var2)) {
            return this;
        }
        C3558d.m15416a("Attempt to register non-equal parser for already existing object of type: ".concat(strM46425b));
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final as4 m46567c(ir4 ir4Var) throws GeneralSecurityException {
        Map map = this.f42997c;
        if (!map.containsKey(ir4Var.m50830b())) {
            map.put(ir4Var.m50830b(), ir4Var);
            return this;
        }
        ir4 ir4Var2 = (ir4) map.get(ir4Var.m50830b());
        if (ir4Var2.equals(ir4Var) && ir4Var.equals(ir4Var2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(ir4Var.m50830b().toString()));
    }

    /* JADX INFO: renamed from: d */
    public final as4 m46568d(fr4 fr4Var) throws GeneralSecurityException {
        Map map = this.f42998d;
        String strM49432b = fr4Var.m49432b();
        if (!map.containsKey(strM49432b)) {
            map.put(strM49432b, fr4Var);
            return this;
        }
        fr4 fr4Var2 = (fr4) map.get(strM49432b);
        if (fr4Var2.equals(fr4Var) && fr4Var.equals(fr4Var2)) {
            return this;
        }
        C3558d.m15416a("Attempt to register non-equal parser for already existing object of type: ".concat(strM49432b));
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Map m46569e() {
        return this.f42995a;
    }

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Map m46570f() {
        return this.f42996b;
    }

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Map m46571g() {
        return this.f42997c;
    }

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Map m46572h() {
        return this.f42998d;
    }

    public as4() {
        this.f42995a = new HashMap();
        this.f42996b = new HashMap();
        this.f42997c = new HashMap();
        this.f42998d = new HashMap();
    }
}
