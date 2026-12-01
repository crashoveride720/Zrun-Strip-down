package p462ll;

import p361h5.AbstractC14154a;
import p474m5.InterfaceC15907c;

/* JADX INFO: renamed from: ll.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15759c extends AbstractC14154a {
    public C15759c() {
        super(20, 21);
    }

    @Override // p361h5.AbstractC14154a
    public void migrate(InterfaceC15907c interfaceC15907c) {
        interfaceC15907c.getClass();
        interfaceC15907c.mo75800z("ALTER TABLE RecordEntity ADD COLUMN recordType INTEGER NOT NULL DEFAULT 1");
    }
}
