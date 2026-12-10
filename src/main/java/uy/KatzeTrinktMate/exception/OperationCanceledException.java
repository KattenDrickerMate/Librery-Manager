package uy.KatzeTrinktMate.exception;

public class OperationCanceledException extends  RuntimeException{
    public OperationCanceledException(String message){
        super(message);
    }
}
