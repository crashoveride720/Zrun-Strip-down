package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.tm */
/* JADX INFO: loaded from: classes4.dex */
public final class C9495tm implements Comparator {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        int length;
        C9532um c9532um = (C9532um) obj;
        C9532um c9532um2 = (C9532um) obj2;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            length = c9532um.f58012a.length;
            if (i10 >= length || i11 >= c9532um2.f58012a.length) {
                break;
            }
            int iCompare = Integer.compare(C9532um.m56629g(c9532um.m56632b(i10)), C9532um.m56629g(c9532um2.m56632b(i11)));
            if (iCompare != 0) {
                return iCompare;
            }
            i10++;
            i11++;
        }
        return Integer.compare(length, c9532um2.f58012a.length);
    }
}
