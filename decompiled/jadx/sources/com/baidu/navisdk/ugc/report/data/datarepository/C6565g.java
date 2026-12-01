package com.baidu.navisdk.ugc.report.data.datarepository;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.data.datarepository.g */
/* JADX INFO: loaded from: classes2.dex */
public class C6565g {

    /* JADX INFO: renamed from: a */
    private ArrayList<Object> f30884a = null;

    /* JADX INFO: renamed from: b */
    private ArrayList<Object> f30885b = null;

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.report.data.datarepository.g$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C6565g f30886a = new C6565g();
    }

    /* JADX INFO: renamed from: b */
    public static C6565g m32780b() {
        return a.f30886a;
    }

    /* JADX INFO: renamed from: a */
    public void m32781a() {
        ArrayList<Object> arrayList = this.f30884a;
        if (arrayList != null) {
            arrayList.clear();
            this.f30884a = null;
        }
        ArrayList<Object> arrayList2 = this.f30885b;
        if (arrayList2 != null) {
            arrayList2.clear();
            this.f30885b = null;
        }
    }
}
