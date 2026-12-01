package androidx.room;

import bo.InterfaceC2014e;
import fo.C13782b;
import fo.InterfaceC13781a;
import no.InterfaceC16571p;

/* JADX INFO: renamed from: androidx.room.u0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1225u0 extends InterfaceC1224u {

    /* JADX INFO: renamed from: androidx.room.u0$a */
    public enum a {
        DEFERRED,
        IMMEDIATE,
        EXCLUSIVE;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC13781a f5699e = C13782b.m73170a(m6614a());
    }

    /* JADX INFO: renamed from: a */
    Object mo6612a(InterfaceC2014e<? super Boolean> interfaceC2014e);

    /* JADX INFO: renamed from: b */
    <R> Object mo6613b(a aVar, InterfaceC16571p<? super InterfaceC1223t0<R>, ? super InterfaceC2014e<? super R>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super R> interfaceC2014e);
}
