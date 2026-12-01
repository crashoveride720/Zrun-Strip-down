package com.baidu.navisdk.model.datastruct.chargestation;

import com.baidu.navisdk.model.datastruct.destrec.C4887c;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.chargestation.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4880d {
    /* JADX INFO: renamed from: a */
    public static final boolean m22191a(C4878b c4878b) {
        c4878b.getClass();
        List<C4887c> listM22084d = c4878b.m22084d();
        if ((listM22084d instanceof Collection) && listM22084d.isEmpty()) {
            return false;
        }
        Iterator<T> it = listM22084d.iterator();
        while (it.hasNext()) {
            if (!((C4887c) it.next()).m22268c().isEmpty()) {
                return true;
            }
        }
        return false;
    }
}
