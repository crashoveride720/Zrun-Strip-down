package com.zijun.baidu.p262db;

import android.content.Context;
import androidx.room.AbstractC1189c0;
import androidx.room.C1226v;
import kotlin.jvm.internal.C15509j;
import mk.InterfaceC16008b;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaiduNavDatabase extends AbstractC1189c0 {

    /* JADX INFO: renamed from: a */
    public static final C12173a f69395a = new C12173a(null);

    /* JADX INFO: renamed from: b */
    public static volatile BaiduNavDatabase f69396b;

    /* JADX INFO: renamed from: g */
    public abstract InterfaceC16008b mo66759g();

    /* JADX INFO: renamed from: com.zijun.baidu.db.BaiduNavDatabase$a */
    public static final class C12173a {
        public /* synthetic */ C12173a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final BaiduNavDatabase m66760a(Context context) {
            BaiduNavDatabase baiduNavDatabase;
            context.getClass();
            BaiduNavDatabase baiduNavDatabase2 = BaiduNavDatabase.f69396b;
            if (baiduNavDatabase2 != null) {
                return baiduNavDatabase2;
            }
            synchronized (this) {
                baiduNavDatabase = BaiduNavDatabase.f69396b;
                if (baiduNavDatabase == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    AbstractC1189c0 abstractC1189c0M6454d = C1226v.m6615a(applicationContext, BaiduNavDatabase.class, "baidu_nav_db").m6454d();
                    BaiduNavDatabase.f69396b = (BaiduNavDatabase) abstractC1189c0M6454d;
                    baiduNavDatabase = (BaiduNavDatabase) abstractC1189c0M6454d;
                }
            }
            return baiduNavDatabase;
        }

        public C12173a() {
        }
    }
}
