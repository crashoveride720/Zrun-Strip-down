package com.baidu.navisdk.behavrules.util;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.util.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4506b {

    /* JADX INFO: renamed from: a */
    private static a f21656a;

    /* JADX INFO: renamed from: com.baidu.navisdk.behavrules.util.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo19884a(String str, String str2);

        /* JADX INFO: renamed from: b */
        void mo19885b(String str, String str2);
    }

    /* JADX INFO: renamed from: a */
    public static void m19882a(String str, String str2) {
        a aVar = f21656a;
        if (aVar != null) {
            aVar.mo19885b(str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m19883b(String str, String str2) {
        a aVar = f21656a;
        if (aVar != null) {
            aVar.mo19884a(str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m19881a(a aVar) {
        f21656a = aVar;
    }
}
