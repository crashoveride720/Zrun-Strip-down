package com.baidu.p055ar.arrender;

/* JADX INFO: loaded from: classes.dex */
public class Texture {
    public static final long NOT_CREATE_INSIDE = -1;
    public static final int NO_TEXTURE = -1;

    /* JADX INFO: renamed from: kx */
    private long f14106kx;
    private int mId;
    private int mType;

    public Texture() {
        this.f14106kx = -1L;
        this.mId = -1;
        this.mType = 3553;
    }

    public long getHandle() {
        return this.f14106kx;
    }

    public int getId() {
        return this.mId;
    }

    public int getType() {
        return this.mType;
    }

    public void setHandle(long j10) {
        this.f14106kx = j10;
    }

    public void setId(int i10) {
        this.mId = i10;
    }

    public void setType(int i10) {
        this.mType = i10;
    }

    public Texture(int i10, int i11) {
        this.f14106kx = -1L;
        this.mId = i10;
        this.mType = i11;
    }
}
