package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public final class xp4 {

    /* JADX INFO: renamed from: c */
    public static final Logger f59836c = Logger.getLogger(xp4.class.getName());

    /* JADX INFO: renamed from: d */
    public static final xp4 f59837d = new xp4();

    /* JADX INFO: renamed from: a */
    public final ConcurrentMap f59838a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    public final ConcurrentMap f59839b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static xp4 m57925a() {
        return f59837d;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m57926b(hh4 hh4Var, boolean z10) throws GeneralSecurityException {
        m57930f(hh4Var, 1, z10);
    }

    /* JADX INFO: renamed from: c */
    public final hh4 m57927c(String str, Class cls) throws GeneralSecurityException {
        hh4 hh4VarM57931g = m57931g(str);
        if (hh4VarM57931g.zzc().equals(cls)) {
            return hh4VarM57931g;
        }
        String name = cls.getName();
        String strValueOf = String.valueOf(hh4VarM57931g.getClass());
        String string = hh4VarM57931g.zzc().toString();
        StringBuilder sb2 = new StringBuilder(name.length() + 53 + strValueOf.length() + 23 + string.length());
        sb2.append("Primitive type ");
        sb2.append(name);
        sb2.append(" not supported by key manager of type ");
        sb2.append(strValueOf);
        sb2.append(", which only supports: ");
        sb2.append(string);
        throw new GeneralSecurityException(sb2.toString());
    }

    /* JADX INFO: renamed from: d */
    public final hh4 m57928d(String str) throws GeneralSecurityException {
        return m57931g(str);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m57929e(String str) {
        return ((Boolean) this.f59839b.get(str)).booleanValue();
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m57930f(hh4 hh4Var, int i10, boolean z10) throws GeneralSecurityException {
        if (!zo4.m58761a(i10)) {
            throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");
        }
        m57932h(hh4Var, false, z10);
    }

    /* JADX INFO: renamed from: g */
    public final synchronized hh4 m57931g(String str) throws GeneralSecurityException {
        ConcurrentMap concurrentMap;
        concurrentMap = this.f59838a;
        if (!concurrentMap.containsKey(str)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 98);
            sb2.append("No key manager found for key type ");
            sb2.append(str);
            sb2.append(", see https://developers.google.com/tink/faq/registration_errors");
            throw new GeneralSecurityException(sb2.toString());
        }
        return (hh4) concurrentMap.get(str);
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m57932h(hh4 hh4Var, boolean z10, boolean z11) throws GeneralSecurityException {
        try {
            String strMo49424p = hh4Var.mo49424p();
            if (z11) {
                ConcurrentMap concurrentMap = this.f59839b;
                if (concurrentMap.containsKey(strMo49424p) && !((Boolean) concurrentMap.get(strMo49424p)).booleanValue()) {
                    throw new GeneralSecurityException("New keys are already disallowed for key type ".concat(strMo49424p));
                }
            }
            ConcurrentMap concurrentMap2 = this.f59838a;
            hh4 hh4Var2 = (hh4) concurrentMap2.get(strMo49424p);
            if (hh4Var2 != null && !hh4Var2.getClass().equals(hh4Var.getClass())) {
                f59836c.logp(Level.WARNING, "com.google.crypto.tink.internal.KeyManagerRegistry", "insertKeyManager", "Attempted overwrite of a registered key manager for key type ".concat(strMo49424p));
                throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", strMo49424p, hh4Var2.getClass().getName(), hh4Var.getClass().getName()));
            }
            concurrentMap2.putIfAbsent(strMo49424p, hh4Var);
            this.f59839b.put(strMo49424p, Boolean.valueOf(z11));
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
