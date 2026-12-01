package sj;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: sj.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C18499c {
    /* JADX INFO: renamed from: c */
    public static final String m89769c(List<? extends C18503g> list, C18503g c18503g) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<? extends C18503g> it = list.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().m89777f());
            sb2.append("-->");
        }
        if (c18503g != null) {
            sb2.append(c18503g.m89777f());
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m89770d(Set<? extends C18503g> set) {
        return (set == null || set.isEmpty()) ? false : true;
    }
}
