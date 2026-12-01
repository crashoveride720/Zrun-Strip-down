package p462ll;

import p361h5.AbstractC14154a;
import p474m5.InterfaceC15907c;

/* JADX INFO: renamed from: ll.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C15762d extends AbstractC14154a {
    public C15762d() {
        super(21, 22);
    }

    @Override // p361h5.AbstractC14154a
    public void migrate(InterfaceC15907c interfaceC15907c) {
        interfaceC15907c.getClass();
        interfaceC15907c.mo75800z("CREATE TABLE IF NOT EXISTS `DetailsDial` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `deviceNum` TEXT NOT NULL, `dialNum` TEXT NOT NULL, `dialId` TEXT NOT NULL, `platform` INTEGER NOT NULL, `previewUrl` TEXT NOT NULL, `binUrl` TEXT NOT NULL)");
        interfaceC15907c.mo75800z("CREATE UNIQUE INDEX IF NOT EXISTS `index_DetailsDial_deviceNum_dialId_platform` ON `DetailsDial` (`deviceNum`, `dialId`, `platform`)");
    }
}
