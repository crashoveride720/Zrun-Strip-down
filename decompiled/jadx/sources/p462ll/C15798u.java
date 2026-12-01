package p462ll;

import p361h5.AbstractC14154a;
import p451l5.C15632a;
import p451l5.InterfaceC15633b;

/* JADX INFO: renamed from: ll.u */
/* JADX INFO: loaded from: classes5.dex */
public final class C15798u extends AbstractC14154a {
    public C15798u() {
        super(3, 4);
    }

    @Override // p361h5.AbstractC14154a
    public void migrate(InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        C15632a.m80246a(interfaceC15633b, "CREATE TABLE IF NOT EXISTS `TempEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `surfaceTemp` INTEGER NOT NULL, `bodyTemp` INTEGER NOT NULL, `time` INTEGER NOT NULL, `mac` TEXT NOT NULL)");
    }
}
