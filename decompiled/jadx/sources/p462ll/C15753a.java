package p462ll;

import p361h5.AbstractC14154a;
import p474m5.InterfaceC15907c;

/* JADX INFO: renamed from: ll.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15753a extends AbstractC14154a {
    public C15753a() {
        super(18, 19);
    }

    @Override // p361h5.AbstractC14154a
    public void migrate(InterfaceC15907c interfaceC15907c) {
        interfaceC15907c.getClass();
        interfaceC15907c.mo75800z("\n            CREATE TABLE IF NOT EXISTS DrinkRemindEntity_new (\n                id INTEGER PRIMARY KEY NOT NULL,\n                nameKey TEXT NOT NULL,\n                hour INTEGER NOT NULL,\n                minute INTEGER NOT NULL,\n                repeat INTEGER NOT NULL,\n                isOpen INTEGER NOT NULL\n            )\n            ");
        interfaceC15907c.mo75800z("\n            INSERT INTO DrinkRemindEntity_new (id, nameKey, hour, minute, repeat, isOpen)\n            SELECT id,\n                CASE id\n                    WHEN 1 THEN 'drink_type_1'\n                    WHEN 2 THEN 'drink_type_2'\n                    WHEN 3 THEN 'drink_type_8'\n                    WHEN 4 THEN 'drink_type_3'\n                    WHEN 5 THEN 'drink_type_4'\n                    WHEN 6 THEN 'drink_type_5'\n                    WHEN 7 THEN 'drink_type_6'\n                    WHEN 8 THEN 'drink_type_7'\n                    ELSE 'drink_type_1'\n                END,\n                hour, minute, repeat, isOpen\n            FROM DrinkRemindEntity\n            ");
        interfaceC15907c.mo75800z("DROP TABLE DrinkRemindEntity");
        interfaceC15907c.mo75800z("ALTER TABLE DrinkRemindEntity_new RENAME TO DrinkRemindEntity");
    }
}
