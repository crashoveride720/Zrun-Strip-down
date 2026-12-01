package com.baidu.navisdk.module.carlogo.interfaces;

import com.baidu.navisdk.module.carlogo.datas.C5014c;
import com.baidu.navisdk.module.carlogo.listeners.InterfaceC5018a;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.interfaces.b */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5017b {
    /* JADX INFO: renamed from: a */
    void mo23037a();

    /* JADX INFO: renamed from: a */
    void mo23038a(int i10, int i11);

    /* JADX INFO: renamed from: a */
    void mo23039a(int i10, C5014c c5014c);

    /* JADX INFO: renamed from: a */
    void mo23040a(C5014c c5014c);

    /* JADX INFO: renamed from: a */
    void mo23041a(C5014c c5014c, int i10);

    /* JADX INFO: renamed from: a */
    void mo23042a(ArrayList<C5014c> arrayList, int i10);

    /* JADX INFO: renamed from: a */
    void mo23043a(boolean z10);

    /* JADX INFO: renamed from: b */
    void mo23044b();

    /* JADX INFO: renamed from: b */
    void mo23045b(C5014c c5014c);

    /* JADX INFO: renamed from: b */
    void mo23046b(C5014c c5014c, int i10);

    /* JADX INFO: renamed from: c */
    void mo23047c();

    void onDestroy();

    void setPanelListener(InterfaceC5018a interfaceC5018a);
}
