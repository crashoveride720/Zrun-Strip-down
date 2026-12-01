package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.yk */
/* JADX INFO: loaded from: classes4.dex */
public final class C9679yk {

    /* JADX INFO: renamed from: a */
    public long f60310a;

    /* JADX INFO: renamed from: b */
    public final String f60311b;

    /* JADX INFO: renamed from: c */
    public final String f60312c;

    /* JADX INFO: renamed from: d */
    public final long f60313d;

    /* JADX INFO: renamed from: e */
    public final long f60314e;

    /* JADX INFO: renamed from: f */
    public final long f60315f;

    /* JADX INFO: renamed from: g */
    public final long f60316g;

    /* JADX INFO: renamed from: h */
    public final List f60317h;

    /* JADX WARN: Illegal instructions before constructor call */
    public C9679yk(String str, C9268nj c9268nj) {
        String str2 = c9268nj.f53357b;
        long j10 = c9268nj.f53358c;
        long j11 = c9268nj.f53359d;
        long j12 = c9268nj.f53360e;
        long j13 = c9268nj.f53361f;
        List arrayList = c9268nj.f53363h;
        if (arrayList == null) {
            Map map = c9268nj.f53362g;
            arrayList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new C9604wj((String) entry.getKey(), (String) entry.getValue()));
            }
        }
        this(str, str2, j10, j11, j12, j13, arrayList);
    }

    /* JADX INFO: renamed from: a */
    public static C9679yk m58266a(C9716zk c9716zk) throws IOException {
        if (C8824bl.m47044g(c9716zk) != 538247942) {
            throw new IOException();
        }
        String strM47048l = C8824bl.m47048l(c9716zk);
        String strM47048l2 = C8824bl.m47048l(c9716zk);
        long jM47046j = C8824bl.m47046j(c9716zk);
        long jM47046j2 = C8824bl.m47046j(c9716zk);
        long jM47046j3 = C8824bl.m47046j(c9716zk);
        long jM47046j4 = C8824bl.m47046j(c9716zk);
        int iM47044g = C8824bl.m47044g(c9716zk);
        if (iM47044g < 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(iM47044g).length() + 20);
            sb2.append("readHeaderList size=");
            sb2.append(iM47044g);
            throw new IOException(sb2.toString());
        }
        List arrayList = iM47044g == 0 ? Collections.EMPTY_LIST : new ArrayList();
        for (int i10 = 0; i10 < iM47044g; i10++) {
            arrayList.add(new C9604wj(C8824bl.m47048l(c9716zk).intern(), C8824bl.m47048l(c9716zk).intern()));
        }
        return new C9679yk(strM47048l, strM47048l2, jM47046j, jM47046j2, jM47046j3, jM47046j4, arrayList);
    }

    public C9679yk(String str, String str2, long j10, long j11, long j12, long j13, List list) {
        this.f60311b = str;
        this.f60312c = true == "".equals(str2) ? null : str2;
        this.f60313d = j10;
        this.f60314e = j11;
        this.f60315f = j12;
        this.f60316g = j13;
        this.f60317h = list;
    }
}
