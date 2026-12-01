package com.baidu.navisdk.util.worker.lite;

import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.iflytek.sparkchain.utils.constants.ErrorCode;

/* JADX INFO: renamed from: com.baidu.navisdk.util.worker.lite.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7424a {
    /* JADX WARN: Code duplicated, block: B:11:0x001d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    /* JADX INFO: renamed from: a */
    private static C7420e m39129a(int i10) {
        switch (i10) {
            case 10000:
            case 10002:
                return new C7420e(99, 0);
            case 10001:
                return new C7420e(199, 0);
            case 10003:
                return new C7420e(203, 0);
            default:
                switch (i10) {
                    case 20000:
                        return new C7420e(199, 0);
                    case ErrorCode.ERROR_NO_NETWORK /* 20001 */:
                        return new C7420e(99, 0);
                    case ErrorCode.ERROR_NETWORK_TIMEOUT /* 20002 */:
                        return new C7420e(101, 0);
                    default:
                        return new C7420e(i10, 0);
                }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m39136b(AbstractRunnableC7425b abstractRunnableC7425b, int i10) {
        C7418c.m39119a().mo18734b(abstractRunnableC7425b, m39129a(i10));
    }

    /* JADX INFO: renamed from: c */
    public static void m39137c(AbstractRunnableC7425b abstractRunnableC7425b) {
        C7418c.m39119a().mo18732a((AbstractC7421f) abstractRunnableC7425b, m39129a(10000));
    }

    /* JADX INFO: renamed from: b */
    public static void m39135b(AbstractRunnableC7425b abstractRunnableC7425b) {
        m39131a(abstractRunnableC7425b, 10001);
    }

    /* JADX INFO: renamed from: a */
    public static void m39131a(AbstractRunnableC7425b abstractRunnableC7425b, int i10) {
        C7420e c7420eM39129a = m39129a(i10);
        if (i10 == 10000) {
            C7418c.m39119a().mo18732a((AbstractC7421f) abstractRunnableC7425b, c7420eM39129a);
        } else {
            C7418c.m39119a().mo39126c(abstractRunnableC7425b, c7420eM39129a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m39133a(AbstractRunnableC7425b abstractRunnableC7425b, int i10, long j10) {
        C7420e c7420eM39129a = m39129a(i10);
        if (i10 == 10000) {
            C7418c.m39119a().mo39124a(abstractRunnableC7425b, c7420eM39129a, j10);
        } else {
            C7418c.m39119a().mo39125b(abstractRunnableC7425b, c7420eM39129a, j10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m39132a(AbstractRunnableC7425b abstractRunnableC7425b, int i10, int i11) {
        C7418c.m39119a().mo39127c(abstractRunnableC7425b, m39129a(i10), i11);
    }

    /* JADX INFO: renamed from: a */
    public static void m39130a(AbstractRunnableC7425b abstractRunnableC7425b) {
        C7418c.m39119a().mo18733a((AbstractCallableC7422g) abstractRunnableC7425b, false);
    }

    /* JADX INFO: renamed from: a */
    public static void m39134a(AbstractRunnableC7425b abstractRunnableC7425b, long j10) {
        C7418c.m39119a().mo39124a(abstractRunnableC7425b, m39129a(10000), j10);
    }
}
