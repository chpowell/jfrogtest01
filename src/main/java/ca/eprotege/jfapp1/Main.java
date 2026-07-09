package ca.eprotege.jfapp1;

import org.apache.commons.lang3.StringUtils;

public class Main {

   public static void main(String[] args) {

      String text = " Project with Printer class. ";
      Printer.printMessage(StringUtils.trim(text));
   }
}

