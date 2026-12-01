package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.ol */
/* JADX INFO: loaded from: classes.dex */
public class C3412ol extends C3408oh {
    private static final long serialVersionUID = 6908339749836826785L;
    private final int limit;

    public C3412ol(int i10) {
        super(1009);
        this.limit = i10;
    }

    public int getLimit() {
        return this.limit;
    }

    public C3412ol() {
        this(Integer.MAX_VALUE);
    }

    public C3412ol(String str) {
        this(str, Integer.MAX_VALUE);
    }

    public C3412ol(String str, int i10) {
        super(1009, str);
        this.limit = i10;
    }
}
