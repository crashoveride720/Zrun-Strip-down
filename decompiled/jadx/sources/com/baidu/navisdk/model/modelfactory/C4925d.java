package com.baidu.navisdk.model.modelfactory;

import com.baidu.navisdk.model.datastruct.C4910p;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.model.modelfactory.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4925d extends AbstractC4922a {

    /* JADX INFO: renamed from: a */
    private ArrayList<C4910p> f23619a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    private ArrayList<C4910p> f23620b = new ArrayList<>();

    public String toString() {
        StringBuilder sb2 = new StringBuilder("\nOfflineDataModel{");
        if (this.f23619a == null) {
            sb2.append("\n\tmUnDownloadList is null!!!");
        } else {
            sb2.append("\n\tmUnDownloadList: ");
            for (C4910p c4910p : this.f23619a) {
                sb2.append("\n\t\t");
                sb2.append(c4910p);
            }
        }
        if (this.f23620b == null) {
            sb2.append("\n\n\tmDownloadedList is null!!!");
        } else {
            sb2.append("\n\n\tmDownloadedList: ");
            for (C4910p c4910p2 : this.f23620b) {
                sb2.append("\n\t\t");
                sb2.append(c4910p2);
            }
        }
        sb2.append("\n}");
        return sb2.toString();
    }
}
