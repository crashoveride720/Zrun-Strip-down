package com.google.android.gms.internal.ads;

import com.jieli.jl_rcsp.constant.Command;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ut */
/* JADX INFO: loaded from: classes4.dex */
public final class C9539ut {

    /* JADX INFO: renamed from: a */
    public Object f58074a;

    /* JADX INFO: renamed from: b */
    public Object f58075b;

    /* JADX INFO: renamed from: c */
    public int f58076c;

    /* JADX INFO: renamed from: d */
    public long f58077d;

    /* JADX INFO: renamed from: e */
    public long f58078e;

    /* JADX INFO: renamed from: f */
    public boolean f58079f;

    /* JADX INFO: renamed from: g */
    public wj0 f58080g = wj0.f59116e;

    static {
        String str = m93.f52494a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
    }

    /* JADX INFO: renamed from: a */
    public final C9539ut m56693a(Object obj, Object obj2, int i10, long j10, long j11, wj0 wj0Var, boolean z10) {
        this.f58074a = obj;
        this.f58075b = obj2;
        this.f58076c = i10;
        this.f58077d = j10;
        this.f58078e = 0L;
        this.f58080g = wj0Var;
        this.f58079f = z10;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final int m56694b() {
        int i10 = this.f58080g.f59118a;
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public final long m56695c(int i10) {
        long j10 = this.f58080g.m57438a(i10).f42429a;
        return 0L;
    }

    /* JADX INFO: renamed from: d */
    public final int m56696d(int i10) {
        return this.f58080g.m57438a(i10).m45879a(-1);
    }

    /* JADX INFO: renamed from: e */
    public final int m56697e(long j10) {
        this.f58080g.m57438a(-1);
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9539ut.class.equals(obj.getClass())) {
            C9539ut c9539ut = (C9539ut) obj;
            if (Objects.equals(this.f58074a, c9539ut.f58074a) && Objects.equals(this.f58075b, c9539ut.f58075b) && this.f58076c == c9539ut.f58076c && this.f58077d == c9539ut.f58077d && this.f58079f == c9539ut.f58079f && Objects.equals(this.f58080g, c9539ut.f58080g)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final int m56698f(long j10) {
        return -1;
    }

    /* JADX INFO: renamed from: g */
    public final int m56699g(int i10) {
        return this.f58080g.m57438a(i10).f42430b;
    }

    /* JADX INFO: renamed from: h */
    public final long m56700h(int i10, int i11) {
        C8764a c8764aM57438a = this.f58080g.m57438a(i10);
        if (c8764aM57438a.f42430b != -1) {
            return c8764aM57438a.f42434f[i11];
        }
        return -9223372036854775807L;
    }

    public final int hashCode() {
        Object obj = this.f58074a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f58075b;
        int iHashCode2 = ((((iHashCode + Command.CMD_GET_DEVICE_CONFIG_INFO) * 31) + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f58076c;
        long j10 = this.f58077d;
        return (((((iHashCode2 * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 961) + (this.f58079f ? 1 : 0)) * 31) + this.f58080g.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final long m56701i() {
        long j10 = this.f58080g.f59119b;
        return 0L;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m56702j(int i10) {
        boolean z10 = this.f58080g.m57438a(i10).f42438j;
        return false;
    }
}
