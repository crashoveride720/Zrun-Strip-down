package com.google.android.gms.internal.ads;

import bo.InterfaceC2014e;
import kotlin.jvm.internal.C15521p;
import kotlinx.coroutines.sync.Mutex;
import no.InterfaceC16571p;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j54 extends C15521p implements InterfaceC16571p {

    /* JADX INFO: renamed from: b */
    public static final j54 f50642b = new j54();

    public j54() {
        super(2, l54.class, "lockWithoutOwner", "lockWithoutOwner(Lkotlinx/coroutines/sync/Mutex;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 1);
    }

    @Override // no.InterfaceC16571p
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((Mutex) obj).mo73556c(null, (InterfaceC2014e) obj2);
    }
}
