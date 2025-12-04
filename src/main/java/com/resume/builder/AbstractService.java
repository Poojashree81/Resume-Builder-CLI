package com.resume.builder;

public abstract class AbstractService {
    protected String serviceName;
    public abstract void initialize();
    public abstract boolean validate();
}
