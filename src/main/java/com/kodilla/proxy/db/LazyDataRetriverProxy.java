package com.kodilla.proxy.db;

public class LazyDataRetriverProxy implements DbDataRetriver{
    private DbDataRetriver dbDataRetriver;

    @Override
    public int getFirstValue() throws InterruptedException {
        if(dbDataRetriver == null)
            dbDataRetriver = new PostgresDataRetriver();
        return dbDataRetriver.getFirstValue();
    }

    @Override
    public int getSecondValue() throws InterruptedException {
        if(dbDataRetriver == null)
            dbDataRetriver = new PostgresDataRetriver();
        return dbDataRetriver.getSecondValue();
    }

    @Override
    public int getThirdValue() throws InterruptedException {
        if(dbDataRetriver == null)
            dbDataRetriver = new PostgresDataRetriver();
        return dbDataRetriver.getThirdValue();
    }
}
