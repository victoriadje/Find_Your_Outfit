package com.outfitgen.view;

import com.outfitgen.interface_adapter.signup.SignupController;
import com.outfitgen.interface_adapter.signup.SignupState;
import com.outfitgen.interface_adapter.signup.SignupViewModel;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.JTextComponent;

import java.awt.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.function.Consumer;


/**
 * The View for the Signup Use Case.
 */
public class SignupView extends JPanel implements PropertyChangeListener {

  private final SignupViewModel signupViewModel;
  private final JTextField usernameInputField = new JTextField(15);
  private final JPasswordField passwordInputField = new JPasswordField(15);
  private final JPasswordField repeatPasswordInputField = new JPasswordField(15);

  private SignupController signupController;

  private final JButton signUp;
  private final JButton toLogin;

  public SignupView(SignupViewModel signupViewModel) {

    this.signupViewModel = signupViewModel;
    this.signupViewModel.addPropertyChangeListener(this);

    final JLabel title = new JLabel(SignupViewModel.TITLE_LABEL);
    title.setAlignmentX(Component.CENTER_ALIGNMENT);

    final LabelTextPanel usernameInfo = new LabelTextPanel(
        new JLabel(SignupViewModel.USERNAME_LABEL), usernameInputField);

    final LabelTextPanel passwordInfo = new LabelTextPanel(
        new JLabel(SignupViewModel.PASSWORD_LABEL), passwordInputField);

    final LabelTextPanel repeatPasswordInfo = new LabelTextPanel(
        new JLabel(SignupViewModel.REPEAT_PASSWORD_LABEL), repeatPasswordInputField);

    final JPanel buttons = new JPanel();
    toLogin = new JButton(SignupViewModel.TO_LOGIN_BUTTON_LABEL);
    buttons.add(toLogin);

    signUp = new JButton(SignupViewModel.SIGNUP_BUTTON_LABEL);
    buttons.add(signUp);

    signUp.addActionListener(evt -> {
      final SignupState currentState = signupViewModel.getState();
      signupController.execute(
          currentState.getUsername(),
          currentState.getPassword(),
          currentState.getRepeatPassword()
      );
    });

    toLogin.addActionListener(evt -> {
      signupController.switchToLoginView();
    });
    addUsernameListener();
    addPasswordListener();
    addRepeatPasswordListener();

    this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

    this.add(title);
    this.add(usernameInfo);
    this.add(passwordInfo);
    this.add(repeatPasswordInfo);
    this.add(buttons);
  }

  private void addUsernameListener() {
    addDocumentListener(usernameInputField, state -> state.setUsername(usernameInputField.getText()));
  }

  private void addPasswordListener() {
    addDocumentListener(passwordInputField, state -> state.setPassword(new String(passwordInputField.getPassword())));
  }

  private void addRepeatPasswordListener() {
    addDocumentListener(repeatPasswordInputField,
        state -> state.setRepeatPassword(new String(repeatPasswordInputField.getPassword())));
  }

  private boolean updatingFields = false;

  private void addDocumentListener(JTextComponent field, Consumer<SignupState> stateUpdater) {
    field.getDocument().addDocumentListener(new DocumentListener() {
                                              private void updateState() {
                                                if (updatingFields) {
                                                  return;
                                                }
                                                final SignupState currentState = signupViewModel.getState();
                                                stateUpdater.accept(currentState);
                                                signupViewModel.setState(currentState);
                                              }

                                              @Override
                                              public void insertUpdate(DocumentEvent e) {
                                                updateState();
                                              }

                                              @Override
                                              public void removeUpdate(DocumentEvent e) {
                                                updateState();
                                              }

                                              @Override
                                              public void changedUpdate(DocumentEvent e) {
                                                updateState();
                                              }
                                            }
    );
  }

  @Override
  public void propertyChange(PropertyChangeEvent evt) {
    final SignupState state = (SignupState) evt.getNewValue();
    setFields(state);
    if (state.getUsernameError() != null) {
      JOptionPane.showMessageDialog(this, signupViewModel.getState().getUsernameError());
    }
  }

  private void setFields(SignupState state) {
    updatingFields = true;
    try {
      usernameInputField.setText(state.getUsername());
      passwordInputField.setText(state.getPassword());
      repeatPasswordInputField.setText(state.getRepeatPassword());
    } finally {
      updatingFields = false;
    }
  }

  public void setSignupController(SignupController controller) {
    this.signupController = controller;
  }
}
