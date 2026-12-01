package com.baidu.p055ar;

import android.content.Context;
import android.view.OrientationEventListener;

/* JADX INFO: renamed from: com.baidu.ar.ac */
/* JADX INFO: loaded from: classes.dex */
public class C2926ac extends OrientationEventListener {

    /* JADX INFO: renamed from: fE */
    private a f13940fE;

    /* JADX INFO: renamed from: fF */
    private a f13941fF;

    /* JADX INFO: renamed from: fG */
    private boolean f13942fG;

    /* JADX INFO: renamed from: fH */
    private int f13943fH;

    /* JADX INFO: renamed from: fI */
    private int f13944fI;

    /* JADX INFO: renamed from: com.baidu.ar.ac$a */
    public enum a {
        SCREEN_ORIENTATION_PORTRAIT,
        SCREEN_ORIENTATION_LANDSCAPE,
        SCREEN_ORIENTATION_REVERSE_PORTRAIT,
        SCREEN_ORIENTATION_REVERSE_LANDSCAPE,
        SCREEN_ORIENTATION_NOT_DEFINED
    }

    public C2926ac(Context context) {
        super(context);
        this.f13942fG = false;
        this.f13944fI = 0;
    }

    /* JADX INFO: renamed from: aJ */
    private int m12861aJ() {
        a aVar = this.f13940fE;
        if (aVar == a.SCREEN_ORIENTATION_LANDSCAPE) {
            return 90;
        }
        if (aVar == a.SCREEN_ORIENTATION_REVERSE_LANDSCAPE) {
            return -90;
        }
        return aVar == a.SCREEN_ORIENTATION_REVERSE_PORTRAIT ? 180 : 0;
    }

    public void calibrationTouchAngle() {
        this.f13943fH = m12861aJ();
    }

    /* JADX INFO: renamed from: e */
    public void m12862e(int i10) {
        this.f13944fI = i10;
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i10) {
        a aVar;
        if (i10 < 0) {
            this.f13941fF = a.SCREEN_ORIENTATION_NOT_DEFINED;
            return;
        }
        int i11 = this.f13944fI;
        if (i11 != 1) {
            if (i11 == 0) {
                if (i10 <= 45 || i10 > 315) {
                    this.f13941fF = a.SCREEN_ORIENTATION_PORTRAIT;
                    return;
                }
                if (i10 > 45 && i10 <= 135) {
                    this.f13941fF = a.SCREEN_ORIENTATION_REVERSE_LANDSCAPE;
                    return;
                }
                if (i10 > 135 && i10 <= 225) {
                    this.f13941fF = a.SCREEN_ORIENTATION_REVERSE_PORTRAIT;
                    return;
                } else {
                    if (i10 <= 225 || i10 > 315) {
                        return;
                    }
                    this.f13941fF = a.SCREEN_ORIENTATION_LANDSCAPE;
                    return;
                }
            }
            return;
        }
        int i12 = ((i10 + 360) + this.f13943fH) % 360;
        if (i12 <= 45 || i12 > 315) {
            aVar = a.SCREEN_ORIENTATION_PORTRAIT;
        } else if (i12 > 45 && i12 <= 135) {
            aVar = a.SCREEN_ORIENTATION_REVERSE_LANDSCAPE;
        } else {
            if (i12 <= 135 || i12 > 225) {
                if (i12 > 225 && i12 <= 315) {
                    aVar = a.SCREEN_ORIENTATION_LANDSCAPE;
                }
                if (this.f13942fG && i11 == 1) {
                    this.f13942fG = true;
                    this.f13940fE = this.f13941fF;
                    calibrationTouchAngle();
                    return;
                }
            }
            aVar = a.SCREEN_ORIENTATION_REVERSE_PORTRAIT;
        }
        this.f13941fF = aVar;
        if (this.f13942fG) {
        }
    }

    public void release() {
        try {
            disable();
        } catch (RuntimeException e10) {
            e10.printStackTrace();
        }
        this.f13944fI = 0;
    }

    public void start() {
        try {
            enable();
        } catch (RuntimeException e10) {
            e10.printStackTrace();
        }
    }
}
