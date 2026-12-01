package com.google.android.gms.internal.ads;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class or3 extends gr3 {

    /* JADX INFO: renamed from: b */
    public final ExecutorService f54027b;

    /* JADX INFO: renamed from: c */
    public final nr3 f54028c;

    /* JADX INFO: renamed from: d */
    public final x54 f54029d;

    public or3(File file, ExecutorService executorService, nr3 nr3Var, x54 x54Var) {
        super(file);
        this.f54027b = executorService;
        this.f54028c = nr3Var;
        this.f54029d = x54Var;
    }

    @Override // com.google.android.gms.internal.ads.gr3
    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n mo49848a() {
        return jf4.m51321d(new Callable() { // from class: com.google.android.gms.internal.ads.lr3
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f52152a.m53984c();
            }
        }, this.f54027b);
    }

    @Override // com.google.android.gms.internal.ads.gr3
    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n mo49849b(final Object obj) {
        return jf4.m51321d(new Callable() { // from class: com.google.android.gms.internal.ads.kr3
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                this.f51572a.m53985d(obj);
                return null;
            }
        }, this.f54027b);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object m53984c() {
        Object objApply;
        Object objMo50828b;
        synchronized (this) {
            try {
                try {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(this.f48490a);
                        try {
                            objMo50828b = this.f54028c.mo50828b(fileInputStream);
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (IOException e10) {
                        objApply = this.f54029d.apply(new jr3(e10));
                        return objApply;
                    }
                } catch (FileNotFoundException unused) {
                    objApply = this.f54028c.zzc();
                    return objApply;
                }
            } catch (jr3 e11) {
                objApply = this.f54029d.apply(e11);
                return objApply;
            }
        }
        return objMo50828b;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Void m53985d(Object obj) {
        synchronized (this) {
            File file = this.f48490a;
            rc4.m55093b(file);
            String parent = file.getParent();
            String name = file.getName();
            StringBuilder sb2 = new StringBuilder(String.valueOf(name).length() + 5);
            sb2.append(name);
            sb2.append(".temp");
            File file2 = new File(parent, sb2.toString());
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    this.f54028c.mo50827a(obj, fileOutputStream);
                    fileOutputStream.close();
                    if (!file2.renameTo(this.f48490a)) {
                        throw new IOException("Failed to rename file.");
                    }
                } catch (Throwable th2) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (IOException e10) {
                file2.delete();
                throw e10;
            }
        }
        return null;
    }
}
