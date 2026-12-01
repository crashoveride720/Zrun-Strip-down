package com.efs.sdk.memleaksdk.monitor.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.C15512k0;
import kotlin.reflect.InterfaceC15538d;
import mo.C16245a;
import okhttp3.HttpUrl;
import p765yn.C20799o0;
import p765yn.C20804s;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cp */
/* JADX INFO: loaded from: classes3.dex */
public final class C8418cp {

    /* JADX INFO: renamed from: a */
    private static final List<String> f41030a;

    static {
        Set setM97711f = C20799o0.m97711f(C15512k0.m79893b(Boolean.TYPE), C15512k0.m79893b(Character.TYPE), C15512k0.m79893b(Float.TYPE), C15512k0.m79893b(Double.TYPE), C15512k0.m79893b(Byte.TYPE), C15512k0.m79893b(Short.TYPE), C15512k0.m79893b(Integer.TYPE), C15512k0.m79893b(Long.TYPE));
        ArrayList arrayList = new ArrayList(C20804s.m97735v(setM97711f, 10));
        Iterator it = setM97711f.iterator();
        while (it.hasNext()) {
            arrayList.add(C16245a.m82146b((InterfaceC15538d) it.next()).getName().concat(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI));
        }
        f41030a = arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m44518a(AbstractC8369av.d dVar) {
        dVar.getClass();
        return f41030a.contains(dVar.m44295f());
    }
}
