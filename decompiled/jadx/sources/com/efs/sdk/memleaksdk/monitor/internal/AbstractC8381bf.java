package com.efs.sdk.memleaksdk.monitor.internal;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import p765yn.C20771a0;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bf */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8381bf implements Serializable {

    /* JADX INFO: renamed from: b */
    public static final a f40765b = new a(0);
    private static final long serialVersionUID = -2287572510360910916L;

    private AbstractC8381bf() {
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo44219a();

    /* JADX INFO: renamed from: c */
    public abstract List<C8382bg> mo44221c();

    /* JADX INFO: renamed from: d */
    public final Integer m44398d() {
        if (((C8382bg) C20771a0.m97532X(mo44221c())).m44400a() == null) {
            return null;
        }
        Iterator<T> it = mo44221c().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            Integer numM44400a = ((C8382bg) it.next()).m44400a();
            numM44400a.getClass();
            iIntValue += numM44400a.intValue();
        }
        return Integer.valueOf(iIntValue);
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        String str2 = "";
        if (m44398d() != null) {
            str = m44398d() + " bytes retained by leaking objects\n";
        } else {
            str = "";
        }
        sb2.append(str);
        if (mo44221c().size() > 1) {
            str2 = "Displaying only 1 leak trace out of " + mo44221c().size() + " with the same signature\n";
        }
        sb2.append(str2);
        sb2.append("Signature: ");
        sb2.append(mo44219a());
        sb2.append('\n');
        sb2.append((C8382bg) C20771a0.m97532X(mo44221c()));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.bf$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(byte b10) {
            this();
        }
    }

    public /* synthetic */ AbstractC8381bf(byte b10) {
        this();
    }
}
