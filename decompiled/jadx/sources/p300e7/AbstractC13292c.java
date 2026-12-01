package p300e7;

import android.graphics.Bitmap;
import bo.InterfaceC2014e;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15526s;
import p045c7.C2144i;

/* JADX INFO: renamed from: e7.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13292c {
    /* JADX INFO: renamed from: a */
    public abstract String mo71556a();

    /* JADX INFO: renamed from: b */
    public abstract Object mo71557b(Bitmap bitmap, C2144i c2144i, InterfaceC2014e<? super Bitmap> interfaceC2014e);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AbstractC13292c) && C15526s.m79938b(mo71556a(), ((AbstractC13292c) obj).mo71556a());
    }

    public int hashCode() {
        return mo71556a().hashCode();
    }

    public String toString() {
        return C15512k0.m79893b(getClass()).mo79884h() + "(cacheKey=" + mo71556a() + ')';
    }
}
