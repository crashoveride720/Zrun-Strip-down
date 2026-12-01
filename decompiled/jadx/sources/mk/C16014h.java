package mk;

import com.zijun.baidu.p263ui.navigation.NavigationHistoryItem;

/* JADX INFO: renamed from: mk.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C16014h {
    /* JADX INFO: renamed from: a */
    public static final C16013g m81683a(NavigationHistoryItem navigationHistoryItem) {
        navigationHistoryItem.getClass();
        return new C16013g(0L, navigationHistoryItem.getName(), navigationHistoryItem.getAddress(), navigationHistoryItem.getLatitude(), navigationHistoryItem.getLongitude(), navigationHistoryItem.getTimestamp(), 1, null);
    }

    /* JADX INFO: renamed from: b */
    public static final NavigationHistoryItem m81684b(C16013g c16013g) {
        c16013g.getClass();
        return new NavigationHistoryItem(c16013g.m81681g(), c16013g.m81677c(), c16013g.m81679e(), c16013g.m81680f(), c16013g.m81682h());
    }
}
