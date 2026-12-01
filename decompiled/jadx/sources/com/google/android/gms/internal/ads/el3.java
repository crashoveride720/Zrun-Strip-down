package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import java.util.HashSet;
import se.C18471j;

/* JADX INFO: loaded from: classes4.dex */
public final class el3 {

    /* JADX INFO: renamed from: a */
    public final File f47002a;

    /* JADX INFO: renamed from: b */
    public final File f47003b;

    /* JADX INFO: renamed from: c */
    public final SharedPreferences f47004c;

    /* JADX INFO: renamed from: d */
    public final EnumC9392qv f47005d;

    public el3(Context context, EnumC9392qv enumC9392qv) {
        this.f47004c = context.getSharedPreferences("pcvmspf", 0);
        File dir = context.getDir("pccache", 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        this.f47002a = dir;
        File dir2 = context.getDir("tmppccache", 0);
        fl3.m49366d(dir2, true);
        this.f47003b = dir2;
        this.f47005d = enumC9392qv;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0078  */
    /* JADX INFO: renamed from: a */
    public final boolean m48761a(C9466sv c9466sv, il3 il3Var) {
        boolean z10;
        String strM46646f0 = c9466sv.m55864f0().m46646f0();
        byte[] bArrM47695e = c9466sv.m55865g0().m47695e();
        byte[] bArrM47695e2 = c9466sv.m55866h0().m47695e();
        if (!TextUtils.isEmpty(strM46646f0) && bArrM47695e2.length != 0) {
            File file = this.f47003b;
            fl3.m49367e(file);
            file.mkdirs();
            fl3.m49365c(strM46646f0, file).mkdirs();
            File fileM49363a = fl3.m49363a(strM46646f0, "pcam.jar", file);
            if ((bArrM47695e.length <= 0 || fl3.m49364b(fileM49363a, bArrM47695e)) && fl3.m49364b(fl3.m49363a(strM46646f0, "pcbc", file), bArrM47695e2)) {
                File fileM49363a2 = fl3.m49363a(c9466sv.m55864f0().m46646f0(), "pcam.jar", file);
                if (fileM49363a2.exists() && il3Var != null && !il3Var.mo50758a(fileM49363a2)) {
                    return false;
                }
                String strM46646f1 = c9466sv.m55864f0().m46646f0();
                if (TextUtils.isEmpty(strM46646f1)) {
                    z10 = false;
                } else {
                    File fileM49363a3 = fl3.m49363a(strM46646f1, "pcam.jar", file);
                    File fileM49363a4 = fl3.m49363a(strM46646f1, "pcbc", file);
                    File fileM49363a5 = fl3.m49363a(strM46646f1, "pcam.jar", m48764d());
                    File fileM49363a6 = fl3.m49363a(strM46646f1, "pcbc", m48764d());
                    if ((!fileM49363a3.exists() || fileM49363a3.renameTo(fileM49363a5)) && fileM49363a4.exists() && fileM49363a4.renameTo(fileM49363a6)) {
                        C9727zv c9727zvM46643m0 = C8797aw.m46643m0();
                        c9727zvM46643m0.m58809A(c9466sv.m55864f0().m46646f0());
                        c9727zvM46643m0.m58810B(c9466sv.m55864f0().m46647g0());
                        c9727zvM46643m0.m58812D(c9466sv.m55864f0().m46649i0());
                        c9727zvM46643m0.m58813E(c9466sv.m55864f0().m46650j0());
                        c9727zvM46643m0.m58811C(c9466sv.m55864f0().m46648h0());
                        C8797aw c8797aw = (C8797aw) c9727zvM46643m0.m48133v();
                        C8797aw c8797awM48763c = m48763c(1);
                        SharedPreferences.Editor editorEdit = this.f47004c.edit();
                        if (c8797awM48763c != null && !c8797aw.m46646f0().equals(c8797awM48763c.m46646f0())) {
                            editorEdit.putString(m48765e(), C18471j.m89647a(c8797awM48763c.m51687e()));
                        }
                        editorEdit.putString(m48766f(), C18471j.m89647a(c8797aw.m51687e()));
                        if (editorEdit.commit()) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                }
                HashSet hashSet = new HashSet();
                C8797aw c8797awM48763c2 = m48763c(1);
                if (c8797awM48763c2 != null) {
                    hashSet.add(c8797awM48763c2.m46646f0());
                }
                C8797aw c8797awM48763c3 = m48763c(2);
                if (c8797awM48763c3 != null) {
                    hashSet.add(c8797awM48763c3.m46646f0());
                }
                for (File file2 : m48764d().listFiles()) {
                    String name = file2.getName();
                    if (!hashSet.contains(name)) {
                        fl3.m49367e(fl3.m49365c(name, m48764d()));
                    }
                }
                return z10;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final dl3 m48762b(int i10) {
        C8797aw c8797awM48763c = m48763c(1);
        if (c8797awM48763c == null) {
            return null;
        }
        String strM46646f0 = c8797awM48763c.m46646f0();
        File fileM49363a = fl3.m49363a(strM46646f0, "pcam.jar", m48764d());
        if (!fileM49363a.exists()) {
            fileM49363a = fl3.m49363a(strM46646f0, "pcam", m48764d());
        }
        return new dl3(c8797awM48763c, fileM49363a, fl3.m49363a(strM46646f0, "pcbc", m48764d()), fl3.m49363a(strM46646f0, "pcopt", m48764d()));
    }

    /* JADX INFO: renamed from: c */
    public final C8797aw m48763c(int i10) {
        SharedPreferences sharedPreferences = this.f47004c;
        String string = i10 == 1 ? sharedPreferences.getString(m48766f(), null) : sharedPreferences.getString(m48765e(), null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            byte[] bArrM89648b = C18471j.m89648b(string);
            c85 c85Var = c85.f45180b;
            C8797aw c8797awM46641k0 = C8797aw.m46641k0(c85.m47680F(bArrM89648b, 0, bArrM89648b.length));
            String strM46646f0 = c8797awM46641k0.m46646f0();
            File fileM49363a = fl3.m49363a(strM46646f0, "pcam.jar", m48764d());
            if (!fileM49363a.exists()) {
                fileM49363a = fl3.m49363a(strM46646f0, "pcam", m48764d());
            }
            File fileM49363a2 = fl3.m49363a(strM46646f0, "pcbc", m48764d());
            if (fileM49363a.exists() && fileM49363a2.exists()) {
                return c8797awM46641k0;
            }
            return null;
        } catch (ca5 unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    public final File m48764d() {
        File file = new File(this.f47002a, Integer.toString(this.f47005d.mo46754k()));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    /* JADX INFO: renamed from: e */
    public final String m48765e() {
        int iMo46754k = this.f47005d.mo46754k();
        StringBuilder sb2 = new StringBuilder(String.valueOf(iMo46754k).length() + 6);
        sb2.append("FBAMTD");
        sb2.append(iMo46754k);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: f */
    public final String m48766f() {
        int iMo46754k = this.f47005d.mo46754k();
        StringBuilder sb2 = new StringBuilder(String.valueOf(iMo46754k).length() + 6);
        sb2.append("LATMTD");
        sb2.append(iMo46754k);
        return sb2.toString();
    }
}
