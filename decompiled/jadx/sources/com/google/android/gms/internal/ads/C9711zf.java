package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.zf */
/* JADX INFO: loaded from: classes4.dex */
public final class C9711zf implements InterfaceC9598wd {

    /* JADX INFO: renamed from: a */
    public final List f61047a;

    /* JADX INFO: renamed from: b */
    public final long[] f61048b;

    /* JADX INFO: renamed from: c */
    public final long[] f61049c;

    public C9711zf(List list) {
        this.f61047a = Collections.unmodifiableList(new ArrayList(list));
        int size = list.size();
        this.f61048b = new long[size + size];
        for (int i10 = 0; i10 < list.size(); i10++) {
            C9301of c9301of = (C9301of) list.get(i10);
            long[] jArr = this.f61048b;
            int i11 = i10 + i10;
            jArr[i11] = c9301of.f53835b;
            jArr[i11 + 1] = c9301of.f53836c;
        }
        long[] jArr2 = this.f61048b;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f61049c = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9598wd
    /* JADX INFO: renamed from: a */
    public final List mo49704a(long j10) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i10 = 0;
        while (true) {
            List list = this.f61047a;
            if (i10 >= list.size()) {
                break;
            }
            long[] jArr = this.f61048b;
            int i11 = i10 + i10;
            if (jArr[i11] <= j10 && j10 < jArr[i11 + 1]) {
                C9301of c9301of = (C9301of) list.get(i10);
                g81 g81Var = c9301of.f53834a;
                if (g81Var.f48212e == -3.4028235E38f) {
                    arrayList2.add(c9301of);
                } else {
                    arrayList.add(g81Var);
                }
            }
            i10++;
        }
        Collections.sort(arrayList2, new Comparator() { // from class: com.google.android.gms.internal.ads.yf
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Object obj, Object obj2) {
                return Long.compare(((C9301of) obj).f53835b, ((C9301of) obj2).f53835b);
            }
        });
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            f71 f71VarM49654a = ((C9301of) arrayList2.get(i12)).f53834a.m49654a();
            f71VarM49654a.m49076f((-1) - i12, 1);
            arrayList.add(f71VarM49654a.m49088r());
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9598wd
    /* JADX INFO: renamed from: b */
    public final long mo49705b(int i10) {
        g64.m49630a(i10 >= 0);
        long[] jArr = this.f61049c;
        g64.m49630a(i10 < jArr.length);
        return jArr[i10];
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9598wd
    /* JADX INFO: renamed from: k */
    public final int mo49706k() {
        return this.f61049c.length;
    }
}
