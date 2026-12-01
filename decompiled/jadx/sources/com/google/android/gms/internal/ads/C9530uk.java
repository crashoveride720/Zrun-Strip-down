package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import p278d8.C13026c;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.uk */
/* JADX INFO: loaded from: classes4.dex */
public class C9530uk implements InterfaceC9641xj {

    /* JADX INFO: renamed from: a */
    public final AbstractC9493tk f57972a;

    /* JADX INFO: renamed from: b */
    public final C9605wk f57973b;

    public C9530uk(AbstractC9493tk abstractC9493tk) {
        C9605wk c9605wk = new C9605wk(4096);
        this.f57972a = abstractC9493tk;
        this.f57973b = c9605wk;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01be  */
    /* JADX WARN: Code duplicated, block: B:102:0x01c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:103:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:105:0x01db  */
    /* JADX WARN: Code duplicated, block: B:119:0x0210  */
    /* JADX WARN: Code duplicated, block: B:146:0x024e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x0248 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x01b6  */
    @Override // com.google.android.gms.internal.ads.InterfaceC9641xj
    /* JADX INFO: renamed from: a */
    public C8785ak mo56613a(AbstractC8971fk abstractC8971fk) throws Throwable {
        byte[] bArr;
        int iM48262a;
        C9306ok c9715zj;
        String str;
        C8785ak c8785ak;
        int iM49316r;
        Map map;
        byte[] byteArray;
        byte[] bArrM57442a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            C8898dl c8898dl = null;
            try {
                C9268nj c9268njM49312m = abstractC8971fk.m49312m();
                if (c9268njM49312m == null) {
                    map = Collections.EMPTY_MAP;
                } else {
                    HashMap map2 = new HashMap();
                    String str2 = c9268njM49312m.f53357b;
                    if (str2 != null) {
                        map2.put("If-None-Match", str2);
                    }
                    long j10 = c9268njM49312m.f53359d;
                    if (j10 > 0) {
                        map2.put("If-Modified-Since", C8860cl.m47825c(j10));
                    }
                    map = map2;
                }
                C8898dl c8898dlMo50379a = this.f57972a.mo50379a(abstractC8971fk, map);
                try {
                    int iM48262a2 = c8898dlMo50379a.m48262a();
                    List listM48263b = c8898dlMo50379a.m48263b();
                    if (iM48262a2 == 304) {
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        C9268nj c9268njM49312m2 = abstractC8971fk.m49312m();
                        if (c9268njM49312m2 == null) {
                            return new C8785ak(304, (byte[]) null, true, jElapsedRealtime2, listM48263b);
                        }
                        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                        if (!listM48263b.isEmpty()) {
                            Iterator it = listM48263b.iterator();
                            while (it.hasNext()) {
                                treeSet.add(((C9604wj) it.next()).m57436a());
                            }
                        }
                        ArrayList arrayList = new ArrayList(listM48263b);
                        List list = c9268njM49312m2.f53363h;
                        if (list != null) {
                            if (!list.isEmpty()) {
                                for (C9604wj c9604wj : c9268njM49312m2.f53363h) {
                                    if (!treeSet.contains(c9604wj.m57436a())) {
                                        arrayList.add(c9604wj);
                                    }
                                }
                            }
                        } else if (!c9268njM49312m2.f53362g.isEmpty()) {
                            for (Map.Entry entry : c9268njM49312m2.f53362g.entrySet()) {
                                if (!treeSet.contains(entry.getKey())) {
                                    arrayList.add(new C9604wj((String) entry.getKey(), (String) entry.getValue()));
                                }
                            }
                        }
                        return new C8785ak(304, c9268njM49312m2.f53356a, true, jElapsedRealtime2, (List) arrayList);
                    }
                    InputStream inputStreamM48265d = c8898dlMo50379a.m48265d();
                    if (inputStreamM48265d != null) {
                        int iM48264c = c8898dlMo50379a.m48264c();
                        C9605wk c9605wk = this.f57973b;
                        C9084il c9084il = new C9084il(c9605wk, iM48264c);
                        try {
                            bArrM57442a = c9605wk.m57442a(1024);
                            while (true) {
                                try {
                                    int i10 = inputStreamM48265d.read(bArrM57442a);
                                    if (i10 == -1) {
                                        break;
                                    }
                                    c9084il.write(bArrM57442a, 0, i10);
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        inputStreamM48265d.close();
                                    } catch (IOException unused) {
                                        C9418rk.m55136a("Error occurred when closing InputStream", new Object[0]);
                                    }
                                    c9605wk.m57443b(bArrM57442a);
                                    c9084il.close();
                                    throw th;
                                }
                            }
                            byteArray = c9084il.toByteArray();
                            try {
                                inputStreamM48265d.close();
                            } catch (IOException unused2) {
                                C9418rk.m55136a("Error occurred when closing InputStream", new Object[0]);
                            }
                            c9605wk.m57443b(bArrM57442a);
                            c9084il.close();
                        } catch (Throwable th3) {
                            th = th3;
                            bArrM57442a = null;
                        }
                    } else {
                        byteArray = new byte[0];
                    }
                    byte[] bArr2 = byteArray;
                    try {
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        if (C9418rk.f55661b || jElapsedRealtime3 > 3000) {
                            C9418rk.m55137b("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", abstractC8971fk, Long.valueOf(jElapsedRealtime3), bArr2 != null ? Integer.valueOf(bArr2.length) : "null", Integer.valueOf(iM48262a2), Integer.valueOf(abstractC8971fk.m49301B().m55727b()));
                        }
                        if (iM48262a2 < 200 || iM48262a2 > 299) {
                            throw new IOException();
                        }
                        return new C8785ak(iM48262a2, bArr2, false, SystemClock.elapsedRealtime() - jElapsedRealtime, listM48263b);
                    } catch (IOException e10) {
                        e = e10;
                        c8898dl = c8898dlMo50379a;
                        bArr = bArr2;
                        if (e instanceof SocketTimeoutException) {
                            c9715zj = new C9269nk();
                            str = "socket";
                        } else {
                            if (!(e instanceof MalformedURLException)) {
                                C13026c.m70180a("Bad URL ".concat(String.valueOf(abstractC8971fk.m49308g())), e);
                                return null;
                            }
                            if (c8898dl != null) {
                                throw new C8823bk(e);
                            }
                            iM48262a = c8898dl.m48262a();
                            C9418rk.m55138c("Unexpected response code %d for %s", Integer.valueOf(iM48262a), abstractC8971fk.m49308g());
                            if (bArr != null) {
                                c8785ak = new C8785ak(iM48262a, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, c8898dl.m48263b());
                                if (iM48262a == 401 && iM48262a != 403) {
                                    if (iM48262a < 400 || iM48262a > 499) {
                                        throw new C9231mk(c8785ak);
                                    }
                                    throw new C9417rj(c8785ak);
                                }
                                c9715zj = new C9230mj(c8785ak);
                                str = "auth";
                            } else {
                                c9715zj = new C9715zj();
                                str = "network";
                            }
                        }
                        C9454sj c9454sjM49301B = abstractC8971fk.m49301B();
                        iM49316r = abstractC8971fk.m49316r();
                        try {
                            c9454sjM49301B.m55728c(c9715zj);
                            abstractC8971fk.m49303b(String.format("%s-retry [timeout=%s]", str, Integer.valueOf(iM49316r)));
                        } catch (C9306ok e11) {
                            abstractC8971fk.m49303b(String.format("%s-timeout-giveup [timeout=%s]", str, Integer.valueOf(iM49316r)));
                            throw e11;
                        }
                    }
                } catch (IOException e12) {
                    e = e12;
                    bArr = null;
                    c8898dl = c8898dlMo50379a;
                    if (e instanceof SocketTimeoutException) {
                        c9715zj = new C9269nk();
                        str = "socket";
                    } else {
                        if (!(e instanceof MalformedURLException)) {
                            C13026c.m70180a("Bad URL ".concat(String.valueOf(abstractC8971fk.m49308g())), e);
                            return null;
                        }
                        if (c8898dl != null) {
                            throw new C8823bk(e);
                        }
                        iM48262a = c8898dl.m48262a();
                        C9418rk.m55138c("Unexpected response code %d for %s", Integer.valueOf(iM48262a), abstractC8971fk.m49308g());
                        if (bArr != null) {
                            c8785ak = new C8785ak(iM48262a, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, c8898dl.m48263b());
                            if (iM48262a == 401) {
                            }
                            c9715zj = new C9230mj(c8785ak);
                            str = "auth";
                        } else {
                            c9715zj = new C9715zj();
                            str = "network";
                        }
                    }
                    C9454sj c9454sjM49301B2 = abstractC8971fk.m49301B();
                    iM49316r = abstractC8971fk.m49316r();
                    c9454sjM49301B2.m55728c(c9715zj);
                    abstractC8971fk.m49303b(String.format("%s-retry [timeout=%s]", str, Integer.valueOf(iM49316r)));
                }
            } catch (IOException e13) {
                e = e13;
                bArr = null;
            }
            abstractC8971fk.m49303b(String.format("%s-retry [timeout=%s]", str, Integer.valueOf(iM49316r)));
        }
    }
}
