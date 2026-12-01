package com.baidu.tts.client.model;

import android.content.Context;
import com.baidu.tts.C8020f5;
import com.baidu.tts.C8034h5;
import com.baidu.tts.C8034h5.a;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes3.dex */
public class Statistics {
    public static boolean isStatistics = true;

    /* JADX INFO: renamed from: a */
    public C8020f5 f38634a;

    public Statistics(Context context) {
        this.f38634a = new C8020f5(context);
    }

    public static void setEnable(boolean z10) {
        isStatistics = z10;
    }

    public int start() {
        int iIntValue;
        C8020f5 c8020f5 = this.f38634a;
        C8034h5 c8034h5 = c8020f5.f38823a;
        c8034h5.getClass();
        FutureTask<Integer> futureTask = new FutureTask<>(c8034h5.new a());
        c8034h5.f38866c = futureTask;
        c8034h5.f38869f.submit(futureTask);
        FutureTask<Integer> futureTask2 = c8034h5.f38866c;
        c8020f5.f38824b = futureTask2;
        try {
            iIntValue = futureTask2.get().intValue();
        } catch (InterruptedException e10) {
            e10.printStackTrace();
            iIntValue = -1;
        } catch (ExecutionException e11) {
            e11.printStackTrace();
            iIntValue = -1;
        }
        LoggerProxy.m42870d("StatisticsClient", "Statistics uploade result=" + iIntValue);
        return 0;
    }

    public int stop() {
        C8020f5 c8020f5 = this.f38634a;
        if (c8020f5.f38824b == null) {
            return 0;
        }
        c8020f5.f38823a.f38866c.cancel(true);
        return 0;
    }
}
