package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class m70 {

    /* JADX INFO: renamed from: b */
    public static final m70 f52471b = new m70(m94.m52735r());

    /* JADX INFO: renamed from: a */
    public final m94 f52472a;

    static {
        String str = m93.f52494a;
        Integer.toString(0, 36);
    }

    public m70(List list) {
        this.f52472a = m94.m52742y(list);
    }

    /* JADX INFO: renamed from: a */
    public final m94 m52668a() {
        return this.f52472a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m52669b(int i10) {
        int i11 = 0;
        while (true) {
            m94 m94Var = this.f52472a;
            if (i11 >= m94Var.size()) {
                return false;
            }
            m60 m60Var = (m60) m94Var.get(i11);
            if (m60Var.m52656b() && m60Var.m52658d() == i10) {
                return true;
            }
            i11++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m70.class != obj.getClass()) {
            return false;
        }
        return this.f52472a.equals(((m70) obj).f52472a);
    }

    public final int hashCode() {
        return this.f52472a.hashCode();
    }
}
