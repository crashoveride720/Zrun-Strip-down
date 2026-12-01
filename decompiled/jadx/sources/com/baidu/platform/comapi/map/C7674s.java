package com.baidu.platform.comapi.map;

import android.content.Context;
import android.view.SurfaceView;
import com.baidu.platform.comapi.util.EglConfigUtils;

/* JADX INFO: renamed from: com.baidu.platform.comapi.map.s */
/* JADX INFO: loaded from: classes3.dex */
public class C7674s {

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.s$a */
    public enum a {
        OPENGL_ES,
        VULKAN,
        AUTO
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceSurfaceHolderCallback2C7673r m40924a(SurfaceView surfaceView, a aVar, boolean z10, Context context) {
        C7660e c7660e = new C7660e(surfaceView);
        c7660e.m40847a(3);
        int i10 = !z10 ? 0 : 4;
        try {
            if (EglConfigUtils.isSupportConfig(8, 8, 8, 8, 24, 8, z10 ? 1 : 0, i10)) {
                c7660e.m40848a(8, 8, 8, 8, 24, 8, z10 ? 1 : 0, i10);
            } else {
                c7660e.m40851a(true);
            }
        } catch (IllegalArgumentException unused) {
            c7660e.m40851a(true);
        }
        c7660e.m40852b(true);
        return c7660e;
    }
}
