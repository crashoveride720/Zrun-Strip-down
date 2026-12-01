package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class n32 {

    /* JADX INFO: renamed from: a */
    public final Map f53094a = new ConcurrentHashMap();

    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    /* JADX INFO: renamed from: a */
    public final synchronized void m53257a(long j10, int i10, long j11) {
        int iIntValue;
        ArrayDeque arrayDeque;
        Long l10;
        try {
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43750X8)).booleanValue()) {
                if (i10 == 2) {
                    l32 l32Var = new l32();
                    l32Var.mo52129a(j10);
                    l32Var.mo52130b(1);
                    r32 r32VarMo52131c = l32Var.mo52131c();
                    Map map = this.f53094a;
                    ArrayDeque arrayDeque2 = (ArrayDeque) map.get(r32VarMo52131c);
                    if (arrayDeque2 != null && !arrayDeque2.isEmpty()) {
                        arrayDeque2.removeFirst();
                        if (arrayDeque2.isEmpty()) {
                            map.remove(r32VarMo52131c);
                        }
                    }
                    i10 = 2;
                }
                l32 l32Var2 = new l32();
                l32Var2.mo52129a(j10);
                l32Var2.mo52130b(i10);
                r32 r32VarMo52131c2 = l32Var2.mo52131c();
                int iMo52613b = r32VarMo52131c2.mo52613b();
                if (iMo52613b == 0) {
                    iIntValue = 0;
                } else if (iMo52613b == 1) {
                    iIntValue = ((Integer) C19327a0.m93451c().m58502d(b40.f43874e9)).intValue();
                } else if (iMo52613b == 2) {
                    iIntValue = ((Integer) C19327a0.m93451c().m58502d(b40.f43892f9)).intValue();
                } else if (iMo52613b != 3) {
                    iIntValue = 0;
                } else {
                    iIntValue = ((Integer) C19327a0.m93451c().m58502d(b40.f43910g9)).intValue();
                }
                if (iIntValue > 0) {
                    Map map2 = this.f53094a;
                    ArrayDeque arrayDeque3 = (ArrayDeque) map2.get(r32VarMo52131c2);
                    if (arrayDeque3 == null) {
                        arrayDeque3 = new ArrayDeque();
                        map2.put(r32VarMo52131c2, arrayDeque3);
                    }
                    arrayDeque3.addLast(Long.valueOf(j11));
                    while (arrayDeque3.size() > iIntValue) {
                        arrayDeque3.removeFirst();
                    }
                    m53259c();
                    int iIntValue2 = ((Integer) C19327a0.m93451c().m58502d(b40.f43928h9)).intValue();
                    if (iIntValue2 <= 0) {
                        map2.clear();
                        return;
                    }
                    while (true) {
                        Iterator it = map2.values().iterator();
                        int size = 0;
                        while (it.hasNext()) {
                            size += ((ArrayDeque) it.next()).size();
                        }
                        if (size <= iIntValue2) {
                            break;
                        }
                        if (!map2.isEmpty()) {
                            Long l11 = Long.MAX_VALUE;
                            Map.Entry entry = null;
                            for (Map.Entry entry2 : map2.entrySet()) {
                                ArrayDeque arrayDeque4 = (ArrayDeque) entry2.getValue();
                                if (!arrayDeque4.isEmpty() && (l10 = (Long) arrayDeque4.peekFirst()) != null && l10.longValue() < l11.longValue()) {
                                    entry = entry2;
                                    l11 = l10;
                                }
                            }
                            if (entry != null && (arrayDeque = (ArrayDeque) entry.getValue()) != null && !arrayDeque.isEmpty()) {
                                arrayDeque.removeFirst();
                                if (arrayDeque.isEmpty()) {
                                    map2.remove(entry.getKey());
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized Map m53258b() {
        HashMap map;
        map = new HashMap();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43750X8)).booleanValue()) {
            m53259c();
            for (Map.Entry entry : this.f53094a.entrySet()) {
                map.put((r32) entry.getKey(), new ArrayDeque((Collection) entry.getValue()));
            }
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    /* JADX INFO: renamed from: c */
    public final void m53259c() {
        long jLongValue;
        long jMo89628b = C19070s.m92449o().mo89628b();
        Iterator it = this.f53094a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            r32 r32Var = (r32) entry.getKey();
            ArrayDeque arrayDeque = (ArrayDeque) entry.getValue();
            int iMo52613b = r32Var.mo52613b();
            if (iMo52613b == 0) {
                jLongValue = 0;
            } else if (iMo52613b == 1) {
                jLongValue = ((Long) C19327a0.m93451c().m58502d(b40.f43820b9)).longValue();
            } else if (iMo52613b == 2) {
                jLongValue = ((Long) C19327a0.m93451c().m58502d(b40.f43838c9)).longValue();
            } else if (iMo52613b != 3) {
                jLongValue = 0;
            } else {
                jLongValue = ((Long) C19327a0.m93451c().m58502d(b40.f43856d9)).longValue();
            }
            if (jLongValue == 0) {
                it.remove();
                jLongValue = 0;
            }
            if (jLongValue > 0) {
                Iterator it2 = arrayDeque.iterator();
                while (it2.hasNext() && jMo89628b - ((Long) it2.next()).longValue() > jLongValue) {
                    it2.remove();
                }
                if (arrayDeque.isEmpty()) {
                    it.remove();
                }
            }
        }
    }
}
