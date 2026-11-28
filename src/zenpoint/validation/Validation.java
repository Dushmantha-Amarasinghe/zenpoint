package zenpoint.validation;

public enum Validation {

  EMAIL(){
      @Override
      public String Validate(){
          return "^[a-zA-Z0-9_!#$%&amp;'*+/=?`{|}~^.-]+@[a-zA-Z0-9.-]+$";
      }
  },
  MOBILE(){
      @Override
      public String Validate(){
          return "^(0{1})(7{1})([1|2||4|5|6|7|8]{1})([0-9]{7})";
      }
  },
  PASSWORD(){
      @Override
      public String Validate(){
          return "^.*(?=.{4,})(?=..*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=]).*$";
      }
  },
  PRICE(){
      @Override
      public String Validate(){
          return "^(\\d{1,3}(,\\d{3})+|\\d+)(\\.\\d{2})?(/=)?$";
      }
      
  },
  QUANTITY(){
      @Override
      public String Validate(){
          return "^[1-9]\\d*$";
      }
  },
  BARCODE(){
      @Override
      public String Validate(){
          return "^\\d{8,20}$";
      }
  };
  
  public String Validate(){
      return "";
  }
}
