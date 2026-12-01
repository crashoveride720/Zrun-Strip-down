package p607rh;

import p580qg.C17685t;

/* JADX INFO: renamed from: rh.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C18141a extends C17685t {

    /* JADX INFO: renamed from: c */
    public final float f93221c;

    public C18141a(float f10, float f11, float f12) {
        super(f10, f11);
        this.f93221c = f12;
    }

    /* JADX INFO: renamed from: f */
    public boolean m88419f(float f10, float f11, float f12) {
        if (Math.abs(f11 - m86266d()) > f10 || Math.abs(f12 - m86265c()) > f10) {
            return false;
        }
        float fAbs = Math.abs(f10 - this.f93221c);
        return fAbs <= 1.0f || fAbs <= this.f93221c;
    }

    /* JADX INFO: renamed from: g */
    public C18141a m88420g(float f10, float f11, float f12) {
        return new C18141a((m86265c() + f11) / 2.0f, (m86266d() + f10) / 2.0f, (this.f93221c + f12) / 2.0f);
    }
}
