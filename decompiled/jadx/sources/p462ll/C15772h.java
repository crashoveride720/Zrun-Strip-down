package p462ll;

import p361h5.AbstractC14154a;
import p451l5.C15632a;
import p451l5.InterfaceC15633b;

/* JADX INFO: renamed from: ll.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C15772h extends AbstractC14154a {
    public C15772h() {
        super(11, 12);
    }

    @Override // p361h5.AbstractC14154a
    public void migrate(InterfaceC15633b interfaceC15633b) throws Exception {
        interfaceC15633b.getClass();
        C15632a.m80246a(interfaceC15633b, "ALTER TABLE `MusicEntity` ADD COLUMN `sourceType` INTEGER NOT NULL DEFAULT 0");
    }
}
