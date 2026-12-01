package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.MotionEvent;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class j50 {

    /* JADX INFO: renamed from: a */
    public MotionEvent f50633a = MotionEvent.obtain(0, 0, 1, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0);

    /* JADX INFO: renamed from: b */
    public MotionEvent f50634b = MotionEvent.obtain(0, 0, 0, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0);

    /* JADX INFO: renamed from: c */
    public final ScheduledExecutorService f50635c;

    public j50(Context context, ScheduledExecutorService scheduledExecutorService, m50 m50Var, hb3 hb3Var) {
        this.f50635c = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: a */
    public final void m51104a(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 && motionEvent.getEventTime() > this.f50633a.getEventTime()) {
            this.f50633a = MotionEvent.obtain(motionEvent);
        } else {
            if (motionEvent.getAction() != 0 || motionEvent.getEventTime() <= this.f50634b.getEventTime()) {
                return;
            }
            this.f50634b = MotionEvent.obtain(motionEvent);
        }
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n m51105b() {
        return (ze4) jf4.m51326i(ze4.m58686C(jf4.m51318a(null)), ((Long) d60.f45749c.m53280e()).longValue(), TimeUnit.MILLISECONDS, this.f50635c);
    }
}
