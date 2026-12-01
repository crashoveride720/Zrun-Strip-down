package p462ll;

import p361h5.AbstractC14154a;
import p474m5.InterfaceC15907c;

/* JADX INFO: renamed from: ll.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C15765e extends AbstractC14154a {
    public C15765e() {
        super(22, 23);
    }

    @Override // p361h5.AbstractC14154a
    public void migrate(InterfaceC15907c interfaceC15907c) {
        interfaceC15907c.getClass();
        interfaceC15907c.mo75800z("ALTER TABLE `DetailsDial` ADD COLUMN `binSize` INTEGER NOT NULL DEFAULT 0");
    }
}
