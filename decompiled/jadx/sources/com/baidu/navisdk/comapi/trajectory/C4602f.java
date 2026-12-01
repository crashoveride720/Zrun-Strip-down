package com.baidu.navisdk.comapi.trajectory;

import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.skyeye.C6433a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.trajectory.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4602f {

    /* JADX INFO: renamed from: c */
    private long f21991c;

    /* JADX INFO: renamed from: d */
    private long f21992d;

    /* JADX INFO: renamed from: e */
    private long f21993e;

    /* JADX INFO: renamed from: f */
    private long f21994f;

    /* JADX INFO: renamed from: g */
    private long f21995g;

    /* JADX INFO: renamed from: h */
    private long f21996h;

    /* JADX INFO: renamed from: i */
    private long f21997i;

    /* JADX INFO: renamed from: j */
    private long f21998j;

    /* JADX INFO: renamed from: k */
    private long f21999k;

    /* JADX INFO: renamed from: l */
    private long f22000l;

    /* JADX INFO: renamed from: m */
    private long f22001m;

    /* JADX INFO: renamed from: n */
    private long f22002n;

    /* JADX INFO: renamed from: o */
    private long f22003o;

    /* JADX INFO: renamed from: p */
    private long f22004p;

    /* JADX INFO: renamed from: q */
    private long f22005q;

    /* JADX INFO: renamed from: r */
    private long f22006r;

    /* JADX INFO: renamed from: s */
    private int f22007s;

    /* JADX INFO: renamed from: t */
    private boolean f22008t;

    /* JADX INFO: renamed from: a */
    private final String f21989a = "BNTrajectoryMonitor";

    /* JADX INFO: renamed from: b */
    private final long f21990b = 1800000;

    /* JADX INFO: renamed from: u */
    private final int f22009u = 10;

    public C4602f(int i10) {
        m20653c();
        this.f22007s = i10;
    }

    /* JADX INFO: renamed from: b */
    private final String m20652b() {
        StringBuffer stringBuffer = new StringBuffer(this.f21989a);
        stringBuffer.append(SystemInfoUtil.COMMA);
        stringBuffer.append(this.f21991c / 1000);
        stringBuffer.append(SystemInfoUtil.COMMA);
        stringBuffer.append(this.f21992d / 1000);
        stringBuffer.append(SystemInfoUtil.COMMA);
        stringBuffer.append(this.f21994f);
        stringBuffer.append(SystemInfoUtil.COMMA);
        stringBuffer.append(this.f21993e);
        stringBuffer.append(SystemInfoUtil.COMMA);
        stringBuffer.append(this.f22005q / 1000);
        stringBuffer.append(SystemInfoUtil.COMMA);
        stringBuffer.append(this.f21997i);
        stringBuffer.append(SystemInfoUtil.COMMA);
        stringBuffer.append(this.f21996h);
        stringBuffer.append(SystemInfoUtil.COMMA);
        stringBuffer.append(this.f21998j);
        stringBuffer.append(SystemInfoUtil.COMMA);
        stringBuffer.append(this.f21999k / 1000);
        stringBuffer.append(SystemInfoUtil.COMMA);
        stringBuffer.append(this.f22000l / 1000);
        stringBuffer.append(SystemInfoUtil.COMMA);
        stringBuffer.append(this.f22006r);
        stringBuffer.append(SystemInfoUtil.COMMA);
        stringBuffer.append(this.f21995g);
        stringBuffer.append(SystemInfoUtil.COMMA);
        stringBuffer.append(this.f22007s);
        stringBuffer.append(SystemInfoUtil.COMMA);
        stringBuffer.append(this.f22001m / 1000);
        stringBuffer.append(SystemInfoUtil.COMMA);
        stringBuffer.append(this.f22002n / 1000);
        stringBuffer.append(SystemInfoUtil.COMMA);
        stringBuffer.append(this.f22003o / 1000);
        stringBuffer.append(SystemInfoUtil.COMMA);
        stringBuffer.append(this.f22004p / 1000);
        stringBuffer.append(SystemInfoUtil.COMMA);
        stringBuffer.append(this.f22009u);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: c */
    private final void m20653c() {
        this.f21991c = Long.MIN_VALUE;
        this.f21992d = Long.MAX_VALUE;
        this.f21995g = 0L;
        this.f21996h = -1L;
        this.f21998j = -1L;
        this.f22005q = 1577808000000L;
        this.f22001m = -1L;
        this.f22002n = -1L;
        this.f22003o = Long.MIN_VALUE;
        this.f22004p = Long.MAX_VALUE;
        this.f21999k = -1L;
        this.f22000l = -1L;
        this.f21997i = -1L;
        this.f21993e = -1L;
        this.f21994f = -1L;
        this.f22006r = 0L;
        this.f22007s = -1;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m20655a(C4906l c4906l) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f22003o = Math.max(this.f22003o, jCurrentTimeMillis);
        this.f22004p = Math.min(this.f22004p, jCurrentTimeMillis);
        if (this.f22001m < 0) {
            this.f22001m = jCurrentTimeMillis;
        }
        if (this.f21999k < 0) {
            this.f21999k = c4906l.f23367j;
        }
        long j10 = c4906l.f23367j;
        this.f22000l = j10;
        this.f22002n = jCurrentTimeMillis;
        int iM20651a = m20651a(j10, jCurrentTimeMillis);
        if (c4906l.f23368k == 1) {
            if (iM20651a < 0) {
                EnumC7268i enumC7268i = EnumC7268i.GPS;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(this.f21989a, "check,invalid_time:locData.time:" + c4906l.f23367j + ",checkRet:" + iM20651a);
                }
                if (this.f21996h < 0) {
                    this.f21996h = this.f22006r;
                }
                if (this.f21997i < 0) {
                    this.f21997i = c4906l.f23367j;
                }
                this.f21998j = this.f22006r;
                this.f21995g++;
            }
            long j11 = c4906l.f23367j;
            if (j11 > this.f21991c) {
                this.f21991c = j11;
                this.f21994f = this.f22006r;
            }
            if (j11 < this.f21992d) {
                this.f21992d = j11;
                this.f21993e = this.f22006r;
            }
            long j12 = this.f22006r + 1;
            this.f22006r = j12;
            if (!this.f22008t && j12 <= this.f22009u) {
                this.f22008t = iM20651a != 0;
            }
        }
        return iM20651a == 0;
    }

    public String toString() {
        return "BNTrajectoryMonitor{maxGpsTimeStamp=" + this.f21991c + ", minGpsTimeStamp=" + this.f21992d + ", minGpsTimeStampIndex=" + this.f21993e + ", maxGpsTimeStampIndex=" + this.f21994f + ", invalidGpsTimeStampCount=" + this.f21995g + ", firstInvalidGpsTimeStampIndex=" + this.f21996h + ", firstInvalidGpsTimeStamp=" + this.f21997i + ", lastInvalidGpsTimeStampIndex=" + this.f21998j + ", firstGpsTimeStamp=" + this.f21999k + ", lastGpsTimeStamp=" + this.f22000l + ", firstSystemCurrentTimeMillis=" + this.f22001m + ", lastSystemCurrentTimeMillis=" + this.f22002n + ", maxSystemCurrentTimeMillis=" + this.f22003o + ", minSystemCurrentTimeMillis=" + this.f22004p + ", baseTimeStamp=" + this.f22005q + ", gpsCount=" + this.f22006r + ", fromType=" + this.f22007s + '}';
    }

    /* JADX INFO: renamed from: a */
    private final int m20651a(long j10, long j11) {
        if (j10 <= 0) {
            return -1;
        }
        if (j10 < j11 - this.f21990b) {
            return -2;
        }
        return j10 < this.f22005q ? -3 : 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m20654a() {
        String strM20652b = m20652b();
        EnumC7268i enumC7268i = EnumC7268i.GPS;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a(this.f21989a, "report，needReport:" + this.f22008t + " ,data is:" + strM20652b);
        }
        if (this.f22008t) {
            C6433a.m31364m().m31369a(4096, 2, "结束轨迹记录上传");
        }
    }
}
