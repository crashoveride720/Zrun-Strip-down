package com.baidu.navisdk.util.drivertool;

import android.graphics.Bitmap;
import com.baidu.navisdk.C4823k;
import com.baidu.navisdk.util.common.LogUtil;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.f */
/* JADX INFO: loaded from: classes3.dex */
public class C7319f {

    /* JADX INFO: renamed from: c */
    private static C7319f f34975c;

    /* JADX INFO: renamed from: a */
    private Bitmap f34976a = null;

    /* JADX INFO: renamed from: b */
    private Object f34977b = null;

    private C7319f() {
    }

    /* JADX INFO: renamed from: c */
    public static C7319f m38508c() {
        if (f34975c == null) {
            f34975c = new C7319f();
        }
        return f34975c;
    }

    /* JADX INFO: renamed from: a */
    public String m38509a() {
        return C7317d.m38473b(2);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public void m38510b() {
        FileOutputStream fileOutputStream;
        Bitmap bitmap;
        Bitmap bitmap2 = this.f34976a;
        if (bitmap2 == null) {
            return;
        }
        if (!bitmap2.isMutable()) {
            LogUtil.m37974e("drivingTool", "photoFinishAction bitmap is not mutable");
            this.f34976a = this.f34976a.copy(Bitmap.Config.RGB_565, true);
        }
        C7317d.m38464a(this.f34976a, C7317d.m38478e(), C7317d.m38475c(), this.f34977b);
        try {
            fileOutputStream = new FileOutputStream(new File(m38509a()));
            try {
                try {
                    this.f34976a.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream);
                    try {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } catch (Exception unused) {
                    }
                    Bitmap bitmap3 = this.f34976a;
                    if (bitmap3 != null && !bitmap3.isRecycled() && C4823k.f22765a) {
                        this.f34976a.recycle();
                    }
                } catch (Exception unused2) {
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("drivingTool", "photoFinishAction Exception");
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                        } catch (Exception unused3) {
                        }
                    }
                    Bitmap bitmap4 = this.f34976a;
                    if (bitmap4 != null && !bitmap4.isRecycled() && C4823k.f22765a) {
                    }
                    this.f34976a = null;
                    C7315b.m38433n().m38443a(false);
                    C7315b.m38433n().m38439a(2).show();
                }
            } catch (Throwable th2) {
                th = th2;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    } catch (Exception unused4) {
                    }
                }
                bitmap = this.f34976a;
                if (bitmap != null && !bitmap.isRecycled() && C4823k.f22765a) {
                    this.f34976a.recycle();
                }
                this.f34976a = null;
                throw th;
            }
        } catch (Exception unused5) {
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
            if (fileOutputStream != null) {
                fileOutputStream.flush();
                fileOutputStream.close();
            }
            bitmap = this.f34976a;
            if (bitmap != null) {
                this.f34976a.recycle();
            }
            this.f34976a = null;
            throw th;
        }
        this.f34976a = null;
        C7315b.m38433n().m38443a(false);
        C7315b.m38433n().m38439a(2).show();
    }
}
