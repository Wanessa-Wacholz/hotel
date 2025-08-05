package extra;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.Toast;

import java.io.ByteArrayInputStream;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FuncoesExtra {
    public String testarSenha(String senha) {
        if (senha.length() < 8) {
            return "Senha pequena";
        }
        boolean achouNumero = false, achouMaiuscula = false,
                achouMinuscula = false, achouSimbolo = false;
        for (char c : senha.toCharArray()) {
            if (c >= '0' && c <= '9') {
                achouNumero = true;
            } else if (c >= 'A' && c <= 'Z') {
                achouMaiuscula = true;
            } else if (c >= 'a' && c <= 'z') {
                achouMinuscula = true;
            } else {
                achouSimbolo = true;
            }
        }
        if (!achouMaiuscula) {
            return "A senha não contem caracteres maiusculos";
        } else if (!achouMinuscula) {
            return "A senha não contem caracteres minusculos";
        } else if (!achouNumero) {
            return "A senha não contem numeros";
        } else if (!achouSimbolo) {
            return "A senha não contem caracteres especiais";
        }
        return "ok";
    }

    // this method return true if the passed phone number is
    // valid as per the region specified
    /*public static boolean isPhoneNumberValid(String phone) {
        // creating an instance of PhoneNumber Utility class
        PhoneNumberUtil phoneUtil
                = PhoneNumberUtil.getInstance();

        // creating a variable of type PhoneNumber
        PhoneNumber phoneNumber = null;

        try {
            // the parse method parses the string and
            // returns a PhoneNumber in the format of
            // specified region
            phoneNumber = phoneUtil.parse(phone, "IN");

            // this statement prints the type of the phone
            // number
            System.out.println(
                    "\nType: "
                    + phoneUtil.getNumberType(phoneNumber));
        } catch (NumberParseException e) {

            // if the phoneUtil is unable to parse any phone
            // number an exception occurs and gets caught in
            // this block
            System.out.println(
                    "Unable to parse the given phone number: "
                    + phone);
            e.printStackTrace();
        }

        // return the boolean value of the validation
        // performed
        return phoneUtil.isValidNumber(phoneNumber);
    }*/

    /*public int calendario(int mes, int ano){
        int retorno;
        switch(mes){
            case 1, 3, 5, 7, 8, 10, 12:
                retorno = 31;
                break;
            case 2:
                if(ano%4 == 0){
                    retorno = 29;
                }else{
                    retorno = 28;
                }
                break;
            case 4, 6, 9, 11:
                retorno = 30;
            default:
                retorno = 0;
        }
        return retorno;
    }*/

    public boolean testarEmail(String email) {
        boolean isEmailIdValid = false;
        if (email != null && email.length() > 0) {
            String expression = "^[\\w\\.-]+@([\\w\\-]+\\.)+[A-Z]{2,4}$";
            Pattern pattern = Pattern.compile(expression, Pattern.CASE_INSENSITIVE);
            Matcher matcher = pattern.matcher(email);
            if (matcher.matches()) {
                isEmailIdValid = true;
            }
        }
        return isEmailIdValid;
    }

    public boolean calcularMaioridade(Date nascimento) {
        Date dataAtual = new Date();
        SimpleDateFormat y = new SimpleDateFormat("yyyy");
        SimpleDateFormat m = new SimpleDateFormat("MM");
        SimpleDateFormat d = new SimpleDateFormat("dd");

        boolean retorno = true;
        int ano1 = Integer.parseInt(y.format(nascimento));
        int ano2 = Integer.parseInt(y.format(dataAtual));
        int idade = ano2 - ano1;

        int mes1 = Integer.parseInt(m.format(nascimento));
        int mes2 = Integer.parseInt(m.format(dataAtual));

        int dia1 = Integer.parseInt(d.format(nascimento));
        int dia2 = Integer.parseInt(d.format(dataAtual));

        if (mes2 < mes1) {
            idade--;
            System.out.println("mes " + mes2 + " menor que " + mes1);
        } else if (mes2 == mes1) {
            System.out.println("mes " + mes2 + " igual que " + mes1);
            if (dia2 < dia1) {
                idade--;
            }
        } else if (dia2 >= dia1) {
            idade = idade;
        }
        if (idade < 18) {
            retorno = false;
        }

        return retorno;
    }

    public int calculaDisponibilidade(Time horaEntrada){
        Date dataAtual = new Date();
        SimpleDateFormat h = new SimpleDateFormat("HH");
        SimpleDateFormat m = new SimpleDateFormat("mm");

        int retorno = -1;
        int h1 = Integer.parseInt(h.format(horaEntrada));
        int h2 = Integer.parseInt(h.format(dataAtual));
        System.out.println("h1 " + h1 + "h2 " + h2);
        int m1 = Integer.parseInt(m.format(horaEntrada));
        int m2 = Integer.parseInt(m.format(dataAtual));
        System.out.println("m1 " + m1 + "m2 " + m2);

        if (h1 == h2) {
            System.out.println("horas iguais");
            retorno = 0;
        } else if (h1 >= h2) {
            System.out.println("h1 " + h1 + "maior q h2 " + h2);
            retorno = 1;
        } else if (h1 <= h2) {
            System.out.println("h1 " + h1 + "menor q h2 " + h2);
            retorno = 2;
        }

        return retorno;


    }

    public Bitmap ByteArraytoBitmap(byte[] byteArray){
        ByteArrayInputStream arrayInputStream = new ByteArrayInputStream(byteArray);
        Bitmap bitmap = BitmapFactory.decodeStream(arrayInputStream);
        return bitmap;
    }

    public Date dataFormatada(Date dia){
        DateFormat formatter = new java.text.SimpleDateFormat("dd/MM/yyyy");
        try{
            dia = formatter.parse(dia.toString());
        }catch(ParseException e){
            dia = null;
        }
        return dia;
    }

}
