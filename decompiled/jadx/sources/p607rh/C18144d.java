package p607rh;

import p580qg.C17685t;

/* JADX INFO: renamed from: rh.d */
/* JADX INFO: loaded from: classes4.dex */
public final class C18144d extends C17685t {

    /* JADX INFO: renamed from: c */
    public final float f93233c;

    /* JADX INFO: renamed from: d */
    public final int f93234d;

    public C18144d(float f10, float f11, float f12, int i10) {
        super(f10, f11);
        this.f93233c = f12;
        this.f93234d = i10;
    }

    /* JADX INFO: renamed from: f */
    public boolean m88436f(float f10, float f11, float f12) {
        if (Math.abs(f11 - m86266d()) > f10 || Math.abs(f12 - m86265c()) > f10) {
            return false;
        }
        float fAbs = Math.abs(f10 - this.f93233c);
        return fAbs <= 1.0f || fAbs <= this.f93233c;
    }

    /* JADX INFO: renamed from: g */
    public C18144d m88437g(float f10, float f11, float f12) {
        int i10 = this.f93234d;
        int i11 = i10 + 1;
        float fM86265c = (i10 * m86265c()) + f11;
        float f13 = i11;
        return new C18144d(fM86265c / f13, ((this.f93234d * m86266d()) + f10) / f13, ((this.f93234d * this.f93233c) + f12) / f13, i11);
    }

    /* JADX INFO: renamed from: h */
    public int m88438h() {
        return this.f93234d;
    }

    /* JADX INFO: renamed from: i */
    public float m88439i() {
        return this.f93233c;
    }

    public C18144d(float f10, float f11, float f12) {
        this(f10, f11, f12, 1);
    }
}
