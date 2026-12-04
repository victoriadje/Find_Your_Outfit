package com.outfitgen.interface_adapter.save_preferences;

public class SaveToFolderState {

    private String successMessage;
    private String savingError;

    public String getMessage() {
        return successMessage;
    }

    public void setMessage(String successMessage) {
        this.successMessage = successMessage;
    }

    public String getError() {
        return savingError;
    }

    public void setError(String error) {
        this.savingError = error;
    }
}
