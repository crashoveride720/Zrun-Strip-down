package p434k9;

import com.clj.fastble.data.BleDevice;
import java.util.HashMap;
import p410j9.C14804a;
import p556p9.C17430b;

/* JADX INFO: renamed from: k9.b */
/* JADX INFO: loaded from: classes3.dex */
public class C15270b {

    /* JADX INFO: renamed from: a */
    public final C17430b<String, C15269a> f82598a = new C17430b<>(C14804a.m76725g().m76732h());

    /* JADX INFO: renamed from: b */
    public final HashMap<String, C15269a> f82599b = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public synchronized void m79025a(C15269a c15269a) {
        if (c15269a == null) {
            return;
        }
        if (!this.f82598a.containsKey(c15269a.m79015B())) {
            this.f82598a.put(c15269a.m79015B(), c15269a);
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized C15269a m79026b(BleDevice bleDevice) {
        C15269a c15269a;
        c15269a = new C15269a(bleDevice);
        if (!this.f82599b.containsKey(c15269a.m79015B())) {
            this.f82599b.put(c15269a.m79015B(), c15269a);
        }
        return c15269a;
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m79027c(C15269a c15269a) {
        if (c15269a == null) {
            return;
        }
        if (this.f82598a.containsKey(c15269a.m79015B())) {
            this.f82598a.remove(c15269a.m79015B());
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m79028d(C15269a c15269a) {
        if (c15269a == null) {
            return;
        }
        if (this.f82599b.containsKey(c15269a.m79015B())) {
            this.f82599b.remove(c15269a.m79015B());
        }
    }
}
