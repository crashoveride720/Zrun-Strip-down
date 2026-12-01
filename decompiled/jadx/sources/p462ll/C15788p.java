package p462ll;

import p361h5.AbstractC14154a;
import p451l5.C15632a;
import p451l5.InterfaceC15633b;

/* JADX INFO: renamed from: ll.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C15788p extends AbstractC14154a {
    public C15788p() {
        super(24, 25);
    }

    @Override // p361h5.AbstractC14154a
    public void migrate(InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        C15632a.m80246a(interfaceC15633b, "CREATE TABLE IF NOT EXISTS `SportRecordEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `sportType` INTEGER NOT NULL, `startTime` INTEGER NOT NULL, `durationSec` INTEGER NOT NULL, `distanceMeter` INTEGER NOT NULL, `caloriesKcal` INTEGER NOT NULL)");
    }
}
