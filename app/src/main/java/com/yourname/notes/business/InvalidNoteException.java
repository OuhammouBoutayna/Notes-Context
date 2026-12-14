package com.yourname.notes.business;

public class InvalidNoteException extends Exception {

    public enum Reason { TITLE_EMPTY, TITLE_TAKEN, DESCRIPTION_TOO_LONG }

    public InvalidNoteException(Reason reason) {
        super(reason.name());
    }
}