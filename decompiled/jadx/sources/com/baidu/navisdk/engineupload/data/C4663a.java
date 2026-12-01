package com.baidu.navisdk.engineupload.data;

import android.text.TextUtils;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: renamed from: com.baidu.navisdk.engineupload.data.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4663a {

    /* JADX INFO: renamed from: b */
    private static final Object f22285b = new Object();

    /* JADX INFO: renamed from: a */
    private Queue<String> f22286a = new LinkedList();

    /* JADX INFO: renamed from: com.baidu.navisdk.engineupload.data.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private static final C4663a f22287a = new C4663a();
    }

    /* JADX INFO: renamed from: b */
    public static C4663a m20952b() {
        return a.f22287a;
    }

    /* JADX INFO: renamed from: a */
    public String m20953a() {
        Queue<String> queue;
        synchronized (f22285b) {
            queue = this.f22286a;
            this.f22286a = new LinkedList();
        }
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = true;
        while (!queue.isEmpty()) {
            String strPoll = queue.poll();
            if (!TextUtils.isEmpty(strPoll)) {
                if (z10) {
                    z10 = false;
                } else {
                    sb2.append(SystemInfoUtil.COLON);
                }
                sb2.append(strPoll);
            }
        }
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UserOpEngineUploadData", "getEngineUploadStats --> stats = " + ((Object) sb2));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public void m20954a(String str) {
        synchronized (f22285b) {
            try {
                if (this.f22286a.size() >= 500) {
                    this.f22286a.poll();
                }
                this.f22286a.offer(str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
