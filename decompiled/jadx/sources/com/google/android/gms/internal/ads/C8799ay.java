package com.google.android.gms.internal.ads;

import ae.C0195o;
import java.util.PriorityQueue;
import p781zd.C21183m1;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ay */
/* JADX INFO: loaded from: classes4.dex */
public final class C8799ay {
    /* JADX INFO: renamed from: a */
    public static void m46690a(String[] strArr, int i10, int i11, PriorityQueue priorityQueue) {
        int length = strArr.length;
        if (length < 6) {
            m46691b(i10, m46694e(strArr, 0, length), m46692c(strArr, 0, length), length, priorityQueue);
            return;
        }
        long jM46694e = m46694e(strArr, 0, 6);
        m46691b(i10, jM46694e, m46692c(strArr, 0, 6), 6, priorityQueue);
        int i12 = 1;
        while (true) {
            int length2 = strArr.length;
            if (i12 >= length2 - 5) {
                return;
            }
            long jM57626a = C9618wx.m57626a(strArr[i12 - 1]);
            long jM57626a2 = C9618wx.m57626a(strArr[i12 + 5]);
            String strM46692c = m46692c(strArr, i12, 6);
            jM46694e = ((((((jM46694e + 1073807359) - ((m46693d(16785407L, 5) * ((jM57626a + 2147483647L) % 1073807359)) % 1073807359)) % 1073807359) * 16785407) % 1073807359) + ((jM57626a2 + 2147483647L) % 1073807359)) % 1073807359;
            m46691b(i10, jM46694e, strM46692c, length2, priorityQueue);
            i12++;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m46691b(int i10, long j10, String str, int i11, PriorityQueue priorityQueue) {
        C9692yx c9692yx = new C9692yx(j10, str, i11);
        if ((priorityQueue.size() != i10 || (((C9692yx) priorityQueue.peek()).f60592c <= c9692yx.f60592c && ((C9692yx) priorityQueue.peek()).f60590a <= c9692yx.f60590a)) && !priorityQueue.contains(c9692yx)) {
            priorityQueue.add(c9692yx);
            if (priorityQueue.size() > i10) {
                priorityQueue.poll();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m46692c(String[] strArr, int i10, int i11) {
        int i12 = i11 + i10;
        if (strArr.length < i12) {
            int i13 = C21183m1.f102850b;
            C0195o.m904c("Unable to construct shingle");
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            int i14 = i12 - 1;
            if (i10 >= i14) {
                sb2.append(strArr[i14]);
                return sb2.toString();
            }
            sb2.append(strArr[i10]);
            sb2.append(' ');
            i10++;
        }
    }

    /* JADX INFO: renamed from: d */
    public static long m46693d(long j10, int i10) {
        if (i10 == 1) {
            return j10;
        }
        int i11 = i10 >> 1;
        long j11 = (j10 * j10) % 1073807359;
        return ((i10 & 1) == 0 ? m46693d(j11, i11) : j10 * (m46693d(j11, i11) % 1073807359)) % 1073807359;
    }

    /* JADX INFO: renamed from: e */
    public static long m46694e(String[] strArr, int i10, int i11) {
        long jM57626a = (((long) C9618wx.m57626a(strArr[0])) + 2147483647L) % 1073807359;
        for (int i12 = 1; i12 < i11; i12++) {
            jM57626a = (((jM57626a * 16785407) % 1073807359) + ((((long) C9618wx.m57626a(strArr[i12])) + 2147483647L) % 1073807359)) % 1073807359;
        }
        return jM57626a;
    }
}
