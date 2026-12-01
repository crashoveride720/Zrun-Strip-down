package com.baidu.platform.comapi.bmsdk.style;

import com.baidu.platform.comapi.bmsdk.BmObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BmDrawableResource extends BmObject {

    /* JADX INFO: renamed from: a */
    private static Object f36636a = new Object();

    /* JADX INFO: renamed from: b */
    private static List<WeakReference<BmDrawableResource>> f36637b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private InterfaceC7595a f36638c;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.bmsdk.style.BmDrawableResource$a */
    public interface InterfaceC7595a {
    }

    private BmDrawableResource() {
        super(55, 0L);
        this.f36638c = null;
    }

    private static native boolean nativeSetListener(long j10, boolean z10);

    public BmDrawableResource(int i10, long j10) {
        super(i10, j10);
        this.f36638c = null;
    }
}
