package com.baidu.mapframework.nirvana;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ThreadPoolProfile {

    /* JADX INFO: renamed from: a */
    List<ProfileItem> f20112a = new ArrayList();

    public static class ProfileItem {
        public long endTime;
        public String name;
        public long startTime;

        public String toString() {
            return "[" + this.name + "|" + this.startTime + SystemInfoUtil.COMMA + this.endTime + ", dur:" + ((this.endTime - this.startTime) / 1000000) + " ms ]";
        }
    }

    /* JADX INFO: renamed from: a */
    private long m17387a() {
        long j10 = 0;
        for (ProfileItem profileItem : this.f20112a) {
            j10 += profileItem.endTime - profileItem.startTime;
        }
        return j10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Task size:");
        sb2.append(this.f20112a.size());
        sb2.append(", Total execution time:");
        sb2.append((m17387a() / 1000000) + " ms");
        sb2.append("\n");
        Iterator<ProfileItem> it = this.f20112a.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            sb2.append("\n");
        }
        return sb2.toString();
    }
}
