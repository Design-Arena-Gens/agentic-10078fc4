package com.farm.dto.response;

public class AnalyticsSummaryResponse {

    private long totalGoats;
    private long does;
    private long bucks;
    private long kids;
    private long pregnantDoes;
    private double totalIncome;
    private double totalExpense;
    private double netIncome;
    private long upcomingFeedSchedules;
    private long recentHealthEvents;

    public AnalyticsSummaryResponse(long totalGoats, long does, long bucks, long kids, long pregnantDoes,
                                    double totalIncome, double totalExpense, double netIncome,
                                    long upcomingFeedSchedules, long recentHealthEvents) {
        this.totalGoats = totalGoats;
        this.does = does;
        this.bucks = bucks;
        this.kids = kids;
        this.pregnantDoes = pregnantDoes;
        this.totalIncome = totalIncome;
        this.totalExpense = totalExpense;
        this.netIncome = netIncome;
        this.upcomingFeedSchedules = upcomingFeedSchedules;
        this.recentHealthEvents = recentHealthEvents;
    }

    public long getTotalGoats() {
        return totalGoats;
    }

    public long getDoes() {
        return does;
    }

    public long getBucks() {
        return bucks;
    }

    public long getKids() {
        return kids;
    }

    public long getPregnantDoes() {
        return pregnantDoes;
    }

    public double getTotalIncome() {
        return totalIncome;
    }

    public double getTotalExpense() {
        return totalExpense;
    }

    public double getNetIncome() {
        return netIncome;
    }

    public long getUpcomingFeedSchedules() {
        return upcomingFeedSchedules;
    }

    public long getRecentHealthEvents() {
        return recentHealthEvents;
    }
}
