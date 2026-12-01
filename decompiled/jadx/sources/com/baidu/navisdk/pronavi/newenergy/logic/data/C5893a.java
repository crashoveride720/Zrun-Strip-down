package com.baidu.navisdk.pronavi.newenergy.logic.data;

import com.baidu.navisdk.model.datastruct.chargestation.C4878b;
import com.baidu.navisdk.model.datastruct.destrec.C4887c;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import p765yn.C20803r;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.logic.data.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5893a {

    /* JADX INFO: renamed from: a */
    private String f28031a;

    /* JADX INFO: renamed from: b */
    private List<C4887c> f28032b = C20803r.m97725l();

    /* JADX INFO: renamed from: c */
    private List<C4878b> f28033c = C20803r.m97725l();

    /* JADX INFO: renamed from: d */
    private int f28034d;

    /* JADX INFO: renamed from: e */
    private String f28035e;

    /* JADX INFO: renamed from: f */
    private int f28036f;

    /* JADX INFO: renamed from: g */
    private int f28037g;

    /* JADX INFO: renamed from: h */
    private boolean f28038h;

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m28632a(C5893a c5893a) {
        c5893a.getClass();
        this.f28031a = c5893a.f28031a;
        this.f28034d = c5893a.f28034d;
        this.f28035e = c5893a.f28035e;
        this.f28036f = c5893a.f28036f;
        this.f28037g = c5893a.f28037g;
        this.f28038h = c5893a.f28038h;
        this.f28032b = c5893a.f28032b;
        this.f28033c = c5893a.f28033c;
    }

    /* JADX INFO: renamed from: b */
    public final void m28639b(List<C4887c> list) {
        list.getClass();
        this.f28032b = list;
    }

    /* JADX INFO: renamed from: c */
    public final void m28641c(int i10) {
        this.f28034d = i10;
    }

    /* JADX INFO: renamed from: d */
    public final int m28642d() {
        return this.f28037g;
    }

    /* JADX INFO: renamed from: e */
    public final int m28643e() {
        return this.f28034d;
    }

    /* JADX INFO: renamed from: f */
    public final String m28644f() {
        return this.f28031a;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m28645g() {
        return this.f28038h;
    }

    public String toString() {
        return "RGCsTipData(uid=" + this.f28031a + ", type=" + this.f28034d + ", name=" + this.f28035e + ", distance=" + this.f28036f + ", totalChargeStationOnWay=" + this.f28037g + ", isShowDownHighDist=" + this.f28038h + ')';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.newenergy.logic.data.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m28640c() {
        return this.f28036f;
    }

    /* JADX INFO: renamed from: b */
    public final List<C4887c> m28636b() {
        return this.f28032b;
    }

    /* JADX INFO: renamed from: b */
    public final void m28638b(String str) {
        this.f28031a = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m28637b(int i10) {
        this.f28037g = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m28634a(List<C4878b> list) {
        list.getClass();
        this.f28033c = list;
    }

    /* JADX INFO: renamed from: a */
    public final void m28633a(String str) {
        this.f28035e = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m28631a(int i10) {
        this.f28036f = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m28635a(boolean z10) {
        this.f28038h = z10;
    }

    /* JADX INFO: renamed from: a */
    public final List<C4878b> m28630a() {
        return this.f28033c;
    }
}
