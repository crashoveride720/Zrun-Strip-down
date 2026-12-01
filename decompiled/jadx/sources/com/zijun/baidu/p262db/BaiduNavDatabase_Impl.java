package com.zijun.baidu.p262db;

import androidx.room.AbstractC1201i0;
import androidx.room.C1214p;
import com.zijun.baidu.p262db.BaiduNavDatabase_Impl;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C15512k0;
import kotlin.reflect.InterfaceC15538d;
import mk.InterfaceC16008b;
import no.InterfaceC16556a;
import p361h5.AbstractC14154a;
import p406j5.C14758b;
import p406j5.C14772p;
import p451l5.C15632a;
import p451l5.InterfaceC15633b;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes5.dex */
public final class BaiduNavDatabase_Impl extends BaiduNavDatabase {

    /* JADX INFO: renamed from: c */
    public final InterfaceC20227i<InterfaceC16008b> f69397c = C20228j.m95603a(new InterfaceC16556a() { // from class: mk.a
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return BaiduNavDatabase_Impl.m66761h(this.f84742a);
        }
    });

    /* JADX INFO: renamed from: com.zijun.baidu.db.BaiduNavDatabase_Impl$a */
    public static final class C12174a extends AbstractC1201i0 {
        public C12174a() {
            super(1, "37c9e871ce3da7f0c3c5b8a2dd8b2f68", "edb9ef72262e5f65e5f87ecebb12bab6");
        }

        @Override // androidx.room.AbstractC1201i0
        /* JADX INFO: renamed from: a */
        public void mo6508a(InterfaceC15633b interfaceC15633b) throws Exception {
            interfaceC15633b.getClass();
            C15632a.m80246a(interfaceC15633b, "CREATE TABLE IF NOT EXISTS `navigation_history` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `address` TEXT NOT NULL, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `timestamp` INTEGER NOT NULL)");
            C15632a.m80246a(interfaceC15633b, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            C15632a.m80246a(interfaceC15633b, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '37c9e871ce3da7f0c3c5b8a2dd8b2f68')");
        }

        @Override // androidx.room.AbstractC1201i0
        /* JADX INFO: renamed from: b */
        public void mo6509b(InterfaceC15633b interfaceC15633b) throws Exception {
            interfaceC15633b.getClass();
            C15632a.m80246a(interfaceC15633b, "DROP TABLE IF EXISTS `navigation_history`");
        }

        @Override // androidx.room.AbstractC1201i0
        /* JADX INFO: renamed from: f */
        public void mo6513f(InterfaceC15633b interfaceC15633b) {
            interfaceC15633b.getClass();
        }

        @Override // androidx.room.AbstractC1201i0
        /* JADX INFO: renamed from: g */
        public void mo6514g(InterfaceC15633b interfaceC15633b) {
            interfaceC15633b.getClass();
            BaiduNavDatabase_Impl.this.internalInitInvalidationTracker(interfaceC15633b);
        }

        @Override // androidx.room.AbstractC1201i0
        /* JADX INFO: renamed from: h */
        public void mo6515h(InterfaceC15633b interfaceC15633b) {
            interfaceC15633b.getClass();
        }

        @Override // androidx.room.AbstractC1201i0
        /* JADX INFO: renamed from: i */
        public void mo6516i(InterfaceC15633b interfaceC15633b) {
            interfaceC15633b.getClass();
            C14758b.m76505a(interfaceC15633b);
        }

        @Override // androidx.room.AbstractC1201i0
        /* JADX INFO: renamed from: j */
        public AbstractC1201i0.a mo6517j(InterfaceC15633b interfaceC15633b) {
            interfaceC15633b.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("id", new C14772p.a("id", "INTEGER", true, 1, null, 1));
            linkedHashMap.put("name", new C14772p.a("name", "TEXT", true, 0, null, 1));
            linkedHashMap.put("address", new C14772p.a("address", "TEXT", true, 0, null, 1));
            linkedHashMap.put("latitude", new C14772p.a("latitude", "REAL", true, 0, null, 1));
            linkedHashMap.put("longitude", new C14772p.a("longitude", "REAL", true, 0, null, 1));
            linkedHashMap.put("timestamp", new C14772p.a("timestamp", "INTEGER", true, 0, null, 1));
            C14772p c14772p = new C14772p("navigation_history", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
            C14772p c14772pM76561a = C14772p.f80479e.m76561a(interfaceC15633b, "navigation_history");
            if (c14772p.equals(c14772pM76561a)) {
                return new AbstractC1201i0.a(true, null);
            }
            return new AbstractC1201i0.a(false, "navigation_history(com.zijun.baidu.db.NavigationHistoryEntity).\n Expected:\n" + c14772p + "\n Found:\n" + c14772pM76561a);
        }
    }

    /* JADX INFO: renamed from: h */
    public static C12175a m66761h(BaiduNavDatabase_Impl baiduNavDatabase_Impl) {
        return new C12175a(baiduNavDatabase_Impl);
    }

    @Override // androidx.room.AbstractC1189c0
    public void clearAllTables() {
        super.performClear(false, "navigation_history");
    }

    @Override // androidx.room.AbstractC1189c0
    public List<AbstractC14154a> createAutoMigrations(Map<InterfaceC15538d<Object>, Object> map) {
        map.getClass();
        return new ArrayList();
    }

    @Override // androidx.room.AbstractC1189c0
    public C1214p createInvalidationTracker() {
        return new C1214p(this, new LinkedHashMap(), new LinkedHashMap(), "navigation_history");
    }

    @Override // com.zijun.baidu.p262db.BaiduNavDatabase
    /* JADX INFO: renamed from: g */
    public InterfaceC16008b mo66759g() {
        return this.f69397c.getValue();
    }

    @Override // androidx.room.AbstractC1189c0
    public Set<InterfaceC15538d<Object>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.AbstractC1189c0
    public Map<InterfaceC15538d<?>, List<InterfaceC15538d<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(C15512k0.m79893b(InterfaceC16008b.class), C12175a.f69399c.m66774a());
        return linkedHashMap;
    }

    @Override // androidx.room.AbstractC1189c0
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public AbstractC1201i0 createOpenDelegate() {
        return new C12174a();
    }
}
