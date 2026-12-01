package com.baidu.navisdk.adapter.impl.base.mapsensor;

/* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.base.mapsensor.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4286a {

    /* JADX INFO: renamed from: a */
    private float f21076a;

    /* JADX INFO: renamed from: b */
    private float f21077b = 2.0f;

    /* JADX INFO: renamed from: a */
    private float m18870a(float f10, float f11, float f12) {
        float f13 = f10 - f11;
        if (f13 > 180.0f || f13 < -180.0f) {
            return f11;
        }
        return (f13 < (-f12) || f12 < f13) ? (f10 + f11) / 2.0f : f10;
    }

    /* JADX INFO: renamed from: a */
    public float m18871a(float f10) {
        float fM18870a = m18870a(this.f21076a, f10, this.f21077b);
        this.f21076a = fM18870a;
        return fM18870a;
    }
}
