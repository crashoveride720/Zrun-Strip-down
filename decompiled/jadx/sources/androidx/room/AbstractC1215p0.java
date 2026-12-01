package androidx.room;

import java.util.concurrent.atomic.AtomicBoolean;
import no.InterfaceC16556a;
import p474m5.InterfaceC15911g;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: androidx.room.p0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1215p0 {
    private final AbstractC1189c0 database;
    private final AtomicBoolean lock;
    private final InterfaceC20227i stmt$delegate;

    public AbstractC1215p0(AbstractC1189c0 abstractC1189c0) {
        abstractC1189c0.getClass();
        this.database = abstractC1189c0;
        this.lock = new AtomicBoolean(false);
        this.stmt$delegate = C20228j.m95603a(new InterfaceC16556a() { // from class: androidx.room.o0
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return AbstractC1215p0.m6577a(this.f5622a);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC15911g m6577a(AbstractC1215p0 abstractC1215p0) {
        return abstractC1215p0.createNewStatement();
    }

    private final InterfaceC15911g createNewStatement() {
        return this.database.compileStatement(createQuery());
    }

    private final InterfaceC15911g getStmt(boolean z10) {
        return z10 ? getStmt() : createNewStatement();
    }

    public InterfaceC15911g acquire() {
        assertNotMainThread();
        return getStmt(this.lock.compareAndSet(false, true));
    }

    public void assertNotMainThread() {
        this.database.assertNotMainThread();
    }

    public abstract String createQuery();

    public void release(InterfaceC15911g interfaceC15911g) {
        interfaceC15911g.getClass();
        if (interfaceC15911g == getStmt()) {
            this.lock.set(false);
        }
    }

    private final InterfaceC15911g getStmt() {
        return (InterfaceC15911g) this.stmt$delegate.getValue();
    }
}
