package entites;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import enums.Role;
import enums.Status;

public class EmployeeService {
	private List<Employee> employees = new ArrayList<>();;
	private Integer idCounter=1;
	
	public EmployeeService() {
	}

	public EmployeeService(Integer idCounter) {
		this.idCounter = idCounter;
	}

	public List<Employee> getEmployees() {
		return employees;
	}

	public Integer getIdCounter() {
		return idCounter;
	}

	public void setIdCounter(Integer idCounter) {
		this.idCounter = idCounter;
	}
	private int generateId() {
		return idCounter++;
	}
//	 Cadastra usuario de acordo com o id classificando como ACTIVE ("ativo")
	
	public void addEmployee(String name, Role role) {
		int id= generateId();
		Employee employee= new Employee(id,name,role,Status.ACTIVE);
		employees.add(employee);
		
		System.out.println(
				"Funcionario Cadastrado com sucesso \n"+
				"ID: "+id+"\n"+
				"Nome: "+ name+"\n"+
				"Cargo: "+role+"\n");
		
	}
	
//Verifica o status do funcionario se estpa ativo ou inativo
	
	public Optional<Employee> findById(Long id) {
		  return employees.stream()
		            .filter(e -> e.getId().equals(id))
		            .findFirst();
		
	}
	
//	Remove usuarios de acordo com o id classificando como INACTIVE("inativo")
	public boolean removeEmployee(Long id) {
		  Optional<Employee> employee = findById(id);

		    if (employee.isPresent()) {
		        employees.remove(employee.get());
		        return true;
		    }
		    return false;
	}
	public void listAll() {

	    if (employees.isEmpty()) {
	        System.out.println("Nenhum funcionário cadastrado.");
	        return;
	    }

	    for (Employee e : employees) {
	    	System.out.println("Nome:"+e.getName()+"\n"+"Cargo:"+e.getRole()+"\n"+"Status:"+e.getStatus()+"\n"+"ID:"+e.getId()+"\n0");
	    }
	}
	
	public Employee findByIdemployee(int id) {
	    for (Employee e : employees) {
	        if (e.getId() == id) {
	            return e;
	        }
	    }
	    return null;
	}

	
	

}
