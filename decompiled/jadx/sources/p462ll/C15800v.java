package p462ll;

import p361h5.AbstractC14154a;
import p451l5.C15632a;
import p451l5.InterfaceC15633b;

/* JADX INFO: renamed from: ll.v */
/* JADX INFO: loaded from: classes5.dex */
public final class C15800v extends AbstractC14154a {
    public C15800v() {
        super(4, 5);
    }

    @Override // p361h5.AbstractC14154a
    public void migrate(InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        C15632a.m80246a(interfaceC15633b, "CREATE TABLE IF NOT EXISTS `BloodSugarEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `bsValue` REAL NOT NULL, `time` INTEGER NOT NULL, `mac` TEXT NOT NULL)");
        C15632a.m80246a(interfaceC15633b, "CREATE TABLE IF NOT EXISTS `BloodFatEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `totalCholesterol` REAL NOT NULL, `highCholesterol` REAL NOT NULL, `lowCholesterol` REAL NOT NULL, `triglycerides` REAL NOT NULL, `time` INTEGER NOT NULL, `mac` TEXT NOT NULL)");
        C15632a.m80246a(interfaceC15633b, "CREATE TABLE IF NOT EXISTS `UricAcidEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `uacValue` INTEGER NOT NULL, `time` INTEGER NOT NULL, `mac` TEXT NOT NULL)");
    }
}
