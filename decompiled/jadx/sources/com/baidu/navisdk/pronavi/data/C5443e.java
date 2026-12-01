package com.baidu.navisdk.pronavi.data;

import com.baidu.navisdk.model.datastruct.destrec.C4886b;
import com.baidu.navisdk.model.datastruct.destrec.C4887c;
import com.baidu.navisdk.model.datastruct.destrec.C4889e;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C5443e {

    /* JADX INFO: renamed from: a */
    private C4886b f26519a;

    /* JADX INFO: renamed from: b */
    private ArrayList<C4887c> f26520b;

    /* JADX INFO: renamed from: c */
    private String f26521c;

    /* JADX INFO: renamed from: d */
    private boolean f26522d;

    /* JADX INFO: renamed from: e */
    private boolean f26523e;

    /* JADX INFO: renamed from: f */
    private boolean f26524f;

    public C5443e() {
        new ArrayList();
        this.f26520b = new ArrayList<>();
    }

    /* JADX INFO: renamed from: a */
    public final void m26274a(ArrayList<C4887c> arrayList) {
        arrayList.getClass();
        this.f26520b = arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final void m26277b(ArrayList<C4889e> arrayList) {
        arrayList.getClass();
    }

    /* JADX INFO: renamed from: c */
    public final C4886b m26279c() {
        return this.f26519a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m26281d() {
        return this.f26522d;
    }

    public String toString() {
        return "RGParkingTipShowData(destParkingInfoData=" + this.f26519a + ",isEnable=" + this.f26522d + ", isEqualsEndNode=" + this.f26523e + ", isStrongRec=" + this.f26524f + ", broadcastContent=" + this.f26521c + ')';
    }

    /* JADX INFO: renamed from: c */
    public final void m26280c(boolean z10) {
        this.f26524f = z10;
    }

    /* JADX INFO: renamed from: b */
    public final String m26276b() {
        return this.f26521c;
    }

    /* JADX INFO: renamed from: b */
    public final void m26278b(boolean z10) {
        this.f26523e = z10;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList<C4887c> m26271a() {
        return this.f26520b;
    }

    /* JADX INFO: renamed from: a */
    public final void m26272a(C4886b c4886b) {
        this.f26519a = c4886b;
    }

    /* JADX INFO: renamed from: a */
    public final void m26273a(String str) {
        this.f26521c = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m26275a(boolean z10) {
        this.f26522d = z10;
    }
}
