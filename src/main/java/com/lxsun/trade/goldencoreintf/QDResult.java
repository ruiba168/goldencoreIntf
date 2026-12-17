package com.lxsun.trade.goldencoreintf;

public class QDResult {
    public int askCQD;
    public int bidCQD;
    public int askCVD;
    public int bidCVD;

    public QDResult(int askCQD, int bidCQD, int askCVD, int bidCVD) {
        this.askCQD = askCQD;
        this.bidCQD = bidCQD;
        this.askCVD = askCVD;
        this.bidCVD = bidCVD;
    }

    public int getAskCQD() {return askCQD;}
    public int getBidCQD() {return bidCQD;}
    public int getAskCVD() {return askCVD;}
    public int getBidCVD() {return bidCVD;}
    public int getCQD() {return askCQD + bidCQD;}
}
