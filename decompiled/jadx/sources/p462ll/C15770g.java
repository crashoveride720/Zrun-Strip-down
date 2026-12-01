package p462ll;

import p361h5.AbstractC14154a;
import p451l5.C15632a;
import p451l5.InterfaceC15633b;

/* JADX INFO: renamed from: ll.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C15770g extends AbstractC14154a {
    public C15770g() {
        super(10, 11);
    }

    @Override // p361h5.AbstractC14154a
    public void migrate(InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        C15632a.m80246a(interfaceC15633b, "CREATE TABLE IF NOT EXISTS `MusicEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `songTitle` TEXT NOT NULL, `filePath` TEXT NOT NULL, `time` INTEGER NOT NULL, `isUploaded` INTEGER NOT NULL)");
    }
}
