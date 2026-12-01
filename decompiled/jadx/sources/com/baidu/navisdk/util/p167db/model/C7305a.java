package com.baidu.navisdk.util.p167db.model;

import com.baidu.navisdk.util.p167db.object.C7309c;
import com.baidu.navisdk.util.p167db.table.C7312c;

/* JADX INFO: renamed from: com.baidu.navisdk.util.db.model.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C7305a {

    /* JADX INFO: renamed from: a */
    public static final C7305a f34860a = new C7305a();

    /* JADX INFO: renamed from: b */
    private static final C7312c f34861b = new C7312c();

    private C7305a() {
    }

    /* JADX INFO: renamed from: a */
    public final C7309c m38358a(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        return f34861b.m38389b("cuid = ? AND event_type = ? AND event_sub_type = ? AND event_id = ?", new String[]{str, str2, str3, str4});
    }

    /* JADX INFO: renamed from: b */
    public final void m38360b(C7309c c7309c) {
        c7309c.getClass();
        f34861b.m38385a(c7309c, "cuid = ? AND event_type = ? AND event_sub_type = ? AND event_id = ?", new String[]{c7309c.m38376a(), c7309c.m38379d(), c7309c.m38378c(), c7309c.m38377b()});
    }

    /* JADX INFO: renamed from: a */
    public final void m38359a(C7309c c7309c) {
        c7309c.getClass();
        f34861b.m38388b(c7309c);
    }
}
