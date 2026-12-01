package com.baidu.navisdk.comapi.statistics;

import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.statistics.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4590a {

    /* JADX INFO: renamed from: a */
    private int f21926a;

    /* JADX INFO: renamed from: b */
    private List<String> f21927b;

    /* JADX INFO: renamed from: c */
    private List<String> f21928c;

    /* JADX INFO: renamed from: d */
    private List<String> f21929d;

    /* JADX INFO: renamed from: e */
    private int f21930e;

    /* JADX INFO: renamed from: f */
    private int f21931f;

    /* JADX INFO: renamed from: g */
    private List<String> f21932g;

    public C4590a() {
        m20515h();
    }

    /* JADX INFO: renamed from: e */
    private List<String> m20514e(String str) {
        if (C7283p0.m38228d(str)) {
            return null;
        }
        String[] strArrSplit = str.split(SystemInfoUtil.COMMA);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(strArrSplit));
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    private void m20515h() {
        m20520b(7);
        m20523c(5);
        m20517a(10);
        m20524c("50001,50002,50003,50006,50007");
    }

    /* JADX INFO: renamed from: a */
    public void m20518a(String str) {
        List<String> listM20514e = m20514e(str);
        if (listM20514e == null || listM20514e.isEmpty()) {
            return;
        }
        this.f21928c = listM20514e;
    }

    /* JADX INFO: renamed from: b */
    public void m20521b(String str) {
        List<String> listM20514e = m20514e(str);
        if (listM20514e == null || listM20514e.isEmpty()) {
            return;
        }
        this.f21932g = listM20514e;
    }

    /* JADX INFO: renamed from: c */
    public void m20524c(String str) {
        List<String> listM20514e = m20514e(str);
        if (listM20514e == null || listM20514e.isEmpty()) {
            return;
        }
        this.f21929d = listM20514e;
    }

    /* JADX INFO: renamed from: d */
    public void m20526d(String str) {
        List<String> listM20514e = m20514e(str);
        if (listM20514e == null || listM20514e.isEmpty()) {
            return;
        }
        this.f21927b = listM20514e;
    }

    /* JADX INFO: renamed from: f */
    public List<String> m20528f() {
        return this.f21927b;
    }

    /* JADX INFO: renamed from: g */
    public int m20529g() {
        return this.f21931f;
    }

    public String toString() {
        return "BNStatisticsConfig{mMaxContentSize=" + this.f21926a + ", mRealTimeUploadIds=" + this.f21927b + ", mBatchUploadIds=" + this.f21928c + ", mNaviFinishUploadIds=" + this.f21929d + ", mBatchMaxCount=" + this.f21930e + ", mUserOpMaxContentSize=" + this.f21931f + '}';
    }

    /* JADX INFO: renamed from: a */
    public int m20516a() {
        return this.f21930e;
    }

    /* JADX INFO: renamed from: b */
    public List<String> m20519b() {
        return this.f21928c;
    }

    /* JADX INFO: renamed from: c */
    public List<String> m20522c() {
        return this.f21932g;
    }

    /* JADX INFO: renamed from: d */
    public int m20525d() {
        return this.f21926a;
    }

    /* JADX INFO: renamed from: a */
    public void m20517a(int i10) {
        this.f21930e = i10;
    }

    /* JADX INFO: renamed from: b */
    public void m20520b(int i10) {
        this.f21926a = i10 * 1024;
    }

    /* JADX INFO: renamed from: c */
    public void m20523c(int i10) {
        this.f21931f = i10 * 1024;
    }

    /* JADX INFO: renamed from: e */
    public List<String> m20527e() {
        return this.f21929d;
    }
}
