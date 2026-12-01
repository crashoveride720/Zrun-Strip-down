package com.baidu.navisdk.util.common;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.s0 */
/* JADX INFO: loaded from: classes3.dex */
public class C7289s0 {

    /* JADX INFO: renamed from: a */
    private d f34835a;

    /* JADX INFO: renamed from: b */
    private b f34836b;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.common.s0$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo30773a(int i10, boolean z10, ArrayList<String> arrayList);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.common.s0$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        private static final C7289s0 f34837a = new C7289s0();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.common.s0$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo18747a(int i10);

        /* JADX INFO: renamed from: a */
        void mo18748a(int i10, String[] strArr);
    }

    /* JADX INFO: renamed from: b */
    public static C7289s0 m38274b() {
        return c.f34837a;
    }

    /* JADX INFO: renamed from: a */
    public void m38278a(int i10, String[] strArr, int[] iArr) {
        if (iArr.length > 0) {
            ArrayList<String> arrayList = new ArrayList<>(iArr.length);
            for (int i11 = 0; i11 < iArr.length; i11++) {
                if (iArr[i11] != 0) {
                    arrayList.add(strArr[i11]);
                }
            }
            boolean zIsEmpty = arrayList.isEmpty();
            b bVar = this.f34836b;
            if (zIsEmpty) {
                if (bVar != null) {
                    bVar.mo30773a(i10, true, null);
                    this.f34836b = null;
                    return;
                }
                return;
            }
            if (bVar != null) {
                bVar.mo30773a(i10, false, arrayList);
                this.f34836b = null;
            }
        }
    }

    private C7289s0() {
    }

    /* JADX INFO: renamed from: a */
    public void m38277a(int i10, String[] strArr, b bVar) {
        this.f34836b = bVar;
        d dVar = this.f34835a;
        if (dVar != null) {
            dVar.mo18748a(i10, strArr);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38276a(int i10, b bVar) {
        this.f34836b = bVar;
        d dVar = this.f34835a;
        if (dVar != null) {
            dVar.mo18747a(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    public d m38275a() {
        return this.f34835a;
    }

    /* JADX INFO: renamed from: a */
    public void m38279a(d dVar) {
        this.f34835a = dVar;
    }
}
