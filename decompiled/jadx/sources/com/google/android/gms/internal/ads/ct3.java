package com.google.android.gms.internal.ads;

import android.view.InputEvent;
import android.view.MotionEvent;
import java.util.ArrayDeque;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class ct3 {

    /* JADX INFO: renamed from: b */
    public InputEvent f45526b;

    /* JADX INFO: renamed from: c */
    public MotionEvent f45527c;

    /* JADX INFO: renamed from: a */
    public final ArrayDeque f45525a = new ArrayDeque();

    /* JADX INFO: renamed from: d */
    public at3 f45528d = new at3();

    /* JADX INFO: renamed from: a */
    public final synchronized void m47933a(InputEvent inputEvent) {
        try {
            this.f45526b = inputEvent;
            if (inputEvent instanceof MotionEvent) {
                MotionEvent motionEvent = (MotionEvent) inputEvent;
                if (motionEvent.getAction() == 1) {
                    this.f45527c = MotionEvent.obtain(motionEvent);
                }
                this.f45528d.m46575a(motionEvent);
                ArrayDeque arrayDeque = this.f45525a;
                if (arrayDeque.size() >= 6) {
                    arrayDeque.remove();
                }
                arrayDeque.add(new bt3(motionEvent));
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m47934b(Map map) {
        try {
            InputEvent inputEvent = this.f45526b;
            if (inputEvent != null) {
                map.put("evt", inputEvent);
            }
            MotionEvent motionEvent = this.f45527c;
            if (motionEvent != null) {
                map.put("nv", motionEvent);
            }
            map.put("oe", this.f45528d);
            ArrayDeque arrayDeque = this.f45525a;
            map.put("ro", arrayDeque.toArray(new bt3[arrayDeque.size()]));
            this.f45528d = new at3();
            arrayDeque.clear();
            MotionEvent motionEvent2 = this.f45527c;
            if (motionEvent2 != null) {
                motionEvent2.recycle();
                this.f45527c = null;
            }
            this.f45526b = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
