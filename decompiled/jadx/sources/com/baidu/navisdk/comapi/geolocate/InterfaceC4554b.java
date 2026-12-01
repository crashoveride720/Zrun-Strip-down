package com.baidu.navisdk.comapi.geolocate;

import com.baidu.navisdk.model.datastruct.C4906l;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.geolocate.b */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC4554b {
    void onGpsStatusChange(boolean z10, boolean z11);

    void onLocationChange(C4906l c4906l);

    void onWGS84LocationChange(C4906l c4906l, C4906l c4906l2);
}
