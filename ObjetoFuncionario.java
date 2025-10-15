package polimorfismo;

public class ObjetoFuncionario {
	public static void main(String[] args) {
		
		//FUNCIONARIO
		Funcionario funcionario = new Funcionario("Pedro", "151541", 2500.00, "99999-9999", "Rua oi, número 10", "20/10/1995");
		System.out.println("Funcionário: ");
		System.out.println("Nome: " + funcionario.getNome());
		System.out.println("Matrícula: " + funcionario.getMatricula());
		System.out.println("Salário: " + funcionario.getSalario());
		System.out.println("Telefone: " + funcionario.getTelefone());
		System.out.println("Endereço: " + funcionario.getEndereco());
		System.out.println("Data de Nascimento: " + funcionario.getDataNascimento());
		
		System.out.println();
		
		//ADMINISTRADOR
		Administrador administrador = new Administrador("Carla Mendes", "A001", 7200.00, "(11) 97777-6666",
				"Av. Central, 250 - São Paulo/SP", "15/07/1988", 12345);
		System.out.println("Administrador: ");
		System.out.println("Nome: " + administrador.getNome());
		System.out.println("Matrícula: " + administrador.getMatricula());
		System.out.println("Salário: " + administrador.getSalario());
		System.out.println("Telefone: " + administrador.getTelefone());
		System.out.println("Endereço: " + administrador.getEndereco());
		System.out.println("Data de Nascimento: " + administrador.getDataNascimento());
		System.out.println("CRA: " + administrador.getCra());
		
		System.out.println();
		
		//ENGENHEIRO
		Engenheiro engenheiro = new Engenheiro("Lucas Ferreira", "E015", 8900.00, "(21) 98888-5555", 
				"Rua do Sol, 300 - Rio de Janeiro/RJ", "22/11/1990", 45678);
		System.out.println("Engenheiro: ");
		System.out.println("Nome: " + engenheiro.getNome());
		System.out.println("Matrícula: " + engenheiro.getMatricula());
		System.out.println("Salário: " + engenheiro.getSalario());
		System.out.println("Telefone: " + engenheiro.getTelefone());
		System.out.println("Endereço: " + engenheiro.getEndereco());
		System.out.println("Data de Nascimento: " + engenheiro.getDataNascimento());
		System.out.println("Número CREA: " + engenheiro.getNumCrea());
		
		System.out.println();
		
		//MEDICO
		Medico medico = new Medico("Ana Paula Rocha", "M009", 9800.00, "(31) 99999-444", 
				"Rua das Acácias, 45 - Belo Horizonte/MG", "03/02/1983", 78910);
		System.out.println("Médico: ");
		System.out.println("Nome: " + medico.getNome());
		System.out.println("Matrícula: " + medico.getMatricula());
		System.out.println("Salário: " + medico.getSalario());
		System.out.println("Telefone: " + medico.getTelefone());
		System.out.println("Endereço: " + medico.getEndereco());
		System.out.println("Data de Nascimento: " + medico.getDataNascimento());
		System.out.println("CRM: " + medico.getCrm());
		
	}

}
