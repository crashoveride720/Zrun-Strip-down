package com.artillery.wechat.diagnostics;

import android.support.v4.media.session.PlaybackStateCompat;
import ao.C1301a;
import com.artillery.wechat.diagnostics.C2755i;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import jo.C15099c;
import jo.C15110n;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import np.AbstractC16581b;
import np.AbstractC16597j;
import np.C16589f;
import np.C16590f0;
import np.C16592g0;
import np.C16599k;
import np.C16601l;
import np.C16613x;
import p687vo.C19605c;
import p687vo.C19626o;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p765yn.C20771a0;
import p765yn.C20795m0;
import p765yn.C20796n;
import p765yn.C20808w;
import to.C18912h;

/* JADX INFO: renamed from: com.artillery.wechat.diagnostics.i */
/* JADX INFO: loaded from: classes.dex */
public final class C2755i {

    /* JADX INFO: renamed from: a */
    public final File f13097a;

    /* JADX INFO: renamed from: b */
    public final AbstractC16581b f13098b;

    /* JADX INFO: renamed from: com.artillery.wechat.diagnostics.i$a */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C1301a.m6936a(Long.valueOf(((File) obj).lastModified()), Long.valueOf(((File) obj2).lastModified()));
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.diagnostics.i$b */
    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C1301a.m6936a(Long.valueOf(((File) obj).lastModified()), Long.valueOf(((File) obj2).lastModified()));
        }
    }

    public C2755i(File file) {
        file.getClass();
        this.f13097a = file;
        this.f13098b = C16613x.m83265b(null, new InterfaceC16567l() { // from class: g8.d
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C2755i.m11911a((C16589f) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m11916a(C2757k c2757k, long j10) {
        try {
            c2757k.getClass();
            String strM11930f = c2757k.m11930f();
            Charset charset = C19605c.f98122b;
            byte[] bytes = strM11930f.getBytes(charset);
            bytes.getClass();
            if (bytes.length > 32768) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (!new C19626o("[A-Za-z0-9-]{1,64}").m93975g(c2757k.m11928d())) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (!this.f13097a.isDirectory() && !this.f13097a.mkdirs()) {
                throw new IllegalStateException("Check failed.");
            }
            C16592g0 c16592g0 = new C16592g0();
            C16599k.m83225d(c16592g0, "id", c2757k.m11928d());
            C16599k.m83223b(c16592g0, "debug", Boolean.valueOf(c2757k.m11927c()));
            C16599k.m83224c(c16592g0, "createdAt", Long.valueOf(c2757k.m11926b()));
            C16599k.m83225d(c16592g0, "payload", c2757k.m11930f());
            C16599k.m83224c(c16592g0, "attempts", Integer.valueOf(c2757k.m11924a()));
            C16599k.m83224c(c16592g0, "nextAt", Long.valueOf(c2757k.m11929e()));
            byte[] bytes2 = c16592g0.m83197a().toString().getBytes(charset);
            bytes2.getClass();
            if (bytes2.length > 65536) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            File file = new File(this.f13097a, c2757k.m11928d() + ".tmp");
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    fileOutputStream.write(bytes2);
                    C20221e0 c20221e0 = C20221e0.f100007a;
                    C15099c.m78093a(fileOutputStream, null);
                    if (!file.renameTo(new File(this.f13097a, c2757k.m11928d() + ".json"))) {
                        throw new IllegalStateException("Check failed.");
                    }
                    file.delete();
                    m11919b(j10);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C15099c.m78093a(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                file.delete();
                throw th4;
            }
        } catch (Throwable th5) {
            throw th5;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11919b(final long j10) {
        File[] fileArrListFiles = this.f13097a.listFiles(new FileFilter() { // from class: g8.b
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return C2755i.m11914b(file);
            }
        });
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                file.delete();
            }
        }
        List listM97517F0 = C20771a0.m97517F0(C20796n.m97692h0(m11918a(), new b()));
        C20808w.m97746G(listM97517F0, new InterfaceC16567l() { // from class: g8.c
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C2755i.m11912a(j10, (File) obj));
            }
        });
        Iterator it = listM97517F0.iterator();
        long length = 0;
        while (it.hasNext()) {
            length += ((File) it.next()).length();
        }
        while (true) {
            if (listM97517F0.size() <= 200 && length <= 5242880) {
                return;
            }
            File file2 = (File) listM97517F0.remove(0);
            length -= file2.length();
            file2.delete();
        }
    }

    /* JADX INFO: renamed from: c */
    public final C2757k m11920c(File file) {
        Object objM95611b;
        try {
            C20233o.a aVar = C20233o.f100018b;
            if (file.length() > PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArrM11897a = AbstractC2751e.m11897a(fileInputStream, 65536);
                C15099c.m78093a(fileInputStream, null);
                AbstractC16581b abstractC16581b = this.f13098b;
                Charset charset = C19605c.f98122b;
                C16590f0 c16590f0M83239l = C16601l.m83239l(abstractC16581b.m83168f(new String(bArrM11897a, charset)));
                String strMo83174e = C16601l.m83240m((AbstractC16597j) C20795m0.m97643i(c16590f0M83239l, "payload")).mo83174e();
                byte[] bytes = strMo83174e.getBytes(charset);
                bytes.getClass();
                if (bytes.length > 32768) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                String strMo83174e2 = C16601l.m83240m((AbstractC16597j) C20795m0.m97643i(c16590f0M83239l, "id")).mo83174e();
                if (!C15526s.m79938b(file.getName(), strMo83174e2 + ".json") || !new C19626o("[A-Za-z0-9-]{1,64}").m93975g(strMo83174e2)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                objM95611b = C20233o.m95611b(new C2757k(strMo83174e2, C16601l.m83232e(C16601l.m83240m((AbstractC16597j) C20795m0.m97643i(c16590f0M83239l, "debug"))), C16601l.m83242o(C16601l.m83240m((AbstractC16597j) C20795m0.m97643i(c16590f0M83239l, "createdAt"))), strMo83174e, C18912h.m91900l(C16601l.m83237j(C16601l.m83240m((AbstractC16597j) C20795m0.m97643i(c16590f0M83239l, "attempts"))), 0, 30), C16601l.m83242o(C16601l.m83240m((AbstractC16597j) C20795m0.m97643i(c16590f0M83239l, "nextAt")))));
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(fileInputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th4));
        }
        return (C2757k) (C20233o.m95616g(objM95611b) ? null : objM95611b);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m11914b(File file) {
        file.getClass();
        return C15526s.m79938b(C15110n.m78133x(file), "tmp");
    }

    /* JADX INFO: renamed from: a */
    public static final C20221e0 m11911a(C16589f c16589f) {
        c16589f.getClass();
        c16589f.m83186e(true);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m11917a(String str) {
        str.getClass();
        new File(this.f13097a, str + ".json").delete();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C2757k m11915a(long j10) {
        m11919b(j10);
        for (File file : C20796n.m97692h0(m11918a(), new a())) {
            file.getClass();
            C2757k c2757kM11920c = m11920c(file);
            if (c2757kM11920c == null || j10 - c2757kM11920c.m11926b() > 259200000 || c2757kM11920c.m11926b() > ((long) 60000) + j10) {
                file.delete();
            } else if (c2757kM11920c.m11929e() <= j10) {
                return c2757kM11920c;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final File[] m11918a() {
        File[] fileArrListFiles = this.f13097a.listFiles(new FileFilter() { // from class: g8.e
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                return C2755i.m11913a(file);
            }
        });
        return fileArrListFiles == null ? new File[0] : fileArrListFiles;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m11913a(File file) {
        return file.isFile() && C15526s.m79938b(C15110n.m78133x(file), BodyData.TYPE_JSON);
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m11912a(long j10, File file) {
        boolean z10 = file.length() > PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH || j10 - file.lastModified() > 259200000;
        if (z10) {
            file.delete();
        }
        return z10;
    }
}
