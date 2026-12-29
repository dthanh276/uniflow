package com.harry.uniflow;

public class DuplicateSubjectException extends RuntimeException{
    public DuplicateSubjectException(String code){
        super("Subject already exists: "+code);
    }
    
}
