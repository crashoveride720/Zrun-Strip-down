package se;

import android.os.Process;
import p782ze.C21240q;
import p782ze.C21241r;
import p782ze.C21243t;
import p782ze.C21244u;

/* JADX INFO: renamed from: se.r */
/* JADX INFO: loaded from: classes3.dex */
public class C18479r {

    /* JADX INFO: renamed from: a */
    public static Boolean f94174a;

    /* JADX INFO: renamed from: a */
    public static boolean m89665a() {
        Boolean boolValueOf = f94174a;
        if (boolValueOf == null) {
            if (C18476o.m89659d()) {
                boolValueOf = Boolean.valueOf(Process.isIsolated());
            } else {
                try {
                    Object objM99054a = C21241r.m99054a(Process.class, "isIsolated", new C21240q[0]);
                    Object[] objArr = new Object[0];
                    if (objM99054a == null) {
                        throw new C21244u(C21243t.m99061a("expected a non-null reference", objArr));
                    }
                    boolValueOf = (Boolean) objM99054a;
                } catch (ReflectiveOperationException unused) {
                    boolValueOf = Boolean.FALSE;
                }
            }
            f94174a = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }
}
