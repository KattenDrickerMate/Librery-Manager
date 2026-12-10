package uy.KatzeTrinktMate.exception;

public class OperationCanceled extends  RuntimeException{
    public OperationCanceled(String message){
        super(message);
    }
}
