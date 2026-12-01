package p462ll;

import p361h5.AbstractC14154a;
import p474m5.InterfaceC15907c;

/* JADX INFO: renamed from: ll.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C15768f extends AbstractC14154a {
    public C15768f() {
        super(23, 24);
    }

    @Override // p361h5.AbstractC14154a
    public void migrate(InterfaceC15907c interfaceC15907c) {
        interfaceC15907c.getClass();
        interfaceC15907c.mo75800z("ALTER TABLE `DetailsDial` ADD COLUMN `categoryName` TEXT NOT NULL DEFAULT ''");
    }
}
