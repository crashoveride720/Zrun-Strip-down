package com.baidu.navisdk.ugc.eventdetails.model;

import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.eventdetails.model.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6492b {

    /* JADX INFO: renamed from: a */
    public int f30080a;

    /* JADX INFO: renamed from: b */
    public String f30081b;

    /* JADX INFO: renamed from: c */
    public int f30082c;

    /* JADX INFO: renamed from: d */
    public String f30083d;

    /* JADX INFO: renamed from: e */
    public String f30084e;

    /* JADX INFO: renamed from: f */
    public String f30085f;

    /* JADX INFO: renamed from: g */
    public boolean f30086g;

    /* JADX INFO: renamed from: h */
    public String f30087h;

    /* JADX INFO: renamed from: i */
    public String f30088i;

    /* JADX INFO: renamed from: j */
    public String f30089j;

    /* JADX INFO: renamed from: k */
    public String[] f30090k;

    /* JADX INFO: renamed from: l */
    public C6493c.d f30091l;

    /* JADX INFO: renamed from: a */
    public void m31880a() {
        this.f30080a = 0;
        this.f30081b = null;
        this.f30082c = 0;
        this.f30083d = null;
        this.f30084e = null;
        this.f30086g = false;
        this.f30087h = null;
        this.f30088i = null;
        this.f30089j = null;
        this.f30090k = null;
        this.f30085f = null;
        C6493c.d dVar = this.f30091l;
        if (dVar != null) {
            dVar.m31985a();
        }
    }

    public String toString() {
        return "BNFixedPanelDataModel{titleIconId=" + this.f30080a + ", titleIconUrl='" + this.f30081b + "', eventType=" + this.f30082c + ", title='" + this.f30083d + "', time='" + this.f30084e + "', realisticImg='" + this.f30085f + "', isShowAvoidCongestionBtn=" + this.f30086g + ", address='" + this.f30087h + "', distance='" + this.f30088i + "', congestionTime='" + this.f30089j + "', detailLabels=" + Arrays.toString(this.f30090k) + ", source=" + this.f30091l + '}';
    }
}
