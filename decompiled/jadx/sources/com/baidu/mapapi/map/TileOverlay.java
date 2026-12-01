package com.baidu.mapapi.map;

import android.util.Log;
import com.baidu.mapapi.common.Logger;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes2.dex */
public final class TileOverlay {

    /* JADX INFO: renamed from: a */
    private static final String f19056a = "TileOverlay";

    /* JADX INFO: renamed from: b */
    private static int f19057b;

    /* JADX INFO: renamed from: c */
    BaiduMap f19058c;

    /* JADX INFO: renamed from: g */
    private TileProvider f19062g;

    /* JADX INFO: renamed from: e */
    private HashMap<String, Tile> f19060e = new HashMap<>();

    /* JADX INFO: renamed from: f */
    private HashSet<String> f19061f = new HashSet<>();

    /* JADX INFO: renamed from: d */
    private ExecutorService f19059d = Executors.newFixedThreadPool(1);

    /* JADX INFO: renamed from: com.baidu.mapapi.map.TileOverlay$a */
    public class RunnableC3825a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f19063a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f19064b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f19065c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f19066d;

        public RunnableC3825a(int i10, int i11, int i12, String str) {
            this.f19063a = i10;
            this.f19064b = i11;
            this.f19065c = i12;
            this.f19066d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Tile tile = ((FileTileProvider) TileOverlay.this.f19062g).getTile(this.f19063a, this.f19064b, this.f19065c);
            if (tile == null) {
                Log.e(TileOverlay.f19056a, "FileTile pic is null");
            } else if (tile.width == 256 && tile.height == 256) {
                TileOverlay.this.m16905a(this.f19063a + JNISearchConst.LAYER_ID_DIVIDER + this.f19064b + JNISearchConst.LAYER_ID_DIVIDER + this.f19065c, tile);
            } else {
                Log.e(TileOverlay.f19056a, "FileTile pic must be 256 * 256");
            }
            TileOverlay.this.f19061f.remove(this.f19066d);
        }
    }

    public TileOverlay(BaiduMap baiduMap, TileProvider tileProvider) {
        this.f19058c = baiduMap;
        this.f19062g = tileProvider;
    }

    /* JADX INFO: renamed from: b */
    private synchronized Tile m16906b(String str) {
        if (!this.f19060e.containsKey(str)) {
            return null;
        }
        Tile tile = this.f19060e.get(str);
        this.f19060e.remove(str);
        return tile;
    }

    /* JADX INFO: renamed from: c */
    private synchronized boolean m16908c(String str) {
        return this.f19061f.contains(str);
    }

    /* JADX INFO: renamed from: a */
    public Tile m16909a(int i10, int i11, int i12) {
        String str = i10 + JNISearchConst.LAYER_ID_DIVIDER + i11 + JNISearchConst.LAYER_ID_DIVIDER + i12;
        Tile tileM16906b = m16906b(str);
        if (tileM16906b != null) {
            return tileM16906b;
        }
        BaiduMap baiduMap = this.f19058c;
        if (baiduMap != null && f19057b == 0) {
            WinRound winRound = baiduMap.getMapStatus().f18553c.f20505j;
            f19057b = (((winRound.right - winRound.left) / 256) + 2) * (((winRound.bottom - winRound.top) / 256) + 2);
        }
        if (this.f19060e.size() > f19057b) {
            m16910b();
        }
        if (m16908c(str) || this.f19059d.isShutdown()) {
            return null;
        }
        try {
            m16904a(str);
            this.f19059d.execute(new RunnableC3825a(i10, i11, i12, str));
            return null;
        } catch (RejectedExecutionException unused) {
            Log.e(f19056a, "ThreadPool excepiton");
            return null;
        } catch (Exception unused2) {
            Log.e(f19056a, "fileDir is not legal");
            return null;
        }
    }

    public boolean clearTileCache() {
        BaiduMap baiduMap = this.f19058c;
        if (baiduMap == null) {
            return false;
        }
        return baiduMap.m16693a();
    }

    public void removeTileOverlay() {
        BaiduMap baiduMap = this.f19058c;
        if (baiduMap == null) {
            return;
        }
        baiduMap.m16692a(this);
    }

    /* JADX INFO: renamed from: c */
    public void m16911c() {
        this.f19059d.shutdownNow();
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m16910b() {
        Logger.logE(f19056a, "clearTaskSet");
        this.f19061f.clear();
        this.f19060e.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m16905a(String str, Tile tile) {
        this.f19060e.put(str, tile);
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m16904a(String str) {
        this.f19061f.add(str);
    }
}
