package com.baidu.mapapi.map.offline;

import com.baidu.mapsdkplatform.comapi.map.C4086e;
import com.baidu.mapsdkplatform.comapi.map.C4091j;
import com.baidu.mapsdkplatform.comapi.map.C4092k;
import com.baidu.mapsdkplatform.comapi.map.C4093l;
import com.baidu.mapsdkplatform.comapi.map.C4094m;
import com.baidu.mapsdkplatform.comapi.map.InterfaceC4095n;
import com.baidu.platform.comapi.logstatistics.SDKLogFactory;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class MKOfflineMap {
    public static final int TYPE_DOWNLOAD_UPDATE = 0;
    public static final int TYPE_NETWORK_ERROR = 2;
    public static final int TYPE_NEW_OFFLINE = 6;
    public static final int TYPE_VER_UPDATE = 4;

    /* JADX INFO: renamed from: a */
    private C4092k f19223a;

    /* JADX INFO: renamed from: b */
    private MKOfflineMapListener f19224b;

    /* JADX INFO: renamed from: com.baidu.mapapi.map.offline.MKOfflineMap$a */
    public class C3840a implements InterfaceC4095n {
        public C3840a() {
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.InterfaceC4095n
        /* JADX INFO: renamed from: a */
        public void mo16965a(int i10, int i11) {
            if (i10 == 4) {
                ArrayList<MKOLUpdateElement> allUpdateInfo = MKOfflineMap.this.getAllUpdateInfo();
                if (allUpdateInfo != null) {
                    for (MKOLUpdateElement mKOLUpdateElement : allUpdateInfo) {
                        if (mKOLUpdateElement.update) {
                            MKOfflineMap.this.f19224b.onGetOfflineMapState(4, mKOLUpdateElement.cityID);
                        }
                    }
                    return;
                }
                return;
            }
            if (i10 == 6) {
                MKOfflineMap.this.f19224b.onGetOfflineMapState(6, i11);
                return;
            }
            if (i10 == 8) {
                MKOfflineMap.this.f19224b.onGetOfflineMapState(0, i11 >> 8);
            } else if (i10 == 10) {
                MKOfflineMap.this.f19224b.onGetOfflineMapState(2, i11);
            } else {
                if (i10 != 12) {
                    return;
                }
                MKOfflineMap.this.f19223a.m17753a(true, false);
            }
        }
    }

    public void destroy() {
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "1", null);
        this.f19223a.m17763f(0);
        this.f19223a.m17756b((InterfaceC4095n) null);
        this.f19223a.m17755b();
        C4086e.m17734a();
    }

    public ArrayList<MKOLUpdateElement> getAllUpdateInfo() {
        ArrayList<C4094m> arrayListM17759d = this.f19223a.m17759d();
        if (arrayListM17759d == null) {
            return null;
        }
        ArrayList<MKOLUpdateElement> arrayList = new ArrayList<>();
        Iterator<C4094m> it = arrayListM17759d.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getUpdatElementFromLocalMapElement(it.next().m17765a()));
        }
        return arrayList;
    }

    public ArrayList<MKOLSearchRecord> getHotCityList() {
        ArrayList<C4091j> arrayListM17761e = this.f19223a.m17761e();
        if (arrayListM17761e == null) {
            return null;
        }
        ArrayList<MKOLSearchRecord> arrayList = new ArrayList<>();
        Iterator<C4091j> it = arrayListM17761e.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getSearchRecordFromLocalCityInfo(it.next()));
        }
        return arrayList;
    }

    public ArrayList<MKOLSearchRecord> getOfflineCityList() {
        ArrayList<C4091j> arrayListM17757c = this.f19223a.m17757c();
        if (arrayListM17757c == null) {
            return null;
        }
        ArrayList<MKOLSearchRecord> arrayList = new ArrayList<>();
        Iterator<C4091j> it = arrayListM17757c.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getSearchRecordFromLocalCityInfo(it.next()));
        }
        return arrayList;
    }

    public MKOLUpdateElement getUpdateInfo(int i10) {
        C4094m c4094mM17754b = this.f19223a.m17754b(i10);
        if (c4094mM17754b == null) {
            return null;
        }
        return OfflineMapUtil.getUpdatElementFromLocalMapElement(c4094mM17754b.m17765a());
    }

    @Deprecated
    public int importOfflineData(boolean z10) {
        ArrayList<C4094m> arrayListM17759d = this.f19223a.m17759d();
        int size = arrayListM17759d != null ? arrayListM17759d.size() : 0;
        int i10 = size;
        this.f19223a.m17753a(z10, true);
        ArrayList<C4094m> arrayListM17759d2 = this.f19223a.m17759d();
        if (arrayListM17759d2 != null) {
            size = arrayListM17759d2.size();
        }
        return size - i10;
    }

    public boolean init(MKOfflineMapListener mKOfflineMapListener) {
        C4086e.m17736c();
        C4092k c4092kM17747f = C4092k.m17747f();
        this.f19223a = c4092kM17747f;
        if (c4092kM17747f == null) {
            return false;
        }
        c4092kM17747f.m17751a(new C3840a());
        this.f19224b = mKOfflineMapListener;
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "0", null);
        return true;
    }

    public boolean pause(int i10) {
        HashMap map = new HashMap();
        map.put("I", Integer.valueOf(i10));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "4", map);
        return this.f19223a.m17762e(i10);
    }

    public boolean remove(int i10) {
        HashMap map = new HashMap();
        map.put("I", Integer.valueOf(i10));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "5", map);
        return this.f19223a.m17758c(i10);
    }

    public ArrayList<MKOLSearchRecord> searchCity(String str) {
        ArrayList<C4091j> arrayListM17750a = this.f19223a.m17750a(str);
        if (arrayListM17750a == null) {
            return null;
        }
        ArrayList<MKOLSearchRecord> arrayList = new ArrayList<>();
        Iterator<C4091j> it = arrayListM17750a.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getSearchRecordFromLocalCityInfo(it.next()));
        }
        return arrayList;
    }

    public boolean start(int i10) {
        int i11;
        HashMap map = new HashMap();
        if (this.f19223a == null) {
            map.put("I", "null");
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, map);
            return false;
        }
        map.put("I", Integer.valueOf(i10));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, map);
        if (this.f19223a.m17759d() != null) {
            Iterator<C4094m> it = this.f19223a.m17759d().iterator();
            while (it.hasNext()) {
                C4093l c4093l = it.next().f20478a;
                if (c4093l.f20466a == i10) {
                    if (c4093l.f20475j || (i11 = c4093l.f20477l) == 2 || i11 == 3 || i11 == 6) {
                        return this.f19223a.m17760d(i10);
                    }
                    return false;
                }
            }
        }
        return this.f19223a.m17752a(i10);
    }

    public boolean update(int i10) {
        HashMap map = new HashMap();
        if (this.f19223a == null) {
            map.put("I", "null");
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "3", map);
            return false;
        }
        map.put("I", Integer.valueOf(i10));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "3", map);
        if (this.f19223a.m17759d() != null) {
            Iterator<C4094m> it = this.f19223a.m17759d().iterator();
            while (it.hasNext()) {
                C4093l c4093l = it.next().f20478a;
                if (c4093l.f20466a == i10) {
                    if (!c4093l.f20475j) {
                        break;
                    }
                    return this.f19223a.m17764g(i10);
                }
            }
        }
        return false;
    }

    @Deprecated
    public int importOfflineData() {
        return importOfflineData(false);
    }
}
