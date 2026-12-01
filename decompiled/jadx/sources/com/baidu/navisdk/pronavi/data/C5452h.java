package com.baidu.navisdk.pronavi.data;

import java.util.ArrayList;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C5452h {

    /* JADX INFO: renamed from: a */
    private ArrayList<? extends CharSequence> f26572a;

    /* JADX INFO: renamed from: b */
    private long f26573b;

    /* JADX INFO: renamed from: c */
    private int f26574c;

    public C5452h(ArrayList<? extends CharSequence> arrayList, long j10, int i10) {
        this.f26572a = arrayList;
        this.f26573b = j10;
        this.f26574c = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C5452h m26344a(C5452h c5452h, ArrayList arrayList, long j10, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            arrayList = c5452h.f26572a;
        }
        if ((i11 & 2) != 0) {
            j10 = c5452h.f26573b;
        }
        if ((i11 & 4) != 0) {
            i10 = c5452h.f26574c;
        }
        return c5452h.m26346a(arrayList, j10, i10);
    }

    /* JADX INFO: renamed from: b */
    public final int m26347b() {
        return this.f26574c;
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList<? extends CharSequence> m26348c() {
        return this.f26572a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5452h)) {
            return false;
        }
        C5452h c5452h = (C5452h) obj;
        return C15526s.m79938b(this.f26572a, c5452h.f26572a) && this.f26573b == c5452h.f26573b && this.f26574c == c5452h.f26574c;
    }

    public int hashCode() {
        ArrayList<? extends CharSequence> arrayList = this.f26572a;
        return ((((arrayList == null ? 0 : arrayList.hashCode()) * 31) + Long.hashCode(this.f26573b)) * 31) + Integer.hashCode(this.f26574c);
    }

    public String toString() {
        return "RGRoadNameSuffixData(loopContentList=" + this.f26572a + ", animInterval=" + this.f26573b + ", colorRes=" + this.f26574c + ')';
    }

    /* JADX INFO: renamed from: a */
    public final C5452h m26346a(ArrayList<? extends CharSequence> arrayList, long j10, int i10) {
        return new C5452h(arrayList, j10, i10);
    }

    /* JADX INFO: renamed from: a */
    public final long m26345a() {
        return this.f26573b;
    }
}
