package main;

import model.Cliente;
import service.ClienteService;
import service.ClienteServiceImpl;

import java.util.Scanner;

public class RegistroCliente {
    public static void main(String[] args) {
        ClienteService clienteService = new ClienteServiceImpl();
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Registrar cliente");
        System.out.println("2. Actualizar cliente");
        int opcion = sc.nextInt();
        sc.nextLine();

        if (opcion == 1) {
            Cliente c = new Cliente();
            System.out.print("Nombres: ");
            c.setNombres(sc.nextLine());
            System.out.print("Apellidos: ");
            c.setApellidos(sc.nextLine());
            System.out.print("Celular: ");
            c.setCelular(sc.nextLine());

            clienteService.registrarCliente(c);
            System.out.println("Cliente registrado con éxito.");
        } else if (opcion == 2) {
            System.out.print("Ingrese ID del cliente a actualizar: ");
            int id = sc.nextInt(); sc.nextLine();

            Cliente c = clienteService.obtenerCliente(id);
            if (c != null) {
                System.out.print("Nuevo nombre: ");
                c.setNombres(sc.nextLine());
                System.out.print("Nuevo apellido: ");
                c.setApellidos(sc.nextLine());
                System.out.print("Nuevo celular: ");
                c.setCelular(sc.nextLine());

                clienteService.actualizarCliente(c);
                System.out.println("Cliente actualizado correctamente.");
            } else {
                System.out.println("Cliente no encontrado.");
            }
        }
    }
}

