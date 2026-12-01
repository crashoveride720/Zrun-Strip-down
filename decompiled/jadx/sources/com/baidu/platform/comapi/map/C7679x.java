package com.baidu.platform.comapi.map;

import android.view.GestureDetector;
import android.view.MotionEvent;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.baidu.platform.comapi.map.x */
/* JADX INFO: loaded from: classes3.dex */
public class C7679x extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: a */
    private MapController f37208a;

    /* JADX INFO: renamed from: b */
    private OnLongPressListener f37209b;

    /* JADX INFO: renamed from: c */
    private volatile Set<GestureDetector.SimpleOnGestureListener> f37210c = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: d */
    private Object f37211d = new Object();

    /* JADX INFO: renamed from: a */
    public void m40926a(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
        synchronized (this.f37211d) {
            this.f37210c.add(simpleOnGestureListener);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m40929b(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
        synchronized (this.f37211d) {
            this.f37210c.remove(simpleOnGestureListener);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        synchronized (this.f37211d) {
            try {
                Set<GestureDetector.SimpleOnGestureListener> set = this.f37210c;
                if (set != null) {
                    Iterator<GestureDetector.SimpleOnGestureListener> it = set.iterator();
                    while (it.hasNext()) {
                        it.next().onDoubleTap(motionEvent);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        MapController mapController = this.f37208a;
        if (mapController == null) {
            return true;
        }
        mapController.handleDoubleDownClick(motionEvent);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        MapController mapController;
        synchronized (this.f37211d) {
            try {
                Set<GestureDetector.SimpleOnGestureListener> set = this.f37210c;
                if (set != null) {
                    Iterator<GestureDetector.SimpleOnGestureListener> it = set.iterator();
                    while (it.hasNext()) {
                        it.next().onDoubleTapEvent(motionEvent);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (motionEvent.getAction() == 1 && (mapController = this.f37208a) != null) {
            mapController.handleDoubleTouch(motionEvent);
        }
        return super.onDoubleTapEvent(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        synchronized (this.f37211d) {
            try {
                Set<GestureDetector.SimpleOnGestureListener> set = this.f37210c;
                if (set != null) {
                    Iterator<GestureDetector.SimpleOnGestureListener> it = set.iterator();
                    while (it.hasNext()) {
                        it.next().onDown(motionEvent);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return super.onDown(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        synchronized (this.f37211d) {
            try {
                Set<GestureDetector.SimpleOnGestureListener> set = this.f37210c;
                if (set != null) {
                    Iterator<GestureDetector.SimpleOnGestureListener> it = set.iterator();
                    while (it.hasNext()) {
                        it.next().onFling(motionEvent, motionEvent2, f10, f11);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        MapController mapController = this.f37208a;
        if (mapController == null) {
            return false;
        }
        if (mapController.getMapControlMode() == MapController.MapControlMode.STREET) {
            this.f37208a.handleTouchUp(motionEvent2);
        }
        return this.f37208a.handleFling(motionEvent, motionEvent2, f10, f11);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        OnLongPressListener onLongPressListener;
        synchronized (this.f37211d) {
            try {
                Set<GestureDetector.SimpleOnGestureListener> set = this.f37210c;
                if (set != null) {
                    for (GestureDetector.SimpleOnGestureListener simpleOnGestureListener : set) {
                        if (simpleOnGestureListener != null) {
                            simpleOnGestureListener.onLongPress(motionEvent);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        MapController mapController = this.f37208a;
        if (mapController == null || mapController.isEnableDMoveZoom() || this.f37208a.isNaviMode() || (onLongPressListener = this.f37209b) == null) {
            return;
        }
        onLongPressListener.onLongPress(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        synchronized (this.f37211d) {
            try {
                Set<GestureDetector.SimpleOnGestureListener> set = this.f37210c;
                if (set != null) {
                    Iterator<GestureDetector.SimpleOnGestureListener> it = set.iterator();
                    while (it.hasNext()) {
                        it.next().onScroll(motionEvent, motionEvent2, f10, f11);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return super.onScroll(motionEvent, motionEvent2, f10, f11);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
        synchronized (this.f37211d) {
            try {
                Set<GestureDetector.SimpleOnGestureListener> set = this.f37210c;
                if (set != null) {
                    for (GestureDetector.SimpleOnGestureListener simpleOnGestureListener : set) {
                        if (simpleOnGestureListener != null) {
                            simpleOnGestureListener.onShowPress(motionEvent);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        super.onShowPress(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        synchronized (this.f37211d) {
            try {
                Set<GestureDetector.SimpleOnGestureListener> set = this.f37210c;
                if (set != null) {
                    for (GestureDetector.SimpleOnGestureListener simpleOnGestureListener : set) {
                        if (simpleOnGestureListener != null) {
                            simpleOnGestureListener.onSingleTapConfirmed(motionEvent);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        MapController mapController = this.f37208a;
        return mapController != null && mapController.handleTouchSingleClick(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        synchronized (this.f37211d) {
            try {
                Set<GestureDetector.SimpleOnGestureListener> set = this.f37210c;
                if (set != null) {
                    Iterator<GestureDetector.SimpleOnGestureListener> it = set.iterator();
                    while (it.hasNext()) {
                        it.next().onSingleTapUp(motionEvent);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return super.onSingleTapUp(motionEvent);
    }

    /* JADX INFO: renamed from: a */
    public OnLongPressListener m40925a() {
        return this.f37209b;
    }

    /* JADX INFO: renamed from: a */
    public void m40928a(OnLongPressListener onLongPressListener) {
        this.f37209b = onLongPressListener;
    }

    /* JADX INFO: renamed from: a */
    public void m40927a(MapController mapController) {
        this.f37208a = mapController;
    }
}
