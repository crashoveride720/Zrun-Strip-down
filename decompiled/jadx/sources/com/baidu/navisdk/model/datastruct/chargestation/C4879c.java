package com.baidu.navisdk.model.datastruct.chargestation;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.C15520o0;
import p765yn.C20807v;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.chargestation.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4879c {

    /* JADX INFO: renamed from: a */
    private int f23173a;

    /* JADX INFO: renamed from: b */
    private boolean f23174b;

    /* JADX INFO: renamed from: c */
    private boolean f23175c;

    /* JADX INFO: renamed from: d */
    private boolean f23176d;

    /* JADX INFO: renamed from: e */
    private int f23177e;

    /* JADX INFO: renamed from: f */
    private C4878b f23178f;

    /* JADX INFO: renamed from: g */
    private C4878b f23179g;

    /* JADX INFO: renamed from: h */
    private final HashMap<String, C4878b> f23180h = new HashMap<>();

    /* JADX INFO: renamed from: i */
    private ArrayList<C4878b> f23181i = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public final void m22183a(String str, C4878b c4878b) {
        c4878b.getClass();
        if (str != null) {
            if (c4878b.m22105s()) {
                this.f23174b = true;
                this.f23179g = c4878b;
            }
            this.f23175c = c4878b.m22095i() == -1;
            this.f23173a = c4878b.m22095i();
            this.f23176d = c4878b.m22108v();
            this.f23180h.put(str, c4878b);
            this.f23181i.add(c4878b);
            if (c4878b.m22105s()) {
                return;
            }
            if (c4878b.m22102p() == 1) {
                this.f23178f = c4878b;
            } else {
                this.f23177e++;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m22185b() {
        return this.f23177e;
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList<C4878b> m22186c() {
        return this.f23181i;
    }

    /* JADX INFO: renamed from: d */
    public final HashMap<String, C4878b> m22187d() {
        return this.f23180h;
    }

    /* JADX INFO: renamed from: e */
    public final int m22188e() {
        return this.f23173a;
    }

    /* JADX INFO: renamed from: f */
    public final List<C4878b> m22189f() {
        return new ArrayList(this.f23181i);
    }

    /* JADX INFO: renamed from: g */
    public final C4878b m22190g() {
        return this.f23178f;
    }

    public String toString() {
        return "CsInfoGroup(groupId=" + this.f23173a + ", isHasApproach=" + this.f23174b + ", isEndGroup=" + this.f23175c + ", isRecGroup=" + this.f23176d + ", backupCsCount=" + this.f23177e + ", optimalCsInfo=" + this.f23178f + ", approachNeCsInfo=" + this.f23179g + ", csInfoList=" + this.f23181i + ')';
    }

    /* JADX INFO: renamed from: a */
    public final C4878b m22182a() {
        return this.f23179g;
    }

    /* JADX INFO: renamed from: a */
    public final void m22184a(Comparator<Object> comparator) {
        comparator.getClass();
        ArrayList<C4878b> arrayList = new ArrayList<>(this.f23181i);
        C15520o0.m79912a(arrayList).remove(this.f23178f);
        C15520o0.m79912a(arrayList).remove(this.f23179g);
        C20807v.m97739z(arrayList, comparator);
        C4878b c4878b = this.f23178f;
        if (c4878b != null) {
            arrayList.add(0, c4878b);
        }
        C4878b c4878b2 = this.f23179g;
        if (c4878b2 != null) {
            arrayList.add(0, c4878b2);
        }
        this.f23181i = arrayList;
    }
}
