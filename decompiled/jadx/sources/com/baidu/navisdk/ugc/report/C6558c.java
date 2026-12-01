package com.baidu.navisdk.ugc.report;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.c */
/* JADX INFO: loaded from: classes2.dex */
public class C6558c {

    /* JADX INFO: renamed from: a */
    private Set<Integer> f30825a;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.c$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static final C6558c f30826a = new C6558c();
    }

    private C6558c() {
        this.f30825a = new HashSet(3);
    }

    /* JADX INFO: renamed from: a */
    private boolean m32714a(boolean z10, int i10) {
        Set<Integer> set = this.f30825a;
        if (z10) {
            set.add(Integer.valueOf(i10));
        } else {
            set.remove(Integer.valueOf(i10));
        }
        if (z10) {
            return true;
        }
        return !this.f30825a.isEmpty();
    }

    /* JADX INFO: renamed from: b */
    public boolean m32716b(boolean z10) {
        return m32714a(z10, 3);
    }

    /* JADX INFO: renamed from: c */
    public boolean m32717c(boolean z10) {
        return m32714a(z10, 2);
    }

    /* JADX INFO: renamed from: a */
    public boolean m32715a(boolean z10) {
        return m32714a(z10, 1);
    }

    /* JADX INFO: renamed from: a */
    public static C6558c m32713a() {
        return b.f30826a;
    }
}
