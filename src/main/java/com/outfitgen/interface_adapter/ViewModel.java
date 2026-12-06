package com.outfitgen.interface_adapter;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

/**
 * ViewModel base that provides state management and observer support.
 * @param <T> the type of state managed by the ViewModel
 */
public abstract class ViewModel<T> {
    private final PropertyChangeSupport support = new PropertyChangeSupport(this);
    private T state;
    private final String viewName;

    public ViewModel(String viewName) {
        this.viewName = viewName;
    }

    public String getViewName() {
        return viewName;
    }

    //getState returns the current State object stored in View Model
    public T getState() {
        return state;
    }
    public void setState(T state) {
        this.state = state;
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        this.support.addPropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(
            PropertyChangeListener listener) {
        support.removePropertyChangeListener(listener);
    }

    // This gets called by the Presenter when it is done updating the RecommendFitViewModel. (Note that this delegates to a helper method.)
    public void firePropertyChanged() {
        this.support.firePropertyChange("state", null, this.state);
    }
}
