package employee_management_system;

import java.util.Scanner;

import entites.Employee;
import entites.EmployeeService;
import enums.Role;

public class Main {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		Employee e=new Employee();
		EmployeeService es = new EmployeeService();
		
	boolean running = true;
	
	
while(running) {
	
	System.out.println("\n=== SISTEMA DE FUNCIONÁRIOS ===\n");
	System.out.println("Escolha uma opção:");
	System.out.println("1 - Listar todos os funcionários");
	System.out.println("2 - Buscar funcionário por ID");
	System.out.println("3 - Adicionar funcionário");
	System.out.println("4 - Inativar funcionário");
	System.out.println("0 - Sair");
	System.out.println();
	System.out.print("\nOpção: ");
	int option = sc.nextInt();
	
	
	
	switch(option) {
	

    case 1:
        System.out.println("\nLista de funcionários:");
        es.listAll();
        break;

    case 2:
        System.out.print("Digite o ID do funcionário: ");
      
       int searchId=sc.nextInt();
       sc.nextLine();
       
       Employee w = es.findByIdemployee(searchId);

       if (w == null) {
           System.out.println("\n Funcionário não encontrado.\n");
       } else {
           System.out.println(
        		 "\nNome:"+w.getName()
           +"\n"+"Cargo:"+w.getRole()
           +"\n"+"Status:"+w.getStatus()+
           "\n"+"ID:"+w.getId()+"\n");
       }
       break;

    case 3:
        System.out.print("Nome do funcionário: ");
        sc.nextLine(); // limpa o buffer do nextInt
        String name = sc.nextLine();
        System.out.println("Nivel de cargo (JUNIOR, MID_LEVEL, SENIOR): ");
        String roleInput = sc.nextLine().toUpperCase();
        Role role = Role.valueOf(roleInput);

        es.addEmployee(name, role);
        break;

    case 4:
        System.out.print("Digite o ID do funcionário para inativar: ");
        Long removeId = sc.nextLong();
        es.removeEmployee(removeId);
        break;
	
	case 0:
        running = false;
        System.out.println("Encerrando sistema...");
        break;

    default:
        System.out.println("Opção inválida");
	
	}
	
	
}
		sc.close();
		
	
	}

}
