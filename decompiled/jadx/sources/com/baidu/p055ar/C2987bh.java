package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.bh */
/* JADX INFO: loaded from: classes.dex */
public class C2987bh extends C3345n {

    /* JADX INFO: renamed from: kd */
    private String f14296kd;

    /* JADX INFO: renamed from: ke */
    private String f14297ke;

    /* JADX INFO: renamed from: kf */
    private Object f14298kf;

    /* JADX INFO: renamed from: kg */
    private a f14299kg;

    /* JADX INFO: renamed from: com.baidu.ar.bh$a */
    public enum a {
        INT,
        FLOAT,
        FLOAT_ARRAY,
        STRING
    }

    /* JADX INFO: renamed from: b */
    private void m13158b(Object obj) {
        a aVar;
        if ((obj instanceof Float) || (obj instanceof Double)) {
            aVar = a.FLOAT;
        } else if (obj instanceof String) {
            aVar = a.STRING;
        } else if (obj instanceof Integer) {
            aVar = a.INT;
        } else if (!(obj instanceof float[])) {
            return;
        } else {
            aVar = a.FLOAT_ARRAY;
        }
        this.f14299kg = aVar;
    }

    /* JADX INFO: renamed from: L */
    public void m13159L(String str) {
        this.f14297ke = str;
    }

    /* JADX INFO: renamed from: a */
    public void m13160a(Object obj) {
        this.f14298kf = obj;
        m13158b(obj);
    }

    /* JADX INFO: renamed from: bI */
    public String m13161bI() {
        return this.f14297ke;
    }

    /* JADX INFO: renamed from: bJ */
    public Object m13162bJ() {
        return this.f14298kf;
    }

    /* JADX INFO: renamed from: bK */
    public a m13163bK() {
        return this.f14299kg;
    }

    public String getFilterName() {
        return this.f14296kd;
    }

    public void setFilterName(String str) {
        this.f14296kd = str;
    }
}
