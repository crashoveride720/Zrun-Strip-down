package p720x4;

import android.content.Context;
import android.util.Pair;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import kg.AbstractC15407z;
import p459lg.C15726a;
import p518og.C16857u;
import p518og.InterfaceFutureC16850n;
import p567q2.C17590w;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: x4.f3 */
/* JADX INFO: loaded from: classes.dex */
public final class C19966f3 {

    /* JADX INFO: renamed from: x4.f3$a */
    public class a extends Thread {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C16857u f99019a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f99020b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f99021c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ long f99022d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, C16857u c16857u, Context context, String str2, long j10) {
            super(str);
            this.f99019a = c16857u;
            this.f99020b = context;
            this.f99021c = str2;
            this.f99022d = j10;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.f99019a.mo84176z(C19945b2.m94667a(this.f99020b, this.f99021c, this.f99022d));
            } catch (Exception e10) {
                this.f99019a.mo84162A(e10);
            }
        }
    }

    /* JADX INFO: renamed from: x4.f3$b */
    public class b extends Thread {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C16857u f99023a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ File f99024b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ File f99025c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, C16857u c16857u, File file, File file2) {
            super(str);
            this.f99023a = c16857u;
            this.f99024b = file;
            this.f99025c = file2;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x0053 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:32:0x0055 A[Catch: IOException -> 0x0058, TRY_LEAVE, TryCatch #1 {IOException -> 0x0058, blocks: (B:30:0x0050, B:32:0x0055), top: B:36:0x0050 }] */
        /* JADX WARN: Code duplicated, block: B:36:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            FileOutputStream fileOutputStream;
            Throwable th2;
            FileInputStream fileInputStream;
            Exception e10;
            if (this.f99023a.isCancelled()) {
                return;
            }
            try {
                try {
                    fileInputStream = new FileInputStream(this.f99024b);
                    try {
                        fileOutputStream = new FileOutputStream(this.f99025c);
                        try {
                            try {
                                C15726a.m80779b(fileInputStream, fileOutputStream);
                                this.f99023a.mo84176z(null);
                                fileInputStream.close();
                                fileOutputStream.close();
                            } catch (Exception e11) {
                                e10 = e11;
                                this.f99023a.mo84162A(e10);
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                            }
                        } catch (Throwable th3) {
                            th2 = th3;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                } catch (IOException unused) {
                                    throw th2;
                                }
                            } else if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            throw th2;
                        }
                    } catch (Exception e12) {
                        fileOutputStream = null;
                        e10 = e12;
                    } catch (Throwable th4) {
                        fileOutputStream = null;
                        th2 = th4;
                        if (fileInputStream != null) {
                            fileInputStream.close();
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                        } else if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        throw th2;
                    }
                } catch (IOException unused2) {
                }
            } catch (Exception e13) {
                fileOutputStream = null;
                e10 = e13;
                fileInputStream = null;
            } catch (Throwable th5) {
                fileOutputStream = null;
                th2 = th5;
                fileInputStream = null;
            }
        }
    }

    /* JADX INFO: renamed from: x4.f3$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final long f99026a;

        /* JADX INFO: renamed from: b */
        public final AbstractC15407z<Pair<Integer, Long>> f99027b;
    }

    /* JADX INFO: renamed from: a */
    public static C19991l m94762a(C19991l c19991l, boolean z10, boolean z11, c cVar) {
        long jLongValue;
        int iIntValue;
        C19991l.b bVarM94877a = c19991l.m94877a();
        AbstractC15407z<C19938a0> abstractC15407z = c19991l.f99146a;
        ArrayList arrayList = new ArrayList();
        AbstractC15407z<Pair<Integer, Long>> abstractC15407z2 = cVar != null ? cVar.f99027b : null;
        int i10 = 0;
        while (i10 < abstractC15407z.size()) {
            C19938a0 c19938a0 = abstractC15407z.get(i10);
            AbstractC15407z<C20047z> abstractC15407z3 = c19938a0.f98846a;
            ArrayList arrayList2 = new ArrayList();
            if (abstractC15407z2 != null) {
                iIntValue = ((Integer) abstractC15407z2.get(i10).first).intValue();
                jLongValue = ((Long) abstractC15407z2.get(i10).second).longValue();
            } else {
                jLongValue = 0;
                iIntValue = 0;
            }
            int i11 = iIntValue;
            while (i11 < abstractC15407z3.size()) {
                C20047z c20047z = abstractC15407z3.get(i11);
                C20047z.b bVarM95149a = c20047z.m95149a();
                if (i11 == iIntValue) {
                    bVarM95149a.m95155d(c20047z.f99522a.m85842a().m85844b(c20047z.f99522a.f89740f.m85854a().m85865k(c20047z.f99522a.f89740f.f89765a + C18643w0.m90425h1(jLongValue)).m85861g()).m85843a());
                }
                if (z10) {
                    bVarM95149a.m95156e(true);
                }
                if (z11) {
                    bVarM95149a.m95157f(true);
                }
                arrayList2.add(bVarM95149a.m95152a());
                i11++;
                i10 = i10;
            }
            arrayList.add(new C19938a0.b(arrayList2).m94584g(c19938a0.f98847b).m94582e());
            i10++;
        }
        bVarM94877a.m94880b(arrayList);
        return bVarM94877a.m94879a();
    }

    /* JADX INFO: renamed from: b */
    public static C19991l m94763b(C19991l c19991l, long j10, long j11, long j12, boolean z10, boolean z11) {
        C20047z c20047z = c19991l.f99146a.get(0).f98846a.get(0);
        return c19991l.m94877a().m94880b(AbstractC15407z.m79720D(new C19938a0.b(c20047z.m95149a().m95155d(c20047z.f99522a.m85842a().m85844b(new C17590w.d.a().m85866l(j10).m85864j(j11).m85867m(z10).m85861g()).m85843a()).m95153b(j12).m95154c(z11 ? new C19964f1(c20047z.f99528g.f99017a, AbstractC15407z.m79719C()) : c20047z.f99528g).m95152a()).m94582e())).m94879a();
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceFutureC16850n<Void> m94764c(File file, File file2) {
        C16857u c16857uM84216C = C16857u.m84216C();
        new b("TransmuxTranscodeHelper:CopyFile", c16857uM84216C, file, file2).start();
        return c16857uM84216C;
    }

    /* JADX INFO: renamed from: d */
    public static C19991l m94765d(C19991l c19991l, String str) {
        C19991l c19991lM94762a = m94762a((C19991l) C18598a.m90016e(c19991l), false, true, null);
        C19991l.b bVarM94877a = c19991lM94762a.m94877a();
        ArrayList arrayList = new ArrayList(c19991lM94762a.f99146a);
        arrayList.add(new C19938a0.b(new C20047z.b(new C17590w.c().m85853k(str).m85843a()).m95152a()).m94582e());
        bVarM94877a.m94880b(arrayList);
        bVarM94877a.m94881c(true);
        return bVarM94877a.m94879a();
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceFutureC16850n<C19945b2> m94766e(Context context, String str, long j10) {
        C16857u c16857uM84216C = C16857u.m84216C();
        new a("TransmuxTranscodeHelper:Mp4Info", c16857uM84216C, context, str, j10).start();
        return c16857uM84216C;
    }
}
