package com.resume.builder;

import com.resume.builder.ResumeData;
import com.resume.builder.exceptions.InvalidInputException;

public interface Renderable {
    String render(ResumeData data) throws InvalidInputException;
}
