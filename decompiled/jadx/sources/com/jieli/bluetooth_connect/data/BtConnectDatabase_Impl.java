package com.jieli.bluetooth_connect.data;

import androidx.room.AbstractC1189c0;
import androidx.room.C1188c;
import androidx.room.C1209m0;
import androidx.room.C1214p;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.jieli.bluetooth_connect.data.dao.HistoryRecordDao;
import com.jieli.bluetooth_connect.data.dao.HistoryRecordDao_Impl;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import p406j5.C14758b;
import p406j5.C14772p;
import p474m5.InterfaceC15907c;
import p474m5.InterfaceC15908d;

/* JADX INFO: loaded from: classes4.dex */
public final class BtConnectDatabase_Impl extends BtConnectDatabase {
    private volatile HistoryRecordDao _historyRecordDao;

    @Override // androidx.room.AbstractC1189c0
    public void clearAllTables() {
        super.assertNotMainThread();
        InterfaceC15907c interfaceC15907cMo75780V0 = super.getOpenHelper().mo75780V0();
        try {
            super.beginTransaction();
            interfaceC15907cMo75780V0.mo75800z("DELETE FROM `HistoryRecord`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            interfaceC15907cMo75780V0.mo75792W0("PRAGMA wal_checkpoint(FULL)").close();
            if (!interfaceC15907cMo75780V0.mo75795t()) {
                interfaceC15907cMo75780V0.mo75800z("VACUUM");
            }
        }
    }

    @Override // androidx.room.AbstractC1189c0
    public C1214p createInvalidationTracker() {
        return new C1214p(this, new HashMap(0), new HashMap(0), "HistoryRecord");
    }

    @Override // androidx.room.AbstractC1189c0
    public InterfaceC15908d createOpenHelper(C1188c c1188c) {
        return c1188c.f5503c.mo6859a(InterfaceC15908d.b.m81348a(c1188c.f5501a).m81351c(c1188c.f5502b).m81350b(new C1209m0(c1188c, new C1209m0.b(4) { // from class: com.jieli.bluetooth_connect.data.BtConnectDatabase_Impl.1
            @Override // androidx.room.C1209m0.b
            public void createAllTables(InterfaceC15907c interfaceC15907c) {
                interfaceC15907c.mo75800z("CREATE TABLE IF NOT EXISTS `HistoryRecord` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT, `address` TEXT NOT NULL, `mapped_address` TEXT, `dev_type` INTEGER NOT NULL, `connect_type` INTEGER NOT NULL, `sdk_flag` INTEGER NOT NULL, `irk_value` TEXT, `vid` INTEGER NOT NULL, `uid` INTEGER NOT NULL, `pid` INTEGER NOT NULL, `left_dev_lat` REAL NOT NULL, `left_dev_lon` REAL NOT NULL, `left_dev_update_time` INTEGER NOT NULL, `right_dev_lat` REAL NOT NULL, `right_dev_lon` REAL NOT NULL, `right_dev_update_time` INTEGER NOT NULL, `online_time` INTEGER NOT NULL, `update_address` TEXT)");
                interfaceC15907c.mo75800z("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                interfaceC15907c.mo75800z("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '23a05f70436b347732b579d2f86614f3')");
            }

            @Override // androidx.room.C1209m0.b
            public void dropAllTables(InterfaceC15907c interfaceC15907c) {
                interfaceC15907c.mo75800z("DROP TABLE IF EXISTS `HistoryRecord`");
                if (((AbstractC1189c0) BtConnectDatabase_Impl.this).mCallbacks != null) {
                    int size = ((AbstractC1189c0) BtConnectDatabase_Impl.this).mCallbacks.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        ((AbstractC1189c0.b) ((AbstractC1189c0) BtConnectDatabase_Impl.this).mCallbacks.get(i10)).m6461d(interfaceC15907c);
                    }
                }
            }

            @Override // androidx.room.C1209m0.b
            public void onCreate(InterfaceC15907c interfaceC15907c) {
                if (((AbstractC1189c0) BtConnectDatabase_Impl.this).mCallbacks != null) {
                    int size = ((AbstractC1189c0) BtConnectDatabase_Impl.this).mCallbacks.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        ((AbstractC1189c0.b) ((AbstractC1189c0) BtConnectDatabase_Impl.this).mCallbacks.get(i10)).mo6459b(interfaceC15907c);
                    }
                }
            }

            @Override // androidx.room.C1209m0.b
            public void onOpen(InterfaceC15907c interfaceC15907c) {
                ((AbstractC1189c0) BtConnectDatabase_Impl.this).mDatabase = interfaceC15907c;
                BtConnectDatabase_Impl.this.internalInitInvalidationTracker(interfaceC15907c);
                if (((AbstractC1189c0) BtConnectDatabase_Impl.this).mCallbacks != null) {
                    int size = ((AbstractC1189c0) BtConnectDatabase_Impl.this).mCallbacks.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        ((AbstractC1189c0.b) ((AbstractC1189c0) BtConnectDatabase_Impl.this).mCallbacks.get(i10)).mo6463f(interfaceC15907c);
                    }
                }
            }

            @Override // androidx.room.C1209m0.b
            public void onPostMigrate(InterfaceC15907c interfaceC15907c) {
            }

            @Override // androidx.room.C1209m0.b
            public void onPreMigrate(InterfaceC15907c interfaceC15907c) {
                C14758b.m76506b(interfaceC15907c);
            }

            @Override // androidx.room.C1209m0.b
            public C1209m0.c onValidateSchema(InterfaceC15907c interfaceC15907c) {
                HashMap map = new HashMap(19);
                map.put("id", new C14772p.a("id", "INTEGER", true, 1, null, 1));
                map.put("name", new C14772p.a("name", "TEXT", false, 0, null, 1));
                map.put("address", new C14772p.a("address", "TEXT", true, 0, null, 1));
                map.put("mapped_address", new C14772p.a("mapped_address", "TEXT", false, 0, null, 1));
                map.put("dev_type", new C14772p.a("dev_type", "INTEGER", true, 0, null, 1));
                map.put("connect_type", new C14772p.a("connect_type", "INTEGER", true, 0, null, 1));
                map.put("sdk_flag", new C14772p.a("sdk_flag", "INTEGER", true, 0, null, 1));
                map.put("irk_value", new C14772p.a("irk_value", "TEXT", false, 0, null, 1));
                map.put("vid", new C14772p.a("vid", "INTEGER", true, 0, null, 1));
                map.put("uid", new C14772p.a("uid", "INTEGER", true, 0, null, 1));
                map.put(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, new C14772p.a(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID, "INTEGER", true, 0, null, 1));
                map.put("left_dev_lat", new C14772p.a("left_dev_lat", "REAL", true, 0, null, 1));
                map.put("left_dev_lon", new C14772p.a("left_dev_lon", "REAL", true, 0, null, 1));
                map.put("left_dev_update_time", new C14772p.a("left_dev_update_time", "INTEGER", true, 0, null, 1));
                map.put("right_dev_lat", new C14772p.a("right_dev_lat", "REAL", true, 0, null, 1));
                map.put("right_dev_lon", new C14772p.a("right_dev_lon", "REAL", true, 0, null, 1));
                map.put("right_dev_update_time", new C14772p.a("right_dev_update_time", "INTEGER", true, 0, null, 1));
                map.put("online_time", new C14772p.a("online_time", "INTEGER", true, 0, null, 1));
                map.put("update_address", new C14772p.a("update_address", "TEXT", false, 0, null, 1));
                C14772p c14772p = new C14772p("HistoryRecord", map, new HashSet(0), new HashSet(0));
                C14772p c14772pM76559a = C14772p.m76559a(interfaceC15907c, "HistoryRecord");
                if (c14772p.equals(c14772pM76559a)) {
                    return new C1209m0.c(true, null);
                }
                return new C1209m0.c(false, "HistoryRecord(com.jieli.bluetooth_connect.bean.history.HistoryRecord).\n Expected:\n" + c14772p + "\n Found:\n" + c14772pM76559a);
            }
        }, "23a05f70436b347732b579d2f86614f3", "6415408b47927bef35366cab46e16a45")).m81349a());
    }

    @Override // androidx.room.AbstractC1189c0
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(HistoryRecordDao.class, HistoryRecordDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // com.jieli.bluetooth_connect.data.BtConnectDatabase
    public HistoryRecordDao historyRecordDao() {
        HistoryRecordDao historyRecordDao;
        if (this._historyRecordDao != null) {
            return this._historyRecordDao;
        }
        synchronized (this) {
            try {
                if (this._historyRecordDao == null) {
                    this._historyRecordDao = new HistoryRecordDao_Impl(this);
                }
                historyRecordDao = this._historyRecordDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return historyRecordDao;
    }
}
