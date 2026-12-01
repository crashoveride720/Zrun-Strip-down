package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import java.util.HashSet;
import se.C18471j;

/* JADX INFO: loaded from: classes4.dex */
public final class ey3 {

    /* JADX INFO: renamed from: a */
    public final File f47232a;

    /* JADX INFO: renamed from: b */
    public final File f47233b;

    /* JADX INFO: renamed from: c */
    public final SharedPreferences f47234c;

    /* JADX INFO: renamed from: d */
    public final lh5 f47235d;

    /* JADX INFO: renamed from: e */
    public final a34 f47236e;

    public ey3(Context context, SharedPreferences sharedPreferences, lh5 lh5Var, a34 a34Var) {
        this.f47234c = sharedPreferences;
        File dir = context.getDir("pccache2", 0);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        this.f47232a = dir;
        File dir2 = context.getDir("tmppccache2", 0);
        fl3.m49366d(dir2, true);
        this.f47233b = dir2;
        this.f47235d = lh5Var;
        this.f47236e = a34Var;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m48972a(es3 es3Var, byte[] bArr, byte[] bArr2) {
        boolean z10;
        String strM46646f0 = es3Var.m48840f0().m46646f0();
        if (!TextUtils.isEmpty(strM46646f0) && bArr2.length != 0) {
            File file = this.f47233b;
            fl3.m49367e(file);
            file.mkdirs();
            File fileM49365c = fl3.m49365c(strM46646f0, file);
            fileM49365c.getClass();
            fileM49365c.mkdirs();
            File fileM49363a = fl3.m49363a(strM46646f0, "pcam.jar", file);
            fileM49363a.getClass();
            if (bArr == null || bArr.length <= 0 || fl3.m49364b(fileM49363a, bArr)) {
                File fileM49363a2 = fl3.m49363a(strM46646f0, "pcbc", file);
                fileM49363a2.getClass();
                if (fl3.m49364b(fileM49363a2, bArr2)) {
                    String strM46646f1 = es3Var.m48840f0().m46646f0();
                    if (TextUtils.isEmpty(strM46646f1)) {
                        z10 = false;
                    } else {
                        File fileM49363a3 = fl3.m49363a(strM46646f1, "pcam.jar", file);
                        fileM49363a3.getClass();
                        File fileM49363a4 = fl3.m49363a(strM46646f1, "pcbc", file);
                        fileM49363a4.getClass();
                        File fileM49363a5 = fl3.m49363a(strM46646f1, "pcam.jar", m48975d());
                        fileM49363a5.getClass();
                        File fileM49363a6 = fl3.m49363a(strM46646f1, "pcbc", m48975d());
                        fileM49363a6.getClass();
                        if (fileM49363a3.exists() && !fileM49363a3.renameTo(fileM49363a5)) {
                            this.f47236e.m46006b(15318);
                        } else if (fileM49363a4.exists() && fileM49363a4.renameTo(fileM49363a6)) {
                            es3 es3VarM48974c = m48974c(1);
                            SharedPreferences.Editor editorEdit = this.f47234c.edit();
                            if (es3VarM48974c != null && !es3Var.m48840f0().m46646f0().equals(es3VarM48974c.m48840f0().m46646f0())) {
                                editorEdit.putString(m48976e(), C18471j.m89647a(es3VarM48974c.m51687e()));
                            }
                            editorEdit.putString(m48977f(), C18471j.m89647a(es3Var.m51687e()));
                            if (editorEdit.commit()) {
                                z10 = true;
                            } else {
                                this.f47236e.m46006b(15320);
                            }
                        } else {
                            this.f47236e.m46006b(15319);
                        }
                        z10 = false;
                    }
                    HashSet hashSet = new HashSet();
                    es3 es3VarM48974c2 = m48974c(1);
                    if (es3VarM48974c2 != null) {
                        hashSet.add(es3VarM48974c2.m48840f0().m46646f0());
                    }
                    es3 es3VarM48974c3 = m48974c(2);
                    if (es3VarM48974c3 != null) {
                        hashSet.add(es3VarM48974c3.m48840f0().m46646f0());
                    }
                    File[] fileArrListFiles = m48975d().listFiles();
                    if (fileArrListFiles != null) {
                        for (File file2 : fileArrListFiles) {
                            String name = file2.getName();
                            if (!hashSet.contains(name)) {
                                File fileM49365c2 = fl3.m49365c(name, m48975d());
                                fileM49365c2.getClass();
                                fl3.m49367e(fileM49365c2);
                            }
                        }
                    }
                    return z10;
                }
            }
        }
        this.f47236e.m46006b(15316);
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final dl3 m48973b(int i10) {
        es3 es3VarM48974c = m48974c(1);
        if (es3VarM48974c == null) {
            this.f47236e.m46006b(15315);
            return null;
        }
        String strM46646f0 = es3VarM48974c.m48840f0().m46646f0();
        File fileM49363a = fl3.m49363a(strM46646f0, "pcam.jar", m48975d());
        fileM49363a.getClass();
        if (!fileM49363a.exists()) {
            fileM49363a = fl3.m49363a(strM46646f0, "pcam", m48975d());
            fileM49363a.getClass();
        }
        File fileM49363a2 = fl3.m49363a(strM46646f0, "pcopt", m48975d());
        fileM49363a2.getClass();
        File fileM49363a3 = fl3.m49363a(strM46646f0, "pcbc", m48975d());
        fileM49363a3.getClass();
        return new dl3(es3VarM48974c.m48840f0(), fileM49363a, fileM49363a3, fileM49363a2);
    }

    /* JADX INFO: renamed from: c */
    public final es3 m48974c(int i10) {
        SharedPreferences sharedPreferences = this.f47234c;
        String string = i10 == 1 ? sharedPreferences.getString(m48977f(), null) : sharedPreferences.getString(m48976e(), null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            byte[] bArrM89648b = C18471j.m89648b(string);
            c85 c85Var = c85.f45180b;
            es3 es3VarM48835j0 = es3.m48835j0(c85.m47680F(bArrM89648b, 0, bArrM89648b.length));
            String strM46646f0 = es3VarM48835j0.m48840f0().m46646f0();
            File fileM49363a = fl3.m49363a(strM46646f0, "pcam.jar", m48975d());
            if (fileM49363a == null) {
                throw null;
            }
            if (!fileM49363a.exists() && (fileM49363a = fl3.m49363a(strM46646f0, "pcam", m48975d())) == null) {
                throw null;
            }
            File fileM49363a2 = fl3.m49363a(strM46646f0, "pcbc", m48975d());
            if (fileM49363a2 == null) {
                throw null;
            }
            if (fileM49363a.exists() && fileM49363a2.exists()) {
                return es3VarM48835j0;
            }
            return null;
        } catch (ca5 unused) {
            this.f47236e.m46006b(15317);
        }
    }

    /* JADX INFO: renamed from: d */
    public final File m48975d() {
        File file = new File(this.f47232a, Integer.toString(((EnumC9392qv) this.f47235d.m52294p()).mo46754k()));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    /* JADX INFO: renamed from: e */
    public final String m48976e() {
        int iMo46754k = ((EnumC9392qv) this.f47235d.m52294p()).mo46754k();
        StringBuilder sb2 = new StringBuilder(String.valueOf(iMo46754k).length() + 6);
        sb2.append("FBAMTD");
        sb2.append(iMo46754k);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: f */
    public final String m48977f() {
        int iMo46754k = ((EnumC9392qv) this.f47235d.m52294p()).mo46754k();
        StringBuilder sb2 = new StringBuilder(String.valueOf(iMo46754k).length() + 6);
        sb2.append("LATMTD");
        sb2.append(iMo46754k);
        return sb2.toString();
    }
}
