package com.google.android.gms.internal.ads;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes4.dex */
public final class at3 {

    /* JADX INFO: renamed from: a */
    public long f43006a;

    /* JADX INFO: renamed from: b */
    public long f43007b;

    /* JADX INFO: renamed from: c */
    public long f43008c;

    /* JADX INFO: renamed from: d */
    public long f43009d;

    /* JADX INFO: renamed from: e */
    public double f43010e;

    /* JADX INFO: renamed from: f */
    public double f43011f;

    /* JADX INFO: renamed from: g */
    public double f43012g;

    /* JADX INFO: renamed from: h */
    public float f43013h;

    /* JADX INFO: renamed from: i */
    public float f43014i;

    /* JADX INFO: renamed from: j */
    public float f43015j;

    /* JADX INFO: renamed from: k */
    public float f43016k;

    /* JADX INFO: renamed from: b */
    public static double m46574b(MotionEvent motionEvent, double d10, double d11, double d12) {
        return d12 + Math.hypot(((double) motionEvent.getRawX()) - d10, ((double) motionEvent.getRawY()) - d11);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m46575a(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f43006a++;
            this.f43012g = 0.0d;
            this.f43010e = motionEvent.getRawX();
            this.f43011f = motionEvent.getRawY();
            this.f43013h = motionEvent.getX();
            this.f43014i = motionEvent.getY();
            this.f43015j = motionEvent.getRawX();
            this.f43016k = motionEvent.getRawY();
            return;
        }
        if (action == 1) {
            this.f43008c++;
            this.f43012g = m46574b(motionEvent, this.f43010e, this.f43011f, this.f43012g);
            this.f43010e = motionEvent.getRawX();
            this.f43011f = motionEvent.getRawY();
            return;
        }
        if (action != 2) {
            if (action != 3) {
                return;
            }
            this.f43009d++;
        } else {
            this.f43007b += (long) (motionEvent.getHistorySize() + 1);
            this.f43012g = m46574b(motionEvent, this.f43010e, this.f43011f, this.f43012g);
            this.f43010e = motionEvent.getRawX();
            this.f43011f = motionEvent.getRawY();
        }
    }
}
