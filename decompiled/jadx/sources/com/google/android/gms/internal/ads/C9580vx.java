package com.google.android.gms.internal.ads;

import ae.C0195o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.PriorityQueue;
import p781zd.C21183m1;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.vx */
/* JADX INFO: loaded from: classes4.dex */
public final class C9580vx {

    /* JADX INFO: renamed from: a */
    public final int f58796a;

    /* JADX INFO: renamed from: b */
    public final AbstractC9468sx f58797b = new C9655xx();

    public C9580vx(int i10) {
        this.f58796a = i10;
    }

    /* JADX INFO: renamed from: a */
    public final String m57184a(ArrayList arrayList) {
        StringBuilder sb2 = new StringBuilder();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            sb2.append(((String) arrayList.get(i10)).toLowerCase(Locale.US));
            sb2.append('\n');
        }
        String[] strArrSplit = sb2.toString().split("\n");
        if (strArrSplit.length == 0) {
            return "";
        }
        C9543ux c9543ux = new C9543ux();
        int i11 = this.f58796a;
        PriorityQueue priorityQueue = new PriorityQueue(i11, new C9506tx(this));
        for (String str : strArrSplit) {
            String[] strArrM57627b = C9618wx.m57627b(str, false);
            if (strArrM57627b.length != 0) {
                C8799ay.m46690a(strArrM57627b, i11, 6, priorityQueue);
            }
        }
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            try {
                c9543ux.f58217b.write(this.f58797b.mo47980a(((C9692yx) it.next()).f60591b));
            } catch (IOException e10) {
                int i12 = C21183m1.f102850b;
                C0195o.m905d("Error while writing hash to byteStream", e10);
            }
        }
        return c9543ux.toString();
    }
}
