
package zenpoint.validation;

import javax.swing.JOptionPane;

public class Validator {
    public static boolean isEmailValid(String value){
        if(value.isBlank()){
            JOptionPane.showMessageDialog(null, "Email input can not be empty",
                    "Email Validation",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }else if(!value.matches(Validation.EMAIL.Validate())){
            JOptionPane.showMessageDialog(null, "Enter valid Email Address",
                    "Email Validation",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
        
    }
    
    public static boolean isMobileValid(String value){
        if(value.isBlank()){
            JOptionPane.showMessageDialog(null, "Mobile field can not be empty",
                    "Moblie validation",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }else if(!value.matches(Validation.MOBILE.Validate())){
            JOptionPane.showMessageDialog(null, "Enter valid mobile number",
                    "Moblie validation",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
    public static boolean isPriceValid(String value){
        if(value.isBlank()){
            JOptionPane.showMessageDialog(null, "Price field can not be empty",
                    "Price validation",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }else if(!value.matches(Validation.PRICE.Validate())){
            JOptionPane.showMessageDialog(null, "Enter valid price",
                    "Price validation",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
    public static boolean isQuantityValid(String value){
        if(value.isBlank()){
            JOptionPane.showMessageDialog(null, "Quantity field can not be empty",
                    "Quantity validation",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }else if(!value.matches(Validation.QUANTITY.Validate())){
            JOptionPane.showMessageDialog(null, "Enter valid qunatity",
                    "Quantity validation",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
    public static boolean isBarcodeValid(String value){
        if(value.isBlank()){
            JOptionPane.showMessageDialog(null, "Barcode field can not be empty",
                    "Barcode validation",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }else if(!value.matches(Validation.QUANTITY.Validate())){
            JOptionPane.showMessageDialog(null, "Enter valid Barcode",
                    "Barcode validation",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
    
    public static boolean isPasswordValid(String value){
        if(value.isBlank()){
            JOptionPane.showMessageDialog(null, "Password field can not be empty","Password validation", JOptionPane.WARNING_MESSAGE);
            return false;
        }else if(!value.matches(Validation.PASSWORD.Validate())){
            JOptionPane.showMessageDialog(null, "Password must include the following characters. \n"
                    +"At least one lowercase \n"
                    +"At least one uppercase \n"
                    +"A special character \n"
                    +"At least one digit. \n"
                    +"The password must be greater than 4 and less than 8 characters",
                    "Password validation",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
    
    public static boolean isInputFieldValid(String value){
        if(value.isBlank()){
            JOptionPane.showMessageDialog(null,
                    "Input field can't be empty",
                    "Validation Message",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
    
    public static boolean isSelectedItemValid(int value){
        if(value == 0){
            JOptionPane.showMessageDialog(null,
                    "Please select a valid option",
                    "Validation Message",
                    JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
}
