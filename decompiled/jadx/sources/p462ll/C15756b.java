package p462ll;

import p361h5.AbstractC14154a;
import p474m5.InterfaceC15907c;

/* JADX INFO: renamed from: ll.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15756b extends AbstractC14154a {
    public C15756b() {
        super(1, 2);
    }

    @Override // p361h5.AbstractC14154a
    public void migrate(InterfaceC15907c interfaceC15907c) {
        interfaceC15907c.getClass();
        interfaceC15907c.mo75800z("CREATE TABLE IF NOT EXISTS `SleepEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `type` INTEGER NOT NULL, `duration` INTEGER NOT NULL, `time` INTEGER NOT NULL, `mac` TEXT NOT NULL)");
        interfaceC15907c.mo75800z("CREATE INDEX IF NOT EXISTS `index_SleepEntity_id_time` ON `SleepEntity` (`id`, `time`)");
        interfaceC15907c.mo75800z("CREATE INDEX IF NOT EXISTS `index_StepEntity_id_time` ON `StepEntity` (`id`, `time`)");
    }
}
