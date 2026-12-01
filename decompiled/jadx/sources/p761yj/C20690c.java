package p761yj;

import p583qj.C17709h;
import p683vj.C19528b;
import p787zj.InterfaceC21255a;

/* JADX INFO: renamed from: yj.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C20690c implements InterfaceC21255a {
    @Override // p787zj.InterfaceC21255a
    /* JADX INFO: renamed from: a */
    public <T> T mo97283a(String str, Object obj, C19528b c19528b) {
        if (c19528b == null || c19528b.m93708a() != 0) {
            return null;
        }
        try {
            return (T) C17709h.m86337d(Class.forName(c19528b.m93710c()), new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
