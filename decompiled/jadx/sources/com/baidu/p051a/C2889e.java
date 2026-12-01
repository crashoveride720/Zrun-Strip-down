package com.baidu.p051a;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.a.e */
/* JADX INFO: loaded from: classes.dex */
final class C2889e {

    /* JADX INFO: renamed from: a */
    private static volatile C2889e f13628a;

    private C2889e() {
    }

    /* JADX INFO: renamed from: b */
    private Map<String, ArrayList> m12658b(String str) {
        try {
            InetAddress[] allByName = InetAddress.getAllByName(str);
            if (allByName == null || allByName.length == 0) {
                C2894j.m12725a("Dns resolve failed, host(%s), get empty resolve result", str);
                return null;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            HashMap map = new HashMap();
            for (InetAddress inetAddress : allByName) {
                if (inetAddress instanceof Inet4Address) {
                    String hostAddress = inetAddress.getHostAddress();
                    if (C2888d.m12648a(hostAddress)) {
                        arrayList.add(hostAddress);
                    }
                } else if (inetAddress instanceof Inet6Address) {
                    String hostAddress2 = inetAddress.getHostAddress();
                    if (C2888d.m12650b(hostAddress2)) {
                        arrayList2.add(hostAddress2);
                    }
                }
            }
            map.put("ipv4", arrayList);
            map.put("ipv6", arrayList2);
            if (arrayList.isEmpty() && arrayList2.isEmpty()) {
                C2894j.m12725a("Dns resolve failed, host(%s), get no valid resolve result", str);
                return null;
            }
            C2894j.m12725a("Dns resolve successful, host(%s), ipv4List(%s), ipv6List(%s)", str, arrayList.toString(), arrayList2.toString());
            return map;
        } catch (UnknownHostException e10) {
            e10.printStackTrace();
            C2894j.m12725a("Dns resolve failed, host(%s), caught UnknownHostException", str);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public C2886b m12659a(String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Map<String, ArrayList> mapM12658b = m12658b(str);
        if (mapM12658b != null) {
            arrayList = mapM12658b.get("ipv4");
            arrayList2 = mapM12658b.get("ipv6");
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        return ((arrayList == null || arrayList.isEmpty()) && (arrayList2 == null || arrayList2.isEmpty())) ? new C2886b(C2886b.a.BDHttpDnsResolveErrorDnsResolve) : new C2886b(C2886b.b.RESOLVE_FROM_DNS, C2886b.a.BDHttpDnsResolveOK, arrayList, arrayList2);
    }

    /* JADX INFO: renamed from: a */
    public static C2889e m12657a() {
        if (f13628a == null) {
            synchronized (C2889e.class) {
                try {
                    if (f13628a == null) {
                        f13628a = new C2889e();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f13628a;
    }
}
