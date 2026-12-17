package com.lxsun.trade.goldencoreintf;

public interface GoldenCore {
    void reset();
    int onDepth(boolean isBid, int price, int size, boolean snapshotCompleted, long currTime);
    void onTrade(int price, int size, boolean isBidAggressor, long currTime);
    QDResult onInterval(long currTime);
}
