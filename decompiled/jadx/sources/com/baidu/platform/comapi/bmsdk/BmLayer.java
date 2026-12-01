package com.baidu.platform.comapi.bmsdk;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.platform.comapi.bmsdk.p173ui.BmBaseUI;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class BmLayer extends BmObject {

    /* JADX INFO: renamed from: a */
    private ArrayList<BmDrawItem> f36591a;

    /* JADX INFO: renamed from: b */
    private InterfaceC7592c f36592b;

    /* JADX INFO: renamed from: c */
    private long f36593c;

    /* JADX INFO: renamed from: d */
    private final Object f36594d;

    public BmLayer(boolean z10) {
        super(1, nativeCreate());
        this.f36591a = new ArrayList<>();
        this.f36592b = null;
        this.f36593c = 0L;
        this.f36594d = new Object();
        nativeSetCollisionBaseMap(this.nativeInstance, z10);
    }

    private static native boolean nativeAddDrawItem(long j10, long j11);

    private static native boolean nativeAddDrawItemAbove(long j10, long j11, long j12);

    private static native boolean nativeAddDrawItemBelow(long j10, long j11, long j12);

    private static native boolean nativeAddDrawItemByZIndex(long j10, long j11, int i10);

    private static native boolean nativeClearDrawItems(long j10);

    private static native boolean nativeCommitUpdate(long j10);

    private static native long nativeCreate();

    private static native Bundle nativeGetDrawItemRect(long j10, int i10, int i11, int i12, int i13);

    private static native long nativeGetLayerId(long j10);

    private static native boolean nativeHandleClick(long j10, int i10, int i11, int i12, long[] jArr);

    private static native boolean nativeRemoveDrawItem(long j10, long j11);

    private static native boolean nativeSDKHandleClick(long j10, int i10, int i11, int i12, long[] jArr, Bundle bundle);

    private static native boolean nativeSetClickable(long j10, boolean z10);

    private static native boolean nativeSetCollideByArea(long j10, boolean z10);

    private static native boolean nativeSetCollisionBaseMap(long j10, boolean z10);

    private static native boolean nativeSetShowLevel(long j10, int i10, int i11);

    private static native boolean nativeSetVisibility(long j10, int i10);

    private static native boolean nativeUpdateDrawItemZIndex(long j10, long j11, int i10);

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX INFO: renamed from: a */
    public boolean m40479a(int i10, int i11, int i12, boolean z10, boolean z11) {
        BmBaseUI bmBaseUIM40364b;
        long[] jArr = {0, 0, -1};
        Bundle bundle = new Bundle();
        boolean zNativeSDKHandleClick = nativeSDKHandleClick(this.nativeInstance, i10, i11, i12, jArr, bundle);
        if (zNativeSDKHandleClick && this.f36592b != null) {
            long j10 = jArr[0];
            if (j10 != 0) {
                synchronized (this.f36594d) {
                    for (int i13 = 0; i13 < this.f36591a.size(); i13++) {
                        try {
                            BmDrawItem bmDrawItem = this.f36591a.get(i13);
                            if (bmDrawItem.nativeInstance == j10) {
                                long j11 = jArr[1];
                                if (j11 == 0) {
                                    bmBaseUIM40364b = null;
                                } else if (bmDrawItem instanceof BmBaseMarker) {
                                    bmBaseUIM40364b = ((BmBaseMarker) bmDrawItem).m40402b(j11);
                                } else if (bmDrawItem instanceof Bm3DModel) {
                                    bmBaseUIM40364b = ((Bm3DModel) bmDrawItem).m40364b(j11);
                                } else {
                                    bmBaseUIM40364b = null;
                                }
                                if (bundle.containsKey("hole_index")) {
                                    bmDrawItem.m40442a(bundle.getInt("hole_index"));
                                }
                                if (bundle.containsKey("multipoint_index")) {
                                    ((BmMultiPoint) bmDrawItem).m40497e(bundle.getInt("multipoint_index"));
                                }
                                if (!z10) {
                                    InterfaceC7592c interfaceC7592c = this.f36592b;
                                    if (bmBaseUIM40364b == null) {
                                        interfaceC7592c.mo16733a(bmDrawItem);
                                        break;
                                    }
                                    interfaceC7592c.mo16734a(bmDrawItem, bmBaseUIM40364b);
                                    break;
                                }
                                if (!z11) {
                                    break;
                                }
                                InterfaceC7592c interfaceC7592c2 = this.f36592b;
                                if (bmBaseUIM40364b == null) {
                                    interfaceC7592c2.mo16733a(bmDrawItem);
                                    break;
                                }
                                interfaceC7592c2.mo16734a(bmDrawItem, bmBaseUIM40364b);
                                break;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                return zNativeSDKHandleClick;
            }
        }
        return zNativeSDKHandleClick;
    }

    /* JADX INFO: renamed from: b */
    public boolean m40484b() {
        return nativeCommitUpdate(this.nativeInstance);
    }

    /* JADX INFO: renamed from: c */
    public long m40485c() {
        if (this.f36593c == 0) {
            this.f36593c = nativeGetLayerId(this.nativeInstance);
        }
        return this.f36593c;
    }

    public BmLayer() {
        super(1, nativeCreate());
        this.f36591a = new ArrayList<>();
        this.f36592b = null;
        this.f36593c = 0L;
        this.f36594d = new Object();
    }

    /* JADX INFO: renamed from: a */
    public boolean m40483a(String str, BmDrawItem bmDrawItem) {
        long j10;
        synchronized (this.f36594d) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    int size = this.f36591a.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= size) {
                            j10 = 0;
                            break;
                        }
                        if (str.equals(this.f36591a.get(i10).getName())) {
                            long nativeInstance = this.f36591a.get(i10).getNativeInstance();
                            this.f36591a.add(i10 + 1, bmDrawItem);
                            j10 = nativeInstance;
                            break;
                        }
                        i10++;
                    }
                } else {
                    j10 = 0;
                    break;
                }
                if (j10 == 0) {
                    this.f36591a.add(bmDrawItem);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return nativeAddDrawItemAbove(this.nativeInstance, j10, bmDrawItem.getNativeInstance());
    }

    /* JADX INFO: renamed from: a */
    public boolean m40480a(BmDrawItem bmDrawItem) {
        synchronized (this.f36594d) {
            this.f36591a.remove(bmDrawItem);
        }
        return nativeRemoveDrawItem(this.nativeInstance, bmDrawItem.getNativeInstance());
    }

    /* JADX INFO: renamed from: a */
    public boolean m40478a() {
        synchronized (this.f36594d) {
            this.f36591a.clear();
        }
        return nativeClearDrawItems(this.nativeInstance);
    }

    /* JADX INFO: renamed from: a */
    public BmDrawItem m40476a(String str) {
        synchronized (this.f36594d) {
            try {
                for (BmDrawItem bmDrawItem : this.f36591a) {
                    if (!str.isEmpty() && bmDrawItem.getName().equals(str)) {
                        return bmDrawItem;
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m40482a(BmDrawItem bmDrawItem, short s10) {
        return nativeUpdateDrawItemZIndex(this.nativeInstance, bmDrawItem.getNativeInstance(), s10);
    }

    /* JADX INFO: renamed from: a */
    public BmDrawItem m40475a(int i10, int i11, int i12) {
        long[] jArr = {0, 0, -1};
        if (!nativeSDKHandleClick(this.nativeInstance, i10, i11, i12, jArr, new Bundle()) || this.f36592b == null) {
            return null;
        }
        long j10 = jArr[0];
        if (j10 == 0) {
            return null;
        }
        synchronized (this.f36594d) {
            for (int i13 = 0; i13 < this.f36591a.size(); i13++) {
                try {
                    BmDrawItem bmDrawItem = this.f36591a.get(i13);
                    if (bmDrawItem.nativeInstance == j10) {
                        return bmDrawItem;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m40481a(BmDrawItem bmDrawItem, int i10) {
        synchronized (this.f36594d) {
            this.f36591a.add(bmDrawItem);
        }
        return nativeAddDrawItemByZIndex(this.nativeInstance, bmDrawItem.getNativeInstance(), i10);
    }

    /* JADX INFO: renamed from: a */
    public void m40477a(InterfaceC7592c interfaceC7592c) {
        this.f36592b = interfaceC7592c;
    }
}
