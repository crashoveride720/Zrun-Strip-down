package p462ll;

import p361h5.AbstractC14154a;
import p451l5.C15632a;
import p451l5.InterfaceC15633b;

/* JADX INFO: renamed from: ll.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C15792r extends AbstractC14154a {
    public C15792r() {
        super(26, 27);
    }

    @Override // p361h5.AbstractC14154a
    public void migrate(InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        C15632a.m80246a(interfaceC15633b, "CREATE TABLE IF NOT EXISTS `ImportedTrackEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `sourceFormat` TEXT NOT NULL, `pointCount` INTEGER NOT NULL, `pointsJson` TEXT NOT NULL, `importTime` INTEGER NOT NULL)");
    }
}
