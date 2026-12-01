package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes4.dex */
public final class dh4 {

    /* JADX INFO: renamed from: a */
    public final cg4 f45961a;

    /* JADX INFO: renamed from: b */
    public final ArrayDeque f45962b = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    public final ArrayDeque f45963c = new ArrayDeque();

    /* JADX INFO: renamed from: d */
    public final PriorityQueue f45964d = new PriorityQueue();

    /* JADX INFO: renamed from: e */
    public int f45965e = -1;

    /* JADX INFO: renamed from: f */
    public bf4 f45966f;

    public dh4(cg4 cg4Var) {
        this.f45961a = cg4Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m48220a(int i10) {
        g64.m49637h(i10 >= 0);
        this.f45965e = i10;
        m48225f(i10);
    }

    /* JADX INFO: renamed from: b */
    public final int m48221b() {
        return this.f45965e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (r7 < r0.f44440b) goto L33;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m48222c(long j10, rq2 rq2Var) {
        if (j10 != -9223372036854775807L) {
            int i10 = this.f45965e;
            if (i10 != 0) {
                if (i10 != -1) {
                    PriorityQueue priorityQueue = this.f45964d;
                    if (priorityQueue.size() >= this.f45965e) {
                        bf4 bf4Var = (bf4) priorityQueue.peek();
                        String str = m93.f52494a;
                    }
                }
                ArrayDeque arrayDeque = this.f45962b;
                rq2 rq2Var2 = arrayDeque.isEmpty() ? new rq2() : (rq2) arrayDeque.pop();
                rq2Var2.m55279z(rq2Var.m55234C());
                System.arraycopy(rq2Var.m55239H(), rq2Var.m55237F(), rq2Var2.m55239H(), 0, rq2Var2.m55234C());
                bf4 bf4Var2 = this.f45966f;
                if (bf4Var2 != null && j10 == bf4Var2.f44440b) {
                    bf4Var2.f44439a.add(rq2Var2);
                    return;
                }
                ArrayDeque arrayDeque2 = this.f45963c;
                bf4 bf4Var3 = arrayDeque2.isEmpty() ? new bf4() : (bf4) arrayDeque2.pop();
                List list = bf4Var3.f44439a;
                g64.m49637h(list.isEmpty());
                bf4Var3.f44440b = j10;
                list.add(rq2Var2);
                this.f45964d.add(bf4Var3);
                this.f45966f = bf4Var3;
                int i11 = this.f45965e;
                if (i11 != -1) {
                    m48225f(i11);
                    return;
                }
                return;
            }
        } else {
            j10 = -9223372036854775807L;
        }
        this.f45961a.mo47778a(j10, rq2Var);
    }

    /* JADX INFO: renamed from: d */
    public final void m48223d() {
        this.f45964d.clear();
    }

    /* JADX INFO: renamed from: e */
    public final void m48224e() {
        m48225f(0);
    }

    /* JADX INFO: renamed from: f */
    public final void m48225f(int i10) {
        List list;
        while (true) {
            PriorityQueue priorityQueue = this.f45964d;
            if (priorityQueue.size() <= i10) {
                return;
            }
            bf4 bf4Var = (bf4) priorityQueue.poll();
            String str = m93.f52494a;
            int i11 = 0;
            while (true) {
                list = bf4Var.f44439a;
                if (i11 >= list.size()) {
                    break;
                }
                this.f45961a.mo47778a(bf4Var.f44440b, (rq2) list.get(i11));
                this.f45962b.push((rq2) list.get(i11));
                i11++;
            }
            list.clear();
            bf4 bf4Var2 = this.f45966f;
            if (bf4Var2 != null && bf4Var2.f44440b == bf4Var.f44440b) {
                this.f45966f = null;
            }
            this.f45963c.push(bf4Var);
        }
    }
}
