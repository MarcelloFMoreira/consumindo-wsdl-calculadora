package br.com.fiap;

import br.com.fiap3espv.stubclasses.Operation;
import br.com.fiap3espv.stubclasses.SumService;
import jakarta.xml.ws.Service;

import javax.xml.namespace.QName;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Scanner;

public class CalcApp {
    public static void main(String[] args) throws MalformedURLException {
        final String WSDL = "http://localhost:8080/calculadora/soma?wsdl";
        final String TARGET = "http://service.fiap.com.br/";
        final String NAME = "SumService";


        URL url = new URL(WSDL);
        QName qName = new QName(TARGET, NAME);
        Service service = Service.create(url, qName);
        Operation soma = service.getPort(Operation.class);

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite valor 1: ");
        double num1 = scanner.nextDouble();

        System.out.println("Digite valor 2: ");
        double num2 = scanner.nextDouble();

        double result = soma.calculate(num1,num2);
        System.out.println(soma.showResult(num1,num2,result));


    }
}
