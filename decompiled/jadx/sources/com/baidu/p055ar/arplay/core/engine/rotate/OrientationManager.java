package com.baidu.p055ar.arplay.core.engine.rotate;

import android.content.Context;
import android.view.OrientationEventListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class OrientationManager extends OrientationEventListener {
    private Orientation mCurrentOrientation;
    private List<OrientationListener> mListeners;
    private static Orientation sGlobalOrientation = Orientation.UNKNOWN;
    private static boolean isScreenOrientationLandscape = false;

    public interface OrientationListener {
        void onRotateOrientation(Orientation orientation);
    }

    public OrientationManager(Context context) {
        super(context);
        this.mCurrentOrientation = Orientation.PORTRAIT;
        this.mListeners = new ArrayList();
    }

    public static Orientation calcOrientation(int i10, Orientation orientation) {
        if (isScreenOrientationLandscape) {
            i10 = (i10 + 90) % 360;
        }
        Orientation orientationCertainOrientation = certainOrientation(i10);
        if (orientationCertainOrientation != null) {
            return orientationCertainOrientation;
        }
        Orientation[] orientationArrProbablyOrientation = probablyOrientation(i10);
        return (orientation == orientationArrProbablyOrientation[0] || orientation == orientationArrProbablyOrientation[1]) ? orientation : nearOrientation(i10);
    }

    private static Orientation certainOrientation(int i10) {
        if ((i10 >= 0 && i10 <= 10) || (i10 >= 350 && i10 <= 359)) {
            return Orientation.PORTRAIT;
        }
        if (i10 >= 80 && i10 <= 100) {
            return Orientation.LANDSCAPE;
        }
        if (i10 >= 170 && i10 <= 190) {
            return Orientation.PORTRAIT_REVERSE;
        }
        if (i10 < 260 || i10 > 280) {
            return null;
        }
        return Orientation.LANDSCAPE_REVERSE;
    }

    public static Orientation getGlobalOrientation() {
        return sGlobalOrientation;
    }

    private static Orientation nearOrientation(int i10) {
        if ((i10 >= 0 && i10 <= 45) || (i10 >= 315 && i10 < 360)) {
            return Orientation.PORTRAIT;
        }
        if (i10 > 45 && i10 < 135) {
            return Orientation.LANDSCAPE;
        }
        if (i10 < 135 || i10 > 225) {
            return (i10 <= 225 || i10 >= 315) ? Orientation.PORTRAIT : Orientation.LANDSCAPE_REVERSE;
        }
        return Orientation.PORTRAIT_REVERSE;
    }

    private static Orientation[] probablyOrientation(int i10) {
        Orientation orientation;
        Orientation orientation2;
        if (i10 <= 0 || i10 >= 90) {
            if (i10 > 90 && i10 < 180) {
                orientation = Orientation.LANDSCAPE;
            } else if (i10 <= 180 || i10 >= 270) {
                orientation = Orientation.LANDSCAPE_REVERSE;
            } else {
                orientation = Orientation.PORTRAIT_REVERSE;
                orientation2 = Orientation.LANDSCAPE_REVERSE;
            }
            orientation2 = Orientation.PORTRAIT;
        } else {
            orientation = Orientation.PORTRAIT;
            orientation2 = Orientation.LANDSCAPE;
        }
        return new Orientation[]{orientation, orientation2};
    }

    public static void setGlobalOrientation(Orientation orientation) {
        sGlobalOrientation = orientation;
    }

    public void addOrientationListener(OrientationListener orientationListener) {
        if (orientationListener == null || this.mListeners.contains(orientationListener)) {
            return;
        }
        this.mListeners.add(orientationListener);
    }

    public void destroy() {
        sGlobalOrientation = Orientation.UNKNOWN;
        this.mListeners.clear();
    }

    @Override // android.view.OrientationEventListener
    public void disable() {
        try {
            super.disable();
        } catch (RuntimeException e10) {
            e10.printStackTrace();
        }
    }

    @Override // android.view.OrientationEventListener
    public void enable() {
        try {
            super.enable();
        } catch (RuntimeException e10) {
            e10.printStackTrace();
        }
    }

    public void notifyOrientationChanged(Orientation orientation) {
        setGlobalOrientation(orientation);
        Iterator<OrientationListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            it.next().onRotateOrientation(orientation);
        }
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i10) {
        Orientation orientationCalcOrientation;
        if (i10 == -1 || (orientationCalcOrientation = calcOrientation(i10, this.mCurrentOrientation)) == null) {
            return;
        }
        if (sGlobalOrientation == Orientation.UNKNOWN) {
            sGlobalOrientation = orientationCalcOrientation;
        }
        if (this.mCurrentOrientation != orientationCalcOrientation) {
            this.mCurrentOrientation = orientationCalcOrientation;
            notifyOrientationChanged(orientationCalcOrientation);
        }
    }

    public void removeOrientationListener(OrientationListener orientationListener) {
        if (orientationListener == null || !this.mListeners.contains(orientationListener)) {
            return;
        }
        this.mListeners.remove(orientationListener);
    }

    public void setScreenOrientationLandscape(boolean z10) {
        isScreenOrientationLandscape = z10;
    }

    public void notifyOrientationChanged() {
        notifyOrientationChanged(this.mCurrentOrientation);
    }
}
