
package com.aula.model.application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

import com.aula.model.entities.Reservation;
import com.aula.model.exceptions.DomainException;

public class Program {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        try {
            System.out.println("Room number: ");
            int number = sc.nextInt();
            System.out.println("Check in date dd/MM/yyyy: ");
            Date checkIn = sdf.parse(sc.next());
            System.out.println("Check out date dd/MM/yyyy: ");
            Date checkOut = sdf.parse(sc.next());

            Reservation reservation = new Reservation(number, checkIn, checkOut);

            System.out.println("Enter the data to update the reservation");
            System.out.println("Check in date dd/MM/yyyy: ");
            checkIn = sdf.parse(sc.next());
            System.out.println("Check out date dd/MM/yyyy: ");
            checkOut = sdf.parse(sc.next());

            reservation.updateDates(checkIn, checkOut);
            System.out.println("Reservation: " + reservation);
        }
        catch(ParseException e)
        {
            System.out.println("invalid date format"); //exceptions sao erros esperados que precisma de tratamento
        }
        catch (DomainException e){
            System.out.println("Error in reservation: " + e.getMessage());
        }
        catch (RuntimeException e){
            System.out.println("Unexpected error"); // a ideia e corrigir o codigo e nao tratar
        }
        finally{
            sc.close();
        }


    }
}
