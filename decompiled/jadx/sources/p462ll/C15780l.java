package p462ll;

import p361h5.AbstractC14154a;
import p451l5.C15632a;
import p451l5.InterfaceC15633b;

/* JADX INFO: renamed from: ll.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C15780l extends AbstractC14154a {
    public C15780l() {
        super(15, 16);
    }

    @Override // p361h5.AbstractC14154a
    public void migrate(InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        C15632a.m80246a(interfaceC15633b, "CREATE TABLE IF NOT EXISTS `danmaku_history` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `mac` TEXT NOT NULL, `text` TEXT NOT NULL, `duration` INTEGER NOT NULL, `fontSize` INTEGER NOT NULL, `fontColor` INTEGER NOT NULL, `backgroundColor` INTEGER NOT NULL, `previewPath` TEXT NOT NULL, `pushPath` TEXT NOT NULL, `time` INTEGER NOT NULL)");
    }
}
