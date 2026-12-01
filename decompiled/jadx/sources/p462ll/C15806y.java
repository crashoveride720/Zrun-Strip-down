package p462ll;

import p361h5.AbstractC14154a;
import p451l5.C15632a;
import p451l5.InterfaceC15633b;

/* JADX INFO: renamed from: ll.y */
/* JADX INFO: loaded from: classes5.dex */
public final class C15806y extends AbstractC14154a {
    public C15806y() {
        super(7, 8);
    }

    @Override // p361h5.AbstractC14154a
    public void migrate(InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        C15632a.m80246a(interfaceC15633b, "CREATE TABLE IF NOT EXISTS `DeviceEntity` (`deviceType` INTEGER NOT NULL, `mac` TEXT NOT NULL, `shapeType` INTEGER NOT NULL, `userId` TEXT NOT NULL, `lastTime` INTEGER NOT NULL, PRIMARY KEY(`deviceType`))");
    }
}
