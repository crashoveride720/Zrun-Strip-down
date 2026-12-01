package okhttp3.internal.cache;

import java.io.IOException;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16567l;
import okhttp3.C16877a;
import okhttp3.internal.Util;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes5.dex */
public final class DiskLruCache$newJournalWriter$faultHidingSink$1 extends AbstractC15528u implements InterfaceC16567l<IOException, C20221e0> {
    final /* synthetic */ DiskLruCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiskLruCache$newJournalWriter$faultHidingSink$1(DiskLruCache diskLruCache) {
        super(1);
        this.this$0 = diskLruCache;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(IOException iOException) {
        iOException.getClass();
        DiskLruCache diskLruCache = this.this$0;
        if (!Util.assertionsEnabled || Thread.holdsLock(diskLruCache)) {
            this.this$0.hasJournalErrors = true;
        } else {
            C16877a.m84287a(Thread.currentThread().getName(), " MUST hold lock on ", diskLruCache);
        }
    }

    @Override // no.InterfaceC16567l
    public /* bridge */ /* synthetic */ C20221e0 invoke(IOException iOException) {
        invoke2(iOException);
        return C20221e0.f100007a;
    }
}
