package com.baidu.tts;

import com.baidu.tts.InterfaceC8046j3;
import com.baidu.tts.InterfaceCallableC8053k3;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: com.baidu.tts.l3 */
/* JADX INFO: loaded from: classes3.dex */
public class C8059l3<A extends InterfaceCallableC8053k3<A, R>, R extends InterfaceC8046j3> {

    /* JADX INFO: renamed from: a */
    public final ConcurrentMap<A, Future<R>> f38998a = new ConcurrentHashMap();

    /* JADX WARN: Code duplicated, block: B:17:0x0074  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.concurrent.Future] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, java.util.concurrent.FutureTask] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX INFO: renamed from: a */
    public R m42988a(A a10) throws Exception {
        ?? futureTask;
        A next;
        Iterator<A> it = this.f38998a.keySet().iterator();
        do {
            futureTask = 0;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (a10.compareTo(next) != 0);
        Future<R> future = next != null ? this.f38998a.get(next) : null;
        if (future != null) {
            LoggerProxy.m42870d("Memorizer", "+ get f=" + future);
            R r10 = future.get();
            LoggerProxy.m42870d("Memorizer", "- get f=" + future);
            if (r10.mo42965a()) {
                futureTask = future;
            } else {
                LoggerProxy.m42870d("Memorizer", "arg invalid r=" + r10);
                this.f38998a.remove(next);
            }
        } else {
            futureTask = future;
        }
        if (futureTask == 0) {
            futureTask = new FutureTask(a10);
            Future<R> futurePutIfAbsent = this.f38998a.putIfAbsent(a10, (Future<R>) futureTask);
            if (futurePutIfAbsent == null) {
                LoggerProxy.m42870d("Memorizer", "+ run f=" + futureTask);
                futureTask.run();
                LoggerProxy.m42870d("Memorizer", "- run f=" + futureTask);
            } else {
                futureTask = futurePutIfAbsent;
            }
        }
        try {
            return (R) futureTask.get();
        } catch (ExecutionException e10) {
            this.f38998a.remove(a10, futureTask);
            throw ((Exception) e10.getCause());
        } catch (Exception e11) {
            this.f38998a.remove(a10, futureTask);
            throw e11;
        }
    }
}
