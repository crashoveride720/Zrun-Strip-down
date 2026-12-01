package com.google.android.gms.internal.ads;

import android.media.AudioDescriptor;
import android.os.Build;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.function.Function;

/* JADX INFO: loaded from: classes4.dex */
public final class cr5 {
    /* JADX INFO: renamed from: a */
    public static m94 m47905a(List list) {
        if (Build.VERSION.SDK_INT < 31 || list == null) {
            return m94.m52735r();
        }
        TreeSet treeSet = new TreeSet(Comparator.comparing(new Function() { // from class: com.google.android.gms.internal.ads.yq5
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                return new Integer(Integer.bitCount(((Integer) obj).intValue()));
            }
        }).reversed());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AudioDescriptor audioDescriptorM58780a = zq5.m58780a(it.next());
            if (audioDescriptorM58780a.getStandard() == 1) {
                byte[] descriptor = audioDescriptorM58780a.getDescriptor();
                int length = descriptor.length;
                if (length != 3) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 20);
                    sb2.append("Invalid SAD length: ");
                    sb2.append(length);
                    t82.m56035c("AudioDescriptorUtil", sb2.toString());
                } else {
                    byte b10 = descriptor[0];
                    int i10 = (b10 & 7) + 1;
                    if (((b10 >> 3) & 15) == 1) {
                        treeSet.add(Integer.valueOf(m93.m52712g(i10)));
                    }
                }
            }
        }
        return m94.m52742y(treeSet);
    }
}
