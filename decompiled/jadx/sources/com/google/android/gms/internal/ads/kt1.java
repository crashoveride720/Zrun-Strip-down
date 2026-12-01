package com.google.android.gms.internal.ads;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes4.dex */
public final class kt1 implements GestureDetector.OnGestureListener {

    /* JADX INFO: renamed from: a */
    public final as1 f51603a;

    /* JADX INFO: renamed from: b */
    public final bt1 f51604b;

    public kt1(as1 as1Var, bt1 bt1Var) {
        this.f51603a = as1Var;
        this.f51604b = bt1Var;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    @Override // android.view.GestureDetector.OnGestureListener
    public final synchronized boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        int y10;
        try {
            as1 as1Var = this.f51603a;
            if (as1Var != null) {
                int i10 = -1;
                if (Math.abs(f10) > Math.abs(f11)) {
                    if (f10 > LlmConfig.TEMPERATURE_MIN) {
                        y10 = (int) (((motionEvent2.getX() - motionEvent.getX()) / f10) * 1000.0f);
                        i10 = 1;
                    } else if (f10 < LlmConfig.TEMPERATURE_MIN) {
                        y10 = (int) (((motionEvent2.getX() - motionEvent.getX()) / f10) * 1000.0f);
                        i10 = 2;
                    } else {
                        y10 = 0;
                    }
                } else if (f11 > LlmConfig.TEMPERATURE_MIN) {
                    y10 = (int) (((motionEvent2.getY() - motionEvent.getY()) / f11) * 1000.0f);
                    i10 = 8;
                } else if (f11 < LlmConfig.TEMPERATURE_MIN) {
                    y10 = (int) (((motionEvent2.getY() - motionEvent.getY()) / f11) * 1000.0f);
                    i10 = 4;
                } else {
                    y10 = 0;
                }
                if (i10 == as1Var.m46548q()) {
                    as1Var.m46546o(this.f51604b.m47352b6(), y10);
                    return false;
                }
            }
            return false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final synchronized boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }
}
