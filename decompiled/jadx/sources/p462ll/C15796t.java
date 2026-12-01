package p462ll;

import p361h5.AbstractC14154a;
import p451l5.C15632a;
import p451l5.InterfaceC15633b;

/* JADX INFO: renamed from: ll.t */
/* JADX INFO: loaded from: classes5.dex */
public final class C15796t extends AbstractC14154a {
    public C15796t() {
        super(2, 3);
    }

    @Override // p361h5.AbstractC14154a
    public void migrate(InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        C15632a.m80246a(interfaceC15633b, "CREATE TABLE IF NOT EXISTS `SportEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `isWatch` INTEGER NOT NULL, `startTime` INTEGER NOT NULL, `endTime` INTEGER NOT NULL, `mac` TEXT NOT NULL, `mode` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `step` INTEGER NOT NULL, `distance` INTEGER NOT NULL, `calories` INTEGER NOT NULL, `sportTime` INTEGER NOT NULL, `avgSpeed` INTEGER NOT NULL, `avgPace` INTEGER NOT NULL, `avgCadence` INTEGER NOT NULL, `avgStride` INTEGER NOT NULL, `maxHeartRate` INTEGER NOT NULL, `avgHeartRate` INTEGER NOT NULL)");
        C15632a.m80246a(interfaceC15633b, "CREATE TABLE IF NOT EXISTS `_new_StepEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `step` INTEGER NOT NULL, `distance` INTEGER NOT NULL, `cal` INTEGER NOT NULL, `time` INTEGER NOT NULL, `sportTime` INTEGER NOT NULL, `mac` TEXT NOT NULL, `model` INTEGER NOT NULL)");
        C15632a.m80246a(interfaceC15633b, "INSERT INTO `_new_StepEntity` (`id`,`step`,`distance`,`cal`,`time`,`sportTime`,`mac`,`model`) SELECT `id`,`step`,`distance`,`cal`,`time`,`sportTime`,`mac`,`model` FROM `StepEntity`");
        C15632a.m80246a(interfaceC15633b, "DROP TABLE `StepEntity`");
        C15632a.m80246a(interfaceC15633b, "ALTER TABLE `_new_StepEntity` RENAME TO `StepEntity`");
        C15632a.m80246a(interfaceC15633b, "CREATE INDEX IF NOT EXISTS `index_StepEntity_id_time` ON `StepEntity` (`id`, `time`)");
    }
}
