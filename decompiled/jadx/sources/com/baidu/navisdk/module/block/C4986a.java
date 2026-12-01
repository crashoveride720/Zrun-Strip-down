package com.baidu.navisdk.module.block;

import com.baidu.navisdk.module.cloudconfig.C5032a;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.baidu.navisdk.module.block.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4986a {

    /* JADX INFO: renamed from: d */
    public static ConcurrentHashMap<String, Long> f23846d = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    public AtomicInteger f23847a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b */
    public AtomicInteger f23848b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c */
    public AtomicInteger f23849c = new AtomicInteger(0);

    /* JADX INFO: renamed from: com.baidu.navisdk.module.block.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C4986a f23850a = new C4986a();
    }

    /* JADX INFO: renamed from: b */
    public static C4986a m22815b() {
        return a.f23850a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m22816a() {
        return C5032a.m23099b().m23110b("is_open_perform_monitor", false) && C5032a.m23099b().m23110b("is_open_block_monitor", false);
    }
}
