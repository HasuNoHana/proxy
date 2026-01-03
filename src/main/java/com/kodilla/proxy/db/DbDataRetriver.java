package com.kodilla.proxy.db;

public interface DbDataRetriver {
    int getFirstValue() throws InterruptedException;
    int getSecondValue() throws InterruptedException;
    int getThirdValue() throws InterruptedException;
}
