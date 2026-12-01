package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.HashSet;
import se.C18471j;

/* JADX INFO: loaded from: classes4.dex */
public final class jl3 {

    /* JADX INFO: renamed from: f */
    public static final Object f50883f = new Object();

    /* JADX INFO: renamed from: a */
    public final Context f50884a;

    /* JADX INFO: renamed from: b */
    public final SharedPreferences f50885b;

    /* JADX INFO: renamed from: c */
    public final String f50886c;

    /* JADX INFO: renamed from: d */
    public final uk3 f50887d;

    /* JADX INFO: renamed from: e */
    public boolean f50888e;

    public jl3(Context context, EnumC9392qv enumC9392qv, uk3 uk3Var, boolean z10) {
        this.f50888e = false;
        this.f50884a = context;
        this.f50886c = Integer.toString(enumC9392qv.mo46754k());
        this.f50885b = context.getSharedPreferences("pcvmspf", 0);
        this.f50887d = uk3Var;
        this.f50888e = z10;
    }

    /* JADX INFO: renamed from: h */
    public static String m51392h(C9466sv c9466sv) {
        C9727zv c9727zvM46643m0 = C8797aw.m46643m0();
        c9727zvM46643m0.m58809A(c9466sv.m55864f0().m46646f0());
        c9727zvM46643m0.m58810B(c9466sv.m55864f0().m46647g0());
        c9727zvM46643m0.m58812D(c9466sv.m55864f0().m46649i0());
        c9727zvM46643m0.m58813E(c9466sv.m55864f0().m46650j0());
        c9727zvM46643m0.m58811C(c9466sv.m55864f0().m46648h0());
        return C18471j.m89647a(((C8797aw) c9727zvM46643m0.m48133v()).m51687e());
    }

    /* JADX INFO: renamed from: a */
    public final boolean m51393a(C9466sv c9466sv, il3 il3Var) {
        boolean z10;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (f50883f) {
            try {
                C8797aw c8797awM51402k = m51402k(1);
                String strM46646f0 = c9466sv.m55864f0().m46646f0();
                if (c8797awM51402k != null && c8797awM51402k.m46646f0().equals(strM46646f0)) {
                    m51400i(4014, jCurrentTimeMillis);
                    return false;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                File fileM51397e = m51397e(strM46646f0);
                if (fileM51397e.exists()) {
                    String str = true != fileM51397e.isDirectory() ? "0" : "1";
                    String str2 = true != fileM51397e.isFile() ? "0" : "1";
                    z10 = false;
                    StringBuilder sb2 = new StringBuilder(7);
                    sb2.append("d:");
                    sb2.append(str);
                    sb2.append(",f:");
                    sb2.append(str2);
                    m51401j(4023, jCurrentTimeMillis2, sb2.toString());
                    m51400i(4015, jCurrentTimeMillis2);
                } else {
                    z10 = false;
                    if (!fileM51397e.mkdirs()) {
                        m51401j(4024, jCurrentTimeMillis2, "cw:".concat(true != fileM51397e.canWrite() ? "0" : "1"));
                        m51400i(4015, jCurrentTimeMillis2);
                        return false;
                    }
                }
                File fileM51397e2 = m51397e(strM46646f0);
                File file = new File(fileM51397e2, "pcam.jar");
                File file2 = new File(fileM51397e2, "pcbc");
                if (!fl3.m49364b(file, c9466sv.m55865g0().m47695e())) {
                    m51400i(4016, jCurrentTimeMillis);
                    return z10;
                }
                if (!fl3.m49364b(file2, c9466sv.m55866h0().m47695e())) {
                    m51400i(4017, jCurrentTimeMillis);
                    return z10;
                }
                if (il3Var != null && !il3Var.mo50758a(file)) {
                    m51400i(4018, jCurrentTimeMillis);
                    fl3.m49367e(fileM51397e2);
                    return z10;
                }
                String strM51392h = m51392h(c9466sv);
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                SharedPreferences sharedPreferences = this.f50885b;
                String string = sharedPreferences.getString(m51399g(), null);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(m51399g(), strM51392h);
                if (string != null) {
                    editorEdit.putString(m51398f(), string);
                }
                if (!editorEdit.commit()) {
                    m51400i(4019, jCurrentTimeMillis3);
                    return z10;
                }
                HashSet hashSet = new HashSet();
                C8797aw c8797awM51402k2 = m51402k(1);
                if (c8797awM51402k2 != null) {
                    hashSet.add(c8797awM51402k2.m46646f0());
                }
                C8797aw c8797awM51402k3 = m51402k(2);
                if (c8797awM51402k3 != null) {
                    hashSet.add(c8797awM51402k3.m46646f0());
                }
                boolean z11 = z10;
                File[] fileArrListFiles = new File(this.f50884a.getDir("pccache", z11 ? 1 : 0), this.f50886c).listFiles();
                int length = fileArrListFiles.length;
                for (int i10 = z11 ? 1 : 0; i10 < length; i10++) {
                    File file3 = fileArrListFiles[i10];
                    if (!hashSet.contains(file3.getName())) {
                        fl3.m49367e(file3);
                    }
                }
                m51400i(5014, jCurrentTimeMillis);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m51394b(C9466sv c9466sv) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (f50883f) {
            try {
                if (!fl3.m49364b(new File(m51397e(c9466sv.m55864f0().m46646f0()), "pcbc"), c9466sv.m55866h0().m47695e())) {
                    m51400i(4020, jCurrentTimeMillis);
                    return false;
                }
                String strM51392h = m51392h(c9466sv);
                SharedPreferences.Editor editorEdit = this.f50885b.edit();
                editorEdit.putString(m51399g(), strM51392h);
                boolean zCommit = editorEdit.commit();
                if (zCommit) {
                    m51400i(5015, jCurrentTimeMillis);
                } else {
                    m51400i(4021, jCurrentTimeMillis);
                }
                return zCommit;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final dl3 m51395c(int i10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (f50883f) {
            try {
                C8797aw c8797awM51402k = m51402k(1);
                if (c8797awM51402k == null) {
                    m51400i(4022, jCurrentTimeMillis);
                    return null;
                }
                File fileM51397e = m51397e(c8797awM51402k.m46646f0());
                File file = new File(fileM51397e, "pcam.jar");
                if (!file.exists()) {
                    file = new File(fileM51397e, "pcam");
                }
                File file2 = new File(fileM51397e, "pcbc");
                File file3 = new File(fileM51397e, "pcopt");
                m51400i(5016, jCurrentTimeMillis);
                return new dl3(c8797awM51402k, file, file2, file3);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m51396d(int i10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (f50883f) {
            try {
                C8797aw c8797awM51402k = m51402k(1);
                if (c8797awM51402k == null) {
                    m51400i(4025, jCurrentTimeMillis);
                    return false;
                }
                File fileM51397e = m51397e(c8797awM51402k.m46646f0());
                if (!new File(fileM51397e, "pcam.jar").exists()) {
                    m51400i(4026, jCurrentTimeMillis);
                    return false;
                }
                if (new File(fileM51397e, "pcbc").exists()) {
                    m51400i(5019, jCurrentTimeMillis);
                    return true;
                }
                m51400i(4027, jCurrentTimeMillis);
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final File m51397e(String str) {
        return new File(new File(this.f50884a.getDir("pccache", 0), this.f50886c), str);
    }

    /* JADX INFO: renamed from: f */
    public final String m51398f() {
        return "FBAMTD".concat(String.valueOf(this.f50886c));
    }

    /* JADX INFO: renamed from: g */
    public final String m51399g() {
        return "LATMTD".concat(String.valueOf(this.f50886c));
    }

    /* JADX INFO: renamed from: i */
    public final void m51400i(int i10, long j10) {
        this.f50887d.mo56618b(i10, j10);
    }

    /* JADX INFO: renamed from: j */
    public final void m51401j(int i10, long j10, String str) {
        this.f50887d.mo56617a(i10, j10, str);
    }

    /* JADX INFO: renamed from: k */
    public final C8797aw m51402k(int i10) {
        SharedPreferences sharedPreferences = this.f50885b;
        String string = i10 == 1 ? sharedPreferences.getString(m51399g(), null) : sharedPreferences.getString(m51398f(), null);
        if (string == null) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            byte[] bArrM89648b = C18471j.m89648b(string);
            c85 c85Var = c85.f45180b;
            return C8797aw.m46642l0(c85.m47680F(bArrM89648b, 0, bArrM89648b.length), this.f50888e ? t85.m56047b() : t85.m56048c());
        } catch (ca5 unused) {
            return null;
        } catch (NullPointerException unused2) {
            m51400i(2029, jCurrentTimeMillis);
            return null;
        } catch (RuntimeException unused3) {
            m51400i(2032, jCurrentTimeMillis);
            return null;
        }
    }
}
