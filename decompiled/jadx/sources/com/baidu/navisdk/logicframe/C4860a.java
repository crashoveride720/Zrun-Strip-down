package com.baidu.navisdk.logicframe;

import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.logicframe.C4861b;
import com.baidu.navisdk.util.common.C7267h0;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.C15509j;
import p739xn.C20221e0;

/* JADX INFO: renamed from: com.baidu.navisdk.logicframe.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4860a<C extends C4861b> {

    /* JADX INFO: renamed from: a */
    private final Object f22897a = new Object();

    /* JADX INFO: renamed from: b */
    private final LinkedHashMap<String, Func<C>> f22898b = new LinkedHashMap<>();

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    public final <T extends Func<C>> void m21986a(String str, T t10) {
        str.getClass();
        t10.getClass();
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("FuncCenter", "registerFunc --> key = " + str + ", func = " + t10);
        }
        C7267h0.m38095a(str, "Can not register null key to FuncCenter");
        C7267h0.m38095a(t10, "Can not register null func to FuncCenter");
        synchronized (this.f22897a) {
            this.f22898b.put(str, t10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap<String, Func<C>> m21987b() {
        LinkedHashMap<String, Func<C>> linkedHashMap;
        synchronized (this.f22897a) {
            linkedHashMap = new LinkedHashMap<>(this.f22898b);
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.logicframe.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final <T extends Func<C>> T m21984a(String str) {
        Func<C> func;
        str.getClass();
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("FuncCenter", "getFunc --> key = " + str);
        }
        synchronized (this.f22897a) {
            func = this.f22898b.get(str);
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
        if (func == null) {
            return null;
        }
        return func;
    }

    /* JADX INFO: renamed from: a */
    public final void m21985a() {
        synchronized (this.f22897a) {
            this.f22898b.clear();
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }
}
