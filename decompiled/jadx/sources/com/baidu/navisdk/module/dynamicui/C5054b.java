package com.baidu.navisdk.module.dynamicui;

import com.baidu.baidumaps.mystique.MystiqueEngine;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.module.dynamicui.p129i.InterfaceC5072b;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.module.dynamicui.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5054b {

    /* JADX INFO: renamed from: b */
    private static C5054b f24466b;

    /* JADX INFO: renamed from: a */
    private Map<String, InterfaceC5072b> f24467a = new HashMap();

    public C5054b() {
        new HashSet();
    }

    /* JADX INFO: renamed from: b */
    public static C5054b m23304b() {
        if (f24466b == null) {
            f24466b = new C5054b();
        }
        return f24466b;
    }

    /* JADX INFO: renamed from: a */
    public void m23307a(String... strArr) {
        if (strArr != null) {
            for (String str : strArr) {
                this.f24467a.remove(str);
                if (C4820j.m21710e()) {
                    MystiqueEngine.with(C4665a.m20958c().m20961b()).unRegisterClickHandler(str);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23306a(String str, InterfaceC5072b interfaceC5072b) {
        this.f24467a.put(str, interfaceC5072b);
    }

    /* JADX INFO: renamed from: a */
    public Map<String, InterfaceC5072b> m23305a() {
        return this.f24467a;
    }
}
